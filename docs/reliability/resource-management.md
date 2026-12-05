# Resource management — Proposed

## Cơ sở
NoUiDisplayComponent vẫn tạo image/paint; legacy game loop có repaint/serviceRepaints và sleeps. Chưa có CPU/RSS benchmark, không đưa số worker/VPS sizing. Static state khiến process/session là đề xuất stability, không tối ưu RAM đã đo.

| Tài nguyên | Ownership / giới hạn | Kiểm chứng và xử lý |
|---|---|---|
| CPU | Worker count/admission và OS quota; giữ game tick semantics | Measure idle/update/render JFR trước throttle; high CPU không tự kết luận spin |
| Heap | Per-profile Xmx sau baseline; chừa native/nonheap/process headroom | GC live set, pauses, OOM; không coi Xmx là RSS limit |
| Native/nonheap | Fonts/images/JNA/class metadata/thread stacks | RSS + NMT khi bật; NMT không bao toàn third-party allocation |
| Threads | Legacy threads + bounded own executors | Baseline stable; snapshot reconnect cycles; join/stop proof |
| FD/socket | Worker closes; parent drains pipes, reaps PID | /proc FD Linux; platform equivalent; after repeated cycles không tăng |
| Disk | logs/WAL/RMS/backups có quota/retention riêng | Low-space trigger stop admission, preserve active state |
| Event queues | Bound frames/count/bytes | Critical overflow→resync/fail safe; telemetry coalesce |
| Network | Deny egress PoC; allowlist authorized profile về sau | Throughput/error counters; no packet payload logs |

## Leak investigation
Phân biệt warm-up/cache với leak: baseline sau warm-up, repeated lifecycle cùng workload; post-GC live heap, RSS slope, FD/thread trends. Không ép full GC liên tục làm hệ thống mất responsiveness. Diagnostics có deadline, rate limit và disk budget; heap dumps có thể chứa credentials nên quyền0600 và retention ngắn. NMT phải bật trước và có overhead, dùng khi cần ([Oracle NMT](https://docs.oracle.com/en/java/javase/21/vm/native-memory-tracking.html)).

## Backpressure và graceful resource release
Control response ưu tiên hơn metrics; log producer không block game loop vô hạn. Parent không waitFor child trước drain output. Khi queue/state store unavailable, ngừng side-effect tasks; không giả vờ checkpoint thành công. Resource limits cấu hình cho daemon và child khác nhau; kill một worker không kéo toàn host.

## Trade-off và mở
Cap memory quá chặt có thể gây churn/recovery storm; CPU quota thấp có thể tạo false watchdog. Giới hạn phải calibration theo [benchmark](performance-benchmark.md), không copy cấu hình mẫu thành production. Xem [deployment](../deployment/production-deployment.md).
