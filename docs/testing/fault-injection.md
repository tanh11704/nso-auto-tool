# Fault injection và chaos có giới hạn — Proposed / NOT RUN

## Phạm vi
Chỉ fake runtime, temp DB, child process test và network namespace deny egress. Không thử phá server bên ngoài hoặc production. Trigger xác định bằng barrier/fake clock để tái lập; không sleep random rồi hy vọng race xảy ra.

| Fault / điểm inject | Assertions | Cleanup / abort |
|---|---|---|
| Kill worker sau command sent trước ack | Task UNCERTAIN, no blind resend | Reap old PID/start token, temp state |
| Kill daemon sau desired commit trước IPC | Restart reconciles intent đúng một generation | Single instance lock, no duplicate child |
| Kill daemon khi child còn sống | Verified adopt hoặc fence/stop rồi replace; không PID-only | No orphan left after test |
| Flood stdout/stderr + slow consumer | Control remains bounded; counters/overflow policy visible | Cap log size; stop scenario |
| Truncated/oversized/wrong protocol frame | Reject version/frame, no deserialization side effect | Close connection, bounded diagnostics |
| Reorder/duplicate event, old generation | Ignore stale sequence; gap→resync | Assert no side effect until fresh |
| Network lost/timeout/refusal | Bounded jittered retries; refusal→human required | Never outbound external |
| Disk full/readonly/DB busy | Failed commit không report accepted; tasks quiesce | Dedicated temp volume/mock filesystem |
| Corrupt checkpoint/schema/hash | Fail closed; no migration replay mù | Restore test backup only |
| Wall clock forward/backward, suspend | Monotonic deadlines stable; restart schedule clamp | Fake clock, no host clock modification |
| Deadlocked/blocked task handler | Progress watchdog independent of heartbeat; contain | Deadline process kill allowed only test child |
| Thread/FD growth mỗi reconnect | Detection triggers threshold, parent stable | Leak test bounded cycles |
| Memory/CPU pressure | Resource isolation and operator control remain | Sandbox limits; do not stress shared host unbounded |
| Two simultaneous start requests | One durable desired transition and one active generation | Cleanup exclusive lease |

## Chaos policy
Chỉ sau deterministic suite và snapshot backup; một fault mỗi lần trước khi combine. Record seed/build/hash/error timeline. Abort khi chạm host memory/disk floor hoặc thấy attempted external egress. Không tự sửa host firewall/clock/system service trong nghiên cứu. Xem [FMEA](../reliability/failure-mode-analysis.md), [runbook](../runbooks/incident-response.md).
