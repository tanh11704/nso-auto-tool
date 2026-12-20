# Mạng và proxy

[← Danh mục chức năng](../README.md) · Vận hành và kiểm thử

IP chung, SOCKS5, nhóm dự phòng và giới hạn kết nối.

## IP riêng qua proxy SOCKS5 (chạy thật)

Trong `--mode live`, ô có `network.group` là một proxy (`proxy-…`) được ghim policy `transport: SOCKS5` thay vì direct:

- Daemon chỉ resolve **host của proxy** thành IPv4. Host server game giữ nguyên dạng tên trong catalog và được gửi cho proxy (SOCKS5 ATYP DOMAIN), để proxy tự resolve. Policy không có IP server game và không chứa mật khẩu. Relay đọc mật khẩu proxy từ Keychain mỗi lần mở kết nối.
- Không có đường direct để fallback. Relay chốt lỗi và đóng. Mặc định ô dừng. Chỉ khi chọn dự phòng và relay báo `PROXY_DOWN`, supervisor mới thử một proxy khác theo Plan F. Sai hoặc thiếu thông tin xác thực luôn dừng.
- Worker vẫn bị `sandbox-exec` chặn mọi INET và DNS, kể cả tới chính proxy. Chỉ relay trong daemon mở socket.
- Kiểm offline (`test-p5-network.sh`): GCF trong sandbox → UDS → relay → proxy SOCKS5 giả có xác thực → server giả. Server giả chỉ nhận kết nối do proxy tunnel; proxy chỉ nhận tên host. Khi giết proxy, relay chốt `PROXY_DOWN` và server không nhận thêm kết nối nào. Sai mật khẩu proxy thì không có kết nối game.
- Chưa thử với proxy thật. Đây là lượt "qua proxy" của gate P5 và cần người dùng quyết định.

## Plan F · Tài khoản và mạng

- **Tài khoản & mạng** mặc định dừng khi proxy hỏng. Chọn proxy hoặc Tự gán rồi chọn **Đổi proxy còn chỗ** để bật `network.failover=NEXT_PROXY`. Chỉ lỗi `PROXY_DOWN` do relay chốt mới được chuyển. Worker cũ phải đóng trước khi ghi chính sách SOCKS5 mới cho đúng một đích. Không chuyển sang mạng chung. Tối đa 3 lượt trong 24 giờ mỗi ô, tránh proxy nghi lỗi trong 30 phút. Dừng rồi bắt đầu lại dùng proxy gốc. Xem số ô đang dùng và thời điểm hết nghi lỗi trong **Quản lý proxy**.
- **Giờ nghỉ tài khoản** dùng múi giờ daemon. Tối đa 24 khoảng qua đêm hoặc trong ngày. Số giờ tối đa mỗi ngày bằng 0 là không giới hạn. Độ lệch 0–30 phút dịch cả hai đầu cùng một lượng mỗi ngày. Mặc định không có khoảng nghỉ, không dịch giờ. Hạn mức cộng thời gian worker hoạt động của các ô dùng cùng server và tài khoản, kể cả lúc đăng nhập. Lưu vào `limits.json` mỗi 30 giây và khi dừng. Nếu mất điện có thể mất phần thời gian chưa ghi. Khi nghỉ, ô đóng worker, giữ yêu cầu chạy và không tăng retry. Khởi động lại daemon vẫn cần người dùng bấm chạy. **Lịch ngày → Nghỉ** giữ nhân vật ở làng. Nút **Chuyển sang nghỉ thoát game** chuyển mục đó thành khoảng nghỉ ngoại tuyến, cần bấm Lưu.
- Cảnh báo IP tính theo số ô đã cấu hình dùng mạng chung trên từng server. Mặc định cảnh báo từ ô thứ tư. Đặt thuộc tính JVM của daemon `-Dnso.farm.sharedWarningThreshold=3` để chọn ngưỡng. Cảnh báo không chặn chạy.
- **VERIFIED offline** qua FarmTests, MappingTests và P5NetworkTests với máy chủ và hai proxy loopback. Đã thử hết hạn mức, khởi động lại, lỗi xác thực và giữ đường hầm. **INFERRED** nhận diện lời thoại yêu cầu nâng cấp có dấu hoặc không dấu. Khi gặp `CLIENT_VERSION_REJECTED` ô dừng, ghi sự kiện lỗi, không tự đổi version. **UNKNOWN** câu trả lời thật của server và trường hợp chỉ đóng kết nối, không suy ra đổi phiên bản từ mất kết nối.
