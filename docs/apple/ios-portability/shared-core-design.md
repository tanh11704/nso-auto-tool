# Shared core design — macOS + iOS

Trạng thái: **Proposed** (tài liệu, không implement toàn bộ). Căn cứ: [audit](source-portability-audit.md), [API inventory](incompatible-api-inventory.md), PoC `poc/apple/ios-portability/` (Java canonical + Swift port cho output trùng byte-by-byte trên macOS và iOS Simulator), macOS headless PoC (`docs/poc/`).

## 1. Nguyên tắc
1. **Game logic legacy không được viết lại.** Nó tồn tại dưới dạng bytecode `game.jar`; giữ nguyên hành vi bằng cách chạy bytecode đó trên một *MIDP host*.
2. **Shared core = code mới của chúng ta** (không phải code game): lifecycle, task FSM, event, serialization, config, persistence contract, runtime abstraction. Đây là phần cần chia sẻ macOS ↔ iOS.
3. **Platform layer mỏng**: display, input, storage path, timers thật, app lifecycle, notification, energy.
4. Hướng phụ thuộc: `Platform → Shared core ← Game host adapter`; shared core không import AWT/UIKit/MicroEmulator.

```
┌──────────────────── macOS CLI / app ───────────────────┐  ┌──────────────────── iOS app ─────────────────────┐
│ Platform: launcher, sandbox, process, files, timers     │  │ Platform: UIApplication lifecycle, UIView/Metal,  │
│ Game host: MicroEmulator Headless (JVM) [đã chạy]       │  │ files (Application Support), DispatchSource timer │
│                                                         │  │ Game host: MIDP subset mới (không AWT) [chưa có]  │
└───────────────┬─────────────────────────────────────────┘  └───────────────┬───────────────────────────────────┘
                │ ports (interfaces)                                          │ ports
        ┌───────▼─────────────────────── Shared core ─────────────────────────▼──────┐
        │ Lifecycle FSM · TaskEngine · EventBus · Codecs (RMS .rs, frames, literals)  │
        │ Config model · Persistence contract (KeyValueStore) · RuntimePort           │
        └─────────────────────────────────────────────────────────────────────────────┘
```

## 2. Thành phần dùng chung (đề xuất)
| Thành phần | Interface | Ghi chú | Evidence PoC |
|---|---|---|---|
| Domain models | value types bất biến: `RuntimeStatus`, `HealthSnapshot`, `TaskSpec`, `ConfigProfile` | Không chứa field game obfuscated; ACL map từ game | — |
| State machine | `Lifecycle.fire(event) -> Bool`, bảng transition tường minh, `generation` | `pauseSupported=false` mã hoá sự thật legacy | VERIFIED: Java = Swift (dòng `FSM` trong report) |
| Task lifecycle | `TaskEngine` FSM per task: PENDING→RUNNING→{DONE,FAILED,CANCELLED,UNCERTAIN}; deadline qua `TimerPort` | Chưa implement | — |
| Event handling | `EventBus.publish(Event)`, bounded queue, owner-thread | Chưa implement | — |
| Serialization | `Bytes.Reader/Writer` (DataInput semantics, modified UTF-8), `Codecs` | Dùng cho RMS, frame, literal | VERIFIED 2 ngôn ngữ, cùng fixture |
| Configuration | `ConfigProfile` + codec versioned | Chưa implement | — |
| Persistence contract | `KeyValueStore { add, get, set, delete, count }` + contract test dùng chung | Implementation: file `.rs` (macOS: MicroEmulator; iOS: host mới) | VERIFIED contract (dòng `KV`) |
| Runtime abstraction | `RuntimePort { start(), stop(), status(), health(), send(InputEvent) }` | macOS: worker JVM qua UDS (đã có trong `poc/`); iOS: in-process host | macOS VERIFIED; iOS NOT TESTED |

