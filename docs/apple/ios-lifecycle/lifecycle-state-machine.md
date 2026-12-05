# State Machine Vòng đời Ứng dụng iOS (Lifecycle State Machine)

- **Ngày:** 01/12/2026
- **Phạm vi:** Mô hình chuyển trạng thái cấp Process (`UIApplication`) và cấp Scene (`UIScene` / SwiftUI `ScenePhase`), tích hợp cơ chế Checkpoint Persistence và State Restoration cho NSO.

---

## 1. Sơ đồ State Machine Tổng quát

```mermaid
stateDiagram-v2
    [*] --> NotRunning: Cold Launch / Sau Terminate

    NotRunning --> Launching: User mở app / System wake (BGTask / BGURLSession)
    Launching --> Inactive: didFinishLaunching -> Scene kết nối
    Launching --> Background: System wake không có UI (BGTask / URLSession)

    Inactive --> Active: sceneDidBecomeActive / scenePhase=.active
    Active --> Inactive: willResignActive (Lock screen / App switcher / Call)

    Inactive --> Active: User hủy chuyển app / mở khóa nhanh
    Inactive --> Background: didEnterBackground / scenePhase=.background

    Background --> Inactive: willEnterForeground (User quay lại kịp)
    Background --> BackgroundExtending: beginBackgroundTask (~30s) hoặc BGContinuedProcessingTask
    BackgroundExtending --> Background: Hoàn thành task / expirationHandler
    Background --> Suspended: Hết background assertions (0% CPU)

    Suspended --> Background: System wake hợp lệ (BGURLSession completion)
    Suspended --> Inactive: willEnterForeground (Warm resume từ RAM)
    Suspended --> Terminated: Jetsam thu hồi RAM / User Force Quit

    Background --> Terminated: Watchdog kill (quá hạn expiration) / Jetsam / Force Quit
    Active --> Terminated: Crash / Force Quit / Device Reboot

    Terminated --> NotRunning: Chờ lần mở lại tiếp theo
```

---

## 2. Bảng Quy tắc Chuyển Trạng thái & Hành động Bắt buộc

| Transition | Trigger Hệ thống | Tín hiệu Code nhận được | Hành động bắt buộc trong `NSOLifecyclePoC` |
|---|---|---|---|
| `NotRunning -> Launching -> Active` | Người dùng chạm icon app | `didFinishLaunchingWithOptions`, `scenePhase = .active`, `didBecomeActiveNotification` | Đăng ký `BGTaskScheduler` trước khi `didFinishLaunching` kết thúc; đọc `thermalState` trước khi observe notification; kiểm tra `active_checkpoint.json` + `@SceneStorage` để đề nghị khôi phục. |
| `Active -> Inactive` | Nhấn nút khóa máy, mở Control Center, vuốt App Switcher | `willResignActiveNotification`, `scenePhase = .inactive` | Giảm tốc độ UI timer, chuẩn bị trạng thái an toàn cho workload. |
| `Inactive -> Background` | Về Home Screen, chuyển app khác, màn hình khóa hoàn toàn | `didEnterBackgroundNotification`, `scenePhase = .background`, `protectedDataWillBecomeUnavailable` (nếu khóa có passcode) | **Flush checkpoint atomic ngay lập tức** (`active_checkpoint.json`); tùy cấu hình có thể gọi `beginBackgroundTask(withName:expirationHandler:)` để hoàn tất tác vụ dở dang ngắn hạn hoặc tạm dừng ngay (`pauseOnBackground`). |
| `Background -> Suspended` | Hết cửa sổ `beginBackgroundTask` (~30s) hoặc không giữ assertion hợp lệ | **Không có callback khi vào Suspended** (process bị kernel đóng băng) | Trước khi bị đóng băng, mọi timer/task không còn được cấp CPU. Khi tỉnh lại ở lần sau, `ClockService` so sánh `ContinuousClock` giữa 2 tick để ghi nhận `SuspensionGap`. |
| `Background -> Expiration` | Thời gian `beginBackgroundTask` hoặc `BGTask` sắp cạn | `expirationHandler()` | Hủy Swift `Task` ngay, ghi checkpoint với status `.expired`, gọi `endBackgroundTask(_:)` hoặc `setTaskCompleted(success: false)` ngay lập tức để tránh Watchdog kill. |
| `Suspended / Background -> Active` | Người dùng mở lại app khi process còn trong RAM | `willEnterForegroundNotification`, `didBecomeActiveNotification`, `scenePhase = .active` | Đọc `ContinuousClock` phát hiện `SuspensionGap` (nếu run đang mở), đóng `UIBackgroundTaskIdentifier` nếu chưa hết hạn, tiếp tục workload từ `completedUnits` hiện tại. |
| `Any -> Terminated (Jetsam / System)` | Thiếu RAM khi app ở nền | Thường **không** gọi `willTerminateNotification` | Checkpoint atomic đã lưu ở bước `didEnterBackground` / mỗi step vẫn còn nguyên trên đĩa; `@SceneStorage` và `NSUserActivity` được iOS giữ lại. |
| `Any -> Terminated (Force Quit)` | Người dùng vuốt tắt app trong App Switcher | `willTerminateNotification` (có thể gọi khi app đang active/background trước khi kill; không gọi nếu đang suspended) | Dừng các BG task; iOS xóa snapshot `@SceneStorage` và hủy `URLSession` background transfers, **nhưng checkpoint file trên `Application Support` vẫn còn** để lần mở lại có thể Resume. |

---

## 3. Cơ chế Phát hiện Suspension (Không phụ thuộc Log Im lặng)

Trong hệ thống nhúng/iOS, khi process chuyển sang `Suspended`, không có thread nào chạy để ghi log `"I am suspended"`. Do đó `NSOLifecyclePoC` tách biệt 3 đồng hồ:

1. **Wall-clock (`Date`)**: Thời gian thực theo đồng hồ hệ thống.
2. **Monotonic continuous (`ContinuousClock`)**: Đo khoảng thời gian trôi qua liên tục kể cả khi thiết bị sleep.
3. **Actual Executed Time**: Chỉ cộng dồn thời gian thực sự hoàn tất từng unit trong loop user-space.

Khi `currentMonotonic - previousMonotonic > max(2.0, expectedStepSeconds + 1.5)`, hệ thống ghi nhận sự kiện `SuspensionGap` với thời lượng suy luận bị treo `inferredSuspendedSeconds`. Cách này chứng minh khách quan thời gian process **không thực thi**, tránh ngộ nhận từ log im lặng.
