# Dashboard và cấu hình mẫu

[← Danh mục chức năng](../README.md) · Sử dụng website

Thẻ, bảng, mẫu sáu phái, nhân bản, biểu đồ và nhật ký.

## Giao diện sáng & Preset Cày chay theo phái (12/2026)

- **Giao diện sáng (`style.css`):** Chuyển toàn bộ dashboard sang nền sáng (`color-scheme: light`) độ tương phản cao, chữ rõ ràng để chỉnh cài đặt nhanh; giữ vùng xem game tối để nổi bật khung hình pixel. Chế độ viewer (`body.viewer`) tiếp tục ẩn toàn bộ nút ghi/chỉnh sửa.
- **Trải nghiệm tổng quan & người mới (`index.html`, `app.js`):**
  - Thanh KPI tổng quan trên đầu trang (đang chạy, ô cần chú ý — bấm để lọc, tổng EXP/giờ, tổng Yên/giờ), chuyển đổi **Thẻ / Bảng**, tìm kiếm nhanh theo ô/nhân vật/server/phái, nút **Bắt đầu / Dừng** trực tiếp trên thẻ và hàng loạt (**Bắt đầu danh sách / Dừng tất cả**), **Nhân bản ô**, tab **Nhật ký** đọc `/api/slots/<id>/events`, khối gập cho các mục chưa hỗ trợ, và hộp thoại **Hướng dẫn** 3 bước.
- **Preset Cày chay theo 6 phái (`CLASS_PRESETS` trong `app.js`):**
  - Khi tạo ô mới trong dashboard, giao diện tự nạp preset Cày chay cho **Kunai (ID 3 · Ngoại công/SM)**; người dùng chọn một trong 7 preset (**Kiếm 1, Tiêu 2, Kunai 3, Cung 4, Đao 5, Quạt Chiến 6, Quạt Buff 6**) theo đúng bảng `aM.V()` (`1, 3, 5` Ngoại công · Sức mạnh; `2, 4, 6` Nội công · Chakra) để áp nhanh thông số hồi HP/MP, thức ăn mua bằng yên (tự chọn cấp ≤ 50 theo cấp nhân vật hoặc mặc định 30), Remap, giới hạn chết 10/giờ, tự cộng tiềm năng/skill (`AUTO` AREA/LEVEL), nhặt đồ và lịch NV ngày / Tà Thú.

## Plan G · Dashboard

Chọn **Tất cả → Bảng** để xem chung các ô, bấm tiêu đề để sắp xếp. Trình duyệt nhớ chế độ Thẻ hoặc Bảng. Quản trị viên đánh dấu các ô cần điều khiển rồi chọn Bắt đầu, Dừng, NV ngày hoặc Tà Thú. Bắt đầu theo lô cách nhau 3 giây. Lỗi hiển thị theo từng ô. **Dừng tất cả** yêu cầu xác nhận và gồm cả các ô bị ẩn bởi bộ lọc.

**Nhật ký** nhận tín hiệu cập nhật từ SSE, cho lọc theo nhóm và dùng múi giờ daemon. Biểu đồ lấy mẫu 24 giờ theo 5 phút hoặc 7 ngày theo giờ. API `GET /api/slots/01/metrics?hours=24` chỉ trả số, đọc file hiện tại và một file xoay vòng, mỗi file tối đa 5 MiB. Dữ liệu có thể ngắn hơn 7 ngày. Online ước theo số mẫu trong game mỗi phút. Số lần chết tính theo thay đổi bộ đếm giữa các mẫu. Không nối đường biểu đồ qua khoảng trống. Viewer chỉ đọc, player chỉ xem lịch sử ô mình sở hữu. Thông báo trình duyệt mặc định tắt, cần cấp quyền và giữ tab mở. Chỉ báo lúc chuyển sang lỗi, đầy túi hoặc vượt giới hạn chết.

**VERIFIED** qua bytecode game.jar và đối chiếu lớp bP của PC. `bP.a(JZ)V` trừ lần lượt bảng `bP.c:[J` khỏi EXP tổng rồi lưu cấp vào `aM.cw:I` và phần đã đạt vào `aM.at:J`. Ẩn % khi không có dữ liệu hợp lệ. ETA chỉ hiện khi có ít nhất 600 giây đo và EXP/giờ dương. **UNKNOWN** sai số trên server thật.

**Nhân bản** xóa tên đăng nhập, nhân vật, liên kết tài khoản và không sao chép mật khẩu. Trong **Mẫu cấu hình và tệp JSON**, quản trị viên lưu mẫu từ bản đã ghi của ô. Mẫu ở `templates/*.json` với quyền 0600. Tệp xuất và mẫu loại bỏ tài khoản, vai trò, mạng, nhóm, các đích buff và mật khẩu. Chỉ áp những nhóm đã chọn. Nhập tệp tối đa 64 KiB, kiểm tra qua Profiles.validate, xem lại rồi bấm Lưu. Có thể áp nóng hỗ trợ, combat, loot, buff, lịch, giới hạn, lên cấp, nhân vật mới và nhiệm vụ. Các mục còn lại như màn hình, mạng, vai trò, tài khoản, đập đồ và điểm cần dừng ô trước khi lưu. Đổi cấu hình an toàn sẽ được gửi khi worker có thể nhận applyConfig.
