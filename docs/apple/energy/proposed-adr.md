# ADR đề xuất: tối ưu năng lượng theo capability và evidence

Trạng thái: **Proposed**, ngày 01/12/2026. Không ghi đè ADR hoặc code của các agent khác; chưa được thông qua để triển khai production.

## Bối cảnh

Legacy PC ghép simulation và repaint trong cùng loop, có counter theo tick, NoUi vẫn raster, sender polling và các đường shared static state. macOS headless thành công không đồng nghĩa no-render; iOS chưa có semantic/runtime parity được xác nhận trong gói này. Giảm tùy ý tick hoặc bỏ callback có thể đổi trạng thái.

Measurement hiện có trong nhiệm vụ này chỉ là synthetic smoke. Thiếu controlled NSO baseline, timer trace và process energy hợp lệ; chưa chọn numeric targets hoặc khẳng định native tiết kiệm hơn JVM.

## Quyết định đề xuất

1. Đo useful operations, logical correctness, latency và resource scope trước thay đổi. Raw evidence, version/hash và reproduction command là bắt buộc cho mọi claim.
2. Giữ simulation/protocol cadence khi chưa có equivalence proof. Tách render/audio/UI optional qua capability do runtime owner xác minh; default capability chưa rõ là false.
3. Dùng bounded event queues và monotonic deadlines cho thành phần có nguồn event đầy đủ. UI/telemetry được coalesce, critical state event không được silently drop; overload có fail-safe/resync rõ ràng.
4. Energy policy kết hợp base mode với Low Power/thermal/lifecycle constraints. Degrade nhanh, recovery hysteresis, critical stop latch; suspend iOS không được giả định chạy liên tục.
5. macOS JVM và native ARM64 được so trên cùng semantic fixture/device và settings release; iOS có campaign physical-device riêng. Đo cold/startup, steady, idle và recovery tách biệt.
6. Chỉ thay implementation sau replay/fixture gate; triển khai bởi owner macOS/iOS, không patch legacy/decompile trong gói energy.

## Lựa chọn đã cân nhắc

| Lựa chọn | Đánh giá |
|---|---|
| Tăng sleep/giảm `B.aJ` tùy ý | Không chấp nhận: `B.aJ` pace cả update, không chỉ render |
| Coi NoUi là zero rendering | Không đúng với evidence source/experiment cũ |
| Rewrite toàn bộ sang native ngay | Trì hoãn: chi phí/semantics lớn, chưa có baseline chứng minh hotspot nằm ở JVM |
| Chuyển mọi tick sang event-only ngay | Không đủ điều kiện: tick counters và time-dependent actions cần model/replay |
| Giữ runtime gốc và có instrumentation/optimization độc lập | Chọn cho giai đoạn này: bảo vệ ownership và tạo evidence tái lập |

## Hệ quả

Có thêm instrumentation, workload fixtures, queue/cancellation design và trách nhiệm duy trì baseline. Có thể tối ưu observer/UI trước, nhưng no-raster hoặc event hóa automation phải đợi gate. Chế độ critical có thể dừng session để giữ correctness/thiết bị thay vì tiếp tục với tick sai. Missing metric làm hẹp kết luận, không tạo số 0 thay thế.

## Điều kiện thông qua và bàn giao

Owner review capability semantics, safe-point checkpoint và overload behavior; chốt latency/durability SLO. Chạy controlled campaign, xem variation/effect size và budget sau baseline. Cần bằng chứng không lost/duplicate event, correct checkpoint/resume và bounded resources. Chỉ sau đó mới tạo ADR chính thức theo quy trình repository; tệp này vẫn giữ trạng thái Proposed.
