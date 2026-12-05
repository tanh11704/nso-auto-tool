# Source portability audit — iOS ARM64

Ngày: 01/12/2026. Nguồn: bytecode `NSO-CLI/lib/game.jar` (pinned `aaf40eba…`), `MICRO_NST.jar`, decompiled `legacy/NST_PC_V1`, wrapper `legacy/NST_APK_V1/app-android`. Evidence máy đọc: `poc/apple/ios-portability/evidence/` (`jdeps-game-class.txt`, `external-classes.txt`, `external-members.txt`, `game-class-categories.json`, `case-collisions.txt`, `javac-decompiled-game.log`).

Nhãn: **VERIFIED** (thấy trong bytecode/source hoặc đã chạy), **INFERRED** (suy luận có lý do), **BLOCKED**, **NOT TESTED**.

## 1. Bức tranh tổng thể
```
game.jar (193 class, Java 8 bytecode, obfuscated)
  ├─ java.lang/io/util (CLDC-like + vài API Java SE do bản mod thêm)
  ├─ MIDP: lcdui(15 class) · rms · midlet · io(Connector/SocketConnection) · wireless.messaging
  └─ java.net.HttpURLConnection (fetch cấu hình lúc khởi động)
MICRO_NST.jar (MicroEmulator 2.0.4) = implementation MIDP trên AWT/Swing + classloader instrument bytecode + JNA
APK wrapper (J2ME Loader) = implementation MIDP trên Android (Activity, Canvas Android, .so)
```
Kết luận cốt lõi (VERIFIED): **bề mặt nền tảng mà game cần rất nhỏ** — 67 class ngoài (`external-classes.txt`), không reflection động, không AWT. Toàn bộ phụ thuộc desktop/Android nằm ở *runtime host* (MicroEmulator / J2ME Loader), **không nằm trong game**.

## 2. Số liệu bytecode game (VERIFIED)
| Chỉ số | Giá trị | Evidence |
|---|---|---|
| Class | 193 | jdeps |
| Class không gọi trực tiếp API nền tảng (MIDP/net/thread/file) | 119 | `game-class-categories.json` |
| Class sạch bắc cầu (không phụ thuộc class game chạm nền tảng) | 116 | 〃 (xấp xỉ, chu trình tính là sạch) |
| Class dùng `lcdui` | 53 | 〃 |
| Class dùng `Thread/Runnable` | 25 (28 `new Thread`, 18 `sleep`, 7 `interrupt`) | `external-members.txt` |
| Class dùng `MIDlet` | 19 | 〃 |
| Class dùng mạng (`Connector`, `SocketConnection`, SMS, `HttpURLConnection`) | 7 | 〃 |
| Class dùng RMS | 5 | 〃 |
| Class dùng `java.io.File/FileOutputStream` | 1 (`cr`: log file) | 〃 |
| Reflection | Chỉ `Class.getName` (5), `getResourceAsStream` (4), `isInstance` (1); **0** `forName`/`newInstance`/`java.lang.reflect` | `external-members.txt` |
| `System.currentTimeMillis` | 376 lời gọi | 〃 — cần clock thật, không ảnh hưởng port |
| `System.getProperty` | 6 (`a`, `bu`, `cr`) | 〃 — iOS cần cung cấp giá trị |
| Tên class trùng khi bỏ phân biệt hoa/thường | **84 cặp** (168/193 class) | `case-collisions.txt` |
| Source decompile compile được? | **Không** — javac: 435 lỗi cú pháp trong 12 file (dừng ở pha parse) | `javac-decompiled-game.log` |

