# Plan F — An toàn tài khoản và mạng

**Mục tiêu:** giảm rủi ro mất ô vì proxy, nhịp treo bất thường hoặc server đổi phiên bản, mà không nới lớp chặn mạng hiện có.

**Phụ thuộc:** Plan A (sự kiện, thông báo).

**Đọc trước:** [quy tắc chung](README.md#quy-tắc-chung-mọi-plan-đều-phải-tuân-thủ), [GameEgressRelay.java](../../../poc/farm/src/nso/farm/GameEgressRelay.java), [Socks5.java](../../../poc/farm/src/nso/farm/Socks5.java), [P5Policy.java](../../../poc/farm/src/nso/farm/P5Policy.java), [Profiles.java](../../../poc/farm/src/nso/farm/Profiles.java) (gán proxy `auto`), mục "IP riêng qua proxy SOCKS5" trong [README farm](../../../poc/farm/README.md).

**Bất biến không được phá:**
- Worker luôn bị chặn INET ở tầng OS.
- **Không bao giờ** đi thẳng khi ô đã chọn proxy.
- Policy ghim đúng một đích cho mỗi lần chạy.

**Thứ tự:** F1 → F3 → F4 → F2.

---

## F1. Proxy dự phòng trong pool (opt-in)

**Hiện trạng (VERIFIED):** lỗi proxy đầu tiên được chốt, relay đóng, ô ERROR, không retry.

**Sửa:**
1. Profile `network.failover` ∈ `NONE` (mặc định, hành vi cũ) | `NEXT_PROXY`. Chỉ hợp lệ khi `network.group` là proxy hoặc `auto`. `shared` + `NEXT_PROXY` → `FAILOVER_REQUIRES_PROXY`.
2. Khi relay chốt `PROXY_DOWN` (**không** áp dụng cho `PROXY_AUTH_FAILED`, `PROXY_CREDENTIALS_REQUIRED`):
   - Supervisor chọn proxy khác trong pool còn chỗ (theo `maxSlots`), không trùng proxy vừa lỗi.
   - Ghi policy mới cho lần (re)start: vẫn `SOCKS5`, vẫn ghim một đích.
   - Sự kiện `PROXY_FAILOVER {from,to}`. Đổi tối đa 3 lần mỗi 24 giờ; hết lượt → ERROR như cũ.
3. Proxy lỗi bị đánh dấu "nghi lỗi" 30 phút trong pool (UI hiện).
4. Chọn proxy mới **không** ghi đè profile người dùng: lưu `effectiveGroup` trong trạng thái ô; bấm Dừng/Bắt đầu lại thì về proxy gốc.

**Test:** `P5NetworkTests` (loopback): hai proxy giả, giết proxy 1 → ô chạy qua proxy 2, server giả chỉ nhận kết nối qua tunnel, không có kết nối direct. Auth lỗi → không failover.

## F3. Cảnh báo nhiều ô dùng chung IP

1. UI: khi số ô `shared` cùng server vượt ngưỡng (cấu hình trong daemon, mặc định 3) thì hiện cảnh báo ở panel Tài khoản & mạng và trên đầu dashboard. Chỉ cảnh báo, không chặn.
2. Panel proxy hiện số ô đang dùng / `maxSlots` cho từng proxy (nếu chưa có).

**Test:** `UISettingsTests.js`.

## F4. Phát hiện server đổi phiên bản client

**Hiện trạng:** login gửi version `2.5.1` cố định.

**Khảo sát:** server trả gì khi version cũ: lời thoại/alert, mã đóng kết nối. Tìm trong `bH` các chuỗi kiểu "phiên bản", "cập nhật".

**Sửa:**
1. `classifyError` nhận ra thông báo cập nhật → `CLIENT_VERSION_REJECTED`, thêm vào `TERMINAL`.
2. UI: "Server yêu cầu bản game mới; hệ thống chưa hỗ trợ bản này". Thông báo A4.
3. **Không** cho người dùng tự đổi chuỗi version: đổi bản game kéo theo đổi jar ghim, nằm ngoài phạm vi.

**Test:** `MappingTests` cho `classifyError` với vài câu mẫu (cả có dấu và bỏ dấu).

## F2. Giờ nghỉ và giới hạn giờ treo mỗi tài khoản

**Lưu ý:** dùng chung `REST` của E4 nếu E4 đã làm; nếu chưa, làm bản tối thiểu ở đây rồi để E4 gộp sau.

1. Profile `limits: {"maxHoursPerDay":0,"restWindows":[{"from":"HH:MM","to":"HH:MM"}]}`. `0` = không giới hạn.
2. Hết giờ hoặc vào cửa sổ nghỉ → ô thoát game sạch: worker đóng kết nối, daemon giữ `desired=true` với `reason="RESTING"` và **không** tính là lỗi/retry. Hết nghỉ thì tự login lại.
   - Điều này không trái quy tắc "daemon không tự start khi mở": đây là ô người dùng đã bấm Bắt đầu.
3. Tuỳ chọn `limits.jitterMinutes` (0–30): lệch ngẫu nhiên giờ bắt đầu/kết thúc nghỉ mỗi ngày.
4. UI hiện "Đang nghỉ tới HH:MM".

**Test:** logic thuần (cửa sổ qua nửa đêm, tổng giờ trong ngày theo múi giờ A3), fake worker nghỉ rồi chạy lại, `retries` không đổi.

---

## Tiêu chí xong

- Test offline PASS, đặc biệt `test-p5-network.sh` vẫn chứng minh không có đường direct.
- Cần nghiệm thu live: proxy thật (lượt "qua proxy" của gate P5 vẫn mở, do người dùng quyết định), failover thật.
