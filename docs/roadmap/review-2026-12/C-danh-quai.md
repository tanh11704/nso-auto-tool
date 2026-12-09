# Plan C — Đánh quái: mở khoá các tuỳ chọn còn bị chặn

**Mục tiêu:** các tuỳ chọn đánh quái mà người chơi thật hay dùng (lọc nhặt, chọn loại quái, đan, phân thân, né PK…) chạy được khi treo thật. Ô không còn đầy hành trang rồi đánh vô ích.

**Phụ thuộc:** Plan A (A5 `bagFree`, A9 sự kiện).

**Đọc trước:** [quy tắc chung](README.md#quy-tắc-chung-mọi-plan-đều-phải-tuân-thủ), [LegacyBridge.java](../../../poc/farm/src/nso/farm/LegacyBridge.java) (dòng 270–320: `UNSUPPORTED_SUPPORT`, `UNSUPPORTED_COMBAT`, `validateActivation`, `apply`), bảng "Mapping app → website" trong [README farm](../../../poc/farm/README.md) (trang canvas `bP.aw(40)` có 29 cờ, đã đọc/ghi được qua `NativeApp`).

**Hiện trạng (VERIFIED):**
- `UNSUPPORTED_SUPPORT = changeMapWhenNoBoss, suicideWhenOutOfMp, antiPkAtMapEntry`.
- `UNSUPPORTED_COMBAT = huntTatl, followParty, dodgePk, usePill, useClone, autoHsl`.
- `loot.filter` khác rỗng → `UNSUPPORTED_LOOT_FILTER`.
- Ô đánh quái bắt buộc bật đủ `normal/elite/leader` (`UNSUPPORTED_MOB_FILTER`).

**Cách làm chung cho mỗi cờ** (lặp lại cho C1, C3–C6):
1. Từ mapping 29 cờ của `NativeApp`, xác định field `aM` tương ứng và **nơi vòng auto (`B`, `w`, `c`, `A`) đọc field đó**: `javap -p -c`, ghi kết luận vào README.
2. Ghi field đó trong `LegacyBridge.apply()` (giống `aM.bs`/`aM.bO`), gỡ khỏi danh sách unsupported, thêm descriptor vào `check_legacy_descriptors.py`.
3. Test trên `game.jar` thật (`PacketMappingTests`): readback cờ, và một kịch bản chứng minh vòng auto đổi hành vi khi bật/tắt.
4. UI: bỏ nhãn "chưa hỗ trợ", thêm giải thích tiếng Việt. Cập nhật `UISettingsTests.js`.
5. Nếu vòng auto **không** đọc cờ (chỉ là cờ hiển thị) thì giữ unsupported và ghi rõ lý do.

**Thứ tự:** C1 → C2 → C3 → C4 → C5 → C6 → C7.

---

## C1. Lọc nhặt đồ (`loot.filter`)

**Khảo sát:** cơ chế lọc nhặt của client: menu "Lọc đồ" `n.U()`, các cờ nhặt HP/MP/đá theo cấp, danh sách item lọc lưu trong RMS. Cần xác định client lọc theo **ID item**, theo **loại**, hay chỉ theo nhóm có sẵn.

**Sửa:**
1. Nếu client lọc theo nhóm (đá cấp X, bình, trang bị…): đổi schema thành các cờ nhóm theo đúng menu client. Giữ `loot.filter` cũ cho tương thích, vẫn từ chối nếu khác rỗng, và thêm migration.
2. Nếu client lọc theo ID: ghi danh sách ID vào đúng cấu trúc client dùng (qua handler của form `n.U()` hoặc field). Kiểm giới hạn số mục của client.
3. UI "Nhặt / Lọc": chọn item theo tên catalog (đã có ô gợi ý), bỏ nhãn "chưa hỗ trợ".

**Test:** world giả có hai item rơi (một trong lọc, một ngoài lọc) → client chỉ nhặt đúng món.

## C2. Xử lý đầy hành trang: bán, cất rương, vứt

**Khảo sát:** handler bán cho NPC, cất rương (kho), vứt item trong client. Xem client có auto bán/cất sẵn không ("Lọc đồ", "Kích yên"…).

**Sửa:**
1. Profile `inventory`:
   ```json
   {"action":"NONE","keep":[],"sellIds":[],"dropIds":[],"whenFreeBelow":3}
   ```
   `action` ∈ `NONE` | `SELL` | `STORE` | `DROP`, lấy theo những gì client hỗ trợ.
2. Chỉ xử lý item nằm trong danh sách người dùng chọn (`sellIds`/`dropIds`). **Không bao giờ** đụng tới đồ đang mặc, đồ khoá, hoặc item trong `keep`. Mặc định không làm gì.
3. Bán/cất: chỉ khi đứng ở làng/trường. Gắn vào lượt về làng có sẵn (sau NV ngày, sau khi chết) hoặc một chuyến riêng: deactivate → travel về làng → xử lý → quay lại map up (dùng lại cách `DailyQuestController` về map up).
4. Sự kiện `INVENTORY_CLEANED {sold, stored, dropped}`. A5 `onBagFull` thêm giá trị `CLEAN`.

**Test:** `PacketMappingTests` với hành trang giả: chỉ đúng ô được bán/vứt, packet gốc, không đụng đồ khoá. Fake worker: chuyến dọn và quay lại.

## C3. Lọc loại quái

Bỏ ràng buộc "phải bật đủ ba loại" nếu khảo sát xác nhận vòng auto tôn trọng cờ thường/tinh anh/thủ lĩnh. Kiểm trường hợp tắt cả ba → từ chối `MOB_FILTER_EMPTY`.

## C4. Săn TATL (`huntTatl`) và đổi map khi hết boss (`changeMapWhenNoBoss`)

Theo cách làm chung. Nếu client đổi map/khu tự động khi bật thì cần kiểm tương tác với progression (Plan B) và `returnMap` của quest: ghi rõ ai "sở hữu" map up.

## C5. Dùng đan (`usePill`) và phân thân (`useClone`)

Theo cách làm chung. Hai mục này tăng EXP nên ưu tiên cao. Kiểm thêm:
- Đan: client dùng loại nào khi có nhiều loại. Hết đan thì không lỗi.
- Phân thân: không tranh chấp với lịch buff của Quạt cùng nhóm; ghi chú nếu có.

## C6. PK: né PK (`dodgePk`), chống PK ở cửa map (`antiPkAtMapEntry`), tự sát khi hết MP (`suicideWhenOutOfMp`), `autoHsl`, đánh theo nhóm (`followParty`)

Theo cách làm chung, mỗi cờ một commit. `followParty` liên quan tới `c.a(true)` chờ hồi sinh: kiểm cùng A7.

## C7. Phản ứng khi bị PK (lớp daemon)

Chỉ làm nếu C6 không đủ (client không có hành vi né khi bị đánh).
1. Phát hiện bị người chơi đánh: khảo sát field hoặc thông báo của client (ví dụ HP giảm khi không có quái gần, hoặc thông báo hệ thống).
2. Profile `combat.onPk` ∈ `NONE` | `CHANGE_ZONE` | `RETURN_VILLAGE`. Hành động dùng API đổi khu/về làng có sẵn; chống lặp bằng cooldown 2 phút.

---

## Tiêu chí xong

- Danh sách unsupported trong `LegacyBridge` chỉ còn những mục đã khảo sát và kết luận "client không có engine". README ghi lý do cho từng mục.
- Test offline PASS. Cần nghiệm thu live: lọc nhặt, bán/cất, đan, phân thân, né PK.
