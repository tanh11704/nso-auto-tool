# Lịch ngày và giới hạn treo

[← Danh mục chức năng](../README.md) · Lịch và nhiệm vụ

Ví dụ trên một ô Đánh quái, đặt **NV hằng ngày** lúc 06:15, **Hang động** lúc 08:15 và **Danh vọng** lúc 10:15. Xem lại **Lịch ngày** và múi giờ daemon. Lịch chỉ được xử lý khi ô hoạt động. Nhiệm vụ trước có thể khiến nhiệm vụ sau bắt đầu muộn. Nếu đang dùng bảng giờ tùy chỉnh, chọn dùng giờ trong từng tab khi muốn đồng bộ lại.

Khi kết hợp [Quạt buff](quat.md) và [Hang động](hang-dong.md), cần đi đơn lúc bắt đầu vào hang. Xem riêng [nhiệm vụ ngày](nhiem-vu-ngay.md), [Tà Thú](ta-thu.md) và [Danh vọng](danh-vong.md) để đặt điều kiện từng hoạt động.

## Phản hồi quá tải

Khi tự kết nối lại được bật, thông báo đăng nhập “quá tải” hoặc “thử lại sau” đưa ô vào WAITING_SERVER ngay từ lần đầu. Chờ tối thiểu 5 phút và tôn trọng thời gian dài hơn nếu client đọc được. Mất kết nối không kèm thông báo vẫn dùng bộ đếm thử nhanh. Lỗi sai mật khẩu, khóa hoặc xác minh có ưu tiên hơn lời nhắc thử lại.

## Plan E — Lịch ngày và nhiệm vụ Ameji

Trên ô đánh quái, đặt giờ trong từng tab hoặc mở **Lịch ngày** để sắp xếp bằng kéo thả và nút ↑ ↓. Khi chỉnh danh sách, lịch này thay thế giờ riêng trong các tab. **Dùng giờ trong từng tab** khôi phục chế độ cũ. Lịch cũ được chuyển thành các mục theo thứ tự NV ngày, Tà Thú, Hang động và Danh vọng nếu đã bật.

- `schedule.items` nhận `kind` gồm `DAILY`, `TA_THU`, `CAVE`, `REPUTATION`, `REST`, giờ `at` theo HH:MM và `durationMinutes` từ 1 đến 1440. Các mục đã đến giờ chạy tuần tự theo vị trí trong danh sách. Có thể đặt nhiều giờ cho cùng hoạt động. Mỗi cặp loại và giờ chỉ xuất hiện một lần.
- Mốc tính ngày theo múi giờ daemon. Kết quả trong `daily.json` dùng ngày bắt đầu, loại và giờ, giữ tối đa 256 mục mỗi ô. Thời lượng nhiệm vụ tính từ lúc chạy. Khoảng nghỉ tính từ giờ đặt, kể cả qua nửa đêm. Trong lúc nghỉ, nhân vật dừng đánh và về làng map 22, sau đó về bãi cũ. Khoảng nghỉ đã hết sẽ bị bỏ qua.
- Hai nút trên thẻ ô gọi `POST /api/slots/<id>/cave` và `POST /api/slots/<id>/reputation` với `{"action":"start"}` hoặc `{"action":"stop"}`. Sau khi kết thúc, nhân vật trở về bãi theo cấu hình.

## Vận hành 24/7 (Plan A)

- A1 — VERIFIED offline: sau 5 phút liên tục trong game, xoá bộ đếm lỗi liên tiếp; tổng reconnect vẫn giữ cho dashboard. Lỗi liên tiếp giữ backoff 2–32 giây và budget cũ, LOGIN_REJECTED chờ ít nhất 30 giây, lỗi terminal vẫn dừng ngay.

