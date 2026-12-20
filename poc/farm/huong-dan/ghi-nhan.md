# Ghi nhận trong game

[← Danh mục chức năng](../README.md) · Farm và vật phẩm

Ghi nhận giá, sách, trang bị và kiểm tra kết quả.

## B6 / B3 / B4 — Bổ sung Ghi nhận (10/12/2026)

**Trạng thái:** đã viết code, build và test thuần/Node PASS; khảo sát descriptor/bytecode VERIFIED. Các ca mới trên game.jar thật đã viết trong PacketMappingTests nhưng **chưa chạy**: `sandbox-exec` không hoạt động trong sandbox hiện tại; bộ duyệt quyền mở fixture đã timeout hai lần. Không coi auto mua/học/mặc là VERIFIED runtime trước khi chạy `test-observed.sh` và nghiệm thu live. Không sửa jar hay đăng nhập ô thật trong phiên này.

**Ghi nhận:** Chức năng app → Điều khiển app → **Ghi nhận**. Worker theo dõi đúng lời gọi gốc `bK.F(I)V` (dùng item), `bK.b(III)V` (mua) và `bK.a(BIII)V` (menu NPC). Agent đổi tên thân hàm gốc trong RAM, thêm wrapper báo intent bằng số rồi gọi nguyên thân hàm; không sửa packet. Chỉ ghi khi người dùng bật, app đang giữ quyền và không có task auto. Ghi nhận tự tắt khi trả quyền hoặc thay worker; không có username/password/token/payload packet đi vào dữ liệu quan sát.

Một lần chỉ dùng/mặc một món; đợi phản hồi. Chỉ ghép sách → skill khi đúng một cuốn giảm một đơn vị, đúng một skill mới, không mất skill cũ hay đổi item khác; dùng chồng nhau, đổi map/phái/giới tính hoặc quá 30 giây thì không học. Mặc đồ chỉ ghi khi slot trang bị đổi sang đúng template. Thông tin gắn với server, phái, giới tính và SHA-256 metadata template (ID/loại/cấp/giới tính/mô tả). Quan sát không chứng minh cấp tối thiểu: sách tự học từ quan sát mặc định yêu cầu ít nhất cấp của nhân vật lúc dùng thành công; danh sách trắng có cấp do người dùng chọn.

Daemon nhận evidence từ worker, gộp vào `catalog/<server>-observed.json` **0600** (tối đa 2.000 dòng mỗi nhóm). Không có API HTTP để nạp evidence tuỳ ý. Các nhóm `shops`, `books`, `equipment`, `blocked` có schema riêng, không nhận key lạ. Xung đột sách → skill đưa item vào blacklist. Blacklist tồn tại qua restart; **Bỏ khoá các item đã lỗi** là hành động người dùng, không tự retry qua reconnect. Đọc GET `/api/observed/<server>`; xoá blacklist POST `/api/observed/<server>/clear-blocks` chỉ admin. Worker chỉ nhận hint có giới hạn kích thước để không vượt frame điều khiển.

**Cửa hàng — khảo sát xác minh:** `bH` nhận danh sách vào các mảng `bP.v/w/x/y/z/A/D/r…q/E/C/B/J:[LaT;`, cùng `aT.eZ` (shop) và `eQ` (index). Chi tiết từ `bK.o(II)V` được parser đặt vào item và bật `aT.ci`. `aT.eU` là giá xu (một loại shop là xu gia tộc), **`eV` là giá yên**, `eW` là giá lượng. Nhãn Việt thật trong `bM.cO/cP/cQ/cR` lần lượt là “Giá mua: # xu / xu gia tộc / yên / lượng”. `aT.eY` là giá bán, không dùng làm giá mua. Khi mở NPC trong Ghi nhận, worker chỉ đọc mảng mới sau intent mở, yêu cầu chi tiết từng item chưa có (throttle 500 ms) rồi ghi giá. Mở trước lúc bật Ghi nhận thì cần mở lại. Không coi giá 0 hay item chưa tải chi tiết là hàng miễn phí.

**Bình HP/MP:** có thể dùng bình sẵn trong hành trang và bật theo dõi số bình qua `support.potion`. Cấu hình mua bình cũ bị bỏ qua.

**Mua thức ăn:** bật `support.autoBuyFood` để nhân vật tự ăn đúng cấp đã chọn khi hết hiệu ứng. Client gốc mua cấp 1–50 khi có dịp qua làng/trường. Khi chưa có thức ăn trong hành trang, client mua một phần dự phòng nếu hiệu ứng còn, hoặc hai phần nếu cần ăn ngay. Với cửa hàng đã ghi nhận (`support.foodPurchase`), bot mua từng phần đúng cấp bằng yên, kiểm tra trần giá và yên dự trữ. Chỉ mua lúc nhân vật có dịp qua làng/trường, hành trang còn chỗ và đủ yên. Không tự thêm chuyến đi mua.

