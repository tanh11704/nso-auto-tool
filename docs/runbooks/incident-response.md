# Runbook xử lý sự cố — Proposed

## Phạm vi
Đây là quy trình cho platform tương lai; commands `nso worker ...` chưa tồn tại trong CLI hiện tại. Không copy chạy trên source audit. Trạng thái current CLI và commands proposed xem [CLI design](../architecture/cli-design.md).

| Triệu chứng | Triage có bằng chứng | Hành động / điều kiện phục hồi |
|---|---|---|
| Worker không ready | Profile hash/JDK, startup stage, resource/native error, heartbeat vs baseline | Không tăng timeout mù; permanent→FAILED; runtime capture có deadline |
| Heartbeat sống nhưng không progress | Snapshot freshness, pending ack, thread dump, queue/log stall | Pause admission; reconcile effect; contain process nếu timeout |
| Reconnect storm | Error class, retry budget/history, refusal/maintenance | Open breaker; không reset DB budget; operator chỉ enable sau nguyên nhân rõ |
| Disk low/DB write error | Free space/WAL/log quota, last committed intent | Stop new tasks, rotate only safe old logs; không xóa active DB/WAL |
| Crash/OOM | Exit status/cgroup event, last generation/task state, bounded dump | Record UNCERTAIN; enforce limits; restart only recoverable+budget |
| Duplicate/orphan workers | Process start token, parent ownership, handshake generation | Fence stale, confirm exit trước replace; không kill theo PID file chưa xác minh |
| Suspected secret leak | Log canary/raw key traces, access exposure | Stop sensitive log collection; restrict artifact; operator rotate secret |
| Corrupt state | Integrity/schema/checkpoint hash | Stop/fence, backup forensic bounded, restore offline desired STOPPED |

## Recovery checklist
1. Freeze side effects và ghi desired state trước nếu storage còn writable.
2. Giữ timeline/version/hash/request IDs đã redacted; không thu raw credentials.
3. Confirm process identity rồi graceful stop có deadline; kill được ghi forced containment.
4. Restore/config rollback chỉ từ bản verify, kiểm tra profile/schema/RMS consistency.
5. Fresh baseline+identity+authorization trước resume; task uncertain có quyết định rõ.
6. Đóng incident bằng root cause/evidence/test regression; không gọi “resolved” vì chỉ restart thành công.

Liên quan: [FMEA](../reliability/failure-mode-analysis.md), [recovery](../reliability/recovery-strategy.md), [production](../deployment/production-deployment.md).
