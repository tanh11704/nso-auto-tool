# Hang động

[← Danh mục chức năng](../README.md) · Lịch và nhiệm vụ

Trong ô **Đánh quái → Hang động**, đặt giờ, chọn map quay lại rồi lưu. Giữ **Dùng lệnh bài khi hết lượt** ở trạng thái tắt nếu muốn tránh tiêu lệnh bài.

**Nếu đang đi cùng Quạt**, hãy kiểm tra nhóm trước giờ vào hang. Khi nhóm thực tế có hơn một người, hệ thống từ chối vào với mã `CAVE_SOLO_ONLY`. Tắt tự lập nhóm để tránh ghép lại, rời nhóm hiện tại và kiểm tra số thành viên trước khi chạy. Có thể bật lại tổ đội sau khi ra hang.

## Kiểm tra vũ khí trước khi vào

Đặt **Cấp yêu cầu tối thiểu của vũ khí đang mặc** từ 1 đến 150. Ví dụ 40 nghĩa là vũ khí yêu cầu cấp 40 trở lên, không phải mức nâng +40. Nếu không đọc được trang bị hoặc vũ khí không đạt, ô dừng trước khi dùng lệnh bài. Đặt 0 để bỏ qua kiểm tra này. Đây là một điều kiện tối thiểu, không dự báo nhân vật có thể hoàn thành hang.

## Hang động

**VERIFIED offline** — `w.F()` kiểm tra giờ/phút `N.bp/bo` và cờ hang `N.aR`. Lệnh bài dùng `N.aS`, giờ/phút `N.br/bq`, ID 280. Form N dùng `B.aw` cho đan. Lịch web chạy riêng, không sửa các giờ trong form. `j.h()` chọn map 91, 94, 105, 114, 125 hoặc 157 theo cấp. Auto gọi `j.J()` rồi `B.a(c)` trên ngăn xếp rỗng. `j.F()` gọi `bK.dr()` khi nhóm có hơn một người, cũng là lệnh client dùng để rời nhóm. Auto chặn khởi chạy trong trường hợp này với `CAVE_SOLO_ONLY`. Không có bằng chứng cần phối hợp nhóm trong task này.

**UNKNOWN live** — `aM.cY` khớp nhãn lượt vào hang còn lại của `bM.am[16]`. Chưa xác minh số lượt cấp mỗi ngày, thời điểm server cập nhật, điều kiện vào từng hang hay kết thúc mọi map. `aM.dr` dùng theo dõi tiến độ. Hết lượt thì dừng trừ khi chủ động bật dùng lệnh bài. Mỗi lần bắt đầu chỉ yêu cầu một lệnh bài, chờ lượt tăng rồi mới khởi chạy. Nếu chưa xác nhận, kiểm tra hành trang trước khi chạy lại.
