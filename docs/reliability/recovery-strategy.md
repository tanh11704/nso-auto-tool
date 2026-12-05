# Reliability và self-healing — Proposed

## Evidence và scope
Legacy có cleanup socket (`bD.case.java:129-168`) nhưng chưa join hoàn tất; empty `GameMidlet.destroyApp`, CLI exit và memory RMS không đủ để hứa 24/7. Chiến lược sau là target cần test offline trước server được phép.

## Phân loại lỗi
| Class | Ví dụ | Tự phục hồi |
|---|---|---|
| Transient recoverable | Local network interrupted, temporary unavailable đã xác minh | Reconnect sau close, budget còn, state reconciled |
| Recoverable process-scoped | Deadlock/progress watchdog, worker crash một lần | Capture bounded diagnostics, reap, generation mới |
| Permanent/nonrecoverable | Artifact/schema incompatible, missing required class | FAILED, giữ error, không auto restart loop |
| Human intervention | Credential/server denied, CAPTCHA/protection, ambiguous side effect | Pause/FAILED, alert, không bypass/retry |
| Unknown | Unmapped status/exception | Fail closed; classify bằng evidence, không mặc định transient |

## Health và recovery policy
Đề xuất heartbeat mỗi5s, stale15s; game progress timeout theo mode (idle khác combat), không dùng “không di chuyển” làm lỗi chung. Liveness=process/control heartbeat, readiness=baseline coherent và allowed state, progress=game tick/event/ack thích hợp. Heartbeat từ scheduler riêng có thể sống khi game thread chết nên cần nhiều tín hiệu.

Backoff full jitter `uniform(0,min(60s,1s*2^attempt))`, tối đa5 reconnect/15phút/worker, global launch budget để tránh storm. Đây là giá trị thử nghiệm, chưa benchmark. Persist attempts/nextRetryAt và failure class; reset sau healthy window đề xuất10phút, không reset khi daemon restart. Circuit open khi hết budget/permanent; half-open duy nhất1 probe được phép, không probe server đang từ chối truy cập. Maintenance schedule có thể đưa desired PAUSED theo operator, không liên tục reconnect.

```mermaid
flowchart TD
    E[Failure / stale progress] --> C[Classify + freeze new side effects]
    C -->|denied / incompatible / unknown| H[FAILED hoặc HUMAN_REQUIRED]
    C -->|recoverable| B{Budget + desired + permission?}
    B -->|no| H
    B -->|yes| Q[Cancel / release input / close]
    Q --> R[Reap hoặc verified reconnect]
    R --> J[Jittered backoff]
    J --> S[Fresh baseline / new epoch]
    S --> U[Reconcile UNCERTAIN tasks]
    U -->|proof safe| A[Resume scheduling]
    U -->|no proof| H
```

## Graceful shutdown và startup reconciliation
1. Phân biệt trigger: explicit `worker stop`/`platform stop` ghi desired STOPPED trước signal; daemon shutdown, OS SIGTERM/reboot và upgrade drain giữ desired worker hiện có, ghi durable drain/restart intent. Cả hai ngừng admission; recovery không respawn trong shutdown.
2. Cancel tasks, release held keys, checkpoint known/uncertain outcome, close connection/runtime.
3. Deadline grace10s đề xuất, sau đó terminate rồi kill sau5s; log mode thực tế. Không ghi graceful PASS nếu kill.
4. Confirm PID/start token exited, close/drain pipes, reap child, release lease. Persist observed STOPPED chỉ khi đã chắc; desired RUNNING có thể giữ nguyên qua daemon shutdown để reconcile ở boot theo authorization policy.
5. Daemon restart: lock instance, schema/config validate, mark observed stale, inspect owned child identity/handshake, fence unknown generation. Không adopt process từ PID file đơn lẻ. Thao tác từng worker để hạn chế storm.

OS service restart daemon chỉ khi daemon lỗi; worker permanent reason trong DB không biến thành transient. Operator explicit stop toàn platform mặc định ghi STOPPED; OS reboot/service shutdown/upgrade không được tự chuyển desired thành STOPPED. Boot tiếp tục desired RUNNING chỉ nếu profile cho phép reconnect, không permanent failure và recovery budget còn; drain intent cleared sau reconcile. Upgrade pause khác explicit stop, phải ghi trigger/audit rõ.

## Risks và câu hỏi
Không có authoritative acknowledgement cho mọi action; recovery có thể phải dừng chờ người dùng. Không hứa RPO/MTTR trước benchmark và restore drill. Xem [lifecycle](../architecture/runtime-lifecycle.md), [FMEA](failure-mode-analysis.md), [runbook](../runbooks/incident-response.md).
