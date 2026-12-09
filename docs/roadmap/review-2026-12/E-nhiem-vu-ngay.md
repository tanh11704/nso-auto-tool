# Plan E — Nhiệm vụ và hoạt động trong ngày

**Mục tiêu:** tận dụng hết hoạt động có thưởng mỗi ngày, và bớt mất 10 phút cho mỗi lần kẹt.

**Phụ thuộc:** Plan A (A3 múi giờ, A5 đầy hành trang, A9 sự kiện).

**Đọc trước:** [quy tắc chung](README.md#quy-tắc-chung-mọi-plan-đều-phải-tuân-thủ), [DailyQuestController.java](../../../poc/farm/src/nso/farm/DailyQuestController.java) (có `Spec` cho DAILY và TA_THU), [SlotManager.java](../../../poc/farm/src/nso/farm/SlotManager.java) (`beginQuest`, `runQuest`, `activeQuest`), [LegacyGamePort.java](../../../poc/farm/src/nso/farm/LegacyGamePort.java) (`startDaily`, `startTaThu`, `dailyStatus`, `taThuStatus`), các mục "Nhiệm vụ hằng ngày", "Truy bắt Tà Thú" trong [README farm](../../../poc/farm/README.md).

**Mẫu có sẵn để làm theo:** task client được bật bằng lệnh chat (`anv` → task `o`, `att` → task `v`), đặt lên ngăn xếp `B.c` rỗng, chờ task tự rời ngăn xếp (`B.az()`), rồi về map up. Mỗi hoạt động mới là một `Spec` mới, theo đúng mẫu này.

**Thứ tự:** E1 → E2 → E3 → E4 → E5.

---

## E1. Hang động (task `j`)

**Hiện trạng:** README ghi "Hang động (task `j`) có engine riêng trong client nhưng chưa nối vào, vì cần nhóm". Form `N` (giờ/phút, đan, hang động, lệnh bài) đã map qua `NativeApp`.

**Khảo sát:**
- Task `j`: cách bật (lệnh chat?), cách vào hang, điều kiện nhóm (có bắt buộc không, client tự lập nhóm hay chờ), số lượt/ngày, bộ đếm lượt trong `aM`, điều kiện kết thúc.
- Form `N`: field nào điều khiển giờ, dùng lệnh bài, dùng đan.
- Ghi VERIFIED/UNKNOWN vào README.

**Sửa:**
1. `Spec.CAVE` trong `DailyQuestController`. Profile `cave: {"schedule":false,"time":"","returnMap":-1,"useToken":false}`, chỉ ô đánh quái (`CAVE_GRINDER_ONLY`). Các tuỳ chọn khác lấy đúng theo form `N`.
2. Nếu bắt buộc nhóm: chỉ chạy khi ô đang ở trong nhóm. Nếu các ô cùng nhóm đều trong hệ thống, điều phối để cả nhóm vào cùng lúc: ô trưởng bật task, ô thành viên chờ, dùng `leaderSlot` có sẵn. Thiếu điều kiện → `CAVE_PARTY_REQUIRED`, không chạy.
3. Thứ tự lịch: NV ngày → Tà Thú → Hang động (mở rộng logic "cùng giờ" hiện có thành danh sách).
4. Dừng an toàn giống mẫu: `NO_QUEST`/`STALLED`/`TIMEOUT`, gỡ task rồi về map up.
5. Nút trên thẻ ô "Đi hang động" / "Dừng hang động"; tab cài đặt "Hang động". API `POST /api/slots/<id>/cave`.

**Test:** `FarmTests` với fake worker (luồng đủ, thứ tự lịch, giữ qua restart). `PacketMappingTests` với task `j` thật trên ngăn xếp, sandbox deny-all. `UICaveTests.js`.

## E2. Nhiệm vụ ngày loại không phải đánh quái

**Hiện trạng:** auto của client chỉ đánh quái `cc`. Loại khác treo 10 phút → `STALLED`.

**Khảo sát:** các loại nhiệm vụ hiệu trưởng giao (field loại trong `bn` hoặc nội dung lời thoại), và có lựa chọn huỷ/đổi nhiệm vụ trong menu hiệu trưởng (`bP.e(25,…)`) không.

**Sửa:**
1. Worker báo `daily.questKind` (`KILL` | `OTHER` | `UNKNOWN`) từ model nhiệm vụ.
2. `OTHER` → không chờ 10 phút:
   - Nếu client có huỷ nhiệm vụ thì gọi đúng menu gốc rồi nhận tiếp (tuỳ chọn `daily.skipUnsupported`, mặc định false).
   - Nếu không thì kết thúc lượt ngay với `UNSUPPORTED_QUEST_KIND`, về map up.
3. Hạ ngưỡng `STALLED` cho trường hợp đã biết là không tiến triển.

**Test:** logic thuần + `PacketMappingTests` với nhiệm vụ giả loại khác.

## E3. Tà Thú bị người khác giết trước

1. Khi đã tới map nhiệm vụ mà quá N phút (mặc định 3) không thấy tiến độ và không có quái `cc` trong tầm nhìn: đổi sang khu kế tiếp (API đổi khu có sẵn, giới hạn số khu thử ở `taThu.maxZoneTries`, mặc định 5), rồi để task `v` tiếp tục.
2. Khảo sát trước: task `v` có tự chọn khu không; đổi khu giữa chừng có làm task lỗi không.

**Test:** `FarmTests` fake worker; `PacketMappingTests` nếu cần.

## E4. Lịch trong ngày dạng dòng thời gian

**Sửa:**
1. Profile `schedule: {"items":[{"kind":"DAILY|TA_THU|CAVE|REST","at":"HH:MM","durationMinutes":N}]}`. Giữ tương thích: `daily.time`/`taThu.time` cũ chuyển thành item bằng migration; field cũ giữ đọc được cho tới khi xoá trong một phiên bản sau.
2. `REST`: cửa sổ nghỉ. Ô deactivate và đứng ở làng, hoặc thoát game (tuỳ chọn); hết giờ thì quay lại map up. Liên quan Plan F (F2).
3. Hàng đợi: nếu hai mục chồng nhau thì chạy tuần tự theo thứ tự trong danh sách. Ghi kết quả từng mục vào `daily.json` theo ngày (múi giờ A3).
4. UI: danh sách kéo thả, xem trước "hôm nay sẽ chạy gì lúc nào", và kết quả từng mục.

**Test:** logic thuần (sắp lịch, chồng giờ, qua nửa đêm, restart daemon), `UIScheduleTests.js`.

## E5. Khảo sát các hoạt động khác (chỉ khảo sát, chưa làm)

Lập bảng trong README cho: Lôi đài, Chiến trường, nhiệm vụ/điểm danh gia tộc, quà online/quà cấp, sự kiện, Danh vọng tự động. Mỗi dòng ghi:
- Có engine/handler trong client không (tên class/method).
- Nhãn VERIFIED/UNKNOWN.
- Đề xuất có nên làm không.

Không viết code cho mục nào ở bước này. Kết quả dùng để người dùng chọn plan tiếp theo.

---

## Tiêu chí xong

- Test offline PASS. Bảng khảo sát E5 có trong README.
- Cần nghiệm thu live: hang động (đặc biệt điều kiện nhóm), huỷ nhiệm vụ, đổi khu khi Tà Thú bị tranh.
