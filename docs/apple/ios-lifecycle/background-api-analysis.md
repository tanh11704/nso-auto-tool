# Phân tích Chi tiết Các API Chạy Nền & Vòng đời iOS (Background API Analysis)

- **Ngày:** 01/12/2026
- **Nguồn đối chiếu:** Tài liệu chính thức Apple Developer (`UIKit`, `BackgroundTasks`, `Foundation/NSURLSession`, `UserNotifications`, `SwiftUI`) và SDK headers trực tiếp từ `iPhoneOS.sdk` (iOS 27.2 / Xcode 27.2).
- **Nguyên tắc:** Không diễn giải bất kỳ Background API nào thành cơ chế duy trì process vô hạn.

---

## 1. Bảng Tóm tắt Đánh giá 8 Cơ chế / API

| API / Cơ chế | Min iOS | Mục đích thiết kế | Khả năng chạy 24/7 khi khóa máy | Mức độ phù hợp với NSO |
|---|---|---|---|---|
| `UIApplication` background task (`beginBackgroundTask`) | iOS 4.0 / 7.0 | Gia hạn ngắn (~30s) để dọn dẹp / lưu state khi rời foreground | **Không** | **Cao** (chỉ để flush checkpoint an toàn khi xuống nền) |
| `BGAppRefreshTask` | iOS 13.0 | Làm mới dữ liệu nhỏ, ngắn (~30s) theo lịch của hệ thống | **Không** | **Thấp–Trung bình** (chỉ để kiểm tra/làm mới trạng thái nhẹ) |
| `BGProcessingTask` | iOS 13.0 | Bảo trì / đồng bộ nặng (vài phút) khi máy rảnh / cắm sạc | **Không** | **Trung bình** (chỉ hợp tác vụ bảo trì khi cắm sạc & rảnh) |
| `BGContinuedProcessingTask` | iOS 26.0 | Hoàn thành tác vụ hữu hạn do user khởi tạo kèm Live Activity | **Không** (hữu hạn, phải báo `Progress`) | **Trung bình–Cao** cho tác vụ xuất/đồng bộ có điểm kết thúc |
| Background `URLSession` | iOS 7.0 | Ủy quyền transfer file/data cho daemon `nsurlsessiond` ngoài app | **Chỉ cho transfer mạng**, không chạy logic app | **Cao** cho tải/gửi gói dữ liệu, cập nhật tài nguyên |
| Push Notifications (`APNs` / Silent Push) | iOS 7.0+ | Alert cho user (priority 10) hoặc wake nhẹ (`content-available: 1`) | **Không** | **Cao cho Alert**, **Thấp cho wake nền** (bị throttle/chặn bởi LPM) |
| State Restoration (`@SceneStorage`, `NSUserActivity`, disk checkpoint) | iOS 13.0 / 14.0+ | Khôi phục UI và tiến trình sau khi suspend/terminate | N/A (cơ chế khôi phục) | **Bắt buộc** (nền tảng của mô hình Checkpoint & Resume) |
| Scene Lifecycle (`UISceneDelegate` / SwiftUI `scenePhase`) | iOS 13.0 / 14.0+ | Tách biệt vòng đời UI scene và app process | N/A (cơ chế điều phối) | **Bắt buộc** (điều phối tạm dừng/lưu/khôi phục theo từng scene) |

---

## 2. Phân tích Chi tiết Từng API (Đủ 10 Tiêu chí)

