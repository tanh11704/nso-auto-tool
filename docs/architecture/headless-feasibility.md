# Headless feasibility — kết luận có điều kiện

## Mục đích và scope
Đánh giá runtime PC và binary được NSO-CLI dùng, không triển khai PoC. VERIFIED: có headless entry point. INFERRED: đây là ứng viên ít thay đổi nhất để kiểm chứng đầu tiên. UNKNOWN: game khởi tạo hoàn chỉnh, đóng sạch và chạy bền trên Mac/Linux không display.

## Bằng chứng quyết định
| Dependency / hành vi | Evidence | Kết luận |
|---|---|---|
| GUI entry | `legacy/NST_PC_V1/microemu/org/microemu/app/Main.java:54,358-367` | Main extends JFrame nhưng headless branch chạy trước `new Main()` |
| No-UI bootstrap | `.../org/microemu/app/Headless.java:17-39` | Có sẵn initParams/initMIDlet; `javap -c` MICRO_NST.jar xác nhận |
| Context | `legacy/NST_PC_V1/microemu/J.case.java:14-40` | NoUiDisplayComponent + J2SE input/display/font |
| Raster work | `.../org/microemu/app/ui/noui/NoUiDisplayComponent.java:34-55` | Vẫn allocate mutable image và paint; không phải render-free |
| Toolkit image load | `.../org/microemu/device/j2se/J2SEDeviceDisplay.java:233,258,404,449,463` | BufferedImage/Toolkit còn được dùng; headless AWT compatibility phải test |
| Memory RMS | `.../org/microemu/app/Headless.java:20-21` | Thêm `--rms memory` mặc định; chưa chứng minh override qua args có hiệu lực |
| Canvas | `legacy/NST_PC_V1/game/cj.java:4,72-77,96-164` | Graphics + input abstraction có điểm hook |
| Update/render coupling | `legacy/NST_PC_V1/game/a.java:950-998` | Update rồi repaint/serviceRepaints rồi pacing cùng vòng |
| Shutdown thiếu | `legacy/NST_PC_V1/game/nso/GameMidlet.java:31-35` | destroyApp/pauseApp rỗng, xác nhận bytecode game.jar |
| Native Windows hook | `.../org/microemu/app/MerKeyHook.java:247-248` | JNA Native.load user32 tồn tại |
| Native monitor | `.../org/microemu/app/ui/swing/SystemMonitor.java:77,284-285` | pdh/kernel32 Windows dependencies tồn tại |
| Hook call site | `.../org/microemu/app/ui/swing/SwingDisplayComponent.java:47` | GUI display gọi hook; không chứng minh toàn bộ headless path tuyệt đối không reach native |

`...` trong bảng là `legacy/NST_PC_V1/microemu`. Không suy ra native dependency làm hỏng headless chỉ vì JAR chứa JNA. Cũng không khẳng định native libraries không bao giờ được load: reflective/static initialization paths chưa có tracing runtime.

## Platform feasibility
| Platform | Hiện trạng | Gate bắt buộc |
|---|---|---|
| macOS ARM64 | javap 21.0.13 chạy được qua mise Temurin; Corretto 17.0.20 ARM64 được java_home liệt kê, chưa dùng để kiểm tra game | Network-denied lifecycle test; font/image/native resolution |
| macOS x86_64 | UNKNOWN execution | Cùng test với JDK tương ứng |
| Linux ARM64 | INFERRED có đường pure Java/no-UI; chưa xác minh | Không DISPLAY, headless AWT, fonts, native reachability, lifecycle |
| Linux x86_64 | INFERRED như trên | Offline container/VM không egress, kiểm tra thread/RSS/FD |
| Windows | Có Windows-specific GUI code | No-UI vẫn phải test độc lập; EXE tồn tại không chứng minh headless ổn định |

Không cần Android Context/Activity cho đường PC này. Android APK runtime là phương án tham chiếu; chưa có bằng chứng JVM desktop chạy trực tiếp wrapper Android. Audio/resource/native completeness phải inventory và test, không loại bỏ stub trước khi biết callee.