- A2 — Bảo trì chờ 5 phút mỗi lần, không trừ retry; quá 8 giờ báo `MAINTENANCE_TOO_LONG`. Tắt autoReconnect vẫn dừng ngay. VERIFIED offline; bảo trì thật UNKNOWN.
  - **Server không báo "bảo trì":** lúc bảo trì server có thể chỉ từ chối kết nối hoặc im lặng. Các lỗi kết nối client không giải thích được (`CONNECT_FAILED`, `LOGIN_TIMEOUT`, `DISCONNECTED`, `LOGIN_REJECTED`) vẫn thử nhanh 5 lần như cũ (2→32 s). Hết 5 lần thì chuyển sang chờ chậm `WAITING_SERVER`: 5 phút mỗi lần, không dừng ô, quá 8 giờ thì báo `SERVER_UNREACHABLE_TOO_LONG`. Đang chờ bảo trì mà gặp lỗi kết nối thì vẫn chờ tiếp trong cùng cửa sổ 8 giờ; ngược lại, thấy chữ "bảo trì" thì đổi nhãn sang bảo trì và giữ mốc bắt đầu. Sự kiện `SERVER_UNREACHABLE_STARTED` / `SERVER_REACHABLE`. Lỗi của chính worker (`WORKER_EXITED`…) và lỗi terminal không đi đường này.
  - **Game yêu cầu chờ:** nếu lời game báo lúc đăng nhập có dạng "chờ/đợi/sau N giây|phút|s" thì lượt thử kế tiếp đợi đúng N + 2 giây (tối đa 30 phút), thay vì vào sớm rồi bị từ chối lại.
  - **Đếm ngược:** daemon gửi `retryInMs` (thời gian còn lại, không lệch đồng hồ giữa trình duyệt và VPS); thẻ ô hiện "Thử lại sau m:ss (lúc HH:MM:SS)", cập nhật theo mỗi nhịp SSE 1 giây.
  - **Log chẩn đoán kết nối:** mỗi lỗi kết nối không giải thích được ghi một dòng JSON vào `<state>/diagnostics/connect-slot-XX.log` (0600, xoay 256 KiB, giữ một bản `.1`, xoá khi xoá ô): giờ theo múi giờ lịch, mã lỗi, pha login, số lần thử, và lời game báo (tối đa 200 ký tự; tên đăng nhập và tên nhân vật bị thay bằng `***`, ký tự điều khiển bị bỏ). File này không qua HTTP, không vào sự kiện hay thông báo. Sau một lần bảo trì thật, đọc file này để biết server báo gì và bổ sung mẫu cho `classifyError`.

- A3 — `--time-zone <IANA>` thắng `NSO_FARM_TZ`; không cấu hình thì giữ múi giờ máy. `/api/info` có `timeZone`, `utcOffset`, `serverTime`; UI hiển thị múi giờ và giờ daemon. ID sai: `INVALID_TIME_ZONE`. VERIFIED offline lịch 06:00 Việt Nam tại 23:00 UTC hôm trước.

- A9 — Nhật ký 200 sự kiện/ô trong RAM, `GET /api/slots/<id>/events?since=<ms>` lọc `at > since` (viewer được xem). Lưu `events/slot-XX.jsonl` 0600, xoay 1 MiB và giữ một bản cũ; lịch sử API tính từ lần daemon chạy, file giữ qua restart. Chi tiết chỉ có số/mã, không có tài khoản/địa chỉ/secret. Vào game, văng, ERROR, bảo trì, chết/sống lại, lên cấp, bắt đầu/kết thúc quest và proxy lỗi đã nối. VERIFIED offline.

- A5 — `support.onBagFull`: `NOTIFY` (mặc định), `STOP_GRIND`, `CONTINUE`; `bagFullBelow`: 0–10 (mặc định 1). Snapshot dùng `aM.b:[LaT;` như ForgeModel: độ dài là tổng ô, null là ô trống (VERIFIED javap/source và packet fixture). Một `BAG_FULL` mỗi đợt đầy, cả ba chế độ đều kết thúc quest sớm với kết quả này; STOP_GRIND dừng đánh tới khi có chỗ trống. UI hiện số ô trống. Không tự bán/cất/vứt. UNKNOWN ảnh hưởng server thật.

- A6 — `deathsLastHour` đếm chuyển HP >0 → ≤0 trong cửa sổ trượt 60 phút, không đếm lại các tick HP 0. `deathLimitPerHour`: 0 (mặc định tắt), 1–60; đạt ngưỡng ghi `DEATH_LIMIT`. `onDeathLimit`: NOTIFY (mặc định) / STOP_GRIND; STOP_GRIND giữ dừng kể cả cửa sổ đã hết, chỉ xoá khi bấm **Bắt đầu lại** trên thẻ (Dừng rồi Bắt đầu) hoặc lưu NOTIFY (Thông báo / tiếp tục). Quest bị ngắt có kết quả DEATH_LIMIT. VERIFIED offline.