### 2.1. `UIApplication` Background Task (`beginBackgroundTask(withName:expirationHandler:)`)
- **Minimum iOS version:** iOS 4.0 (`beginBackgroundTaskWithExpirationHandler:`), iOS 7.0 (`beginBackgroundTaskWithName:expirationHandler:`). *(Xác minh trong `UIApplication.h` lines 139–143).*
- **Intended purpose:** Xin thêm một khoảng thời gian ngắn khi app vừa rời foreground để hoàn tất công việc dở dang quan trọng (lưu file checkpoint, đóng kết nối gọn gàng, gửi gói tin cuối).
- **Eligibility:** Mọi iOS app ở foreground hoặc trong khoảnh khắc chuyển sang background; không cần capability/entitlement đặc biệt.
- **Scheduling behavior:** Không xếp lịch trước cho tương lai; được cấp trực tiếp tại thời điểm gọi khi app đang chạy.
- **Execution guarantees:** Không có cam kết thời gian cố định; thực tế iOS thường cấp khoảng **~30 giây** (có thể ít hơn nếu hệ thống thiếu tài nguyên), theo dõi qua `UIApplication.shared.backgroundTimeRemaining`.
- **Expiration conditions:** Hết ngân sách thời gian nền hoặc áp lực hệ thống buộc thu hồi; hệ thống gọi `expirationHandler` ngay trước khi hết hạn.
- **Cancellation:** Phải gọi `UIApplication.shared.endBackgroundTask(_:)` cả khi hoàn thành sớm lẫn bên trong `expirationHandler`. Không gọi sẽ khiến hệ thống **kill process**.
- **Network availability:** Giữ được kết nối mạng thông thường trong cửa sổ ngắn trước khi hết hạn; nhưng nếu kết nối kéo dài hơn ~30s sẽ bị ngắt khi app suspend.
- **Impact on battery:** Thấp nếu dùng đúng mục đích (chỉ vài giây để flush state); cao/gây hại nếu cố giữ tới sát giới hạn 30s mỗi lần chuyển app.
- **Mức độ phù hợp thực tế với NSO:** **Rất phù hợp làm lớp bảo vệ chuyển trạng thái** (flush checkpoint atomic, ngắt socket sạch khi user thoát app/khóa máy), **không phù hợp** để chạy gameplay/automation liên tục.

---

### 2.2. `BGAppRefreshTask` (`BackgroundTasks`)
- **Minimum iOS version:** iOS 13.0. *(Xác minh trong `BGTask.h` line 114, `BGTaskRequest.h` line 41).*
- **Intended purpose:** Đánh thức app ngắn hạn để tải/cập nhật lượng dữ liệu nhỏ giữ nội dung luôn mới.
- **Eligibility:** Bắt buộc bật `UIBackgroundModes` -> `fetch` trong `Info.plist`, khai báo identifier trong `BGTaskSchedulerPermittedIdentifiers`, đăng ký handler trước khi `application(_:didFinishLaunchingWithOptions:)` kết thúc, và người dùng chưa tắt Background App Refresh. Không chạy trên Simulator (trả lỗi `BGTaskSchedulerErrorCodeUnavailable = 1` nếu không simulate qua LLDB).
- **Scheduling behavior:** Submit `BGAppRefreshTaskRequest` (tối đa **1 refresh task** đang chờ tại một thời điểm theo `BGTaskScheduler.h` line 99). `earliestBeginDate` chỉ là mốc *không sớm hơn*, còn thời điểm chạy thực tế do Duet Activity Scheduler (`dasd`) quyết định dựa trên thói quen mở app của user, pin, mạng.
- **Execution guarantees:** **Không đảm bảo** sẽ chạy đúng giờ hay chạy đều đặn. Mỗi lần chạy thường giới hạn ngắn (~30 giây). Nếu user force-quit app hoặc ít dùng app, hệ thống có thể không bao giờ đánh thức.
- **Expiration conditions:** Hết cửa sổ thời gian cấp (~30s) hoặc hệ thống cần tài nguyên; `task.expirationHandler` được gọi (nếu không gán `expirationHandler`, hệ thống tự đánh dấu task fail thay vì cảnh báo).
- **Cancellation:** `BGTaskScheduler.shared.cancel(taskRequestWithIdentifier:)` hoặc `cancelAllTaskRequests()`, hoặc tự động bị hủy nếu user force quit. Bên trong task chạy phải hủy work và gọi `task.setTaskCompleted(success:)`.
- **Network availability:** Có mạng khi được đánh thức (thường chọn lúc có kết nối tốt).
- **Impact on battery:** Rất thấp do `dasd` gộp lịch đánh thức (coalescing) và tôn trọng Low Power Mode.
- **Mức độ phù hợp thực tế với NSO:** **Phù hợp hạn chế** cho việc đồng bộ trạng thái nhẹ hoặc kiểm tra trạng thái từ companion/server (nếu có) ở tần suất thưa, **hoàn toàn không dùng được** cho vòng lặp real-time hay polling mỗi phút.

