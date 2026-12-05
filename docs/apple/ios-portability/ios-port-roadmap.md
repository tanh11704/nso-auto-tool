# iOS port roadmap — đề xuất

Trạng thái: **Proposed**. Mỗi bước có gate. Không bước nào có kết nối server, live automation hay thay đổi signing của người dùng.

| Bước | Mục tiêu | Output | Gate (PASS khi) | Phụ thuộc | Rủi ro chính |
|---|---|---|---|---|---|
| I0 (đã xong) | Audit + PoC portability | `docs/apple/ios-portability/*`, `poc/apple/ios-portability/` | Swift core trùng Java trên macOS + Simulator ✔; J2ObjC toolchain build/run (xem PoC report) | — | — |
| **I1** | **Spike AOT bytecode trên macOS**: GraalVM Native Image biên dịch `game.jar` + MIDP stub tối thiểu (không AWT, không classloader động), chạy constructor `GameMidlet` tới `startApp` offline | native binary macOS + log | Binary chạy, game loop tạo frame vào buffer stub; liệt kê config reflection/resource cần thiết | Cần người dùng cho phép tải GraalVM | Closed-world, `Class.getResourceAsStream`, class trùng tên theo hoa/thường trong jar (jar thì OK, chỉ lỗi khi bung ra đĩa) |
| I2 | MIDP host tối thiểu thuần Java (Canvas/Graphics 13 method/Image PNG/Display/RecordStore file) chạy được trên JVM macOS | `midp-host` module + test so CRC frame với MicroEmulator | Frame CRC/ảnh màn hình đầu trùng hoặc khác có giải thích so với MicroEmulator headless | I1 | Semantics `drawRegion`/clip/alpha |
| I3 | AOT cho iOS Simulator (Gluon Substrate hoặc MobiVM) với host I2 | `.app` Simulator hiển thị buffer | READY offline trên Simulator, input phím hoạt động | I2 + toolchain | Toolchain iOS 27 / Xcode 27 |
| I4 | Shared core (lifecycle FSM, codec RMS, contract) dùng chung macOS/iOS | Java canonical (nếu I3 PASS) hoặc Swift (nếu I3 FAIL) | Contract test chung PASS trên cả hai | I3 | Nhân đôi logic nếu phải chọn Swift |
| I5 | UI cho Form/ChoiceGroup/TextField (màn hình cấu hình) | SwiftUI mapping | Các màn hình cấu hình hiển thị/nhập được offline | I3 | Số lượng màn hình |
| I6 | Thiết bị thật | Build ký bởi tài khoản của người dùng | Chạy trên iPhone, không chỉ Simulator | Người dùng cấu hình signing | Signing/provisioning |
| I7 | Lifecycle iOS (không có process kill) | Thiết kế dừng/khởi động lại game loop trong cùng process | Restart không rò thread (khác macOS PoC) | I3 | `destroyApp` rỗng → cần hook trong host MIDP |

Fallback nếu I1/I3 FAIL: đánh giá "selective port" (dịch tay từng phần game sang Swift) chỉ cho các chức năng thật sự cần; đây là chi phí lớn và cần phê duyệt riêng. Chưa có evidence nào buộc phải làm vậy.

Ngoài phạm vi (theo yêu cầu): background execution trên iOS, automation production, macOS PoC chính.
