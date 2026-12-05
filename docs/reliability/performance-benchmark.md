# Performance benchmark plan — NOT RUN

## Mục tiêu và evidence
Đo trước tối ưu; hiện compile/help/parser không tạo benchmark game. Headless vẫn raster paint ([analysis](../architecture/headless-feasibility.md)). Không có CPU/RAM/session capacity thực đo để công bố.

## Protocol đo
Ghi artifact hashes, adapter version, JDK vendor/version/flags, OS/architecture, cores/RAM, filesystem, permitted scenario, seed, rendering settings, sample interval và tool overhead. Warm-up10phút đề xuất; lấy1s OS metrics,5s JVM/queue, task/event latency histograms. So sánh cùng workload và lặp tối thiểu3 trial cho short tests; long soak ghi raw data + time windows. Simulator workload không thay thế game worker baseline.

| Scenario | Thiết kế | Kết quả cần thu | Gate/giới hạn |
|---|---|---|---|
| Single offline worker | Bootstrap/idle/snapshot/stop | startup p50/p95, CPU/RSS, heap, GC, threads/FD | Không GUI/egress; no claimed live coverage |
| Multiple workers | 1→2→4 theo capacity host; admission stop trước áp lực | Aggregate + per worker, startup contention, isolation | Chỉ fake/offline trước; không tăng session server tự động |
| Repeated lifecycle | 100 cycles, warm-up tách riêng | Child reaped, FD/thread/RSS deltas | Graceful phải phân biệt forced kill |
| Long-running | 1/8/24/72/168h tiers | Memory slope, GC, error/retry/disk trends | [Soak gates](../testing/soak-test-plan.md) |
| CPU stress | Controlled local load/quota, không trên production | Tick delay, missed deadlines, false watchdog | Bound duration, abort khi host unsafe |
| Memory pressure | Lower cgroup cap trên Linux test | OOM behavior, checkpoint uncertainty, parent survival | No real credentials/state; heap dump quota |
| Network interruption | Fake transport disconnect/timeout/reorder; authorized local endpoint only | Reconnect latency/budget/duplicate actions | Deny external egress remains |
| Crash recovery | Kill fake worker/daemon ở commit/ack boundaries | Recovery time, orphan/duplicate count | Exactly-once không được giả định |

## Diagnostic tools
| Công cụ | Dùng trong project | Compatibility / overhead / giới hạn |
|---|---|---|
| JFR | Allocation/GC/thread/CPU sample trong worker PoC | Chọn recording profile và đo overhead; modern JDK; không suy ra legacy JRE có cùng events |
| JMC | Phân tích file JFR trên máy dev | GUI chỉ cho developer; production runtime vẫn headless |
| jcmd | VM.version, Thread.print, JFR.start/dump, GC.class_histogram khi cần | Cùng user và compatible JDK; diagnostics có thể pause, dump nhạy cảm |
| jstack | Thread snapshot nếu jcmd không phù hợp | Pin tool/JDK, chỉ evidence deadlock/wait, không cure |
| jmap | Heap dump fallback khi cần | Có thể stop-the-world/disk lớn; ưu tiên jcmd nơi hỗ trợ |
| jstat | GC counters sampling | JVM-dependent, correlate RSS/latency |
| VisualVM | Attach local test worker để kiểm tra heap/threads | Dev only; sampling/profiling đổi workload |
| async-profiler | CPU/native/alloc hotspot khi JFR chưa đủ | Native platform/permission gate, chưa cài; không prerequisite |
| Micrometer | Counters/timers/queue gauges ở engine/supervisor | API + registry overhead chưa đo; M9 |
| Prometheus/Grafana | Scrape/history/visualization | Separate services thêm RAM/disk; optional M9 |
| Linux ps/pidstat/top/proc | CPU,RSS,FD,network/cgroup events | Linux-only recipes; Mac không thay /proc bằng số liệu giả |

JDK diagnostic capabilities tham chiếu [Oracle Diagnostic Tools](https://docs.oracle.com/en/java/javase/21/troubleshoot/diagnostic-tools.html); NMT coverage/overhead xem [Oracle NMT](https://docs.oracle.com/en/java/javase/21/vm/native-memory-tracking.html). Không có tool nào trong bảng được coi là đã profile game ở lượt nghiên cứu này.

## Phân tích và trade-off
So sánh p95 latency, post-GC live set, RSS trend sau warm-up, CPU/core và per-worker slope, không chỉ average. Chỉ cân nhắc throttle rendering nếu thấy hotspot và có behavior regression fixtures. Chốt maxWorkers = giá trị thực đo giữ CPU/RAM/disk headroom, không extrapolate linear vô hạn. Open: idle có auto-connect? cần font/native gì? Xem [PoC](../roadmap/proof-of-concept.md).