## 3. Phân loại theo nhóm
| Nhóm | Thành phần / evidence | Reuse | ARM64 compile | AOT | API không tương thích iOS | Chi phí thay thế | Testability | Rủi ro correctness | Phân loại |
|---|---|---|---|---|---|---|---|---|---|
| Pure Java domain logic | ~116–119 class game (model, parse, tính toán, chuỗi obfuscated `$d_*`) | Cao (bytecode) | INFERRED: được qua AOT bytecode; source không compile | INFERRED tốt (không reflection) | Không | Thấp nếu dùng bytecode; **cao** nếu cần source (decompile hỏng) | Trung bình (obfuscated) | Trung bình | **REUSE (bytecode)** / TRANSLATE chỉ cho phần được sửa tay |
| Java ME dependent logic | 53 class `lcdui`, 19 `MIDlet`, game loop `a.run` | Cao nếu có implementation MIDP | Theo implementation MIDP | Theo implementation | `javax.microedition.*` không có trên iOS | Viết MIDP subset (≈25 class được dùng) | Tốt với fixture | Cao (semantics Canvas/serviceRepaints) | **ADAPT** (giữ game, thay host MIDP) |
| Android dependent | APK wrapper: 1.296/3.110 file import `android.*`, 449 `androidx`, 37 native/loadLibrary | Thấp | Không | Không | Toàn bộ Android SDK | Không mang sang | — | — | **BLOCKED** (không dùng; chỉ tham khảo thiết kế J2ME Loader) |
| Desktop Java/AWT/Swing | MicroEmulator: 87 file `java.awt`, 40 `javax.swing`, `J2SEDeviceDisplay`, `J2SEMutableImage`, `NoUiDisplayComponent` | Thấp trên iOS | Có trên JVM macOS | Kém (AWT không có/hạn chế trên iOS AOT) | AWT, Java2D, Toolkit, Swing | Thay device layer | Tốt | Trung bình | **REIMPLEMENT** (device layer) |
| MicroEmulator dependent | `Common`, `MIDletClassLoader` (instrument bytecode, `org.microemu.Injected`), `Launcher`, `Config`, `ImplFactory` | Một phần (API MIDP thuần: `RecordStoreImpl`, `lcdui` logic) | Có trên JVM | **Kém**: 30 file ClassLoader/defineClass, 51 `forName/newInstance`, ASM | Classloading động, bytecode rewrite lúc runtime | Thay bằng nạp tĩnh + áp transform lúc build | Trung bình | Cao | **ADAPT/REIMPLEMENT** |
| Rendering | Game vẽ qua `javax.microedition.lcdui.Graphics` (Image, drawRegion, font bitmap PNG) | Game: REUSE; host: mới | — | — | `Graphics` impl hiện dựa AWT | Raster `int[]` thuần Java hoặc CoreGraphics bridge | Tốt (CRC frame như macOS PoC) | Cao (pixel/alpha/clip) | **REIMPLEMENT** (host) |
| Audio | Game: **0** dùng `javax.microedition.media` | — | — | — | — | Không | — | — | **N/A** |
| Input | `Canvas.keyPressed/Released`, pointer; key code mapping | REUSE logic | — | — | UIKit event → key code | Thấp | Tốt | Thấp | **ADAPT** |
| Storage | RMS `RecordStore` (5 class game); format `.rs` MicroEmulator đã đọc được | REUSE format | Có | Tốt | `user.home` → container app | Thấp | **VERIFIED** (fixture, Swift+Java) | Thấp | **ADAPT** |
| Networking abstractions | `Connector.open` (socket/sms), `HttpURLConnection` (`bv.s`) | Giữ interface | — | — | GCF không có; `java.net` tuỳ runtime | Trung bình (Network.framework hoặc java.net trong runtime AOT) | Fake transport | Cao | **ADAPT** (ngoài phạm vi PoC offline) |
| Threading & timers | 28 `new Thread`, `sleep`, `interrupt`; MicroEmulator `Timer`; game không dùng `java.util.Timer` | REUSE (nếu runtime có thread Java) | — | Tốt với runtime có thread | iOS: không hạn chế thread; app lifecycle/suspend khác | Thấp (AOT) / cao (Swift port) | Fake clock | Trung bình | **REUSE/ADAPT** |
| Reflection | Không đáng kể trong game | — | — | Tốt | — | — | — | Thấp | **REUSE** |
| Dynamic class loading | MicroEmulator `MIDletClassLoader` + ASM rewrite | Không | — | **BLOCKED dưới AOT closed-world** (INFERRED) | iOS cấm sinh/nạp code động (W^X, App Store) | Nạp tĩnh, pre-transform | — | Trung bình | **REIMPLEMENT** |
| Native dependencies | JNA (Windows hook/monitor) — chỉ nhánh Swing; APK `.so` Android | Không | — | — | Toàn bộ | Bỏ | — | — | **BLOCKED/không cần** |

## 4. Hệ quả cho chiến lược port
1. **Tái dùng bytecode game là hướng giữ hành vi tốt nhất** — game ít phụ thuộc, không reflection; cần một runtime Java chạy được trên iOS (AOT bytecode) + implementation MIDP subset không AWT.
2. **Tái dùng source qua J2ObjC không áp dụng được cho game nguyên khối**: source decompile không compile (435 lỗi cú pháp) và 84 cặp tên class trùng hoa/thường sẽ sinh file `.h/.m` trùng trên APFS mặc định. Muốn J2ObjC cần decompile lại + sửa tay + đổi tên — rủi ro correctness cao. J2ObjC vẫn phù hợp cho **code Java mới viết sạch** (shared core).
3. **MicroEmulator không port nguyên trạng sang iOS** (AWT + classloading động). Phần dùng lại được: logic thuần như `RecordStoreImpl` (format), key mapping, ý tưởng `DisplayComponent`.
4. **Không có evidence cần rewrite toàn bộ client.** Phần phải viết mới là *host*: MIDP subset (≈25 class được game dùng), renderer, input, storage path, lifecycle — không phải logic game.

## 5. Chưa làm / giới hạn
- Chưa giải mã semantics từng class trong 116 class “thuần Java”; số liệu là phân loại phụ thuộc, không phải xác nhận chức năng.
- Chưa thử AOT bytecode (GraalVM/MobiVM không được tải theo quyết định của người dùng) → mọi kết luận AOT là INFERRED.
- Bản quyền game/mod chưa rõ (risk K02) — PoC không phân phối game.jar.
