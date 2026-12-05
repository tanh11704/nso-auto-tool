# Failure Mode and Effects Analysis — Proposed

## Phạm vi và căn cứ
Ưu tiên correctness/stability; chưa có production data để gán occurrence/RPN định lượng. “Evidence” phân biệt lỗi source đã thấy với failure thiết kế dự phòng. `Headless.java:20-21` memory RMS, `GameMidlet.java:31` empty destroy, `NsoCli.java:47,75,218` exit/bootstrap/wait chỉ ra rủi ro thực tế. Xem [risk register](../discovery/risk-register.md).

| Failure | Cause / evidence | Impact | Detection | Recovery | Prevention |
|---|---|---|---|---|---|
| Bootstrap treo | Headless.main không deadline ở CLI :75 | Worker không ready | Supervisor startup deadline | Grace stop rồi kill child; classify | Parent deadline; no auto infinite loop |
| Display ready giả game ready | CLI :223-227 chỉ kiểm Display | Task sai world/state | Fresh baseline/identity proof | Disable tasks, synchronize | Readiness contract khác liveness |
| Crash JVM | LinkageError/native/OOM; khả năng chưa test | Mất session, effect uncertain | Exit status+generation+heartbeat | Reap; record UNCERTAIN; retry budget | Pin artifacts; resource limits |
| Main alive nhưng game deadlock | Legacy nhiều thread/singleton | Không progress | Heartbeat + game tick/progress + Thread.print | Quiesce/diagnostic, restart scoped | Command deadlines, owner discipline |
| Socket disconnect | Network/maintenance | Task dở dang | Connection event, timeout/state stale | Backoff; reconcile task effects | Deadline; authorized endpoint |
| Server denied/credentials/CAPTCHA | Explicit refusal | Retry gây vi phạm/lockout | Typed refusal từ adapter, UNKNOWN nếu chưa map | FAILED/HUMAN_REQUIRED, không retry | Không bypass, require operator |
| Mất RMS khi restart | VERIFIED Headless memory | Mất config game/local state | Restart persistence test | Không giả vờ restore; operator config | Persistent RMS provider + per-worker dir PoC |
| Duplicate worker | Race/start/reboot/PID reuse | Hai runtime cùng session | Lease + generation + start token | Fence old; verify exit trước spawn | Single daemon lock, transactional desired |
| Orphan process | Daemon crash | Session vẫn active không ai quản | Startup enumerate owned children+handshake | Adopt only verified generation; else quarantine/stop | OS process groups/cgroups + parent-loss policy |
| IPC full / log flood | stdout mixed protocol, slow reader | Deadlock/control lost | Queue depth, parse errors, pipe stall | Safe pause; bounded log discard counter | Drain streams, dedicated framing/channel |
| Thread/FD leak | close/interrupt thiếu join; repeated reconnect | Exhaustion | Count baseline/trend/limits | Restart after capture; FAILED nếu lặp | Repeated lifecycle tests, leak budget |
| Heap/native leak | Cache/render/resources; chưa đo | OOM/host pressure | RSS/heap/GC slope, cgroup events | Contain worker, cap concurrency | Soak, JFR, memory headroom |
| Disk full | Log growth/WAL/checkpoint | Không persist desired/task | Free space floor + write errors | Stop new mutations/tasks, alert, bounded cleanup | Rotation/retention/quota; never delete active DB blindly |
| DB corruption | Crash/storage error | Desired/history untrusted | Integrity/schema/checksum | Fail closed; restore verified backup offline | Transactions, fsync policy, restore drills |
| Checkpoint stale/incompatible | Upgrade/epoch mismatch | Replay sai action | Version/config/identity guard | UNCERTAIN or manual migrate | Versioned codec, no blind replay |
| Clock jump | NTP/suspend | Sai deadline/retry storm | Compare monotonic/wall deltas | Recalculate schedules conservatively | Monotonic local deadlines, wall for audit |
| Host reboot / power loss | OS failure | All workers mất | OS service + startup reconcile | Respect persisted desired + reconnect policy | Backups, ordered boot, start rate limit |
| Config/artifact sai | Hash/resource/dependency mismatch | Khởi tạo lệch version | Offline validate/hash/capabilities | Permanent failure, rollback profile | Immutable releases, profile pin |
| Secret in logs | CLI key trace :240-241 | Credential disclosure | Redaction tests/canary secret | Stop sensitive tracing; rotate secret manually | No key/raw packet log, secret reference |

## Trade-off và acceptance
Restart là containment, không proof exactly-once. Không tự chạy lại giao dịch/item command sau uncertainty. Mọi retry có budget bền; host service restart không reset permanent failure. Chưa đo xác suất lỗi, capacity hoặc MTTR. Xem [recovery](recovery-strategy.md), [fault tests](../testing/fault-injection.md).