- A7 — `support.reviveWaitSeconds` 10–600, mặc định 60. Chỉ grinder Remap ngoài quest, HP ≤0 liên tục quá hạn gửi `returnToVillage` một lần, ghi REVIVE_TIMEOUT; sau 60 giây vẫn chết ghi REVIVE_FAILED một lần. VERIFIED javap `c.a(Z)V`: nhánh nhóm có Quạt sống chờ không hạn; `bK.di()V` dùng chính packet -9. Worker gọi API này, từ chối NOT_DEAD / TRAVEL_IN_PROGRESS (route thread hoặc `a.e:Z` đang bận; `ab.run` hạ cờ này khi xong). Không gọi `cF.iI()` vì hàm đó block. Packet fixture kiểm đúng một -9 lúc chết, không packet lúc sống/đang bận. UNKNOWN: hồi sinh và task w đi lại map/khu trên server thật.

- A8 — Quạt có `buff.reviveSelf=false` (opt-in) và `reviveSelfWaitSeconds=30` (10–600). Khi chết, chặn cast/movement với SELF_DEAD; quá hạn gửi API về làng một lần, sau sống lại dùng FollowController + travel `ab/aa` để về homeAnchor rồi nhả lịch buff. Anchor lấy từ chế độ đang chọn (cột chuyển khu hoặc vị trí bắt đầu); chưa có cột thì chờ WAITING_ZONE_POLE. Giữ buffEnabled để watchdog không hiểu nhầm, không bật task w. `support.remap` cho Quạt vẫn bị từ chối. VERIFIED offline logic, fake worker và packet fixture; UNKNOWN tự về làng/đường về điểm chờ trên server thật.

- A4 — Thông báo mặc định tắt. Admin mở **Thông báo**, chọn kênh, Chat ID Telegram, lưu token bot/URL webhook vào `Secrets` ref `notify`; `notify.json` 0600 chỉ có enabled/kind/chatId/events/includeCharacterName. Chỉ HTTPS `api.telegram.org` hoặc `discord.com`/`discordapp.com`, Proxy.NO_PROXY, không redirect. Luồng riêng, hàng đợi 128, gộp sự kiện cùng ô/mã trong 5 phút (đếm coalesced), tối đa 20 lượt gửi/giờ kể cả lỗi; không retry mạng tự động. Nội dung mặc định số ô, mã/nhãn tiếng Việt, giờ; tên chỉ khi opt-in. Quest DONE không báo; BAG_FULL + CONTINUE chỉ ghi nhật ký. API `/api/notify` GET/PUT, `/credentials` PUT secret, `/test` POST (202 xếp hàng); viewer đều 403. Đổi kênh với secret mới: UI lưu tắt trước rồi lưu secret và cấu hình cuối. VERIFIED với transport/server loopback giả; chưa gửi Telegram/Discord thật: UNKNOWN.

Nghiệm thu live còn UNKNOWN (chỉ người dùng quyết định chạy): một lần bảo trì thật; lệnh về làng khi chết và task w về map/khu up; Quạt tự về làng rồi về điểm chờ; một tin Telegram/Discord thật. Không tự bật thông báo, không start/login/restart ô thật để kiểm.

Rà soát giao nhau: đổi chính sách chết sang STOP_GRIND áp dụng ngay khi số chết đã đạt ngưỡng; không tự nhả dừng vì snapshot tạm thiếu bagFree; lỗi terminal sau bảo trì xoá lý do chờ cũ; quest bị dừng ô/ERROR cũng có sự kiện kết thúc.

Quạt reconnect khôi phục homeAnchor trước snapshot đầu tiên. Nếu bắt đầu khi đã chết mà chưa từng có điểm chờ, sau hồi sinh báo `SELF_HOME_UNKNOWN` và dừng ô để người dùng chọn lại; không tự coi vị trí trong làng là điểm chờ cũ.
