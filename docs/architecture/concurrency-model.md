# Concurrency và isolation — Proposed

## Bằng chứng
PC `bD.case.java:27,39-44` giữ static singleton transport; `nso/GameMidlet.java:13,25` static current MIDlet; `cj.java:11` static Canvas; CLI `NsoCli.java:47` exit JVM. Chưa có bằng chứng reset sạch toàn bộ static graph. [Mapping](../reverse-engineering/class-mapping.md) và [loop](../reverse-engineering/game-loop-analysis.md) mô tả các thread legacy.

| Mô hình | Correctness/isolation | Overhead | Quyết định |
|---|---|---|---|
| N session cùng JVM | Static state có thể xung đột; crash/System.exit chung | Có thể tiết kiệm heap nền, chưa đo | Không chọn |
| Thread/session | Không cô lập static, deadlock/shared resources | Thấp hơn process về lý thuyết | Không đủ |
| Classloader/session | Không cô lập JVM global, natives, MIDletBridge/System.exit đầy đủ | Complexity cao | Không chọn ban đầu |
| Process/session | Cô lập static/heap/crash; RMS dir phải riêng | JVM RAM/startup chưa đo | Proposed mặc định |
| Worker pool nhiều session | Quay lại static collision | Chưa benchmark | Không chọn |
| Hybrid supervisor + process/session | Một daemon, giới hạn số worker đồng thời | Control overhead nhỏ chưa đo | Target |

## Thread ownership
Legacy giữ thread nội bộ; không viết lại chúng. Worker thêm một bounded command owner và deadline scheduler. Snapshot reads/actions phải được serialize qua adapter trên thread được legacy cho phép; chưa xác minh thì capability unavailable. Daemon có single reconciliation owner; DB write tuần tự và ngắn. Pipes được drain độc lập để logging không khóa control.

Mỗi plugin có resource claims: movement, combat, inventory, session, map-transition. Arbiter cấp claims theo priority và deterministic FIFO tie-break; không cho hai task cùng điều khiển input. Một command đang pending không retry vì timeout trừ khi biết chưa gửi hoặc có idempotency proof. Event queue overflow: counters/telemetry coalesce; state-critical events yêu cầu snapshot resync hoặc stop, không âm thầm drop.

## Lifecycle invariants
Một workerId chỉ một active generation. Acquire singleton daemon lock → reconcile PID/start token/child handshake → fence old generation → spawn; không dựa PID đơn lẻ vì PID reuse. Dùng workdir/RMS/log riêng. Giới hạn launch concurrency để tránh storm. Không chọn Virtual Threads/reactive trước measurement.

## Risks và verification
Process không giải quyết server duplicate session nếu restart quá sớm; cần confirmed exit và authorized server policy. CPU/RSS overhead chưa đo; [benchmark](../reliability/performance-benchmark.md). Test stale event, orphan worker, control pipe full và duplicate start trong [fault injection](../testing/fault-injection.md).
