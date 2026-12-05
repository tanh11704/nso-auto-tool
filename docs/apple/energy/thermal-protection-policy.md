# Policy bảo vệ nhiệt

Đây là policy dự kiến và model kiểm thử, không phải cơ chế bảo vệ đã tích hợp. Thermal state là phân loại áp lực nhiệt của hệ thống, không phải nhiệt độ °C hay riêng nhiệt do NSO tạo ra.

Apple hướng dẫn quan sát power/thermal notifications, giảm optional workload theo mức áp lực và giảm/dừng work ở critical. [Apple responding to power notifications](https://developer.apple.com/documentation/xcode/responding-to-power-notifications). Đọc `thermalState` trước đăng ký thermal notification theo [Apple notification contract](https://developer.apple.com/documentation/foundation/processinfo/thermalstatedidchangenotification).

## State machine

| Signal | Hành động tức thời | Điều kiện rời mức |
|---|---|---|
| Nominal | Base mode và Low Power overlay, không tự replay backlog | Nếu đang bị hạn chế, phải qua recovery hold |
| Fair | Hoãn analytics/export/scan không khẩn, coalesce UI | Liên tục nominal/fair đủ hold, giảm từng cấp; optional fair vẫn bị hạn chế khi signal còn fair |
| Serious | Ngừng render/audio optional nếu capability an toàn, stop admission optional, chuẩn bị quiesce/checkpoint | Nominal/fair ổn định đủ hold; không restore chỉ vì một notification giảm |
| Critical | Latch safe stop; cấm task mới; cancel optional; checkpoint có budget ngắn nếu còn quyền; đóng transport/lifecycle an toàn | Mọi cấp hồi phục xong, checkpoint hợp lệ và restart request/revalidation; không tự restart loop |
| Unknown/mất sensor | Không coi là mát; giữ restriction, reset recovery timer, phát trạng thái degraded | Có sensor lại và đi qua recovery hold |
| iOS suspend | Không thực thi khi OS không cho chạy; chỉ lưu/cancel lúc app còn thời gian | OS resume + validate/resync; nhiệt và Low Power đọc lại ngay |

Model [policy.py](../../../poc/apple/energy/policy.py) dùng clock monotonic, degrade ngay, hold 120 s trước mỗi bước phục hồi và critical latch. Tests bao gồm notification dao động, unknown, thứ tự ưu tiên, timestamp đi lùi và restart bị từ chối trước recovery. 120 s là ví dụ cần calibration; không phải nhiệt độ hoặc energy budget.

## Quy trình dừng

1. Coordinator nhận signal và phát transition duy nhất; không chạy full heap dump/JFR profile nặng ở critical.
2. Chặn work mới, báo unavailable/degraded; không drop command đã acknowledge như thể thành công.
3. Yêu cầu owner quiesce và checkpoint theo deadline có cấu hình. Deadline phải phù hợp lifecycle OS và dữ liệu đo; gói này chưa chọn thời lượng production.
4. Nếu commit thành công, ghi version/hash/sequence và durable acknowledgement. Nếu thất bại/hết budget, giữ checkpoint cũ, đánh dấu chưa có checkpoint mới; không giả vờ an toàn.
5. Đóng resource, stop worker theo lifecycle owner. Nếu không thể stop đúng deadline, supervisor có thể terminate theo policy đã thống nhất, ghi nhận khả năng mất work chưa commit; không sửa source owner ở đây.
6. Restart/resume đọc lại thermal/Low Power, kiểm tra checkpoint integrity và session/network validity. Không tự chạy lại operation có side effect khi chưa có idempotency/resync proof.

Trên iOS, callback suspend/terminate không đảm bảo luôn có đủ thời gian để save; cần incremental durable state ở các safe point. Không giữ app sống bằng timer/audio giả. [Apple background execution](https://developer.apple.com/documentation/uikit/extending-your-app-s-background-execution-time).

## Thực thi trong bộ công cụ

`ThermalProbe.swift` chỉ đọc ProcessInfo. Runner synthetic kiểm tra trước và khoảng mỗi giây; thấy serious/critical thì dừng child synthetic. Đây là guard benchmark coarse, không thay runtime coordinator hoặc notification-driven policy. Nếu probe chưa build/không đọc được, runner ghi unavailable và kết quả không đủ điều kiện kết luận nhiệt. Chưa cố tình tạo tải nóng hay chỉnh power setting để ép transition.

Đo physical temperature cần cảm biến ngoài có vị trí/chu kỳ/hiệu chuẩn, ghi ambient riêng. Không suy °C từ nominal/fair/serious/critical hoặc từ `powermetrics thermal`.
