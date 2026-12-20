# Lên cấp và di chuyển

[← Danh mục chức năng](../README.md) · Farm và vật phẩm

Trong **Lên cấp → Tìm bãi theo quái, NPC hoặc tên map**, tải vị trí đã thấy, chọn khoảng cấp và khu rồi thêm khung. Có thể để khu -1 cho client chọn. Các khung không được trùng cấp. Bật tự chuyển map và lưu để áp dụng. Dữ liệu gợi ý chỉ có ở những nơi đã quan sát trên server đang chọn.

## Lên cấp qua nhiều map (Plan B, 09/12/2026)

Mặc định mọi tính năng mới đều tắt; profile cũ được bổ sung field trước khi kiểm schema. Không có bảng map mặc định hay mẫu cộng điểm theo phái. Chỉ bật cho ô Đánh quái; không điều khiển game trong chế độ app.

### B1 / B7 — Bảng cấp và lùi map: VERIFIED offline

Tab **Lên cấp** có bảng tối đa 30 khung không chồng lấn, cấp 1–150, map 0–255, khu −1 hoặc 0–29. `progression={enabled:false,bands:[],checkEverySeconds:60}`; mỗi dòng có `minLevel`, `maxLevel`, `map`, `zone`, và có thể thêm `fallbackMap`. `checkEverySeconds` 1–3600. Khi cấp ổn định ít nhất 60 giây, ngoài quest và app, daemon dừng task đánh quái → API `daily travel/zone` đã có (route `ab/aa`) → activate `B.e(-1,targetMap)` ở đích. Có ít nhất 10 phút giữa hai lần đổi map thành công. Chưa tới đúng map/khu sau 10 phút thì **không dừng ô** (sự kiện `PROGRESSION_FAILED`, có trong thông báo): khoá khung cấp đó 2 giờ (giữ qua restart) và đi về map vừa rời; đường về cũng kẹt 10 phút thì đánh quái tại chỗ. Lùi map (`MAP_LOWERED`) mà không tới được thì không có đích an toàn: dừng đánh quái như khi không còn khung thấp hơn (`DEATH_LIMIT`), ô vẫn chạy. Chuyến tới map do khoá chuyển hướng (không có trong bảng) thất bại thì đánh tại chỗ, thử lại sau 10 phút. Không bật task đánh quái khi còn đang đi.

`daily.returnMap` / `taThu.returnMap = -1` dùng band theo cấp mới nhất, kể cả lên cấp trong quest. Giá trị map cố định vẫn thắng. Ngoài khung đã cấu hình thì giữ map cũ. **Lưu mẫu cho server** ghi `<state>/catalog/<server>-progression.json`; **Nạp mẫu** thay bảng/check interval, giữ cờ bật/tắt của ô. Không tự ghi đè cấu hình của ô khác. API admin GET/PUT `/api/progression/<server>`; viewer chỉ GET.

`support.onDeathLimit=LOWER_MAP` chỉ hợp lệ với progression bật. Đạt giới hạn chết sẽ ngắt quest nếu có, chọn `fallbackMap` hoặc band thấp hơn còn mở; khi còn chết thì chờ theo `reviveWaitSeconds`, dùng API về làng gốc một lần, sau sống lại đi đến đích. Không còn map thấp hơn: giữ dừng đánh quái như STOP_GRIND. Band vừa rời bị khoá 2 giờ; chọn đích qua các khoá liên tiếp, không tự quay lên khi mới reconnect. Khoá, thời gian đổi map và trạng thái nhiệm vụ đầu game lưu riêng trong `<state>/progression-state.json` (0600), gắn với server và hash định danh nhân vật của profile. File không hợp lệ làm daemon từ chối đọc thay vì bỏ khoá. Đổi nhân vật/server xoá trạng thái tương ứng trong RAM; daemon restart không tự chạy ô. Các sự kiện `MAP_PROGRESSED` / `MAP_LOWERED {from,to,level}` chỉ ghi sau khi tới đúng đích và activate được client.

### B2 — Cộng điểm: VERIFIED mapping và packet offline

Khảo sát bằng `javap -p -c` trên game.jar ghim, đối chiếu `B.case.java`, `bP.case.java` và fixture model gốc:

- Hai cờ cuối menu `bP.aw(40)` là `aM.bZ:Z` (tiềm năng) / `aM.ca:Z` (kỹ năng). Vòng `B.run()` chỉ dùng chúng khi `B.c instanceof r` (Auto 20); task `w` đánh quái không dùng. Vì vậy managed worker luôn tắt hai cờ này, tránh RMS cũ tự cộng thêm.
- Màn hình nhân vật dùng `bK.q(II)V` với chỉ số 0–3. Nhãn thật `bM.ap:[Ljava/lang/String;` đọc được là **Sức mạnh, Thân pháp, Thể lực, Chakra**. Điểm dư `aM.cF:I`, giá trị chỉ số `aM.Q:[I`. Profile `points.potentialPlan={str:0,agi:0,vit:0,chakra:0}` là trọng số 0–100 mỗi chỉ số, phải có tổng >0 khi `autoPotential=true`. Không áp preset phái. Mỗi lượt tối đa 10 điểm, giữ phần làm tròn giữa các lượt để tiến dần về tỉ lệ đã nhập.
- Kỹ năng dùng `bK.r(II)V`, tham số template ID và số điểm. `aM.cG:I` là điểm dư, `bj.fg:I` cấp skill, `bj.fh:I` cấp nhân vật cần, `bt.fl:I` cấp skill tối đa và `bt.a:[Lbj;` bảng cấp. `points.autoSkill` đi lần lượt theo thứ tự trên thanh skill đã chọn: skill đầu tiên còn nâng được ở cấp hiện tại nhận điểm (skill đã tối đa hoặc chưa đủ cấp thì chuyển sang skill kế), một điểm mỗi lượt, khi đã học và đủ cấp; không học template mới.
- Worker chờ các chỉ số tăng đủ số đã gửi / cấp skill tăng trước lượt kế. Không có thay đổi được xác nhận sau 30 giây: **tạm dừng riêng loại điểm đó** cho worker hiện tại (`POTENTIAL_ACK_TIMEOUT` / `SKILL_ACK_TIMEOUT` trong `snapshot.pointsPaused`, sự kiện và thông báo `POINTS_PAUSED`, thẻ ô ghi rõ), không gửi lại; ô vẫn đánh quái. Lần kết nối/worker mới thử lại đúng một lượt. `POINTS_SPENT` chỉ tính sau xác nhận model, không coi enqueue là thành công.

