# Thiết kế energy modes

Các mode là policy cho owner tích hợp sau khi capability và correctness đã được xác minh. Chưa áp dụng vào NSO. [policy.py](../../../poc/apple/energy/policy.py) là model thuần phát quyết định, không điều khiển process.

## Tách lựa chọn người dùng và ràng buộc hệ thống

Base mode: Interactive, Passive hoặc Headless macOS. Overlay: Low Power, Thermal Protection, iOS Suspended/Resume. Overlay hạn chế optional workload của base; không tự bật UI/audio khi rời thermal mode. Thứ tự xử lý an toàn: critical stop latch → iOS suspension → serious thermal → Low Power → fair deferral → base. Suspension luôn cấm thực thi dù một decision khác có độ ưu tiên cao hơn; stop latch chỉ là kế hoạch dừng khi còn quyền thực thi.

| Mode | Render/UI/audio | Scheduling/telemetry | Simulation/network/persistence |
|---|---|---|---|
| Interactive | Presentation phục vụ người dùng, dirty redraw nếu an toàn, audio theo nhu cầu | Đánh thức vì input/events; telemetry có giới hạn | Giữ tick và protocol; persist theo durability contract |
| Passive | UI status thưa/coalesced, ngừng animation trang trí nếu không có side effect | Hoãn work optional; không poll màn hình không được xem | Same logic, deadline và ingress; giảm UI cadence không giảm game cadence |
| Headless macOS | Không cửa sổ; no-raster/silent audio chỉ khi capability gate PASS | Event queue và deadline cần thiết; snapshot khi được yêu cầu | Giữ updates, receive/send ordering và callbacks; headless hiện hữu vẫn paint |
| Low Power | Giảm UI/telemetry, hoãn export/analytics | Batch maintenance với leeway hợp SLO; không thay global OS settings | Không hoãn commit quan trọng/ack hoặc heartbeat tùy ý; nếu không đáp ứng contract thì stop admission |
| Thermal Protection | Bỏ presentation optional, hoãn diagnostics nặng | Cấp tài nguyên cho checkpoint/cancel; giảm concurrency optional | Không giảm tick âm thầm; nếu không thể giữ correctness thì chuyển quiesce và safe stop |
| iOS Suspended/Resume | Ngừng display/audio không thiết yếu khi rời foreground | Khi suspended không có loop chạy nền; callback OS là điều kiện được tiếp tục | Checkpoint lúc còn budget, cancel tasks, khi resume validate checkpoint/session và resync; không catch-up hàng loạt missed tick |

## Capability contract đề xuất

Owner cung cấp các capability `canSuppressRaster`, `canSilenceAudioPreservingCallbacks`, `supportsQuiesce`, `supportsDurableCheckpoint`, `canResumeFromCheckpoint`. Mặc định false cho capability chưa chứng minh. Missing capability không được bỏ công việc tùy tiện; chuyển policy hạn chế optional ở ngoài core, hoặc safe-stop nếu thermal yêu cầu giảm thêm.

Ứng dụng cần deadline/cancel path riêng cho backgrounding; checkpoint phải có acknowledgement durable. UI nên thể hiện mode/reason, checkpoint status và tình trạng cần resync, không hiển thị watt hoặc % pin tiết kiệm không đo được.

## Hysteresis

Degrade ngay khi state tăng mức; recovery chỉ sau một khoảng liên tục trong nominal/fair rồi từng bước. Model dùng hold 120 giây để thử nghiệm, **đây là tham số policy đề xuất, chưa phải target energy đã hiệu chuẩn**. Tăng nhiệt trở lại hoặc sensor unknown xóa đồng hồ recovery. Critical tạo latch; không tự restart khi chỉ thấy một mẫu nominal.

Low Power bật thì áp dụng ngay; khi tắt có thể debounce UI optional trước khôi phục, nhưng điều kiện OS suspension và critical không debounce. Production owner phải cấu hình/đo hold phù hợp thiết bị và SLO; model hiện giữ Low Power theo signal tức thời và hysteresis cho thermal.

Chuyển mode có generation ID, idempotent action và một coordinator để tránh nhiều observer schedule cùng task. Mỗi transition ghi monotonic time, reason, from/to, dropped/coalesced optional count; không ghi payload hoặc credentials.