---

### 2.3. `BGProcessingTask` (`BackgroundTasks`)
- **Minimum iOS version:** iOS 13.0. *(Xác minh trong `BGTask.h` line 85, `BGTaskRequest.h` line 60).*
- **Intended purpose:** Tác vụ xử lý dài (có thể vài phút) có thể trì hoãn được: bảo trì database, nén log, đồng bộ dữ liệu lớn, chạy tác vụ ML offline.
- **Eligibility:** Cần `UIBackgroundModes` -> `processing` và `BGTaskSchedulerPermittedIdentifiers`; tối đa **10 processing tasks** đang chờ (`BGTaskScheduler.h` line 99). Hệ thống cố gắng thực thi trong vòng 2 ngày miễn là user có dùng app trong tuần qua (`BGTaskRequest.h` line 58).
- **Scheduling behavior:** `BGProcessingTaskRequest` hỗ trợ `requiresNetworkConnectivity` (mặc định `NO`) và `requiresExternalPower` (mặc định `NO`). Khi `requiresExternalPower = YES`, tính năng CPU Monitor được tắt cho task này (`BGTaskRequest.h` line 80). Tuy nhiên ngay cả khi `requiresExternalPower = NO`, hệ thống vẫn có thể không chạy khi đang dùng pin.
- **Execution guarantees:** **Chỉ chạy khi thiết bị ở trạng thái rảnh (idle)** (thường ban đêm khi cắm sạc + khóa màn hình). Theo `BGTask.h` lines 82–83: **Hệ thống lập tức chấm dứt mọi `BGProcessingTask` đang chạy ngay khi người dùng bắt đầu sử dụng lại thiết bị.**
- **Expiration conditions:** Người dùng mở máy/dùng thiết bị, hết ngân sách thời gian (vài phút), quá nhiệt, rút sạc (nếu yêu cầu nguồn ngoài), hoặc hết pin.
- **Cancellation:** `cancel(taskRequestWithIdentifier:)`, `cancelAllTaskRequests()`, hoặc hệ thống hủy qua `expirationHandler` -> bắt buộc dừng và gọi `setTaskCompleted(success:)`.
- **Network availability:** Chỉ đảm bảo có mạng khi `requiresNetworkConnectivity = YES`; nếu `NO`, app có thể không có quyền truy cập mạng (`BGTaskRequest.h` line 72).
- **Impact on battery:** Tối ưu cao cho pin (đặc biệt khi bật `requiresExternalPower = YES`) vì chỉ chạy khi máy rảnh/sạc.
- **Mức độ phù hợp thực tế với NSO:** **Phù hợp** cho các tác vụ bảo trì định kỳ (dọn log PoC, nén/đồng bộ checkpoint, phân tích dữ liệu offline khi cắm sạc), **không phù hợp** cho bất kỳ tác vụ tương tác hoặc chạy liên tục theo giờ người dùng mong muốn.

---

