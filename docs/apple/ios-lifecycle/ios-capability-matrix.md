# Ma trận Khả năng & Trạng thái Nền tảng iOS (iOS Capability Matrix)

- **Ngày:** 01/12/2026
- **Phạm vi:** Phân tích cơ chế vòng đời và giới hạn hệ điều hành iOS đối với ứng dụng native (tham chiếu tài liệu Apple Developer hiện hành và iOS 27.2 SDK headers trong Xcode 27.2).
- **Nguyên tắc:** Không giả định ứng dụng có thể chạy liên tục 24/7 khi khóa màn hình; không phụ thuộc kết quả macOS PoC hay Java portability PoC.

---

## 1. Bảng Ma trận Trạng thái & Sự kiện Hệ thống

| Trạng thái / Sự kiện | Code có được thực thi? | CPU / GPU / Timer | Mạng (Network) | Cơ chế chuyển tiếp / Trigger chính | Rủi ro & Giới hạn đối với NSO |
|---|---|---|---|---|---|
| **Foreground execution (Active)** | **Có** (ưu tiên cao nhất) | Toàn quyền CPU/GPU/RunLoop/Swift Concurrency (chịu giới hạn thermal throttling nếu máy quá nóng) | Có (Foreground URLSession, WebSocket, TCP/HTTP bình thường) | `scenePhase == .active`, `UIApplication.didBecomeActiveNotification` | Chỉ duy trì khi người dùng đang mở app trên màn hình và thiết bị chưa khóa. |
| **Inactive state** | **Có** (ngắn hạn, đang chuyển pha) | Chạy nhưng không nhận touch events; cần giảm tải đồ họa/loop | Có | `scenePhase == .inactive`, `UIApplication.willResignActiveNotification` (Control Center, Notification Center, cuộc gọi đến, app switcher) | Tín hiệu bắt buộc để chuẩn bị flush checkpoint vì app có thể sắp xuống `background`. |
| **Background state** | **Có giới hạn nghiêm ngặt** | Chỉ chạy trong cửa sổ hữu hạn (ví dụ `beginBackgroundTask` ~30s) hoặc trong ngân sách do `BGTaskScheduler` / background mode hợp lệ cấp | Có điều kiện (tùy API; background `URLSession` do `nsurlsessiond` đảm nhiệm) | `scenePhase == .background`, `UIApplication.didEnterBackgroundNotification` | Không phải chế độ chạy vô hạn; nếu giữ tài nguyên/không kết thúc task đúng hạn, Watchdog sẽ kill process. |
| **Suspended state** | **Không (0% CPU)** | **Đóng băng hoàn toàn** toàn bộ threads, `Task`, `Timer`, RunLoop; process chỉ nằm trong RAM | Ngắt kết nối TCP/socket chủ động; kernel có thể thu hồi socket | Hệ thống chuyển app từ Background sang Suspended ngay khi hết background task hoặc không còn assertion hợp lệ | Sự im lặng của log trong lúc suspended không có nghĩa là app vẫn đang chạy; đồng hồ tường (`Date`) và `ContinuousClock` vẫn nhảy khi app tỉnh lại. |
| **Terminated state** | **Không (Process không tồn tại)** | Process bị loại khỏi RAM | Không (ngoại trừ Background `URLSession` đang do daemon hệ thống giữ trước khi user force quit) | Jetsam (RAM), Watchdog (treo/không kết thúc background task), hoặc user Force Quit | Mọi state chỉ lưu trên RAM bị mất; chỉ khôi phục được qua checkpoint đĩa + state restoration. |
| **Screen lock (Khóa màn hình)** | **Không cho vòng lặp liên tục** | App đang foreground lập tức chuyển `inactive` -> `background` -> `suspended` sau vài giây nếu không có background task hữu hạn | Bị ngắt với process app; data protection (`NSFileProtectionComplete`) khóa file nhạy cảm | `protectedDataDidBecomeUnavailableNotification`, `willResignActive` -> `didEnterBackground` | **Không thể chạy loop game/automation 24/7 khi khóa màn hình.** Protected data bị khóa khi device có passcode. |
| **App switching (Chuyển app)** | **Ngắn hạn rồi Suspended** | Chuyển qua `inactive` -> `background`; chỉ chạy tiếp trong cửa sổ `beginBackgroundTask` (~30s) hoặc `BGContinuedProcessingTask` (iOS 26+) | Tương tự Background state | App Switcher / mở app khác | Nếu người dùng không quay lại, app bị suspend và có thể bị Jetsam purge để nhường RAM cho app mới. |
| **Force quit (Vuốt đóng app)** | **Không — Vô hiệu hóa đánh thức tự động** | Process bị kill ngay (`SIGKILL`) | **Hủy** các Background `URLSession` đang chạy, chặn `BGAppRefreshTask`/`BGProcessingTask` và silent push (`content-available: 1`) | Người dùng vuốt đóng trong App Switcher | **Trạng thái cứng nhất:** Hệ điều hành tôn trọng ý định dừng hẳn của người dùng; chỉ chạy lại khi người dùng mở app thủ công. |
| **Memory pressure (Áp lực RAM)** | Bị ép giải phóng hoặc bị kill | Không có disk swap truyền thống trên iOS cho app heap; **Jetsam** đánh giá priority band | Không trực tiếp, nhưng process bị kill nếu vượt footprint | `didReceiveMemoryWarningNotification`, `DispatchSource.makeMemoryPressureSource` (`.warning`, `.critical`) | Process ở `background` / `suspended` là đối tượng đầu tiên bị Jetsam thu hồi bộ nhớ khi mở app nặng (camera, game 3D). |
| **Low Power Mode (Chế độ nguồn điện thấp)** | Foreground chạy nhưng bị bóp hiệu năng | CPU/GPU giảm xung; iOS tạm dừng hoặc trì hoãn mạnh các tác vụ nền tùy nghi (`discretionary`) | `URLSession` discretionary và silent push bị trì hoãn hoặc bỏ qua | `ProcessInfo.processInfo.isLowPowerModeEnabled`, `NSProcessInfoPowerStateDidChange` | Mọi tác vụ nền không thiết yếu (sync, `BGAppRefreshTask`, silent push) gần như bị hoãn vô thời hạn cho tới khi tắt LPM hoặc cắm sạc. |
| **Thermal pressure (Áp lực nhiệt)** | Bị throttle dần ở mức hệ thống | OS hạ xung CPU/GPU khi đạt `.serious` / `.critical` để tránh quá nhiệt phần cứng | Khuyến nghị giảm tần suất request ở `.fair`/`.serious`, ngừng ở `.critical` | `ProcessInfo.processInfo.thermalState` (`.nominal`, `.fair`, `.serious`, `.critical`), `thermalStateDidChangeNotification` | **Rất quan trọng với mục tiêu NSO (ít pin, mát máy):** Bắt buộc đọc `thermalState` trước khi đăng ký notification (theo `NSProcessInfo.h`) và hạ tải ngay ở mức `.serious`/`.critical`. |
| **Background execution expiration** | Cảnh báo ngắn trước khi bị suspend/kill | Cần hủy Swift `Task`/work ngay và gọi `endBackgroundTask(_:)` hoặc `setTaskCompleted(success: false)` | Hủy request dở dang hoặc chuyển sang resume data | `expirationHandler` của `UIApplication` hoặc `BGTask` | Không xử lý `expirationHandler` hoặc không gọi hàm kết thúc đúng hạn dẫn đến hệ thống **kill process** và đánh phạt lịch chạy nền về sau. |
| **Device reboot (Khởi động lại máy)** | **Không tự chạy app sau boot** | Process chưa chạy; vùng nhớ trước đó mất hoàn toàn | Trước First Unlock (`BFU`), file có protection cao chưa đọc được | Thiết bị reboot và ở trạng thái Before First Unlock | Cần chọn `FileProtectionType` phù hợp cho checkpoint nếu có nhu cầu đọc trong tác vụ hệ thống sau unlock, và người dùng cần mở lại app sau reboot (ngoại trừ các trường hợp system wake rất hạn chế sau khi đã unlock). |

