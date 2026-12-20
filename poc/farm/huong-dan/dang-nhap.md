# Đăng nhập và phân quyền

[← Danh mục chức năng](../README.md) · Sử dụng website

Mở dashboard và nhập **tên đăng nhập web** cùng mật khẩu web. Tài khoản game dùng ở bước tạo ô. Nếu trình duyệt báo lỗi TLS trước khi hiện biểu mẫu, xem [truy cập qua SSH](vps.md).

## Quên mật khẩu

Quản trị viên khác có thể dùng **Người dùng → Đổi mật khẩu**. Nếu chỉ còn quyền quản trị VPS, chạy lệnh sau trong terminal của VPS với đúng tên tài khoản web quản trị hiện có. Thay TEN_ADMIN trước khi chạy.

```sh
sudo -u nso /opt/nso/poc/nso-farmd --state /var/lib/nso-farm/state --add-user TEN_ADMIN --role admin
```

Nhập mật khẩu mới khi terminal hỏi. Lệnh này có thể tạo tài khoản nếu gõ sai tên. Khi đổi đúng tài khoản, các phiên cũ bị thu hồi. Mật khẩu cũ không đọc lại được từ mã băm.

## 1. Người dùng web và phân quyền
- Tạo hoặc cập nhật tài khoản web bằng CLI (mật khẩu đọc từ terminal/stdin, lưu băm PBKDF2-HMAC-SHA256 210.000 vòng trong `<state>/users.json`, không bao giờ truyền qua tham số dòng lệnh):
  ```sh
  poc/nso-farmd --state /private/tmp/nso-farm-demo --add-user admin1 --role admin
  ```
- Có 3 vai trò:
  - `admin`: toàn quyền (tải/xoá mod, quản lý tài khoản game, quản lý người dùng web, proxy, thông báo, mọi ô). Token admin bootstrap trong `<state>/token` giữ nguyên.
  - `player`: được đăng nhập web, xem danh sách mod và danh sách tài khoản rút gọn (chỉ tên gợi nhớ + server, ẩn username/mật khẩu), bấm **Chơi** để mở ô mới thuộc sở hữu của mình, và điều khiển/cài đặt auto trên các ô do mình tạo; bị chặn truy cập các ô của người khác và mọi API quản trị.
  - `viewer`: chỉ xem (allowlist GET hiện có), dùng `viewer-token` hoặc tài khoản vai trò `viewer`.
- Đăng nhập bằng tên và mật khẩu web. Phiên mặc định dùng cookie theo phiên trình duyệt và hết hạn sau 12 giờ không hoạt động hoặc khi daemon khởi động lại. Chọn **Ghi nhớ đăng nhập 30 ngày** trên máy riêng để duy trì đăng nhập qua các lần cập nhật. Mỗi tài khoản có tối đa 16 phiên ghi nhớ, hết hạn cố định tính từ lúc đăng nhập. Trình duyệt nhận cookie HttpOnly, SameSite=Strict và Secure qua HTTPS. Máy chủ chỉ lưu mã băm của mã phiên trong users.json. Dùng HTTPS khi truy cập từ xa.
- Admin chọn **Người dùng → Đăng xuất mọi thiết bị** để thu hồi toàn bộ phiên của một tài khoản web. Đổi mật khẩu, đổi vai trò hoặc xóa tài khoản cũng thu hồi phiên. Token quản trị trực tiếp của daemon vẫn độc lập. Đăng xuất không dừng nhân vật.
- Đăng nhập có giới hạn thử sai (tối đa 5 lần/user/60 giây, 30 lần toàn cục/60 giây → `LOGIN_RATE_LIMIT`).