### 2.4. `BGContinuedProcessingTask` (`BackgroundTasks`)
- **Minimum iOS version:** iOS 26.0 (chỉ iOS/iPadOS; unavailable trên macOS, tvOS, visionOS, watchOS, Mac Catalyst). *(Xác minh trong `BGTask.h` line 127, `BGTaskRequest.h` line 136).*
- **Intended purpose:** Cho phép một tác vụ **do người dùng trực tiếp khởi tạo ở foreground** (như export video, chuyển đổi tệp, đồng bộ lô lớn có điểm kết thúc rõ ràng) tiếp tục chạy an toàn sau khi người dùng chuyển sang app khác hoặc xuống nền.
- **Eligibility:** Phải khởi tạo từ app đang foreground (`earliestBeginDate` bị bỏ qua và thay bằng `Date.now`). Identifier trong `Info.plist` dùng wildcard dạng `<BundleID>.<Context>.*`. Phải hiển thị UI tiến trình cho user (`title`, `subtitle`, Live Activity) và **bắt buộc** báo cáo tiến độ qua `Progress` (`NSProgressReporting`). Nếu cần GPU nền mới phải xin entitlement `com.apple.developer.background-tasks.continued-processing.gpu`.
- **Scheduling behavior:** `BGContinuedProcessingTaskRequest` có 2 `SubmissionStrategy`:
  - `.queue` (mặc định): xếp hàng nếu hệ thống bận, nhưng **bị hủy nếu user vuốt đóng app khỏi App Switcher**.
  - `.fail`: trả lỗi ngay `BGTaskSchedulerErrorCodeImmediateRunIneligible (4)` nếu hệ thống đang quá tải hoặc hết slot.
- **Execution guarantees:** Không phải công cụ chạy vô hạn! `BGTask.h` lines 124–126 nêu rõ: tác vụ **phải** cập nhật `Progress` liên tục; **nếu hệ thống phát hiện tác vụ bị chững (stalled) hoặc điều kiện nhiệt/tài nguyên thay đổi, scheduler sẽ cưỡng chế expire tác vụ để bảo vệ tài nguyên.**
- **Expiration conditions:** Tác vụ không cập nhật tiến độ thực sự (`stalled`), áp lực nhiệt/tài nguyên hệ thống, người dùng hủy từ UI/Live Activity hoặc force quit.
- **Cancellation:** Người dùng có thể dừng từ Live Activity hoặc app gọi hủy, `expirationHandler` kích hoạt -> dừng ngay và gọi `setTaskCompleted(success: false)`.
- **Network availability:** Cho phép background CPU và mạng mặc định (`BGContinuedProcessingTaskRequestResourcesDefault`), trừ khi hệ thống cắt do hết hạn/áp lực.
- **Impact on battery:** Trung bình–Cao nếu chạy lâu vì có CPU/GPU thực; do đó chỉ nên dùng cho phiên làm việc hữu hạn do user kích hoạt, tôn trọng thermal state.
- **Mức độ phù hợp thực tế với NSO:** **Khá phù hợp** nếu NSO có các phiên xử lý/đồng bộ **hữu hạn, do user bấm chạy** và có thanh tiến độ thực sự (ví dụ: batch sync, build asset cache, export report). **Không dùng được** để giả lập daemon chạy nền 24/7 (vi phạm bản chất API và sẽ bị scheduler coi là stalled/expired).

---

### 2.5. Background `URLSession` (`URLSessionConfiguration.background(withIdentifier:)`)
- **Minimum iOS version:** iOS 7.0.
- **Intended purpose:** Tải lên/tải xuống tệp dữ liệu lớn ở ngoài process của app bằng cách bàn giao transfer cho daemon hệ thống (`nsurlsessiond`).
- **Eligibility:** Mọi iOS app; cần implement `URLSessionDownloadDelegate` / `URLSessionTaskDelegate` và `application(_:handleEventsForBackgroundURLSession:completionHandler:)`. Nếu app chạy với URL local (`http://127.0.0.1:...`) trong PoC cần `NSAllowsLocalNetworking` trong ATS.
- **Scheduling behavior:**
  - Nếu tạo task khi app ở **foreground**: hệ thống tôn trọng `isDiscretionary` bạn đặt.
  - Nếu tạo task khi app đang ở **background**: hệ thống tự động ép `isDiscretionary = true`.
  - Khi `isDiscretionary = true`, hệ thống trì hoãn transfer tới khi có Wi-Fi / nguồn sạc / điều kiện tối ưu.