---

## 2. Phân tích Chi tiết Các Yếu tố Cốt lõi

### 2.1. Thực thi Foreground vs. Chuyển sang Background & Screen Lock
- Trên iOS, **Foreground Active** là trạng thái duy nhất cho phép một ứng dụng sử dụng CPU/GPU/mạng liên tục không bị Watchdog cắt ngang (chỉ bị giới hạn bởi thermal throttling và memory footprint).
- Ngay khi người dùng nhấn nút nguồn để **khóa màn hình** hoặc vuốt về Home Screen / chuyển app:
  1. Hệ thống gửi `willResignActive` (`scenePhase = .inactive`).
  2. Ngay sau đó gửi `didEnterBackground` (`scenePhase = .background`).
  3. Nếu app không giữ một `UIBackgroundTaskIdentifier` hợp lệ hoặc không có tác vụ được hệ thống cấp phép (`BGContinuedProcessingTask` trên iOS 26+), iOS chuyển process sang **Suspended** trong khoảng vài giây.
  4. Khi khóa màn hình có mật khẩu/Face ID, `UIApplication.protectedDataDidBecomeUnavailableNotification` được phát và các tệp dùng mức bảo vệ hoàn toàn bị khóa truy cập cho đến khi mở khóa.

### 2.2. Suspended State và Sai lầm "Log Im lặng = Đang Chạy"
- Khi một process iOS ở trạng thái **Suspended**, kernel ngừng cấp CPU cycles cho mọi thread của process đó. Process vẫn còn trang nhớ trong RAM (nên nếu quay lại nhanh trước khi Jetsam thu hồi, app không cần cold launch).
- Vì mọi thread đều dừng, **không có dòng log nào được ghi thêm** trong suốt thời gian suspended. Do đó, trong kiểm thử, không bao giờ được suy luận từ "không có log lỗi" rằng tác vụ vẫn đang chạy.
- Cách đo chuẩn xác là đối chiếu 3 đại lượng sau khi process thức dậy:
  1. **Wall-clock elapsed (`Date`)**: Tiếp tục trôi qua suốt thời gian app bị suspend và máy ngủ.
  2. **Monotonic continuous clock (`ContinuousClock`)**: Tiến liên tục qua trạng thái sleep; hiệu `Δmonotonic - expectedStepDuration` vạch rõ chính xác khoảng thời gian process bị đóng băng (`SuspensionGap`).
  3. **Actual executed time**: Chỉ tích luỹ trong từng bước thực thi thật ở user-space; luôn nhỏ hơn hoặc xấp xỉ hằng số khi app bị suspend.

