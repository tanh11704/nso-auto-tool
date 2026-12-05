# Kế hoạch Kiểm thử Thiết bị & Simulator (Device & Simulator Test Plan)

- **Ngày:** 01/12/2026
- **Ứng dụng PoC:** [NSOLifecyclePoC](file:///Users/tanh11704/Desktop/NSO/poc/apple/ios-lifecycle/README.md)
- **Môi trường phát hiện tại thời điểm lập kế hoạch:**
  - **Host:** macOS 26.6.2 (`arm64`), Xcode 27.2 (`27B52`), iOS SDK 27.2.
  - **Simulator khả dụng:** `iPhone 18 Pro` (`1508CB77-A39F-4230-A9F0-9A60F1FD8843`, iOS 27.2).
  - **Thiết bị thật phát hiện qua `devicectl`:** `anh` — iPhone 13 (`iPhone14,5`, iOS `26.3.1 (a)`, UDID `00008110-0019059926EB801E`, trạng thái `available (paired)`, Developer Mode `Enabled`). **Lưu ý:** Keychain hiện có `0 valid identities found` (chưa có signing identity) và Developer Disk Image chưa mount; đồng thời theo chính sách an toàn, **không tự ý cài đặt hoặc chạy benchmark dài trên thiết bị của người dùng khi chưa được phê duyệt & cấp signing**.

---

## 1. Phân biệt Môi trường Simulator vs. Physical iPhone

| Tiêu chí | iOS Simulator (`iPhone 18 Pro`, iOS 27.2) | Physical iPhone (`iPhone 13`, iOS 26.3.1+) |
|---|---|---|
| **CPU / Thermal Pressure** | Dùng CPU/tản nhiệt máy Mac; `thermalState` thường giữ `.nominal` (trừ khi simulate trong Xcode). | Phản ánh nhiệt độ phần cứng SoC thực; tự throttle ở `.serious`/`.critical`. |
| **Low Power Mode** | Không có toggle Low Power Mode hệ thống thực như iPhone pin thật. | Có Low Power Mode thật (`isLowPowerModeEnabled`); kiểm chứng trực tiếp tác động lên `dasd` và `BGTask`. |
| **Background Suspension** | Có vòng đời `active -> inactive -> background`, nhưng Simulator chạy trên macOS kernel nên hành vi sleep sâu/Jetsam/Watchdog **nhẹ hơn hoặc khác** thiết bị thật. | Kernel XNU + Jetsam + Watchdog + `dasd` thật; app bị đóng băng hoàn toàn sau ~30s hoặc ngay sau khi hết assertion. |
| **BGTaskScheduler (`BGAppRefreshTask`, `BGProcessingTask`)** | API `BGTaskScheduler.shared.submit` trả về `BGTaskSchedulerErrorCodeUnavailable` (`code=1`) trên Simulator (đúng như ghi chú trong `BGTaskScheduler.h`). Chỉ kiểm thử handler qua LLDB debug trigger. | Chạy scheduler `dasd` thật (khi gắn debugger có thể dùng `_simulateLaunchForTaskWithIdentifier:`, và chạy thật không gắn Xcode để đo ngân sách pin). |
| **Background `URLSession` + Local Fixture** | Chạy được với `http://127.0.0.1:<port>` (`NSAllowsLocalNetworking = YES`). | Cần bind fixture server vào LAN IP hoặc tunnel USB và kiểm chứng với Wi-Fi/Cellular thực. |
| **Screen Lock / Protected Data** | Mô phỏng khóa màn hình hạn chế hơn phần cứng Secure Enclave thật. | Secure Enclave khóa `NSFileProtectionComplete` thực sự (`protectedDataWillBecomeUnavailableNotification`). |

---

## 2. Ma trận 12 Kịch bản Kiểm thử (Test Matrix)

| ID | Kịch bản | Mục tiêu đo lường | Môi trường mục tiêu | Cách kích hoạt & Điểm hoàn thành |
|---|---|---|---|---|
| **T01** | **App mở ở Foreground** | `scenePhase == .active`, `wallElapsed ≈ monotonicElapsed ≈ actualExecution`, `suspensionGaps == 0` | Simulator + Physical | Mở app, chạy Event-Driven Workload 20 units (interval 500ms) tới khi `status == completed`. |
| **T02** | **Chuyển sang ứng dụng khác (App Switcher)** | Transitions `active -> inactive -> background`, `beginBackgroundTask` giữ chạy hữu hạn hoặc pause sạch, checkpoint flush | Simulator + Physical | Đang chạy workload, chuyển sang Safari/Settings trong 5s rồi quay lại; kiểm tra `SuspensionGap` hoặc tiến độ. |
| **T03** | **Quay về Home Screen** | Transitions `active -> inactive -> background`, checkpoint atomic lưu đĩa | Simulator (XCUITest) + Physical | Nhấn Home (`XCUIDevice.shared.press(.home)`), chờ 3–5s, activate lại và kiểm tra log + checkpoint. |
| **T04** | **Khóa màn hình (Screen Lock)** | `willResignActive` -> `didEnterBackground` -> `protectedDataWillBecomeUnavailable`, đóng băng sau cửa sổ BG | Simulator (`xcrun simctl` / lock nếu hỗ trợ) + **Physical bắt buộc** | Bấm nút nguồn khóa máy trong lúc workload chạy; chờ 45s rồi mở khóa, đọc `SuspensionGap`. |
| **T05** | **Mở khóa màn hình (Unlock)** | `protectedDataDidBecomeAvailable` -> `willEnterForeground` -> `didBecomeActive`, đối chiếu `wallDelta` vs `executionDelta` | Physical bắt buộc | Mở khóa máy, mở lại app, xác nhận không mất checkpoint và không hiểu nhầm khoảng im lặng là đang chạy. |
| **T06** | **Low Power Mode** | `isLowPowerModeEnabled == true`, `NSProcessInfoPowerStateDidChange`, workload tự throttle, `BGTask` / silent push bị hoãn | Physical bắt buộc (Settings > Battery > Low Power Mode) | Bật Low Power Mode khi workload đang chạy hoặc trước khi schedule `BGTask`. |
| **T07** | **Background Task Expiration** | Đo thời gian tới khi `expirationHandler` kích hoạt, xác nhận `endBackgroundTask(_:)` / `setTaskCompleted(success: false)` không bị crash | Simulator (probe + LLDB) + Physical | Bấm **Start UIApplication Expiration Probe** -> về Home Screen -> đợi > 30–35s cho tới khi `expirationHandler` ghi log. |
| **T08** | **App bị Terminate (System / Simulated)** | Process bị đóng sau khi checkpoint đã lưu; lần mở lại khôi phục được UI (`@SceneStorage`) và tiến độ | Simulator (XCUITest `app.terminate()` + relaunch) + Physical (Jetsam pressure) | Dừng/terminate process giữa run hoặc sau pause, mở lại và kiểm tra `active_checkpoint.json` + tab restoration. |
| **T09** | **App bị Force Quit** | Vuốt đóng từ App Switcher: `@SceneStorage` bị iOS xóa, BG tasks bị hủy, nhưng `active_checkpoint.json` trên đĩa vẫn còn | Physical bắt buộc (vuốt App Switcher) + Simulator | Vuốt đóng app khi có checkpoint dở dang + background download đang chạy; mở lại kiểm tra trạng thái. |
| **T10** | **App được mở lại (Relaunch)** | Cold launch đọc lại `lifecycle_events.jsonl` và `active_checkpoint.json`, cho phép Resume tới `totalUnits` | Simulator (XCUITest) + Physical | Bấm **Resume Checkpoint** và chạy tới `completedUnits == totalUnits`. |
| **T11** | **Network Interruption (Local Fixture)** | `URLSessionConfiguration.background` tải `/flaky.bin` -> đứt kết nối tại 50% -> thu `resumeData` -> bấm **Resume Transfer** hoàn thành 1,048,576 bytes | Simulator + Local Python Fixture Server | Chạy `local_fixture_server.py` tại `127.0.0.1:8765`, tải `/flaky.bin`, kiểm tra log interruption & resume thành công. |
| **T12** | **Checkpoint Restoration Integrity** | Kiểm tra dữ liệu khôi phục khớp 100% `runID`, `completedUnits`, `accumulatedExecutionSeconds`, `status` | Simulator (XCTest + XCUITest) + Physical | Chạy unit test `testCheckpointStoreAtomicSaveLoadAndArchive` và E2E UI test. |

---

## 3. Quy trình Chạy trên Thiết bị Thật (Khi Được Phê Duyệt & Có Signing)

1. Mở [NSOLifecyclePoC.xcodeproj](file:///Users/tanh11704/Desktop/NSO/poc/apple/ios-lifecycle/NSOLifecyclePoC.xcodeproj) trong Xcode, chọn Signing Team hợp lệ.
2. Cắm hoặc kết nối LAN tới iPhone 13 (`anh`, UDID `00008110-0019059926EB801E`), mở khóa thiết bị để mount Developer Disk Image.
3. Chạy từng test ngắn có điểm kết thúc rõ ràng (T01–T12, mỗi test <= 1–2 phút), thu log qua `Console.app` hoặc export JSONL từ ứng dụng. **Không** chạy soak test dài khi chưa có sự đồng ý rõ ràng từ chủ sở hữu thiết bị.