Chỉ chạy dưới quyền managed grinder hoặc task nhiệm vụ đầu game; không chen vào NV ngày / Tà Thú. Điểm/kỹ năng vẫn phụ thuộc model server; cần nghiệm thu live trước khi coi việc cộng thành công trên server là VERIFIED.

## B5 — Số liệu gợi ý map: VERIFIED offline

`MapStats` dùng FarmRates theo từng đoạn cùng server/map/khung **1–5, 6–10, …, 146–150**, chỉ khi managed grinder đang chạy và progression bật; ngắt đoạn ở quest, app, mất mạng hoặc đổi map/khung cấp. Mỗi lượt đủ ít nhất 2 phút sẽ lưu một mẫu rồi bắt đầu lượt mới, không lưu lặp các cửa sổ trượt. EXP theo giới hạn của FarmRates: không đoán EXP qua lần lên cấp hay giảm EXP. Chết tính từ chuyển HP >0 → ≤0 quan sát được trong đoạn. Không suy ra lần chết bị thiếu snapshot.

`catalog/<server>-map-stats.json` lưu tối đa 120 mẫu/map/khung và 20.000 mẫu/server. UI **Cập nhật số liệu map** hiển thị EXP/giờ trung vị, chết/giờ theo tổng thời gian và số phút đo cho các khung 5 cấp giao với band đang sửa. API GET `/api/map-stats/<server>`, viewer được xem. Mỗi đoạn đo có dấu cấu hình gồm nhặt, combat/thanh skill thực tế, hỗ trợ, trang bị và có Quạt hay không. Đổi dấu sẽ ngắt đoạn. Summary tách từng dấu; mẫu cũ không có dấu giữ nhóm riêng và không được dùng đề xuất. Nút **Đề xuất bảng từ số liệu** chọn map EXP/giờ cao nhất dưới ngưỡng chết/giờ và đủ phút đo, trong cùng dấu, cho từng khung 5 cấp; không nội suy khung thiếu số liệu. UI hiện bản xem trước, phải bấm Dùng bảng đề xuất rồi Lưu mới áp dụng. **Chép bảng từ ô khác** chỉ cho cùng server và giữ cờ bật/tắt của ô hiện tại. Số liệu fake là mô phỏng.

### B8 — Nhiệm vụ đầu game: VERIFIED task offline

Đã tìm thấy engine: chat thực tế đi qua **`B.f(String)`**, không phải `B.e(String)` (hàm `e(String)` là kiểm tên trong nhóm). `as10` tạo `q`, `as20` tạo `r extends q`; các lệnh theo phái tạo `r(int)`. `q.F()` tự nhận/trả/đi map theo model nhiệm vụ; `r.d(aM)` kết thúc khi chỉ số nhiệm vụ `aM.cs ≥17`, có các nhánh nhiệm vụ cấp 15/20, học/dùng đồ và nâng cấp đồ. Đây là engine nhiệm vụ đầu game, không phải auto toàn bộ chính tuyến cấp cao.

`newCharacter={enabled:false,untilLevel:20,school:0}`: chỉ bật khi progression bật cho grinder; cấp dừng 2–20, ID phái 0–6. 0 giữ quyết định của task gốc. Khi `aM.cs=9`, phái `be.E=0` và nhân vật còn sống, daemon dừng ở `WAITING_SCHOOL_SELECTION`, phát `SCHOOL_SELECTION_REQUIRED` một lần, không coi quest đã xong. Thẻ ô có chọn ID phái 1–6; POST `/api/slots/<id>/school` chỉ hợp lệ khi ô đang chờ, cập nhật profile rồi chạy tiếp constructor `r(int)` gốc. Thông báo qua Notifier vẫn opt-in; ID 1–6 được truyền đúng constructor, không tự gán phái theo suy đoán. Controller dùng Spec `MAIN_QUEST`, chờ task tự rời stack hoặc đạt cấp đặt trước, dừng task, về band hiện tại rồi activate đánh quái. Có giới hạn không tiến triển 10 phút / toàn lượt 3 giờ như quest ngày; kết quả và sự kiện `MAIN_QUEST_STARTED/FINISHED`, trạng thái hoàn tất giữ qua restart. Khi muốn chạy lại, đổi cấu hình nhiệm vụ đầu game và lưu. Task gốc có hành động dùng/mua/nâng đồ nhiệm vụ; người dùng cần xem lựa chọn này trước khi bật.