### 2.3. Termination: Jetsam, Watchdog và Force Quit
- **Jetsam:** iOS không sử dụng swap file truyền thống cho heap của app. Khi RAM hệ thống thiếu, Jetsam thu hồi process theo thứ tự ưu tiên (Suspended -> Background -> Foreground vượt giới hạn). App bị kill âm thầm mà `applicationWillTerminate` thường **không kịp được gọi**.
- **Watchdog:** Nếu app không trả về kịp từ `didFinishLaunching`, `didEnterBackground`, hoặc quên gọi `endBackgroundTask(_:)` / `setTaskCompleted(success:)` khi `expirationHandler` kích hoạt, Watchdog giết process với mã lỗi cụ thể (ví dụ `0x8badf00d`).
- **Force Quit:** Khi người dùng vuốt đóng app từ App Switcher, iOS coi đó là tín hiệu dừng tuyệt đối: process bị kết thúc, Background `URLSession` bị hủy, `BGTaskScheduler` và silent push bị chặn đánh thức cho tới khi người dùng mở lại app.

### 2.4. Thermal Pressure & Low Power Mode — Khía cạnh Sống còn cho Pin & Nhiệt độ
- Trong `Foundation/NSProcessInfo.h` (iOS 11+), Apple nhấn mạnh:
  - Phải truy cập thuộc tính `ProcessInfo.processInfo.thermalState` **trước** khi đăng ký `NSProcessInfoThermalStateDidChangeNotification` để nhận được thông báo thay đổi.
  - Ở `.fair`: giảm hoặc hoãn việc nền; ở `.serious`: giảm CPU/GPU/framerate/network; ở `.critical`: dừng toàn bộ tải nặng để hạ nhiệt.
- Trong Low Power Mode (`isLowPowerModeEnabled`, iOS 9+), hệ thống tự giảm xung CPU/GPU và trì hoãn/bỏ qua tác vụ nền tùy nghi (`dasd`). Mọi kiến trúc NSO hướng đến tiết kiệm pin và mát máy phải **chủ động tôn trọng** hai tín hiệu này thay vì cố chạy đua với hệ điều hành.
