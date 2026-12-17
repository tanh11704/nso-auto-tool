# 4. Công cụ phụ

## Xem game

Tab **Xem game** hiển thị màn hình nhân vật.

- **FPS**: 1, 2, 5, 10 hoặc 15 khung/giây. FPS cao tốn CPU và băng thông hơn.
- **Phóng to**: xem toàn màn hình, giữ tỉ lệ. Thoát bằng **Thu nhỏ** hoặc phím `Esc`.
- Phía dưới có danh sách skill đã học của nhân vật.

## Chức năng app

Cho phép điều khiển **menu game gốc** ngay trên web (đập đồ, danh vọng, hang động, PK âm, Auto 20, nhóm, nhặt đồ…).

1. Bấm **Điều khiển app**. Farm/buff của ô **tạm ngưng**, nhưng game vẫn kết nối.
2. Chọn mục ở danh sách *Chức năng* (hoặc từ nút “Mở … trong app” ở tab Cài đặt).
3. Thao tác bằng biểu mẫu hiện ra, hoặc bấm trực tiếp lên **Màn hình app**. Bàn phím: phím mũi tên, `Enter`, `0–9`, `*`, `#`; `F1`/`F2` là hai phím mềm.
4. Xong thì bấm **Trở lại farm / buff**. Cấu hình trước khi điều khiển được khôi phục.
- **Làm mới** tải lại màn hình app.
- **Ghi nhận**: bật rồi tự mua, dùng sách hoặc mặc đồ từng món một, có chờ xác nhận. Có nút *Xem dữ liệu ghi nhận*, *Thêm sách vào danh sách trắng*, *Bỏ khoá các item đã lỗi*.

## Nhật ký

Lịch sử tối đa 200 sự kiện gần nhất của ô. Lọc theo nhóm:

- Tất cả
- Đánh quái / Chết / Lên cấp
- Nhiệm vụ / Tà Thú / Chuyển map
- Hành trang / Bình / Sách
- Kết nối / Bảo trì / Lỗi

Bấm **Tải lại** để cập nhật. Nhật ký không chứa tài khoản hay mật khẩu.

## Quản lý proxy

Dành cho ô **IP riêng**. Nút **Quản lý proxy** mở danh sách proxy SOCKS5.

| Trường | Ý nghĩa |
|---|---|
| ID | Dạng `proxy-01`. |
| Host / Port | Địa chỉ proxy (mặc định 1080). |
| Số ô tối đa | Số ô được dùng chung proxy (1–64). |
| Tên đăng nhập / Mật khẩu | Nếu proxy yêu cầu. Mật khẩu lưu riêng, an toàn. |

Chỉ hoạt động ở `--mode live`. Nếu proxy lỗi, ô **dừng**, không bao giờ tự chuyển sang IP máy.

## Thông báo (Telegram / Discord)

Mặc định tắt. Bấm **Thông báo**:

1. Tick *Bật thông báo ra ngoài*.
2. Chọn kênh. Telegram cần **Chat ID** và **token bot**; Discord cần **URL webhook** (dán vào ô token/URL).
3. Chọn các **sự kiện** cần báo: sắp hết bình, ô dừng do lỗi, bảo trì quá 8 giờ, mất kết nối quá 8 giờ, đạt giới hạn chết, hành trang đầy, proxy bị ngắt, hồi sinh thất bại, không tới được map lên cấp, tạm dừng cộng điểm, NV ngày/Tà Thú có kết quả khác hoàn thành…
4. *Gửi kèm tên nhân vật* (tuỳ chọn).
5. **Lưu**, rồi **Gửi thử** để kiểm tra.

Giới hạn an toàn: gộp sự kiện giống nhau trong 5 phút, tối đa 20 tin/giờ. Để trống ô secret để giữ secret đã lưu.

## Tra cứu ID

Tra tên map, item, quái, NPC mà server gửi cho game sau lần đăng nhập đầu tiên. Chọn *Server*, *Loại*, gõ tên hoặc ID (ví dụ `bình HP`, `14`) rồi bấm **Chép ID** ở kết quả. Mỗi server có thể khác nhau. Cần đăng nhập ít nhất một lần để có dữ liệu.

## Hướng dẫn nhanh

Nút **Hướng dẫn** trên thanh đầu: bản tóm tắt 3 bước khởi tạo, bảng phái và mẹo cày chay.

## Dữ liệu và bảo mật

- Cấu hình ô nằm trong thư mục state, dạng JSON, không chứa mật khẩu.
- Mật khẩu: Keychain (macOS) hoặc file `.sec` mã hoá AES-256-GCM (Linux).
- Game chạy trong lớp chặn mạng của hệ điều hành và chỉ đi ra qua relay tới đúng server đã chọn.
