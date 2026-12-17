# 6. Xử lý sự cố và câu hỏi thường gặp

## Lỗi hay gặp

| Thông báo / mã | Nguyên nhân | Cách xử lý |
|---|---|---|
| Token hết hạn / `UNAUTHORIZED` | Daemon vừa khởi động lại, token đổi. | Mở lại link “Mở dashboard (tự đăng nhập)”, hoặc dán token mới. Dùng `--keep-token` để giữ token. |
| `INVALID_ACCESS_TOKEN` | Dán sai, không đủ 64 ký tự 0–9/a–f. | Dán đúng nội dung file `token`. |
| `VIEWER_READ_ONLY` | Đang dùng link chỉ xem. | Dùng link toàn quyền. |
| `NETWORK_GATE_P5` | Daemon ở chế độ `offline`. | Chạy với `--mode live`. |
| `DISCONNECTED` | Sai tài khoản/mật khẩu, đang online nơi khác, hoặc server từ chối. | Kiểm tra lại, đăng xuất chỗ khác. |
| `CONNECT_FAILED`, `LOGIN_TIMEOUT` | Không kết nối được server. | Kiểm tra mạng, thử lại sau. Server bảo trì sẽ tự thử lại mỗi 5 phút nếu bật Tự kết nối lại. |
| `CHARACTER_NOT_FOUND` | Tên nhân vật không đúng. | Nhập đúng tên nhân vật. |
| Tài khoản bị khoá, cần xác minh | Phải xử lý thủ công. | Ô dừng. Công cụ không giải CAPTCHA. |
| `PROXY_DOWN`, `PROXY_AUTH_FAILED`, `PROXY_CREDENTIALS_REQUIRED` | Proxy hỏng, sai tài khoản, hoặc chưa lưu mật khẩu proxy. | Sửa trong **Quản lý proxy**. Ô không tự chuyển sang IP máy. |
| `UNSUPPORTED_*` | Bật tính năng chưa hỗ trợ khi chạy thật. | Tắt mục đó (nằm trong khối “chưa hỗ trợ”). |
| `PROGRESSION_BAND_INVALID` / `OVERLAP` | Bảng Lên cấp sai (cấp 1–150, tối đa 30 khung, không chồng lấn). | Sửa lại bảng. |
| `PROGRESSION_REQUIRED` | Chọn *Lùi map* khi chưa bật Lên cấp. | Bật Tự chuyển map khi lên cấp. |
| `POINTS_ACK_TIMEOUT` và tương tự | Server không xác nhận cộng điểm. | Tạm dừng tự cộng, vẫn đánh quái. Bắt đầu lại ô. |
| `HUD_PATCH_FAILED` | Không ẩn được thông tin phụ. | Tắt “Ẩn thông tin phụ” trong tab Màn hình. |
| `ITEM_ACTION_PENDING` | Đang chờ server xác nhận mua/dùng. | Chờ rồi thao tác tiếp. |
| `SELF_HOME_UNKNOWN` | Quạt hồi sinh nhưng chưa có điểm chờ. | Chọn lại điểm chờ, bắt đầu lại ô. |

## Câu hỏi thường gặp

**Nhân vật không lên cấp/không đổi map?**
Kiểm tra đã bật *Tự chuyển map khi lên cấp* và có khung cấp phù hợp với cấp hiện tại. Cấp phải ổn định 60 giây và cách lần đổi trước ≥ 10 phút.

**Ô dừng đánh quái sau khi chết nhiều?**
Do *Giới hạn chết = Dừng đánh quái*. Bấm **Bắt đầu lại** trên thẻ, hoặc đổi sang *Thông báo / tiếp tục*, hoặc *Lùi map* nếu đã bật Lên cấp.

**Quạt không buff?**
Kiểm tra: đã tick đúng ô cần phục vụ chưa, cùng server chưa, đã bật *Buff* chưa, có skill buff đã học chưa (danh sách có sau khi vào game), MP dự trữ có quá cao không.

**Sao nhân vật dưới cấp 30 không ăn được thức ăn?**
Mặc định thức ăn cấp 30. Hạ *Cấp thức ăn* xuống 1, 10 hoặc 20 trong tab Tính năng.

**Mở dashboard bị trắng / không vào được?**
Đảm bảo daemon đang chạy, đúng cổng (8787), dùng đúng link. Xoá dữ liệu trang `127.0.0.1:8787` nếu token cũ bị kẹt.

**Có tự bán/cất đồ khi hành trang đầy không?**
Không. Công cụ chỉ báo hoặc dừng đánh quái. Bạn cần dọn đồ bằng **Chức năng app**.

**Máy tôi chậm khi chạy nhiều ô?**
Mỗi ô là một tiến trình Java riêng. Giữ màn hình game nhỏ (176×220), hạ FPS xem game, hoặc chạy trên VPS.

**Dừng ô có làm mất dữ liệu game không?**
Dừng sẽ đóng game gọn gàng. Dữ liệu nhân vật nằm trên server game.

## Khi cần hỗ trợ thêm

Xem tab **Nhật ký** của ô để biết sự kiện cuối cùng. Tài liệu kỹ thuật chi tiết: `poc/farm/README.md`, [runbook sự cố](../runbooks/incident-response.md).
