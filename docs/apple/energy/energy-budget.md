# Energy budget có thể kiểm chứng

Trạng thái: **chưa chốt target số**. Các smoke samples chỉ dùng kiểm tra harness; chưa có idle/active/recovery baseline NSO đủ điều kiện. Không có target watt hoặc % pin giả định.

| Chỉ tiêu | Định nghĩa và scope | Cách thiết lập target sau baseline | Điều kiện correctness |
|---|---|---|---|
| Idle CPU | CPU delta/wall ×100 một core của toàn app coalition; report worker/parent riêng | Baseline UI idle và headless idle ổn định, chọn ceiling vượt noise có margin | Không ngừng simulation/protocol thiết yếu để “đạt idle” |
| CPU/useful op | Tổng CPU process/helper trong cửa sổ / completed operation | So distribution theo scenario, đặt regression ceiling và mục tiêu cải thiện | Cùng operation definition/input/checksum và latency |
| Wakeups/s | Timer, interrupt, package idle tách từng counter | Baseline idle/burst, chọn counter phù hợp và sampling/tool hợp lệ | Không tăng tail latency quá SLO; wait calls không thay OS counter |
| Memory growth | Post-warmup RSS/footprint/live heap slope qua thời gian/lifecycle | Quan sát cache plateau, đặt growth/ceiling có native headroom | Không ép GC/drop state để che leak |
| Peak/mean memory | RSS lifetime peak, mean sampled, heap/nonheap/native riêng | Baseline nhiều lần trên đúng device/runtime/worker count | Không dùng Xmx như process memory limit |
| Disk writes | Logical/physical bytes và commit count per op/hour | Tách checkpoint/log/RMS; target theo durability contract | RPO, crash consistency và ack semantics giữ nguyên |
| Network I/O | Bytes/messages/connects theo useful workload | Baseline offline mock rồi môi trường được phép của owner | Preserve framing/order/ack/heartbeat; không drop stateful requests |
| GPU | Process GPU time/active interval nếu tool hỗ trợ; system power riêng | Baseline display và offscreen/no-raster verified | Chưa có GPU trace không ghi usage=0 |
| Pin %/giờ | Chênh fraction thực hoặc Power Profiler per-hour units trên device thật | Cửa sổ đủ dài, cùng điều kiện/charging, nhiều lần và baseline | Không extrapolate từ simulator/CPU; không gán system draw riêng NSO |
| Thermal transitions | Time in state, transition rate, thời gian hồi phục; system scope | Baseline nominal/fair/serious frequency và workload exposure | Degrade ngay, hysteresis recovery, critical safe stop |
| Recovery overhead | CPU/time/I/O và mất work chưa commit trong checkpoint/resume | Test scenario crash/suspend, distribution latency và recovery cost | Checkpoint valid/hash, sequence/idempotency và resync |

## Quy tắc phê duyệt budget

Owner và người đo thống nhất scenario, đơn vị, scope, thiết bị, số mẫu, độ biến thiên và SLO trước khi chốt threshold. Lưu baseline hash/version và effective date; khi đổi OS/JDK/GC/compiler/workload phải xem xét rebaseline. Budget gồm giới hạn tài nguyên **và** correctness/latency gate; candidate giảm CPU nhưng mất event hoặc tăng recovery loss không được chấp nhận.

Tách mục tiêu khỏi khả năng quan sát: metric unavailable được ghi lý do và owner cần công cụ/quyền nào; không thay null bằng 0 hoặc coi budget đã PASS. Hold 120 s trong thermal policy và các tham số benchmark chỉ là cấu hình thử nghiệm, không phải target ngân sách được suy từ baseline.
