# Application lifecycle — PC runtime

## Mục đích và phạm vi
Theo dấu khởi tạo, thread và kết thúc trong `legacy/NST_PC_V1`; đối chiếu trực tiếp binary `NSO-CLI/lib/game.jar` và `MICRO_NST.jar` bằng `javap -c`, không chạy game.

## Findings và bằng chứng
| Bước | VERIFIED trong source | Ý nghĩa |
|---|---|---|
| Host entry | `microemu/org/microemu/app/Main.java:345-359` | `--headless` chuyển sang Headless trước nhánh tạo Main JFrame |
| No-UI entry | `microemu/org/microemu/app/Headless.java:17-39` | Thêm `--rms memory`, tạo default device, `initParams`, `initMIDlet(true)` |
| MIDlet constructor | `game/nso/GameMidlet.java:21-29` | `y.ao()`, tạo Canvas `cj`, gắn handler `bH` cho `bD`, khởi động `a.c()`, tạo `bX` |
| Thread trước startApp | `game/a.java:1582-1587` | `new Thread(this).start()` không lưu handle trong method này |
| startApp | `game/nso/GameMidlet.java:37-44` | conditional `cr.io()`, `cr.ip()`, `B.aL()`, `Display.setCurrent(cj.a)` |
| pause / destroy | `game/nso/GameMidlet.java:31-35` | Hai callback rỗng; bytecode đều chỉ `return` |
| Resource | `game/nso/GameMidlet.java:60-72` | `getResourceAsStream`; read một lần bằng available, không close trong method |

`javap -classpath NSO-CLI/lib/game.jar -c nso.GameMidlet` xác nhận constructor/start/pause/destroy trên ở binary được CLI dùng. Điều này xác nhận các method khảo sát tương ứng, không chứng minh toàn bộ source tree giống JAR.

```mermaid
sequenceDiagram
  participant Host as MicroEmulator Headless
  participant Midlet as GameMidlet
  participant Loop as a Runnable
  participant Canvas as cj Canvas
  Host->>Midlet: constructor (qua initMIDlet)
  Midlet->>Canvas: new cj
  Midlet->>Loop: new a; c()
  Loop->>Loop: Thread.start
  Host->>Midlet: startApp
  Midlet->>Canvas: Display.setCurrent
  Note over Loop,Canvas: update và repaint cùng vòng run
  Host->>Midlet: destroyApp
  Note over Midlet: callback rỗng; không có join tại đây
```

## Analysis và khuyến nghị
Rủi ro VERIFIED: lifecycle callback không cung cấp cleanup thread; socket cleanup riêng có tồn tại nhưng không được gọi trong destroyApp. Không được coi `notifyDestroyed()` là shutdown hoàn chỉnh của game loop. Đề xuất worker process sở hữu JVM, dừng mềm có deadline và kill cuối cùng ở supervisor; adapter cần đo trạng thái thread thay vì suy ra từ callback. Việc bổ sung lifecycle hook phải chờ phê duyệt PoC.

Trade-off: process isolation tốn memory mỗi JVM nhưng tránh sửa hàng loạt static state. Unknown: startup có side effect mạng qua các callee sâu; do đó chưa chạy ngay entry point dù nó có tên Headless.


## Giới hạn và câu hỏi mở
Đây là khảo sát tĩnh, không khởi tạo game, không kết nối server. VERIFIED nghĩa là hành vi nhìn thấy trong source hoặc bytecode; không đồng nghĩa đã chạy thành công. Các class obfuscated phải định danh kèm phiên bản; source `.case.java` không thể dùng như Java source chuẩn trực tiếp. Chưa kiểm chứng toàn bộ đường đi, race condition hoặc semantics của mọi field.

## Tài liệu liên quan
[Headless feasibility](../architecture/headless-feasibility.md), [Class mapping](class-mapping.md), [Method mapping](method-mapping.md), [Game architecture](game-architecture.md).