- **Execution guarantees:** Transfer **tiếp tục chạy ngay cả khi app bị suspended hoặc bị hệ thống terminate**; khi hoàn thành, iOS đánh thức app ở background để giao kết quả và gọi `completionHandler()`.
- **Expiration conditions:** Timeout hệ thống (`timeoutIntervalForResource`, mặc định 7 ngày), lỗi mạng không khôi phục được, hoặc thiếu dung lượng đĩa.
- **Cancellation:** Gọi `downloadTask.cancel(byProducingResumeData:)` để lấy `resumeData` (khi server hỗ trợ `Accept-Ranges` / `ETag`) nhằm resume về sau. Nếu **user force-quit app**, toàn bộ background transfers bị hủy ngay lập tức.
- **Network availability:** Rất cao cho HTTP/HTTPS transfer (tự động đợi mạng qua `waitsForConnectivity`, chịu được rớt mạng tạm thời). Không hỗ trợ WebSocket/raw TCP game protocol dài hạn ở nền.
- **Impact on battery:** Rất tốt (đặc biệt với `isDiscretionary = true`) vì `nsurlsessiond` gom sóng radio và transfer theo batch cấp hệ thống.
- **Mức độ phù hợp thực tế với NSO:** **Rất phù hợp** cho đồng bộ dữ liệu, tải/gửi gói tài nguyên, gửi log/telemetry hoặc nhận snapshot trạng thái định kỳ dưới dạng HTTP payload; **không dùng để chạy game logic**.

---

### 2.6. Push Notifications (`APNs` Alert & Silent Push `content-available: 1`)
- **Minimum iOS version:** iOS 7.0 (`content-available`), iOS 13+ (`apns-push-type` header bắt buộc).
- **Intended purpose:**
  - **Visible Alert (`apns-push-type: alert`, priority 10):** Thông báo trực tiếp cho người dùng (ví dụ: cảnh báo macOS worker gặp lỗi, cần người dùng mở app).
  - **Silent Background Push (`apns-push-type: background`, priority 5, `content-available: 1`):** Đánh thức app ngắn ở background để tải dữ liệu nhỏ.
- **Eligibility:** Cần Apple Developer Push Notification capability + APNs certificate/key + device token; silent push đòi hỏi `UIBackgroundModes` -> `remote-notification` và user không tắt Background App Refresh.
- **Scheduling behavior:** Với silent push, `dasd` áp dụng ngân sách năng lượng động: Apple khuyến nghị **không quá 2–3 silent pushes/giờ**; vượt ngưỡng sẽ bị throttle, gom nhóm hoặc drop.
- **Execution guarantees:**
  - **Alert push:** Độ tin cậy giao tới màn hình người dùng rất cao (kể cả trong Low Power Mode), nhưng **không tự chạy code app nếu user không chạm vào thông báo** (trừ Notification Service Extension ngắn chỉ để sửa nội dung thông báo).
  - **Silent push:** **Best-effort, không có đảm bảo giao.** Bị hoãn/bỏ qua trong **Low Power Mode**, khi hết ngân sách pin ngày, khi tắt Background App Refresh, hoặc sau khi user **force-quit** app. *(Lưu ý: giới hạn tốc độ bị tắt khi debug qua Xcode, nên dễ gây ảo giác tin cậy nếu không test ngoài Xcode).*
