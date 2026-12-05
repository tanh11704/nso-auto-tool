# Incompatible API inventory — game.jar trên iOS

Nguồn: `javap -c` toàn bộ 193 class của `game.jar` → `poc/apple/ios-portability/evidence/external-members.txt` (số trong ngoặc = số call site trong bytecode). **VERIFIED** ở cấp bytecode. Cột “Thay thế iOS” là đề xuất (INFERRED), chưa implement.

## 1. MIDP / Java ME (không có trên iOS)
| API game gọi | Call sites | Dùng cho | Thay thế iOS đề xuất | Độ khó |
|---|---|---|---|---|
| `lcdui.Display.getDisplay`, `setCurrent` | 43 / 43 | Chuyển màn hình (Canvas ↔ Form) | Host `Display` tự viết; map sang UIViewController hiện tại | Thấp |
| `lcdui.Canvas.<init>`, `setFullScreenMode` | 1 / 1 | Canvas game duy nhất (`cj`) | Host `Canvas` → UIView/CAMetalLayer hiển thị buffer | Trung bình |
| `lcdui.Graphics`: `setColor`, `fillRect`, `drawRect`, `drawLine`, `drawArc`, `drawRoundRect`, `fillRoundRect`, `drawImage`, `drawRegion`, `setClip`, `translate`, `getTranslateX/Y` | **1 mỗi method** (gom qua wrapper) | Toàn bộ vẽ game | Raster thuần (Java/Swift) vào `int[]` ARGB hoặc CoreGraphics; **không cần `drawString`** (font bitmap PNG) | Trung bình — semantics `drawRegion` transform/anchor, clip, alpha |
| `lcdui.Image.createImage` (9), `createRGBImage` (1), `getGraphics` (1), `getWidth/getHeight` (38/36) | 85 | Tải PNG từ jar, ảnh mutable | Decoder PNG (ImageIO/CGImage) → buffer ARGB | Thấp–trung bình |
| `lcdui.Form` (+`append`, `addCommand`, `setCommandListener`) | 72 | Màn hình cấu hình (mod auto) | UIKit/SwiftUI form sinh động theo model | Trung bình–cao (nhiều màn hình) |
| `lcdui.ChoiceGroup` (`append`, `delete`, `getSelectedIndex`, `getString`, `isSelected`, `setSelectedIndex`) | 113 | Lựa chọn cấu hình | UIPickerView/segmented/toggle | Trung bình |
| `lcdui.TextField`, `TextBox` | 66 | Nhập text/số | UITextField; `setConstraints` → keyboard type | Thấp |
| `lcdui.Command`, `CommandListener` | 43 | Soft-key menu | UIBarButtonItem/menu | Thấp |
| `lcdui.Alert`, `AlertType.ERROR` | 3 | Báo lỗi | UIAlertController | Thấp |
| `midlet.MIDlet.<init>` (+ lifecycle do host gọi) | 1 | Entry `nso.GameMidlet` | Host gọi constructor/`startApp`; **pause/destroy rỗng** (macOS PoC) | Thấp |
| `rms.RecordStore` (`openRecordStore` 11, `addRecord` 6, `setRecord` 6, `getNumRecords` 6, `getRecord` 5, `deleteRecordStore` 5, `closeRecordStore` 3) | 42 | Cài đặt/game state | File `.rs` trong Application Support (format MicroEmulator — đã có codec Java+Swift) | Thấp |
| `io.Connector.open`, `SocketConnection` (`openDataInput/OutputStream`, `close`) | 6 | Kết nối game server | Network.framework hoặc java.net của runtime AOT; ngoài phạm vi PoC offline | Trung bình |
| `wireless.messaging.MessageConnection`, `TextMessage` | 5 | Gửi SMS | `MFMessageComposeViewController` (cần người dùng xác nhận) hoặc tắt | Thấp (tắt) |

## 2. Java SE API mà bản mod dùng (không thuộc CLDC)
| API | Call sites | Dùng cho | Trên iOS |
|---|---|---|---|
| `java.net.URL`, `HttpURLConnection` (`setConnect/ReadTimeout`, `getInputStream`, `disconnect`) | ~8 | Fetch cấu hình khởi động (`bv.s`) | Có nếu runtime AOT mang `java.net` (GraalVM/MobiVM có; J2ObjC jre_emul có `HttpURLConnection` dựa NSURLSession — INFERRED theo tài liệu J2ObjC); với Swift port: URLSession |
| `java.io.File`, `FileOutputStream`, `File.separator`, `mkdirs` | 4 | Logger file `cr` | Đường dẫn phải nằm trong container app; `System.getProperty` cần trả thư mục hợp lệ |
| `java.io.BufferedReader`, `InputStreamReader` | — | Đọc HTTP response | Có trong runtime Java; Swift: tự viết |
| `java.nio.ByteBuffer.wrap` | 1 | Parse dữ liệu | Có trong runtime Java |
| `java.lang.StringBuilder`, `CharSequence` | nhiều | Chuỗi | Có |
| `System.getProperty` | 6 | Cấu hình đường dẫn/locale | Runtime phải định nghĩa key mà game đọc (giá trị mã hoá, chưa giải) |
| `System.gc` | 15 | Gợi ý GC | Vô hại |

## 3. Phụ thuộc của host hiện tại (không dùng được trên iOS)
| Thành phần | Lý do | Evidence |
|---|---|---|
| `java.awt.*`, Java2D (`BufferedImage`, `Graphics`, `Font`, `Toolkit`) trong `org.microemu.device.j2se` | AWT không có trên iOS (runtime AOT cho iOS không hỗ trợ desktop AWT — INFERRED theo tài liệu Gluon/MobiVM) | 87 file `java.awt` trong `legacy/NST_PC_V1/microemu` |
| `javax.swing.*` | Như trên | 40 file |
| `MIDletClassLoader` + ASM + `org.microemu.Injected` (rewrite bytecode lúc runtime) | iOS cấm sinh/nạp code lúc chạy; AOT closed-world | 30 file ClassLoader/defineClass; runtime macOS: `NoSuchMethodError Injected.getProperty` |
| JNA (`user32`, `pdh`, `kernel32`) | Windows-only | `MerKeyHook.java:247`, `SystemMonitor.java:77` |
| `sandbox-exec`, subprocess, `System.exit` làm stop | iOS không spawn process; app không tự exit | macOS PoC |
| Android SDK/AndroidX/.so (APK) | Không phải iOS | 1.296 file `android.*` |

## 4. Hạng mục rủi ro ẩn
| Hạng mục | Mô tả | Mức |
|---|---|---|
| Tên class phân biệt hoa/thường | 84 cặp (`a`/`A`, `aA`/`aa`, …) — bung ra filesystem không phân biệt hoa/thường sẽ đè file; J2ObjC sinh header theo tên class | Cao cho mọi đường dựa source/file-per-class |
| Instrumentation `Injected` | MicroEmulator thay `System.getProperty`, `Thread`, `getResourceAsStream`… trong class game khi nạp; host mới phải tái tạo tương đương lúc build | Trung bình |
| Thread game không dừng được (`destroyApp` rỗng) | Trên iOS không có “kill process” để dừng runtime | Cao cho lifecycle iOS |
| Semantics số học Java | Overflow wrap, `>>>`, ép kiểu byte/char — đã kiểm khi port Swift (dòng `ARITH`) | Thấp nếu có test vector |
