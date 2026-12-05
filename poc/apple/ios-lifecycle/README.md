# NSO Apple Runtime – iOS Lifecycle PoC (`NSOLifecyclePoC`)

Ứng dụng SwiftUI độc lập kiểm chứng hành vi vòng đời iOS, giới hạn chạy nền hợp lệ, checkpoint persistence, state restoration, thermal state, Low Power Mode và Background `URLSession` với local fixture server.

## Phạm vi & Nguyên tắc

- Không chứa game logic thật, không dùng credentials, không kết nối máy chủ game.
- Không sử dụng bất kỳ workaround bị cấm nào (fake audio/location/VoIP, private APIs, entitlement abuse, background task chaining).
- Tất cả workload đều có điểm kết thúc rõ ràng (`totalUnits`, `maxDurationSeconds`).
- Không dùng sự im lặng của log làm bằng chứng process đang chạy; `ClockService` phát hiện khoảng trống thời gian (`SuspensionGap`) khi monotonic clock tăng nhưng execution loop không tiến triển.

## Cấu trúc thư mục

- `NSOLifecyclePoC/`: Ứng dụng SwiftUI (`Info.plist`, `Models/`, `Services/`, `Views/`)
- `NSOLifecyclePoCTests/`: Unit tests (`ClockService`, `CheckpointStore`, `EventLogger`, bounded CPU burst)
- `NSOLifecyclePoCUITests/`: XCUITests (foreground, Home Screen backgrounding, termination & checkpoint/state restoration, Background APIs lab)
- `scripts/local_fixture_server.py`: Local HTTP fixture server hỗ trợ `Range` và `/flaky.bin` (ngắt kết nối giữa chừng để test network interruption)

## Build & Run (iOS Simulator)

```bash
cd /Users/tanh11704/Desktop/NSO/poc/apple/ios-lifecycle

# Build cho iOS Simulator
DEVELOPER_DIR=/Applications/Xcode.app/Contents/Developer xcodebuild \
  -project NSOLifecyclePoC.xcodeproj \
  -scheme NSOLifecyclePoC \
  -sdk iphonesimulator \
  -destination 'platform=iOS Simulator,name=iPhone 18 Pro' \
  -derivedDataPath /tmp/nso-ios-derived \
  build

# Chạy Unit & UI Tests
DEVELOPER_DIR=/Applications/Xcode.app/Contents/Developer xcodebuild \
  -project NSOLifecyclePoC.xcodeproj \
  -scheme NSOLifecyclePoC \
  -destination 'platform=iOS Simulator,name=iPhone 18 Pro' \
  -derivedDataPath /tmp/nso-ios-derived \
  test
```

## Kiểm thử Background URLSession với Local Fixture

```bash
python3 scripts/local_fixture_server.py --host 127.0.0.1 --port 8765
```

Sau đó trong tab **BG APIs** của ứng dụng, đặt URL là:
- `http://127.0.0.1:8765/fixture.bin` (download chuẩn)
- `http://127.0.0.1:8765/flaky.bin` (ngắt socket ở 50% để tạo `resumeData`, sau đó bấm **Resume Transfer** để hoàn thành).

## Chạy trên Thiết bị Thật (Physical iPhone)

Để cài đặt lên iPhone thật (`iphoneos`), cần cấu hình Apple Development Team / Signing Certificate trong Xcode (Signing & Capabilities) và bật Developer Mode trên thiết bị.