**Sách:** `combat.books=[{item:ID,minLevel:1,school:6,gender:2}]`, chọn item theo tên catalog từng server của ô; `gender` 2 = cả hai. Chỉ dùng khi `autoLearn=true`, có rule trắng phù hợp hoặc cặp đã ghi nhận, đủ cấp và giới tính gốc. Không tự suy phái từ tên/mô tả. Dữ liệu catalog nay giữ mô tả item để UI hiển thị như gợi ý, không chuyển mô tả thành rule. Cặp đã biết mà skill đã học thì không dùng thêm. Kết quả phải có đúng một skill mới và đúng một cuốn giảm; nếu không, khoá sách và báo. `SKILL_LEARNED` chỉ phát sau xác nhận. Không đọc/ghi packet tự chế.

**Trang bị:** đường nút Sử dụng thật là **`bP.ha()`**, không phải `fM()` (hàm `fM` xử lý nhóm). `ha` kiểm giới tính `aW.z` với `aM.cr`, cấp `aW.A` với `aM.cw`; trang bị chưa khoá đi qua hộp thoại khoá với command gốc dẫn đến `gA()` → `bK.F`. Adapter gọi đúng nhánh này và chỉ xác nhận đúng command khoá mới do `ha()` tạo, không bấm một hộp Yes bất kỳ. Trước khi dùng, tạm dừng task đánh quái; daemon chờ ACK rồi activate lại, tránh đổi chọn túi đồ đồng thời với task.

`equip.autoEquip=false`, `rule=LEVEL_HIGHER`, `allowUpgradeLoss=false`. Chỉ chọn cùng loại, cấp yêu cầu cao hơn và đủ điều kiện client; không đổi món đang mặc đã khoá/có hạn giờ/đang chọn Đập đồ, không dùng candidate đã khoá/có hạn giờ/đang reserved. Phải nhận đủ metadata trang bị trước khi chọn. Nếu món mới có cấp nâng thấp hơn thì bỏ qua trừ khi người dùng bật allowUpgradeLoss. Vũ khí (loại 1) chỉ dùng **đúng template** đã quan sát phái/giới tính hiện tại mặc thành công — chặt hơn suy “cùng loại vũ khí”. Client từ chối hoặc không thấy slot đổi sau 30 giây: blacklist món đó; chỉ phát `EQUIPPED` sau model xác nhận. Không tháo riêng, bán hay vứt đồ cũ. Mặc có thể khoá món mới theo hành vi client.

**Thanh skill:** mặc định giữ cấu hình app; `AUTO` xếp tối đa 5 skill đã học bằng form `V`, ô trống −1. `combat.autoSkillOrder=LEVEL|AREA`; AREA chỉ ưu tiên skill có `bj.fj>1` khi đánh quái thường. `fj` là giới hạn số mục tiêu theo parser `bH` và vòng chọn mục tiêu `c`, không suy AoE từ tầm đánh. Chưa có dữ liệu sát thương được quy đúng cho từng skill nên **DPS vẫn UNKNOWN**, không dùng cooldown hay MP để giả làm DPS.

## Kiểm thử phần Ghi nhận

`poc/farm/test-observed.sh` build riêng, kiểm hash jar daemon giữ nguyên, chạy ObservedTests/NativeControl/Mapping/Farm/Progression, PacketMappingTests + NativeApp/EquipmentForm dưới sandbox deny-all, Bridge và toàn bộ test UI. Bộ fixture mới kiểm wrapper không đổi packet, cửa hàng mới/yên/trần/dự trữ, sách unique/ambiguous/no-ack và bảo vệ trang bị. `ObservedTests` thuần và UIObservedTests đã PASS; chạy game.jar thật vẫn **NOT RUN** trong lượt này vì bộ duyệt quyền timeout. [Báo cáo kiểm thử riêng](../results/observed-last-run.txt) phân biệt rõ phần PASS với phần chưa chạy; jar và source gốc phải qua audit như cũ.

Mẫu tiềm năng do người dùng lưu theo server/phái: GET/PUT `/api/point-templates/<server>/<0..6>`, file `catalog/<server>-potential-templates.json`, 0600. Không có preset cộng điểm “chuẩn” theo trí nhớ trong backend Java. Các tuỳ chọn mua/học/mặc mới đều mặc định tắt ở schema; bật mua/học/mặc chỉ dành cho grinder, dữ liệu thiếu/khác server hay item lạ không được dùng để tự quyết.
