# Plan A — Vận hành 24/7 không tự chết

**Mục tiêu:** một ô treo trên VPS nhiều ngày không rơi vào ERROR vì những sự cố bình thường: văng rải rác, bảo trì, lệch múi giờ, đầy hành trang, chết, Quạt chết. Khi cần người can thiệp thì có báo.

**Đọc trước:** [quy tắc chung](README.md#quy-tắc-chung-mọi-plan-đều-phải-tuân-thủ), [SlotManager.java](../../../poc/farm/src/nso/farm/SlotManager.java), [LegacyBridge.java](../../../poc/farm/src/nso/farm/LegacyBridge.java), [LegacyGamePort.java](../../../poc/farm/src/nso/farm/LegacyGamePort.java), [DailyQuestController.java](../../../poc/farm/src/nso/farm/DailyQuestController.java).

**Thứ tự làm:** A1 → A2 → A3 → A9 (khung sự kiện) → A5 → A6 → A7 → A8 → A4. Mỗi mục là một commit riêng, test đi kèm.

---

## A1. Đặt lại bộ đếm retry sau một phiên ổn định

**Hiện trạng (VERIFIED):** `s.retries` chỉ về 0 trong `start()` ([SlotManager.java:194](../../../poc/farm/src/nso/farm/SlotManager.java#L194)). `fail()` chuyển ERROR khi `s.retries>=5` ([SlotManager.java:527](../../../poc/farm/src/nso/farm/SlotManager.java#L527)). Hệ quả: 5 lần văng trong suốt thời gian treo, dù cách nhau nhiều giờ, là ô chết.

**Sửa:**
1. Thêm hằng `STABLE_SESSION_MS = 5 * 60_000` trong `SlotManager`.
2. Trong `advance()`, sau đoạn `s.state=State.IN_GAME` (khoảng dòng 318): nếu `s.retries>0 && clock.getAsLong()-s.connectedSince>=STABLE_SESSION_MS` thì đặt `s.retries=0`. **Không** đặt lại `s.reconnects`: đây là bộ đếm tích luỹ cho dashboard.
3. Giữ nguyên backoff `1000L<<++s.retries` và mức sàn 30 s cho `LOGIN_REJECTED`.

**Test (`FarmTests`, fake worker + đồng hồ giả):**
- 5 lần lỗi, mỗi lần sau ≥5 phút IN_GAME → ô vẫn RECONNECTING/RUNNING, không ERROR; `reconnects==5`.
- 5 lần lỗi liên tiếp, không có phiên ổn định → ERROR như cũ.
- Lỗi terminal vẫn ERROR ngay.

## A2. Bảo trì: chờ rồi thử lại, không dừng hẳn

**Hiện trạng (VERIFIED):** `MAINTENANCE` nằm trong `TERMINAL` ([SlotManager.java:17](../../../poc/farm/src/nso/farm/SlotManager.java#L17)). `classifyError` nhận ra bảo trì qua chuỗi "bao tri"/"maintenance" ([LegacyGamePort.java:118](../../../poc/farm/src/nso/farm/LegacyGamePort.java#L118)).

**Sửa:**
1. Gỡ `MAINTENANCE` khỏi `TERMINAL`.
2. Trong `fail()`, nhánh riêng cho `MAINTENANCE` đặt trước nhánh retry thường:
   - Lần đầu ghi `s.maintenanceSince=now`.
   - `s.state=RECONNECTING`, `s.reason="WAITING_MAINTENANCE"`, `s.nextRetry=now+MAINTENANCE_RETRY_MS` (5 phút).
   - **Không** tăng `s.retries`.
   - Nếu `now-s.maintenanceSince>MAINTENANCE_MAX_MS` (8 giờ) thì ERROR với mã `MAINTENANCE_TOO_LONG`.
3. Đặt `s.maintenanceSince=0` khi vào game thành công và khi `start()`.
4. Tôn trọng `support.autoReconnect=false`: khi đó vẫn ERROR như cũ.
5. UI: thêm `WAITING_MAINTENANCE` ("Server bảo trì · thử lại sau 5 phút") và `MAINTENANCE_TOO_LONG` vào `app.js`. Thẻ ô hiện giờ thử lại kế tiếp.

**Test:** `FarmTests` với fake worker trả `fatalError=MAINTENANCE` liên tục → retry mỗi 5 phút, `retries` không đổi; sau 8 giờ giả → `MAINTENANCE_TOO_LONG`; hết bảo trì → RUNNING. `UILoginTests.js`: thông báo hiển thị đúng.

## A3. Múi giờ lịch hẹn cấu hình được

**Hiện trạng (VERIFIED):** `SlotManager.zone=ZoneId.systemDefault()` ([SlotManager.java:56](../../../poc/farm/src/nso/farm/SlotManager.java#L56)). UI ghi "Giờ chạy (giờ máy Mac)" (`app.js` dòng 191 và 201). VPS thường để UTC.

**Sửa:** giữ nguyên mặc định trên macOS (quy tắc 9).
1. `FarmDaemon`: thêm cờ `--time-zone <IANA>` và biến môi trường `NSO_FARM_TZ`; cờ thắng biến môi trường. ID không hợp lệ thì thoát với mã lỗi `INVALID_TIME_ZONE`. Truyền vào `SlotManager.zone(...)`.
2. Đưa `timeZone` (ID) và `utcOffset` vào JSON trạng thái daemon mà UI đang đọc.
3. UI: đổi nhãn thành "Giờ chạy (giờ <ID>, hiện <HH:MM>)" theo dữ liệu daemon. Nếu múi giờ khác `Asia/Ho_Chi_Minh` thì hiện gợi ý nhỏ.
4. `poc/deploy`: thêm `NSO_FARM_TZ=Asia/Ho_Chi_Minh` vào file env mẫu và vào README deploy.
5. Cập nhật CLAUDE.md (mục Build & run) và README farm.

**Test:** `FarmTests`: lịch 06:00 với zone `Asia/Ho_Chi_Minh` và đồng hồ giả 23:00 UTC hôm trước → đến hạn. Cờ sai → thoát kèm mã lỗi. `UIDailyTests.js`/`UITaThuTests.js`: nhãn mới. `test-deploy-docker.sh`: env có biến.

## A9. Khung sự kiện theo ô (nền cho A4, A5, A6, G)

**Sửa:**
1. Thêm lớp `SlotEvents`: ring buffer tối đa 200 sự kiện mỗi ô, mỗi sự kiện gồm `{at, code, detail}`. `detail` chỉ chứa số và mã, **không** có tên tài khoản, mật khẩu hay địa chỉ mạng.
2. Ghi sự kiện tại: vào game, mất kết nối (mã lỗi), ERROR, bắt đầu/hết bảo trì, chết, hồi sinh, lên cấp, đầy hành trang, bắt đầu/kết thúc NV ngày và Tà Thú (kèm kết quả), proxy lỗi.
3. Lưu thêm vào `metrics/slot-XX.jsonl` qua `SoakRecorder`, hoặc một file `events/slot-XX.jsonl` 0600 xoay vòng 1 MB.
4. API `GET /api/slots/<id>/events?since=<ms>`. Nếu bật `--viewer`, thêm vào allowlist viewer (`RemoteAccess.viewerAllowed`) vì không chứa dữ liệu nhạy cảm.

**Test:** `FarmTests`: ring buffer giới hạn 200; event ghi đúng khi fake worker chết/văng; viewer GET được; file 0600.

## A5. Phát hiện đầy hành trang

**Khảo sát trước (quy tắc 2):** [ForgeModel.java](../../../poc/farm/src/nso/farm/ForgeModel.java) đã đọc hành trang cho Đập đồ. Dùng lại mapping đó để tính `bagSize` và `bagFree`. Ghi descriptor vào `check_legacy_descriptors.py` nếu có member mới.

**Sửa:**
1. `LegacyBridge.snapshot()` thêm `bagSize` và `bagFree` khi in game. `FakeWorkerMain` mô phỏng hai field này, có lệnh test để đặt giá trị.
2. Profile: `support.onBagFull` ∈ `NOTIFY` (mặc định) | `STOP_GRIND` | `CONTINUE`, và `support.bagFullBelow` (0–10, mặc định 1). Migration bằng `putIfAbsent`.
3. Daemon: khi `bagFree<=bagFullBelow` → sự kiện `BAG_FULL` (một lần cho tới khi hết đầy), `s.reason="BAG_FULL"`.
   - `STOP_GRIND`: ô đánh quái deactivate (đường deactivate có sẵn) và đứng yên.
   - Có NV ngày/Tà Thú đang chạy thì kết thúc lượt với kết quả `BAG_FULL` thay vì chờ 10 phút `STALLED`.
4. Thẻ ô hiện "Hành trang: x/y ô trống", đổi màu khi đầy.
5. Việc tự bán/cất/vứt đồ thuộc **Plan C** (C2). A5 chỉ phát hiện và báo.

**Test:** `BridgeTests`/`PacketMappingTests` trên `game.jar` thật với hành trang giả (đếm đúng). `FarmTests`: ba chế độ, kết thúc quest sớm. UI test cho thẻ.

## A6. Đếm chết và chặn chết liên tục

**Sửa:**
1. Daemon phát hiện chết từ chuỗi snapshot: `hp` chuyển từ `>0` sang `<=0` → sự kiện `DIED` kèm `map` và `zone`. Hồi lại `>0` → `REVIVED`.
2. `FarmRates` hoặc lớp mới `DeathTracker`: đếm số lần chết trong cửa sổ trượt 60 phút. Đưa `deathsLastHour` vào trạng thái ô.
3. Profile: `support.deathLimitPerHour` (0 = tắt, 1–60; mặc định 0) và `support.onDeathLimit` ∈ `NOTIFY` | `STOP_GRIND`. Plan B sẽ thêm giá trị `LOWER_MAP`; để enum mở rộng được.
4. Vượt ngưỡng → sự kiện `DEATH_LIMIT`, thực hiện hành động. Không tự bật lại; người dùng bấm Bắt đầu lại hoặc đặt "tiếp tục".

**Test:** logic thuần (`FarmTests`): đếm đúng trong cửa sổ, không đếm hai lần khi hp ở 0 qua nhiều tick. Fake worker: vượt ngưỡng → deactivate.

## A7. Hết hạn chờ hồi sinh của ô đánh quái

**Hiện trạng (VERIFIED trong README):** với Remap bật, "Đánh theo nhóm" bật và trong nhóm có Quạt còn sống, `c.a(true)` của client đứng "Chờ hồi sinh" không có hạn.

**Khảo sát:** xác nhận descriptor của `bK.di()` (về làng, lệnh -9) và điều kiện trong `c.a(boolean)` bằng `javap -p -c`. Ghim qua `LegacyAccess`.

**Sửa:**
1. Profile: `support.reviveWaitSeconds` (10–600, mặc định 60), chỉ ô đánh quái có Remap.
2. Worker: lệnh mới `{"cmd":"returnToVillage"}` gọi `bK.di()`. Từ chối nếu nhân vật còn sống (`NOT_DEAD`) hoặc đang chuyển map.
3. Daemon: ô đánh quái `hp<=0` liên tục quá `reviveWaitSeconds` → gửi `returnToVillage` một lần, kèm sự kiện `REVIVE_TIMEOUT`. Task `w` của client tự quay lại map/khu up (VERIFIED offline trong README). Không gửi lặp; nếu sau 60 s vẫn chết thì sự kiện `REVIVE_FAILED`.

**Test:** `PacketMappingTests`: lệnh gửi đúng một packet -9 khi chết, không gửi gì khi còn sống. `FarmTests`: timeout gọi đúng một lần.

## A8. Quạt chết thì tự về làng rồi quay lại điểm chờ

**Hiện trạng (VERIFIED):** `REMAP_GRINDER_ONLY` ([LegacyBridge.java:308](../../../poc/farm/src/nso/farm/LegacyBridge.java#L308)). Quạt không chạy task `w`, nên không dùng cờ `aM.bW` được.

**Sửa:**
1. Profile Quạt: `buff.reviveSelf` (bool, mặc định false) và `buff.reviveSelfWaitSeconds` (10–600, mặc định 30). **Giữ** `REMAP_GRINDER_ONLY` cho `support.remap`, vì đây là tuỳ chọn khác.
2. Worker Quạt: khi tick buff thấy bản thân chết → ngừng lịch buff (`buffReason="SELF_DEAD"`). Quá hạn chờ (cho Quạt khác hồi sinh) thì gọi `returnToVillage` (dùng lại A7).
3. Sau khi sống lại: dùng `BuffVisitController`/travel có sẵn (`ab(map)`/`aa(zone)`) để về `homeAnchor`, rồi bật lại lịch buff. Không kích hoạt task Tàn sát (watchdog giữ nguyên).
4. UI: mục "Quạt chết thì tự về làng rồi quay lại điểm chờ" trong tab Nhóm / Buff.

**Test:** `VisitTests`/`PacketMappingTests`: Quạt HP 0 → không cast, sau hạn gửi -9 một lần. Hồi sinh → travel về anchor, lịch buff bật lại. Fake worker trong `FarmTests`.

## A4. Thông báo ra ngoài (Telegram / Discord), opt-in

**Cần người dùng quyết định trước khi bật:** đây là kết nối ra Internet mới từ daemon. Agent chỉ viết code; mặc định **tắt**; test chỉ dùng server giả trên loopback.

**Sửa:**
1. Cấu hình daemon (file `notify.json` 0600 trong state, không nằm trong profile ô):
   - `{enabled, kind: "telegram"|"discord", chatId?, events: [...], includeCharacterName: false}`.
   - Token bot hoặc URL webhook lưu bằng `Secrets` (ref `notify`), không bao giờ nằm trong JSON hay log.
2. Lớp `Notifier`:
   - Chạy luồng riêng, hàng đợi giới hạn, không chặn supervisor.
   - Gom tin cùng mã trong 5 phút; tối đa 20 tin mỗi giờ.
   - HTTPS tới đúng host cố định (`api.telegram.org` hoặc `discord.com`/`discordapp.com`), `Proxy.NO_PROXY`. Từ chối mọi host khác.
3. Nội dung mặc định chỉ gồm số ô, mã sự kiện tiếng Việt và giờ. Tên nhân vật chỉ khi người dùng bật `includeCharacterName`.
4. Sự kiện mặc định: `ERROR`, `MAINTENANCE_TOO_LONG`, `DEATH_LIMIT`, `BAG_FULL`, `PROXY_DOWN`, `REVIVE_FAILED`, kết quả NV ngày/Tà Thú khác `DONE`.
5. API và UI: panel "Thông báo" (admin only, ẩn với viewer), nút "Gửi thử".

**Test:** `FarmTests` với HTTP server giả trên loopback: gom tin, giới hạn tần suất, không có token trong log/JSON, từ chối host lạ, viewer bị 403. Chưa từng gửi thật thì ghi UNKNOWN.

---

## Tiêu chí xong của Plan A

- Mọi test mới PASS cùng các suite cũ (`test-mapping.sh`, `test.sh` hoặc build riêng, `test-packets.sh`, `test-bridge.sh`, UI tests).
- README farm có mục "Vận hành 24/7" mô tả A1–A9, mã lỗi mới, giá trị mặc định.
- Cần người dùng nghiệm thu live: một lần bảo trì thật, `returnToVillage` thật, Quạt tự về, gửi thông báo thật.
