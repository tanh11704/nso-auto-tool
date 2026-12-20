# Thông báo và theo dõi

[← Danh mục chức năng](../README.md) · Vận hành và kiểm thử

Admin vào **Thông báo**, chọn Telegram hoặc Discord, điền thông tin đích và khóa cần thiết, bật thông báo rồi lưu. Gửi thử và kiểm tra tại kênh đã chọn. Mặc định gửi ra ngoài bị tắt. Không đưa khóa bot hoặc URL webhook vào tài liệu, ảnh chụp hay log.

Mở **Nhật ký & thống kê** để đối chiếu thời điểm cảnh báo với trạng thái ô, số lần chết, EXP và yên mỗi giờ.

## Tốc độ farm và số đo soak

- Card hiện EXP/giờ và Yên/giờ trong cửa sổ trượt 60 phút. Cần đo ít nhất 2 phút mới hiện số. EXP chỉ cộng phần tăng trong cùng cấp; khoảng có lên cấp thì bỏ qua (chưa xác minh EXP có về 0 khi lên cấp hay không). Yên là thay đổi ròng. Khoảng mất dữ liệu quá 30 s không được nối. Card cũng hiện thời gian kết nối liên tục và số lần kết nối lại.
- Daemon ghi `metrics/slot-XX.jsonl` (0600, xoay vòng ở 5 MB) mỗi 60 s cho mỗi ô đang chạy: trạng thái, thời gian chạy và kết nối liên tục, số lần kết nối lại, level/EXP/yên/map, tốc độ, hiệu ứng, cùng RSS/thread/FD của worker (`ps`/`lsof`, lấy ngoài lock supervisor). Không ghi tên tài khoản, mật khẩu, token hay địa chỉ mạng. Đây là nguồn số liệu cho bài 1 giờ P5 và soak P6, thay cho script tạm.
- `poc/farm/soak-offline.sh PHÚT SỐ_WORKER` chạy worker game thật (không đăng nhập, sandbox deny-all), gọi snapshot/frame như daemon và đánh giá độ dốc RSS (chỉ xét khi chạy từ 30 phút trở lên) cùng độ trôi thread/FD sau warm-up. Script không kiểm logic trong game hay mạng; phần đó thuộc soak P6.

## Thiết lập Telegram cá nhân

1. Mở [BotFather](https://t.me/BotFather), gửi `/newbot`, đặt tên và username kết thúc bằng `bot`. Giữ riêng token được cấp. Nên tạo bot riêng để tránh xung đột với webhook hoặc ứng dụng đang đọc tin.
2. Từ thư mục gốc dự án, chạy `python3 tooling/telegram_chat_id.py` trong Terminal. Dán token vào ô nhập ẩn. Mở bot vừa tạo, nhấn **Start**, gửi mã ngẫu nhiên mà Terminal hiển thị rồi nhấn Enter trong Terminal. Sao chép số Chat ID. [Công cụ](../../../tooling/telegram_chat_id.py) chỉ đọc [getUpdates](https://core.telegram.org/bots/api#getupdates) để tìm mã trong chat riêng.
3. Đăng nhập trang quản trị qua HTTPS hợp lệ. Nếu tên miền lỗi SSL, chạy `ssh -N -o ExitOnForwardFailure=yes -L 127.0.0.1:8787:127.0.0.1:8787 nso` trên máy đã cấu hình SSH, giữ cửa sổ mở và truy cập http://127.0.0.1:8787/ qua đường hầm.
4. Vào **Hệ thống → Thông báo**, bật thông báo ra ngoài, chọn **Telegram**, điền **Chat ID** và **Token bot / URL webhook**. Giữ tắt gửi tên nhân vật. Chọn ô dừng do lỗi, hành trang đầy và đạt giới hạn chết. Nếu dùng proxy có thể chọn thêm cảnh báo ngắt proxy.
5. Nhấn **Lưu → Gửi thử** rồi kiểm tra chat riêng. Nếu chưa thấy tin, mở lại bảng thông báo để xem lỗi và kiểm tra đã nhấn Start đúng bot. Cảnh báo theo sự kiện hoạt động riêng với báo cáo kiểm thử 24 giờ.
