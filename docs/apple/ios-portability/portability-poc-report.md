# Portability PoC report — iOS ARM64

Ngày: 01/12/2026. Code: `poc/apple/ios-portability/`. Tái lập: `./build-j2objc.sh` (một lần, cần mạng cho Maven), sau đó `./run-poc.sh`. Log: `logs/`. Kết quả: `results/`.

## 1. Môi trường (VERIFIED)
| Mục | Giá trị |
|---|---|
| Máy | Apple M1, 8 GB, macOS 26.6.2 |
| Xcode | 27.2 (27B52), dùng qua `DEVELOPER_DIR` (không đổi `xcode-select`; mặc định của hệ thống vẫn là CommandLineTools) |
| SDK | macOS 27.2, iPhoneOS 27.2, iPhoneSimulator 27.2 |
| Simulator | iPhone 18 Pro, iOS 27.2 (UDID `1508CB77-…`) |
| Thiết bị thật | iPhone 13 đã pair, nhưng **0 code-signing identity** trên máy → không chạy được trên thiết bị |
| Swift | 6.4.2 (Xcode) |
| Java | Temurin 21.0.13 |
| J2ObjC | 3.1 (git `1671e9afb`), **build từ source** trong phiên này |

## 2. Candidate được chọn (tối đa 2)
1. **E — Swift native selective port** (shared core viết lại bằng Swift).
2. **A — J2ObjC** (dịch shared core viết bằng Java).

GraalVM/Gluon và MobiVM không được tải theo lựa chọn của người dùng → NOT TESTED.

## 3. Thành phần đại diện (`java-core/src/nso/core`, Java 8 subset, viết mới, không copy code game)
| Thành phần | Đại diện cho legacy | Fixture |
|---|---|---|
| `Bytes.Reader/Writer` | `DataInputStream` big-endian, modified UTF-8 (`readUTF`) | Sinh tất định |
| `Codecs.parseRms/writeRms` | File `.rs` của MicroEmulator `RecordStoreImpl` | **6 file `.rs` thật do game tạo** trong macOS PoC (store cài đặt, không có dữ liệu tài khoản; bỏ `vjNJlink`) + 3 file hỏng |
| `Codecs.decodeFrames` | Handler message nhị phân (cmd + length + field) | Frame có tiếng Việt, `\u0000`, CJK, số âm, cmd lạ, frame bị cắt |
| `Codecs.decode/encodeLiteral` | Bộ giải mã chuỗi obfuscated `$d_*` (cùng cấu trúc thuật toán) | 4 chuỗi + 1 bản bị sửa |
| `Runtime.Lifecycle` | FSM lifecycle, `pauseSupported=false` theo phát hiện ở macOS | 11 event |
| `Runtime.FakeTimers` | Timer port tất định | periodic + one-shot + cancel |
| `Runtime.MemoryStore` + `storeContract` | Persistence contract (RMS) | CRUD, isolation, defensive copy |
| Dòng `ARITH` | Ngữ nghĩa số học Java (overflow, `>>>`, ép kiểu byte/char) | 9 phép |
| `ResourcePort` | `getResourceAsStream` | `fixtures/manifest.txt` |

Báo cáo chuẩn có 42 dòng, kết thúc bằng `DIGEST fnv1a64=c6afa6c85af8105f lines=41`.

## 4. Kết quả
| Đích | Build | Link | Chạy | Đúng (trùng Java byte-by-byte) | Trạng thái |
|---|---|---|---|---|---|
| Java JVM macOS arm64 (canonical) | ✔ | — | ✔ | (chuẩn) | VERIFIED |
| Swift macOS arm64 | ✔ | ✔ | ✔ | ✔ | **VERIFIED** |
| Swift iOS Simulator arm64 — CLI (`simctl spawn`) | ✔ | ✔ | ✔ | ✔ | **VERIFIED** |
| Swift iOS Simulator — `.app` (resource trong bundle, ghi `Documents` trong container sandbox, ký ad-hoc) | ✔ | ✔ | ✔ `simctl install/launch` | ✔ (cả stdout lẫn file Documents) | **VERIFIED** |
| Swift iPhoneOS arm64 (thiết bị) | ✔ | ✔ (Mach-O platform 2) | ✗ | — | Chạy: **BLOCKED** (signing) |
| J2ObjC translate shared core | ✔ 4 `.h/.m`, 2.175 dòng ObjC | — | — | — | **VERIFIED** |
| J2ObjC macOS arm64 | ✔ | ✔ | ✔ | ✔ | **VERIFIED** |
| J2ObjC iOS Simulator arm64 | ✔ | ✔ (cần thêm `-framework UIKit`) | ✔ `simctl spawn` | ✔ | **VERIFIED** |
| J2ObjC iOS device | — | — | — | — | NOT TESTED (signing BLOCKED) |
| J2ObjC dịch **source game decompile** (189 file) | ✗ dừng ở 100 lỗi front-end, sinh **0** file | — | — | — | **FAIL** (`logs/j2objc-translate-legacy-game.log`) |
| javac compile source game decompile | ✗ 435 lỗi cú pháp trong 12 file | — | — | — | **FAIL** (`evidence/javac-decompiled-game.log`) |

