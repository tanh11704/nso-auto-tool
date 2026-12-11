# Plan B — Đa cấp độ: nuôi nhân vật đi lên qua các cấp

**Trạng thái 09/12/2026:** đã triển khai B1/B7/B2/B5/B8 và cài thanh skill B3, kiểm thử offline; nghiệm thu live còn UNKNOWN. Tự dùng sách (B3), tự mặc đồ (B4), tự mua bình (B6) giữ unsupported sau khảo sát vì điều kiện tổng quát chưa xác minh. Xem kết quả chi tiết tại [README farm — Plan B](../../../poc/farm/README.md#lên-cấp-qua-nhiều-map-plan-b-09122026).

**Bổ sung 10/12/2026:** đã viết Ghi nhận client, mua bằng dữ liệu shop mới, sách whitelist/quan sát, mặc đồ qua handler gốc và xác nhận model; thêm đề xuất/copy bảng, mẫu tiềm năng, chọn phái và dấu cấu hình số liệu. Build/test thuần/Node đạt; các ca packet/runtime mới **chưa chạy do bộ duyệt quyền timeout**. DPS vẫn UNKNOWN. Xem README farm và `observed-last-run.txt`; không nâng trạng thái live từ báo cáo Plan B cũ.

**Mục tiêu:** một ô đánh quái tự đổi map theo cấp, tự cộng điểm, học skill, mặc đồ và mua bình. Như vậy treo từ cấp thấp lên cấp cao không cần người chỉnh tay.

**Phụ thuộc:** Plan A (sự kiện A9, `DEATH_LIMIT` A6, `bagFree` A5). Plan C (C1 lọc nhặt) nên xong trước B5.

**Đọc trước:** [quy tắc chung](README.md#quy-tắc-chung-mọi-plan-đều-phải-tuân-thủ), [GameCatalog.java](../../../poc/farm/src/nso/farm/GameCatalog.java), [FarmRates.java](../../../poc/farm/src/nso/farm/FarmRates.java), [LegacyBridge.java](../../../poc/farm/src/nso/farm/LegacyBridge.java), mục "Mapping app → website" và "Chết thì về làng" trong [README farm](../../../poc/farm/README.md).

**Nguyên tắc riêng:** mọi thao tác trong game (đổi map, cộng điểm, học skill, mặc đồ, mua) phải đi qua handler/API **có sẵn của client**. B2–B6 bắt buộc bước khảo sát; không tìm thấy thì dừng mục đó và ghi UNKNOWN.

**Thứ tự:** B1 → B7 → B2 → B6 → B3 → B4 → B5 → B8.

---

## B1. Bảng "khung cấp → map/khu" và tự đổi map khi lên cấp

**Sửa:**
1. Profile ô đánh quái: thêm mục `progression`:
   ```json
   {"enabled":false,"bands":[{"minLevel":1,"maxLevel":10,"map":-1,"zone":-1}],"checkEverySeconds":60}
   ```
   - `bands` tối đa 30 dòng, không chồng lấn, `minLevel<=maxLevel` trong 1–150, `map` 0–255, `zone` −1 (để client tự chọn) hoặc 0–29.
   - Mã lỗi: `PROGRESSION_BAND_OVERLAP`, `PROGRESSION_BAND_INVALID`, `PROGRESSION_GRINDER_ONLY`.
2. Mẫu bảng theo server: file `catalog/<server>-progression.json` do người dùng lưu từ UI. **Không** hardcode bảng map từ trí nhớ. Có thể có file mẫu `resources/farm/progression-sample.json` gắn nhãn "mẫu, cần chỉnh theo server" với map ID lấy từ catalog Bisento đã có.
3. Daemon, trong `advance()` khi ô RUNNING, không có quest, không ở chế độ app: nếu `level` thuộc một band có `map` khác map đang up thì chuyển map.
   - Dùng đường có sẵn: deactivate → `daily travel/zone` → activate với `targetMap` mới. Tham khảo cách `DailyQuestController` về map up.
   - Chống rung: chỉ đổi khi level ổn định ≥60 s; sau khi đổi, không đổi lại trong 10 phút.
4. Sự kiện `MAP_PROGRESSED {from,to,level}`. `daily.returnMap`/`taThu.returnMap` = −1 phải hiểu là "map của band hiện tại".

**Test:** logic thuần (chọn band, chống rung, validate). Fake worker: lên cấp → đổi map, quest về đúng map band. `PacketMappingTests`: task `B.e(-1,map)` nhận map mới.

## B7. Lùi map khi chết liên tục (`onDeathLimit = LOWER_MAP`)

1. Thêm giá trị `LOWER_MAP` cho `support.onDeathLimit` (A6). Chỉ hợp lệ khi `progression.enabled`.
2. Khi vượt ngưỡng: chọn band liền trước (hoặc map khai báo `fallbackMap` trong band), chuyển map, sự kiện `MAP_LOWERED`. Khoá band hiện tại 2 giờ (lưu trong bộ nhớ daemon và `daily.json` hoặc file state riêng).

**Test:** logic thuần + fake worker.

## B2. Tự cộng điểm tiềm năng và kỹ năng

**Hiện trạng (VERIFIED):** `points.autoPotential`/`points.autoSkill` bị từ chối (`UNSUPPORTED_POINTS_SETTING`, [LegacyBridge.java:317](../../../poc/farm/src/nso/farm/LegacyBridge.java#L317)). Menu Tự động của client có mục "cộng điểm" (`bP.aw(40)`, xem bảng mapping app).

**Khảo sát:**
- Cờ cộng điểm trong `aM` và đoạn code client dùng cờ đó (cộng chỉ số nào, theo tỉ lệ nào).
- Handler cộng điểm thủ công trong màn hình nhân vật (packet gốc).
- Ghi kết quả vào README.

**Sửa (chọn theo kết quả khảo sát):**
- **Phương án 1 — client có engine tự cộng:** map `points.*` sang cờ `aM` như `autoFood`. Gỡ khỏi unsupported, test readback.
- **Phương án 2 — client chỉ có handler cộng tay:** profile `points.potentialPlan` dạng tỉ lệ theo chỉ số mà client hiển thị, ví dụ `{"str":0,"agi":0,"int":0,"vit":0}` (tên field theo khảo sát). Daemon gọi handler gốc khi có điểm dư, tối đa N điểm mỗi tick, sự kiện `POINTS_SPENT`.
- Mẫu theo phái: chỉ cung cấp khi có nguồn xác nhận; nếu không, để người dùng tự nhập.

**Test:** `PacketMappingTests` trên `game.jar` thật: cộng điểm gửi đúng packet gốc, không gửi khi không có điểm dư.

## B6. Tự mua bình HP/MP

**Hiện trạng (VERIFIED):** chỉ có tự mua thức ăn (`aM.bO`, cấp ≤ 50, `B.aV()`). Chưa có mua bình.

**Khảo sát:** `B.aV()` và các nhánh khác của vòng auto. Kiểm xem client có cờ/menu "mua bình HP/MP" không (bảng 29 cờ của `bP.aw(40)`). Kiểm handler mua ở cửa hàng NPC.

**Sửa:**
1. Nếu có cờ client: map sang profile `support.autoBuyPotion` cùng mức/số lượng theo đúng lựa chọn của client.
2. Nếu chỉ có handler mua: thêm hành động "đi mua" chạy khi về làng/trường (sau NV ngày, sau khi chết về làng):
   - Profile `support.potion: {"buyBelow":N,"buyTo":M,"hpItem":id,"mpItem":id}`, item chọn từ catalog.
   - Kiểm đủ yên trước khi mua.
3. Cấp thức ăn > 50 không mua được: UI gợi ý chọn thức ăn ≤ 50 hoặc nhặt; không giả vờ hỗ trợ.

**Test:** `PacketMappingTests` với cửa hàng/hành trang giả. Fake worker: hết bình → chạy lượt mua khi ở làng.

## B3. Tự học skill mới và cài skill đánh

**Khảo sát:** đường học skill (sách kỹ năng hoặc NPC, tuỳ client) và form "Cài skill" `V.a()` đã map trong `NativeApp` (giữ ID `-1`).

**Sửa:**
1. Nếu học skill là dùng vật phẩm sách: khi hành trang có sách đúng phái và đủ cấp thì dùng (handler dùng item gốc). Sự kiện `SKILL_LEARNED`.
2. Cài skill đánh: profile `combat.skillBar: "AUTO"|[ids]`. `AUTO` = ưu tiên skill tấn công đã học có cấp cao nhất, ghi qua form gốc `V.a()` đúng cách client lưu. Danh sách thì từ chối ID chưa học.
3. Không làm được bước nào thì giữ unsupported và báo.

**Test:** `NativeAppTests`/`PacketMappingTests`: ghi cài skill qua form gốc, readback.

## B4. Tự mặc trang bị tốt hơn

**Khảo sát:** cách client so sánh trang bị (chỉ số hiển thị), điều kiện phái/cấp/giới tính, handler mặc đồ.

**Sửa:**
1. Profile `equip.autoEquip` (bool), `equip.rule` ∈ `LEVEL_HIGHER` (món cùng loại có cấp yêu cầu cao hơn, đủ điều kiện). Không tự định nghĩa "tốt hơn" bằng công thức chỉ số chưa xác minh.
2. Không mặc đồ đã khoá/đồ đang dùng cho Đập đồ; không bao giờ bán/vứt đồ vừa tháo (để C2 xử lý theo danh sách).
3. Sự kiện `EQUIPPED`.

**Test:** `EquipmentFormTests`-style với hành trang giả.

## B5. Gợi ý map bằng số liệu EXP/giờ

1. Lưu thống kê theo `(server, map, levelBand 5 cấp)`: EXP/giờ trung vị, số lần chết/giờ, số phút đo. Lấy từ `FarmRates` + A6, ghi `catalog/<server>-map-stats.json`.
2. UI tab "Lên cấp": khi sửa bảng band, hiện EXP/giờ và tỉ lệ chết đã đo cho từng map ở khung cấp đó. Chỉ gợi ý; không tự đổi bảng.

**Test:** logic thuần gộp số liệu, UI test.

## B8. Nhân vật mới (cấp thấp, nhiệm vụ chính tuyến)

**Khảo sát:** client có task auto nhiệm vụ chính tuyến không (tìm như cách đã tìm `o`/`v`, với các lệnh chat auto trong `B.e(String)`).
- **Có:** nối giống `DailyQuestController` (`Spec` mới), chạy đến khi task tự kết thúc hoặc tới cấp người dùng đặt, sau đó chuyển sang progression.
- **Không:** ghi trong README và UI "cần đưa nhân vật tới cấp X bằng tay trước khi treo". Không làm thêm.

---

## UI chung cho Plan B

Thêm tab cài đặt **Lên cấp**: bảng band (thêm/xoá dòng, chọn map theo tên catalog), các mục cộng điểm/skill/trang bị/mua bình. Mục nào chưa hỗ trợ sau khảo sát thì gắn nhãn và khoá. Viết `UIProgressionTests.js`.

## Tiêu chí xong

- Test offline PASS. Mỗi mục có kết luận khảo sát VERIFIED/UNKNOWN trong README.
- Cần nghiệm thu live: đổi map thật khi lên cấp, cộng điểm, mua bình, mặc đồ.