## Các phương án và rủi ro
| Option | Mức thay đổi | Evidence / risk | Khuyến nghị hiện tại |
|---|---|---|---|
| A CLI-first | Thấp cho quản trị, chưa đủ cho runtime | CLI wrapper không tự giải quyết game static/render lifecycle | Tái sử dụng CLI theo audit riêng |
| B MicroEmulator | Thấp nhất cho baseline thử nghiệm | Entry headless sẵn; vẫn paint và memory RMS | Kiểm chứng trước |
| C Headless adapter | Vừa–cao | Hook Canvas/Display có thật, nhưng semantics và shutdown chưa đủ | Sau baseline B |
| D Selective extraction | Cao | bH có decompile holes, global state/coupling | Chỉ component được chứng minh độc lập |
| E Hybrid | Vừa | CLI quản trị + process MicroEmulator + adapter cô lập | Target proposed nếu B qua gate |

Weighted scoring và quyết định tổng thể: [Architecture options](architecture-options.md). Resource consumption, thời gian triển khai và capacity hiện chưa đo; chỉ được xếp hạng rủi ro tương đối theo coupling, không công bố con số runtime.

## PoC đề xuất — chưa triển khai
1. Pin SHA-256 JAR/resource và lấy inventory trước test. Dùng môi trường deny-all outbound, thư mục state tạm, không credentials. Network deny ở OS/container là gate trước startup, không dựa vào việc chưa nhập login.
2. Network deny không đồng nghĩa không có attempted egress. Cần DNS/connect syscall audit toàn child process tree hoặc fake transport hook có coverage chứng minh; thiếu coverage thì zero-attempt gate INCONCLUSIVE. Harness quản lý riêng JVM, `java.awt.headless=true`, khởi tạo bằng entry hiện hữu; test phải fail nếu tạo Window hoặc cố egress, ghi nhận destination đã redacted nếu cần, không tự cho phép truy cập.
3. Đọc snapshot tối thiểu qua adapter đã kiểm tra descriptor; không cần login/live gameplay. Theo dõi callback, lỗi resource/native/HeadlessException và thread state.
4. Shutdown với deadline; chứng minh callback đơn thuần có/không dừng thread, process kill chỉ là containment, không được báo graceful pass khi phải kill.
5. Lặp startup/shutdown 100 lần; đo process exit, FD, thread delta, RSS trend. Soak offline theo plan riêng; không suy ra live compatibility từ offline initialization.
6. Chỉ sau baseline mới cân nhắc render throttling/no-op, và phải so sánh snapshot/side effects từng paint path.

Expected: khởi tạo offline tới trạng thái xác định, đọc được lifecycle, không cửa sổ, shutdown sạch hoặc ghi blocker cụ thể. Failure: egress, missing resource/class/native, indefinite wait, leftover child, thread/FD growth, không thể đọc trạng thái. Fallback: adapter nhỏ cho missing platform service nếu đã chứng minh semantics, hoặc fake runtime cho control-plane/engine trong khi giữ B investigation. Không tự đổi sang live server hoặc Xvfb rồi tuyên bố headless-first đã đạt.

## Trade-offs, risks và câu hỏi mở
Process-per-session tránh collision static nhưng có JVM overhead chưa đo. Memory RMS không đáp ứng restart persistence nếu không có adapter/external state; không copy checkpoint game mù quáng. Việc bỏ repaint có thể thay đổi hành vi nên không được coi là optimization an toàn trước test. Toolchain thực thi javap là Temurin 21.0.13 qua PATH; `/usr/libexec/java_home -V` còn liệt kê Corretto 17.0.20 ARM64. Đây là hai nguồn discovery khác nhau, không phải cùng JDK. Chưa chứng nhận compatibility toàn runtime với JDK nào. Chưa biết classloader reflection/module-access issues trên JDK hiện đại.

## Tài liệu liên quan
[Loop](../reverse-engineering/game-loop-analysis.md), [Lifecycle](../reverse-engineering/application-lifecycle.md), [Game architecture](../reverse-engineering/game-architecture.md), [PoC](../roadmap/proof-of-concept.md), [Concurrency](concurrency-model.md).