Kích thước binary (bytes, chưa strip; `results/build-artifacts.txt`):

| Binary | Kích thước |
|---|---|
| Swift macOS | 161.552 |
| Swift Simulator | 162.816 |
| Swift iPhoneOS | 177.856 |
| J2ObjC macOS | 42.200.416 |
| J2ObjC Simulator | 42.305.632 |

Kích thước J2ObjC lớn vì link `libjre_emul.a` toàn phần (78 MB static, arm64) với `-ObjC`; chưa thử dead-strip hay chỉ link các thư viện con (`libjre_core`…). **Không có số liệu về thời gian chạy hay năng lượng** vì chưa đo.

## 5. Sự cố toolchain gặp phải (VERIFIED, có log)
| # | Sự cố | Cách xử lý | Log |
|---|---|---|---|
| 1 | J2ObjC không còn binary release (3.1 không có asset; URL zip 3.1/3.0/2.8 trả 404; không có Homebrew formula) | Build từ source | `logs/j2objc-clone.log` |
| 2 | Xcode 27 clang: `-Wimplicit-const-int-float-conversion` + `-Werror` ở `java/util/Hashtable.m` | Knob chính thức `WARNINGS=-Wno-implicit-const-int-float-conversion` | `logs/j2objc-build.log` |
| 3 | SDK macOS 27.2: `method_getDescription` deprecated + `-Werror` (`java/lang/reflect/Method.m`, arch macosx64) | Thêm `-Wno-deprecated-declarations` | `logs/j2objc-build-2.log` |
| 4 | Code sinh ra là MRC; compile với `-fobjc-arc` gây `#error` | Compile không bật ARC (mặc định của J2ObjC) | `logs/clang-j2objc-*.log` |
| 5 | Link Simulator thiếu `_OBJC_CLASS_$_UIDevice` (từ `System.o` của jre_emul) | Thêm `-framework UIKit` | 〃 |
| 6 | `simctl launch` báo "No such process" khi app thoát quá nhanh | App chờ 1 s trước khi `exit` | `results/swift-iossim-app.raw` |
| 7 | Build chỉ cho `simulator64 macosx64` (arm64); chưa build `iphone64` | Có thể thêm khi đã có signing | `build-j2objc.sh` |

Thời gian build J2ObjC: translator ~1 phút; `jre_emul` 2 arch ~8 phút cho lần chạy đầu (theo timestamp trong log; máy còn chạy tác vụ khác). Kích thước source sau clone: 265 MB.

## 6. Diễn giải
- **Code Java mới viết theo subset sạch** chạy được trên iOS Simulator qua cả hai đường. Kết quả đúng bit, kể cả các chỗ dễ sai: modified UTF-8, `>>>`, overflow, ép kiểu byte/char, thứ tự timer, defensive copy.
- **Swift port** đơn giản nhất về toolchain, nhưng phải dịch tay (khoảng 440 dòng Swift cho khoảng 700 dòng Java) và phải xử lý ngữ nghĩa Java tường minh: Swift trap khi overflow, không có `>>>`, chuỗi là UTF-16.
- **J2ObjC** giữ được một nguồn Java duy nhất, nhưng toolchain phải tự build, dễ vỡ khi Xcode cập nhật (đã gặp 2 lỗi `-Werror` mới), và binary lớn nếu không tối ưu.
- **Không đường nào trong hai đường này chạy được game legacy**, vì cả hai cần source sạch. Game chỉ có bytecode dùng được, nên để chạy game cần AOT bytecode (spike I1 trong [roadmap](ios-port-roadmap.md)).

## 7. Không làm
GraalVM/Gluon, MobiVM, đo hiệu năng/năng lượng, thiết bị thật, renderer/MIDP host, kết nối mạng.