## 3. Thành phần riêng nền tảng
| Thành phần | macOS | iOS |
|---|---|---|
| Application lifecycle | CLI + worker process, `System.exit` làm stop (destroyApp rỗng) | `UIApplicationDelegate`/`ScenePhase`; **không có process riêng** → cần cách dừng game loop khác (cờ trong host MIDP, hoặc chấp nhận runtime sống theo app) |
| Display | `NoUiDisplayComponent` (AWT, headless) | Buffer ARGB → `CALayer`/Metal texture; renderer không AWT |
| Storage implementation | `${user.home}/.microemulator/suite-*/` qua `-Duser.home` | `Application Support/<runtime>/suite-*/`, cùng format `.rs` |
| Timers | JVM threads/ScheduledExecutor | `DispatchSourceTimer`; app suspended thì timer dừng (ngoài phạm vi: background execution) |
| UI | Không (CLI) | SwiftUI/UIKit cho Form/ChoiceGroup/TextField của game |
| System notifications | Log/CLI | `UNUserNotificationCenter` |
| Energy management | Không giới hạn | Thermal/Low Power, frame pacing (game render ~26 fps trên macOS) |
| Network isolation (offline test) | `sandbox-exec` + audit JVM | App sandbox + fake transport |

## 4. Java canonical hay native shared core?
| Phương án | Ưu | Nhược | Đánh giá |
|---|---|---|---|
| **Java canonical** (code mới viết Java 8-subset, sạch; macOS chạy JVM; iOS qua J2ObjC hoặc AOT) | Một nguồn; cùng ngôn ngữ với game/MicroEmulator; host MIDP iOS cũng viết Java được nếu chọn AOT bytecode | Cần toolchain Java→iOS (J2ObjC phải tự build; GraalVM/Gluon chưa kiểm) | **Khuyến nghị có điều kiện**: chọn nếu runtime iOS cuối cùng là JVM-AOT (vì game bắt buộc chạy bytecode) |
| Swift native shared core | Toolchain Apple chuẩn, debug tốt, build đã VERIFIED trên macOS+Simulator | Hai nguồn sự thật nếu macOS vẫn chạy Java; game bytecode vẫn cần JVM | Hợp lý cho *phần UI/platform*; không thay được việc chạy game |
| C/C++/Rust core qua C ABI | Một binary cho cả hai | Thêm ngôn ngữ thứ ba, không giải quyết bytecode game | Không khuyến nghị lúc này |

Lý do then chốt (INFERRED từ audit): vì **logic game chỉ có ở dạng bytecode Java**, nền tảng iOS cuối cùng *bắt buộc* có một Java runtime (AOT) hoặc phải dịch/viết lại game — điều không có evidence cần làm. Khi đã có Java runtime trên iOS, giữ shared core bằng Java tránh nhân đôi logic. Swift port (đã chứng minh khả thi) là phương án dự phòng cho shared core nếu runtime Java trên iOS thất bại — nhưng khi đó game cũng không chạy được, và quyết định chuyển thành “port chọn lọc game sang Swift” (chi phí rất cao).

## 5. Public interfaces đề xuất (Java, tài liệu)
```java
interface RuntimePort {                       // macOS: WorkerClient (UDS) ; iOS: InProcessMidpHost
  RuntimeStatus start(StartSpec spec) throws RuntimeError;   // returns STARTING..READY|FAILED, never fake READY
  RuntimeStatus stop(Duration deadline);                     // reports graceful=false truthfully
  RuntimeStatus status();
  HealthSnapshot health();                                   // liveness, readiness(offline display), progress(frames)
  void input(InputEvent e) throws RuntimeError;              // key/pointer, requires READY
}
interface TimerPort { int schedule(long delayMs, long periodMs, Task t); void cancel(int id); }
interface KeyValueStore { int add(String store, byte[] d); byte[] get(String store, int id); boolean set(...); boolean delete(...); int count(String store); }
interface ResourcePort { byte[] load(String name) throws FormatException; }
interface Clock { long monotonicMs(); }
```
Dependency direction: `app (macos-cli | ios-app) → shared-core ← game-host-{microemu|ios}`; `game-host-*` phụ thuộc `game.jar` + MIDP implementation; shared-core không phụ thuộc game.

## 6. Không làm trong giai đoạn này
Không implement TaskEngine/EventBus đầy đủ, không viết MIDP host iOS, không UI. Chỉ chứng minh: (a) code core viết Java subset port được sang Swift 1:1 và chạy trên Simulator; (b) toolchain J2ObjC có build được hay không (xem [PoC report](portability-poc-report.md)).