- **Expiration conditions:** Cửa sổ chạy từ silent push tối đa ~30 giây và phải gọi `completionHandler(.newData / .noData / .failed)`.
- **Cancellation:** APNs expiration (`apns-expiration`) hoặc hệ thống hủy wake do quá tải/LPM.
- **Network availability:** Cần mạng cho kết nối APNs persistent của iOS; khi đánh thức app có mạng ngắn để fetch.
- **Impact on battery:** Alert push tốn rất ít pin; lạm dụng silent push gây hao pin và bị hệ thống hạ điểm uy tín (budget penalty).
- **Mức độ phù hợp thực tế với NSO:** **Visible Alert Push rất phù hợp** trong mô hình Companion (báo trạng thái/sự cố từ macOS runtime cho người dùng). **Silent Push không đủ tin cậy** để điều phối runtime thời gian thực.

---

### 2.7. State Restoration (`@SceneStorage`, `NSUserActivity`, Disk Checkpoint)
- **Minimum iOS version:** `NSUserActivity` scene restoration (iOS 13.0), SwiftUI `@SceneStorage` (iOS 14.0).
- **Intended purpose:** Bảo toàn ngữ cảnh giao diện (tab đang chọn, input dở dang, màn hình chi tiết) và trạng thái nghiệp vụ (checkpoint trên đĩa) để khi hệ thống terminate app trong nền, lần mở lại trông liền mạch như chưa từng bị đóng.
- **Eligibility:** Tích hợp sẵn trong UIKit/SwiftUI; với `@SceneStorage` và `NSUserActivity` không cần capability đặc biệt.
- **Scheduling behavior:** UIKit/SwiftUI tự snapshot `NSUserActivity` / `@SceneStorage` khi scene chuyển sang background. Checkpoint đĩa cần app chủ động ghi atomic tại mỗi step và khi nhận `willResignActive` / `didEnterBackground` / `expirationHandler`.
- **Execution guarantees:**
  - Nếu hệ thống **Jetsam terminate** hoặc suspend lâu rồi kill: `@SceneStorage`, `NSUserActivity` và file checkpoint đĩa **được giữ lại** để khôi phục ở lần mở tiếp theo.
  - Nếu người dùng **Force Quit** (vuốt đóng app): hệ thống **xóa** trạng thái UI restoration cấp hệ thống (`@SceneStorage` / scene snapshot) theo hành vi chuẩn iOS, nhưng **file checkpoint atomic trong `Application Support` / `Documents` vẫn còn** để app đọc lại và đề nghị Resume!
- **Expiration conditions / Cancellation / Network / Battery:** Không tiêu tốn mạng; chi phí I/O rất nhỏ nếu ghi JSON atomic theo từng step/checkpoint hợp lý (tránh ghi disk từng millisecond).
- **Mức độ phù hợp thực tế với NSO:** **Cực kỳ quan trọng & Bắt buộc** cho mọi mô hình iOS app bền vững.

---

### 2.8. Scene Lifecycle (`UISceneDelegate` & SwiftUI `ScenePhase`)
- **Minimum iOS version:** iOS 13.0 (`UISceneDelegate`), iOS 14.0 (`@Environment(\.scenePhase)`).
- **Intended purpose:** Tách vòng đời cấp process (`UIApplicationDelegate`: launch, background URLSession wake, terminate) khỏi vòng đời từng cửa sổ/UI (`UISceneDelegate` / `scenePhase`: `.active`, `.inactive`, `.background`).
- **Eligibility:** Chuẩn mặc định của iOS 13+ và SwiftUI App lifecycle.
- **Scheduling & Execution guarantees:** Phản ánh chính xác trạng thái hiển thị thực tế của UI scene; `scenePhase` chuyển `.active -> .inactive -> .background` ngay khi khóa máy, chuyển app hoặc về Home Screen.
- **Expiration / Cancellation / Network / Battery:** Không trực tiếp chạy nền, nhưng là **bộ điều phối sự kiện trung tâm** để pause animation, dừng polling UI, flush checkpoint và kích hoạt `beginBackgroundTask` đúng lúc khi xuống nền.
- **Mức độ phù hợp thực tế với NSO:** **Bắt buộc** trong kiến trúc iOS native.
