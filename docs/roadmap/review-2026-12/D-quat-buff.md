# Plan D — Quạt buff

**Cập nhật triển khai** — D1, D2, D3, D5 và D6 đã có trong mã. Xem [cấu hình farm](../../../poc/farm/README.md#plan-d--quạt-buff) và [bản PC](../../../poc/desktop/README.md). Kiểm thử với đồng hồ giả và bốn JVM ghi nhận chưa gửi vị trí ổn định ở 1.499 ms và gửi ở 1.500 ms. Chưa đo độ trễ máy chủ thật.

**D4 vẫn khóa** vì tác vụ đánh `w` dùng chung `B.c` với các tác vụ mà watchdog phải dừng. Chưa xác minh được cách giới hạn bán kính và gỡ trong một tick. Tương tự, chưa dùng tác vụ `d` cho D5 vì chưa chứng minh dừng sạch. Khi đi rồi về theo tên, mục tiêu phải hiện trong cùng khu.

**Mục tiêu:** Quạt tự lo cho bản thân (buff mình, bình MP, lên cấp), buff theo thứ tự ưu tiên hợp lý, và bớt giới hạn ở buff xa/bám theo.

**Phụ thuộc:** Plan A, đặc biệt A8 (Quạt chết tự về).

**Đọc trước:** [quy tắc chung](README.md#quy-tắc-chung-mọi-plan-đều-phải-tuân-thủ), [SkillScheduler.java](../../../poc/farm/src/nso/farm/SkillScheduler.java), [BuffTargetQueue.java](../../../poc/farm/src/nso/farm/BuffTargetQueue.java), [BuffVisitController.java](../../../poc/farm/src/nso/farm/BuffVisitController.java), [FollowController.java](../../../poc/farm/src/nso/farm/FollowController.java), [BuffEffects.java](../../../poc/farm/src/nso/farm/BuffEffects.java), [SharedTargets.java](../../../poc/farm/src/nso/farm/SharedTargets.java), các mục ALL_BUFF, "Quạt phục vụ nhiều ô", "Hiệu ứng buff thật" trong [README farm](../../../poc/farm/README.md).

**Ràng buộc giữ nguyên:** kiểm tầm thật, MP, cooldown, loại skill (2 buff / 4 hồi sinh), tối thiểu 1 s giữa hai lần gửi, watchdog Tàn sát, không buff xuyên khu.

**Thứ tự:** D1 → D2 → D3 → D4 → D5 → D6.

---

## D1. Thứ tự ưu tiên skill và skill theo mục tiêu

**Hiện trạng:** `SkillScheduler` duyệt luân phiên ALL_BUFF hoặc danh sách ID; không có ưu tiên.

**Sửa:**
1. Profile `buff.skills` đã nhận danh sách ID. Thêm ngữ nghĩa: **thứ tự trong danh sách là thứ tự ưu tiên**. Đặt cờ `buff.skillOrder` ∈ `ROUND_ROBIN` (mặc định, giữ hành vi cũ) | `PRIORITY`.
2. `buff.perTarget`: map `slotId → [skillIds]` (tuỳ chọn), chỉ với ô được tick. ID chưa học → `SKILL_NOT_LEARNED`.
3. Hồi sinh (type 4) luôn ưu tiên trên buff khi mục tiêu chết, giữ như hiện tại.
4. UI: kéo thả thứ tự skill, chọn skill cho từng ô mục tiêu.

**Test:** `MappingTests`/`VisitTests`: PRIORITY chọn skill đầu tiên đủ điều kiện; ROUND_ROBIN không đổi; perTarget lọc đúng.

## D2. Quạt tự buff cho bản thân

**Hiện trạng (VERIFIED):** `useSupportSkill` bị ghi false cho Quạt (`SUPPORT_SKILL_GRINDER_ONLY`) vì `aM.bN()` của client sẽ chen ngang lịch buff.

**Sửa:** giữ cờ client tắt. Làm trong scheduler của website:
1. Profile `buff.selfBuff` (bool, mặc định false), `buff.selfSkills` (`ALL_BUFF` hoặc danh sách ID).
2. Scheduler coi bản thân là một mục tiêu có ưu tiên thấp nhất. Dùng `effects` của chính Quạt (`aM.A`, đã đọc) để chỉ buff khi thiếu hiệu ứng hoặc còn ≤10 s.
3. Khảo sát: cách client buff lên bản thân (`bK.dp()` khi không chọn mục tiêu hay chọn chính mình). Xác nhận bằng `javap` và test packet.

**Test:** `PacketMappingTests`: tự buff gửi đúng packet, không khi đang có hiệu ứng, không chen khi đang có mục tiêu cần buff.

## D3. Quạt dùng bình MP và ngưỡng hồi

**Hiện trạng:** Quạt hết MP dự trữ thì quay về chờ (`RECOVERING_MP`).

**Khảo sát:** `A.u()` (dùng bình MP) có gọi được khi không có task auto không. Cờ `aM.br` + ngưỡng `aM.do` có tác dụng với Quạt (buffer dùng "cờ idle và ngưỡng đã map" theo README) không.

**Sửa:** profile Quạt dùng `support.autoMp` sẵn có. Nếu client chỉ dùng bình trong vòng auto, scheduler gọi `A.u()` qua reflection khi MP < ngưỡng (ghim descriptor). Test bình được dùng khi MP thấp và không dùng khi tắt.

## D4. Quạt lên cấp: vừa buff vừa đánh nhẹ khi rảnh

**Sửa:**
1. Profile `buff.grindWhenIdle` (bool, mặc định false), `buff.idleGrindRange` (px, mặc định 150).
2. Khi không có mục tiêu cần buff trong ≥N giây và đang ở điểm chờ: bật đánh quái quanh điểm chờ.
   - **Không** dùng task Tàn sát (watchdog cấm), trừ khi khảo sát chứng minh có cách bật task `w` giới hạn bán kính mà vẫn tắt được ngay.
   - Nếu không có cách an toàn thì giữ chưa hỗ trợ, ghi lý do.
3. Có mục tiêu cần buff → dừng đánh ngay (deactivate), quay về luồng buff. Watchdog phải phân biệt "đánh khi rảnh" hợp lệ với Tàn sát ngoài dự kiến.

**Test:** `VisitTests` + `PacketMappingTests`: chuyển qua lại đánh/buff, watchdog không báo nhầm, có mục tiêu thì task bị gỡ trong ≤1 tick.

## D5. Buff xa / hồi sinh xa không cần chế độ chuyến đi

**Hiện trạng (VERIFIED):** `farBuff`/`farRevive` chỉ hợp lệ khi `returnAfterBuff=true` (`UNSUPPORTED_FAR_BUFF`). Nhãn "Buff Xa" của client (lệnh `bux`, task `d`) là đi tới rồi quay lại, không phải buff xuyên khu.

**Sửa:**
1. Viết lại nghĩa của mục trong UI: "Buff xa = đi tới mục tiêu rồi quay về điểm chờ". Khi bật `farBuff` thì tự bật `returnAfterBuff` thay vì báo lỗi; thông báo rõ.
2. Mục tiêu ngoài hệ thống (BY_NAME): dùng task `d` của client (đã khảo sát trong README) nếu chứng minh được nó dừng sạch và không bật Tàn sát. Nếu không thì giữ giới hạn.

**Test:** profile migration, `VisitTests`.

## D6. Bám mục tiêu đổi khu liên tục

1. Ô trong hệ thống: daemon đã chia sẻ map/khu qua hint (`SharedTargets`). Giảm độ trễ: gửi hint ngay khi mục tiêu đổi khu xong (đã ổn định 1,5 s) thay vì chờ tick kế tiếp; đo lại.
2. Mục tiêu ngoài hệ thống: giữ cơ chế dò khu. Thêm giới hạn số lần dò mỗi giờ (`buff.followMaxSearchesPerHour`, mặc định 20). Hết lượt thì về điểm chờ, sự kiện `FOLLOW_GAVE_UP`.
3. UI: hiện "lần cuối thấy mục tiêu: map/khu, cách đây x giây".

**Test:** `FollowTests`: giới hạn dò, gửi hint sớm.

---

## Tiêu chí xong

- Test offline PASS (`test-follow.sh`, `test-visit.sh`).
- Cần nghiệm thu live: tự buff, bình MP, đánh khi rảnh, độ trễ bám khu.
