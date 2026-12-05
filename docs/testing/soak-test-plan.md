# Soak test plan — tất cả NOT RUN

## Điều kiện vào
PoC được phê duyệt và qua offline lifecycle gate, artifact/profile pinned, deny egress hoặc authorized test environment rõ ràng, không credentials thật trong fixture, diagnostic/log quotas, baseline sau warm-up và cách cleanup đã test. Simulator soak và actual game worker soak ghi thành hai loại khác nhau.

## Acceptance gates đề xuất
Các ngưỡng trend là gate thử nghiệm, không kết quả đo/capacity. Dùng warm-up10phút; lấy median mỗi5phút, slope least-squares trên các median sau warm-up. RSS/heap allocator có thể không trả bộ nhớ ngay; fail trend kích hoạt điều tra, không tự kết luận memory leak.

| Tier | Workload / fault | Acceptance criteria cụ thể |
|---|---|---|
| 1 giờ | 1 fake/offline worker, lifecycle + 100 startup/stop cycles riêng | 0 GUI/egress, 0 orphan/duplicate generations, 100/100 exit trong grace10s cho graceful gate; kill nào cũng ghi failure riêng; FD/thread cuối về baseline±2 sau quiescence |
| 8 giờ | 1 worker steady, task pause/resume/cancel deterministic | 0 unhandled failure/unsafe action; every scheduled task terminal hoặc paused có lý do; queue≤configured bound; after warm-up RSS end median≤baseline median+max(16MiB,10%); post-GC heap không tăng liên tục |
| 24 giờ | Continuous idle/active mix, 10 fake disconnects | 10/10 recovery theo policy≤120s hoặc FAILED đúng class/budget; no duplicate dispatch for lost ack; bounded logs/disk; RSS positive slope≤1MiB/h và net growth≤max(32MiB,15% baseline) |
| 72 giờ | Multi-fake workers tăng sau benchmark, daemon crash/reboot simulation | 0 dual active generation; all committed desired states recovered; task uncertainty preserved; retry budget survives restart; FD/thread no positive trend, memory same24h gate |
| 168 giờ | Authorized workload hoặc offline scenario rõ; backup/restore/rotation/clock faults | 7 daily backup verifiable; restore drill desired STOPPED; 0 secret leak; all injected failures classified with evidence, no unexplained restart; memory/resource gates như24h, no disk floor breach |

Nếu throughput thấp/idle không tạo task thì không được coi feature/task soak đã pass. Số lượng worker không ấn định cho production; multi-worker test dùng capacity đã đo. Post-GC heap chỉ so khi có GC naturally hoặc bounded diagnostic policy, không force GC mỗi sample.

## Báo cáo bắt buộc
Start/end UTC, host/JDK/profile/hash, mode fake/offline/authorized, sample raw files, timeline faults/recoveries, restart/forced kill count, CPU/RSS/heap/GC/thread/FD/disk summary, threshold violations, exact exit reason và verdict PASS/FAIL/INCONCLUSIVE. Mất metrics dài>60s hoặc thiếu evidence cleanup → INCONCLUSIVE, không PASS. Failure sửa rồi chạy lại từ tier liên quan; 168h không thể rút thành lời hứa trong audit.

## Rủi ro và liên quan
Threshold khởi đầu cần hiệu chỉnh từ baseline với lý do; không hạ ngưỡng sau test để che lỗi. Live-server behavior chưa được phép, không thêm tự động. [Benchmark](../reliability/performance-benchmark.md), [strategy](testing-strategy.md), [acceptance](../roadmap/acceptance-criteria.md).
