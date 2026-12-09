# Plan G — Dashboard và trải nghiệm người dùng

**Mục tiêu:** quản lý 16 ô từ máy tính hoặc điện thoại dễ dàng: nhìn một bảng là biết ô nào có vấn đề, xem được lịch sử, thao tác hàng loạt.

**Phụ thuộc:** A9 (sự kiện) cho G3. Các mục khác làm song song được.

**Đọc trước:** [quy tắc chung](README.md#quy-tắc-chung-mọi-plan-đều-phải-tuân-thủ), [app.js](../../../poc/farm/resources/farm/app.js), [index.html](../../../poc/farm/resources/farm/index.html), [style.css](../../../poc/farm/resources/farm/style.css), [FarmDaemon.java](../../../poc/farm/src/nso/farm/FarmDaemon.java) (route, CSP, SSE), [RemoteAccess.java](../../../poc/farm/src/nso/farm/RemoteAccess.java) (allowlist viewer), [SoakRecorder.java](../../../poc/farm/src/nso/farm/SoakRecorder.java).

**Ràng buộc UI:**
- Vanilla JS/CSS, không thư viện ngoài, không CDN; CSP hiện tại giữ nguyên.
- Mọi chuỗi tiếng Việt.
- Chế độ viewer: chỉ đọc. Route GET mới phải được xét rõ có vào allowlist viewer không và có che dữ liệu không.
- Mỗi tính năng có UI test Node không DOM (theo mẫu `UI*Tests.js`).

**Thứ tự:** G9 → G1 → G3 → G2 → G4 → G5 → G6 → G7 → G8.

---

## G9. Dọn thông báo cũ và nhãn sai (nhỏ, làm trước)

1. `LEGACY_RECOVERY_CANNOT_BE_DISABLED` không còn được backend phát ra. Gỡ khỏi `TERMINAL` ([SlotManager.java:17](../../../poc/farm/src/nso/farm/SlotManager.java#L17)) và `errorMessages`, sau khi `grep` chắc chắn không còn chỗ nào dùng.
2. Rà toàn bộ khoá trong `errorMessages`: mã nào không còn trong `src/` thì gỡ; mã nào backend phát mà thiếu thông báo thì thêm. Viết test Node so sánh hai tập: lấy mã từ `src/nso/farm/*.java` bằng regex, có danh sách bỏ qua cho mã nội bộ.

## G1. Bảng tổng quan tất cả ô

1. Nút chuyển "Thẻ / Bảng" trên trang chính, trình duyệt nhớ lựa chọn.
2. Cột: ô, vai trò, server, nhân vật, cấp, % EXP, map/khu (tên catalog), EXP/giờ, Yên/giờ, chết/giờ (A6), hành trang trống (A5), kết nối liên tục, trạng thái/lý do. Sắp xếp theo cột; hàng lỗi tô màu.
3. Dữ liệu lấy từ SSE hiện có. Thêm field vào status nếu thiếu, không thêm request mỗi giây.
4. Responsive: dưới 700 px chuyển thành danh sách gọn.

## G3. Nhật ký sự kiện từng ô

Tab "Nhật ký" trong panel ô, đọc `GET /api/slots/<id>/events` (A9). Lọc theo loại (kết nối, chết, nhiệm vụ, hành trang, proxy), giờ theo múi giờ daemon (A3). Có sự kiện mới qua SSE thì thêm vào đầu.

## G2. Biểu đồ lịch sử và ETA lên cấp

1. API `GET /api/slots/<id>/metrics?hours=24|168` đọc `metrics/slot-XX.jsonl`, gộp theo 5 phút / 1 giờ, chỉ trả số (level, exp, yên, hp chết, RSS). Có giới hạn kích thước.
2. UI vẽ bằng SVG thuần: EXP và cấp theo thời gian, Yên, số lần chết, thời gian online.
3. ETA lên cấp = EXP còn thiếu / EXP/giờ hiện tại. Chỉ hiện khi đã đo ≥10 phút, ghi "ước tính".
   - Khảo sát: client có bảng EXP mỗi cấp không. Không có thì chỉ hiện % EXP nếu đọc được, hoặc ẩn ETA.

## G4. Thao tác hàng loạt

1. Chọn nhiều ô (checkbox trong bảng G1) → Bắt đầu / Dừng / Làm NV ngày / Làm Tà Thú.
2. API `POST /api/slots/bulk {"action":...,"ids":[...]}` trả kết quả từng ô. Lỗi từng ô hiển thị riêng, không dừng cả lô. Bắt đầu tuần tự cách nhau 3–5 s để không dồn login.
3. Nút "Dừng tất cả" có hộp xác nhận.

## G5. Nhân bản, mẫu cấu hình, xuất/nhập profile

1. "Nhân bản ô": tạo ô mới từ profile ô có sẵn. Xoá `username`, `characterName`; không copy mật khẩu; `passwordRef` theo ô mới.
2. "Lưu làm mẫu" / "Áp mẫu": mẫu lưu trong state (`templates/*.json` 0600), không chứa tài khoản. Áp mẫu chỉ ghi các mục người dùng tick (support/combat/loot/buff/daily…).
3. Xuất/nhập: tải file JSON đã bỏ tài khoản và mật khẩu; khi nhập, chạy qua `Profiles.validate` như bình thường.

## G6. Áp nóng các cài đặt an toàn

**Hiện trạng:** đổi profile ô đang chạy phải Dừng rồi Bắt đầu.

1. Định nghĩa danh sách mục "áp nóng được": ngưỡng HP/MP, thức ăn, khoảng nhặt, giờ lịch, `mpReserve`, ưu tiên skill… Danh sách nằm trong code, kèm test.
2. Lưu profile khi ô đang chạy: nếu mọi thay đổi đều nằm trong danh sách thì gửi `applyConfig` cho worker (đường có sẵn), không cần restart. Nếu có mục khác thì giữ thông báo "Dừng rồi Bắt đầu để áp dụng" như cũ.
3. Đổi tài khoản/server/vai trò/mạng/màn hình: luôn phải restart.

**Test:** `FarmTests` (diff profile, áp nóng, từ chối mục không áp nóng được) và UI test.

## G7. Gom các mục "chưa hỗ trợ"

Trong mỗi tab cài đặt, chuyển mục khoá xuống một khối gập "Chưa hỗ trợ khi chạy thật", có dòng "Dùng qua Chức năng app" kèm nút mở thẳng tab app tương ứng. Danh sách lấy từ `LegacyBridge.unsupportedPaths()` qua API, không hardcode trong JS.

## G8. Điện thoại và thông báo trình duyệt

1. Kiểm bố cục ở 360×640 và 414×896: thẻ ô, panel cài đặt, xem game (khung đúng tỉ lệ, không tràn), bảng G1. Thêm `@media` cần thiết.
2. Tuỳ chọn bật Notification API của trình duyệt: khi SSE báo ô chuyển ERROR, `DEATH_LIMIT` hoặc `BAG_FULL` thì hiện thông báo. Chỉ khi tab đang mở; không dùng service worker/push.
3. Chưa có cách kiểm bằng mắt thì ghi rõ trong README là chưa kiểm trực quan.

---

## Tiêu chí xong

- Mọi UI test cũ và mới PASS, `node --check` PASS.
- `UIViewerTests.js` chứng minh viewer không thấy nút thao tác mới (bulk, nhân bản, mẫu, thông báo).
- README farm cập nhật phần dashboard.
