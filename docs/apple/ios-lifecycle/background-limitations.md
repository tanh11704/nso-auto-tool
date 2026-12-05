# Giới hạn Chạy Nền & Chính sách Tuân thủ Nền tảng iOS (Background Limitations)

- **Ngày:** 01/12/2026
- **Mục tiêu:** Xác định rõ những giới hạn cứng của iOS mà không một API hợp lệ nào có thể vượt qua, đồng thời liệt kê các kỹ thuật bị nghiêm cấm.

---

## 1. Kết luận Cứng về Thực thi Liên tục 24/7 trên iOS

> **Khẳng định kiến trúc:** iOS **không hỗ trợ** ứng dụng phổ thông (non-VoIP, non-navigation, non-audio-player) chạy vòng lặp CPU, duy trì socket game hay thực thi logic liên tục 24/7 khi ứng dụng ở trạng thái nền hoặc khi màn hình thiết bị đã khóa.

Các nguyên nhân cấp hệ điều hành (không phải lỗi cấu hình app):

1. **Suspension mặc định:** Ngay sau khi app rời foreground (`didEnterBackground`), nếu không có background assertion hợp lệ hoặc tác vụ `BGContinuedProcessingTask` có tiến độ hữu hạn, kernel đóng băng toàn bộ thread của app (**0% CPU**).
2. **Cửa sổ `beginBackgroundTask` hữu hạn:** Chỉ cung cấp vài chục giây (~30s) để dọn dẹp/lưu state, sau đó `expirationHandler` buộc app phải kết thúc hoặc bị Watchdog kill.
3. **Ngân sách & Lập lịch `dasd` (Duet Activity Scheduler):** `BGAppRefreshTask` và `BGProcessingTask` hoàn toàn do hệ thống chọn thời điểm (có thể bị hoãn nhiều giờ, chỉ chạy `BGProcessingTask` khi máy rảnh và bị cắt ngay khi người dùng bật máy lại).
4. **Giới hạn của `BGContinuedProcessingTask` (iOS 26+):** Bắt buộc khởi tạo bởi người dùng ở foreground, hiện Live Activity, phải báo cáo `Progress` thực; nếu hệ thống thấy tác vụ chững (`stalled`) hoặc quá nhiệt/thiếu tài nguyên sẽ ép expire.
5. **Chế độ Low Power Mode & Thermal Pressure:** Khi pin yếu hoặc máy nóng (`.serious`/`.critical`), iOS bóp xung nhịp và trì hoãn/bỏ qua gần như toàn bộ hoạt động nền tùy nghi (bao gồm silent push và discretionary transfer).
6. **Jetsam & Force Quit:** Khi thiết bị mở các ứng dụng khác (camera, game nặng), Jetsam có thể thu hồi process đang suspend bất kỳ lúc nào. Nếu người dùng vuốt đóng app (Force Quit), iOS chặn mọi đánh thức nền tự động cho đến lần mở app thủ công tiếp theo.

---

## 2. Các Workaround Bị Cấm Tuyệt Đối trong NSO

Để đảm bảo tính ổn định, tuổi thọ pin, nhiệt độ thiết bị, tuân thủ App Review Guidelines và hành vi hệ điều hành bền vững qua các phiên bản iOS, dự án **tuyệt đối không sử dụng**:

| Kỹ thuật bị cấm | Cơ chế lạm dụng | Hậu quả kỹ thuật & Chính sách |
|---|---|---|
| **Fake Audio** (`AVAudioSession` phát file im lặng) | Giả vờ làm app nghe nhạc để giữ CPU chạy nền | Hao pin nhanh, nóng máy liên tục, xung đột với app nhạc/gọi điện của user, bị Apple từ chối thẳng (Guideline 2.5.4). |
| **Fake Location** (`CLLocationManager` continuous updates) | Giả vờ làm app dẫn đường GPS | Tiêu tốn năng lượng GPS/radio cực lớn, hiện thanh trạng thái xanh lam gây khó chịu, vi phạm Guideline 2.5.4. |
| **Fake VoIP / PushKit** | Dùng `PKPushRegistry` để ép iOS đánh thức process liên tục | Từ iOS 13+, nếu nhận VoIP push mà **không** báo cuộc gọi tới CallKit ngay lập tức, iOS sẽ **kill app** và khóa nhận VoIP push về sau. |
| **Private APIs / Entitlement Abuse** | Gọi SPI không công khai hoặc khai báo entitlement không đúng mục đích | App crash khi cập nhật OS, không qua App Review / không ký được bằng certificate chuẩn. |
| **Background Task Chaining / Fake Progress** | Đệ quy `beginBackgroundTask` hoặc submit liên hoàn `BGTask` / giả vờ tăng `Progress` trong `BGContinuedProcessingTask` | `beginBackgroundTask` lồng nhau không reset được giới hạn tổng từ `didEnterBackground`; scheduler phát hiện stall/abuse sẽ phạt ngân sách chạy nền hoặc kill process. |
| **Jailbreak / Sideloading Bypass** | Đề xuất jailbreak hoặc sideload để tắt cơ chế suspend | Phá vỡ tính bảo mật sandbox, không khả thi cho người dùng phổ thông, không giải quyết được bài toán pin & nhiệt trên phần cứng di động. |

---

## 3. Tác động tới Thiết kế Sản phẩm NSO

Vì iOS không đáp ứng continuous background execution 24/7 cho một runtime dạng worker/game automation:

- **Không tìm workaround để giữ iOS app chạy ngầm 24/7.**
- Mọi tính năng yêu cầu kết nối/treo máy liên tục 24/7 **phải nằm trên macOS runtime** (hoặc server/host luôn chạy), còn ứng dụng iOS đóng vai trò **foreground active client** hoặc **companion app** nhận cảnh báo (APNs alert), xem trạng thái và điều khiển qua API có checkpoint rõ ràng.
