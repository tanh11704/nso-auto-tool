# Chiến lược tối ưu theo phép đo

Mục tiêu là giảm CPU seconds, wakeups và I/O trên mỗi công việc hữu ích mà giữ correctness và latency SLO. Chưa chốt budget số khi chưa có baseline NSO phù hợp.

## Thứ tự ưu tiên

| Ưu tiên | Việc của owner/runtime | Lý do | Evidence và tiêu chí qua gate |
|---|---|---|---|
| P0 | Có operation ID, phase marker và baseline idle/active/recovery | Phân biệt useful work, polling và observer overhead | CPU time/operation, queue latency, logical state hash; metrics missing phải explicit |
| P1 | Queue sender chờ event, error backoff bounded, cleanup ownership | Cấu trúc polling/error có evidence cụ thể; có thể test độc lập | E03/E04/E09; same bytes/order, stop không kẹt, threads/FD ổn định |
| P1 có gate | Loại UI shell; điều tra no-raster và silent audio capability | NoUi vẫn raster; audio chỉ đáng tối ưu khi path chạy | E01/E02/E14; paint/audio callback equivalence và trace hotspot |
| P2 | Coalesce metrics/log/UI refresh; giữ critical deadlines | Giảm công việc observer và I/O ít rủi ro hơn đổi tick | E10/E16; observer CPU, bytes/log, detection latency trong SLO |
| P2 | Cap payload/queue/cache, tránh temporary copy sau profile | Giảm churn, bảo vệ peak memory | E06/E07/E13; frame correctness, allocation/op và steady live-set |
| P3 | Batching RMS/network, event hóa automation | Tác động semantics/durability lớn | E04/E11/E15; replay, crash recovery, latency và RPO contract |
| Sau baseline | Đánh giá JVM/native ARM64 | Chi phí port và semantics khác nhau | Cùng kernel/workload và artifact-release settings, xem bên dưới |

Không áp dụng đồng thời nhiều thay đổi rồi gán hiệu quả cho một nguyên nhân. Mỗi candidate có hypothesis, metric chính, correctness gate, fallback và raw trace tương ứng.

## Thí nghiệm có thể làm độc lập ngay

Bộ [harness](../../../poc/apple/energy/README.md) chỉ tính toán số nguyên, queue và raster mảng synthetic; không import game/JAR. So A–D dùng cùng công việc và arrival schedule. E/F dùng event processing giống nhau, E thêm raster mảng 176×220 cho mỗi công việc, F bỏ raster. Đây là phép đo chi phí công việc trình bày phụ; không yêu cầu E/F tạo cùng output visual.

Event mode trong harness giảm nhu cầu poll rỗng về 0 theo counter ứng dụng, nhưng không đồng nghĩa OS có 0 wakeups. Nếu input liên tục bão hòa, event queue vẫn xử lý liên tục và lợi ích idle có thể biến mất. Phải đo cả sparse, burst và saturated workload trước quyết định production.

## So sánh JVM và native

1. Chốt specification của workload: input trace/seed, integer overflow, queue capacity, event ordering, codec/framing và output checksum. Native không được bỏ validation hoặc render mà JVM vẫn làm.
2. So **kernel chung** trước: cùng useful operation count/arrival schedule/latency SLO trên cùng Mac ARM64. Swift/C/C++ dùng release optimization; JVM pin vendor/version/GC/heap, ghi JIT warm-up. Không so JVM trên Mac với native trên iPhone để kết luận về ngôn ngữ.
3. Báo cáo riêng startup cold, steady state sau warm-up, idle dài, burst, saturation, checkpoint/recovery và footprint nhiều worker. Tổng process native/nonheap phải được tính; Xmx không phải RSS.
4. CPU time gồm mọi thread của process; child/helper được ghi riêng và cộng ở cấp ứng dụng nếu có. JFR allocation là JVM view; native cần Allocations/Time Profiler tương ứng, không so object count trực tiếp với bytes hệ điều hành.
5. Chạy tuần tự, counterbalance order, repeated runs và baseline hệ thống trước/sau. So CPU/op, latency, peak/mean RSS, growth, process I/O và measured power đúng scope. Native không mặc nhiên ít năng lượng hơn.

Chưa triển khai native runtime/kernel trong gói này; iOS portability là phần việc của agent khác. Không thay JDK flags, disable GC hoặc ép QoS trên runtime hiện hữu.
