# Game architecture — lớp đã khảo sát

## Mục đích và findings
Bản PC có một MIDlet, Canvas bridge, loop/screen state, connection singleton, binary message handlers, RMS helper và mod orchestration. Đây là dependency map từ call sites; tên semantic là registry phục vụ đọc hiểu, không rename source.

```mermaid
flowchart TD
  M[nso.GameMidlet] --> A[a Runnable / presentation update]
  M --> C[cj Canvas]
  M --> D[bD connection]
  M --> H[bH message handler]
  A --> C
  A --> Q[cq screen base]
  Q --> P[bP large game screen]
  D --> W[bw connection runner]
  W --> IO[Connector.open / streams]
  D --> H
  H --> P
  H --> RMS[bG RMS helper]
  B[B mod orchestration] --> P
  B --> AM[aM character candidate]
```

## Evidence và trách nhiệm
| Class (PC) | Bằng chứng | Phạm vi kết luận |
|---|---|---|
| `bD` | `bD.case.java:4-43,106-194` | SocketConnection, singleton, thread handles, cleanup streams; chưa có safe join |
| `bw` | `bw.java:69-98` | Connector.open, stream init, sender/reader thread creation; network boundary rõ ràng |
| `bH` | `bH.case.java:396,632-652,666-690,2569` | Message/DataInputStream handling, model update, singleton; một số handler không decompile được |
| `cq` | `cq.java:16-20,33-53` | Screen base có UI command và rendering |
| `bP` | `bP.case.java:7-50` | cq subclass chứa static images/collections và trạng thái; semantic GameScreen là HIGH, chưa map hết |
| `bG` | `bG.case.java:88-103,202-220` | RMS bytes storage; save/load không phải DB transaction |
| `aM` | `cq.java:52`, `B.case.java:1699-1717` | Candidate character singleton từ f(); field semantics còn cần packet/bytecode đối chiếu |
| `B` | `B.case.java:1684-1955,4525` | Mod task dispatch và thread; không nên gọi từ control plane trực tiếp |

## Domain model và giới hạn
Character/world/map/inventory/item/NPC/skill/quest/equipment không được ánh xạ hàng loạt theo tên obfuscated. Đã xác định vùng chứa runtime state (`a`, `bP`, candidate `aM`) nhưng chưa chứng minh từng field có domain meaning cụ thể. Handler `bH.p(by)` ở dòng 662-664 là `Couldn't be decompiled`, chặn suy luận protocol đầy đủ. Domain model mới chỉ là proposed DTO, không được gắn field chưa xác minh.

## Analysis / recommendations
Static singleton `GameMidlet.a`, `cj.a`, `bD.b`, hàng loạt `a`/`bP` static khiến nhiều session cùng classloader có nguy cơ ghi đè nhau. INFERRED: một process cho một session là mặc định bảo thủ. Classloader isolation vẫn phải giải quyết MIDletBridge/DeviceFactory/RMS globals và native state nên chưa ưu tiên.

Resource paths được resolve qua classpath (`GameMidlet.java:60`); giữ JAR và resource bundle cùng phiên bản, checksum pinning. Không rebuild toàn bộ decompiled tree: trùng field names kiểu khác nhau và syntax `.Class` không hợp lệ Java. Bytecode là fallback cho registry và integration.


## Giới hạn và câu hỏi mở
Đây là khảo sát tĩnh, không khởi tạo game, không kết nối server. VERIFIED nghĩa là hành vi nhìn thấy trong source hoặc bytecode; không đồng nghĩa đã chạy thành công. Các class obfuscated phải định danh kèm phiên bản; source `.case.java` không thể dùng như Java source chuẩn trực tiếp. Chưa kiểm chứng toàn bộ đường đi, race condition hoặc semantics của mọi field.

## Tài liệu liên quan
[Headless feasibility](../architecture/headless-feasibility.md), [Class mapping](class-mapping.md), [Method mapping](method-mapping.md), [Game architecture](game-architecture.md).
