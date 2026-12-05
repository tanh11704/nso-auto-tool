# Audit repository thực tế

## Mục đích và phạm vi
Audit snapshot ngày 30/11/2026, không sửa source gốc. Workspace không phải Git repository tại thời điểm kiểm tra. Ba bản mod nằm dưới `legacy/`, khác sơ đồ ban đầu. Quét cấu trúc toàn bộ; đọc sâu các đường lifecycle/CLI/transport/render và automation được dẫn trong các tài liệu liên quan. Không tuyên bố đã đọc thủ công mọi dòng của 4.211 file Java.

## Kết quả đối chiếu
| Tiêu chí | NSO-CLI | NST_APK_V1 | NST_PC_V1 | NST_X1 |
|---|---|---|---|---|
| Vị trí | `NSO-CLI/` | `legacy/NST_APK_V1/` | `legacy/NST_PC_V1/` | `legacy/NST_X1/` |
| Java source | 1 file, 273 dòng | 192 game + 3.110 wrapper | 192 game + 525 emulator | 191 game |
| Ngôn ngữ | Java; launcher POSIX sh | Java decompile Android/J2ME | Java decompile J2ME/Java SE | Java decompile J2ME |
| Build script | README hướng dẫn javac/jar | Không tìm thấy Gradle/Maven project | Không tìm thấy Gradle/Maven project | Không tìm thấy Gradle/Maven project |
| Runtime artifact | 3 JAR trong lib | APK; game JAR nhúng | EXE ZIP tự chứa JAR và Windows JRE | JAR |
| Entry point | NsoCli.main | Source boot GameBootActivity; game nso.GameMidlet; manifest launcher chưa decode | org.microemu.app.Main; nso.GameMidlet | nso.GameMidlet |
| Java version | class major52; compile --release8 trên JDK21 thành công | embedded game major52; DEX wrapper, không suy ngược Java source target từ DEX | game major52; emulator hỗn hợp46/48/52; EXE JRE17.0.19 | major52 |
| Buildability | VERIFIED compile riêng CLI | Decompiled tree không phải buildable project | Decompiled tree không phải buildable project | Decompiled tree không phải buildable project |
| Dependency | MICRO_NST.jar | Android APIs, J2ME Loader, AndroidX/Kotlin và native libs | MicroEmulator, Java desktop, MIDP/CLDC; JNA đóng gói | Cần MIDP implementation; standalone jar không có emulator |
| Resource | game/emulator JAR có resource | APK giữ resources/DEX/native/game JAR | resource ở JAR nhúng; source tree chủ yếu Java | JAR có resources |
| Cấu hình | Script UTF-8, args; RMS memory | Wrapper Android preferences; game RMS | Emulator config/RMS; game static/RMS | Game RMS/static |
| Logging | stdout/stderr; không rotation | Android logging và game printStackTrace | Emulator Logger + game prints | Game prints |
| Test hiện có | Không tìm thấy test suite | Không tìm thấy test suite dự án | Có mã thư viện dạng test không đồng nghĩa suite chạy được | Không tìm thấy test suite |
| Source quality | Source ngắn, compile được | Artifact decompile, duplicate field, .Class reference | Tương tự; binary phải làm chuẩn | Tương tự; mapping khác PC |
| License | Không thấy license cấp quyền cho game/CLI | Có licenses.html, LICENSE-junit trong APK; chưa kết luận quyền game | JRE có legal entries; chưa xác minh license toàn bộ mod/emulator | Không thấy license trong JAR |

Số file/byte, imports và SHA256: [inventory](../evidence/inventory.json). Source/resource không có trong thư mục decompile không có nghĩa thiếu trong binary. Không suy ra build APK thành công từ `Created-By: Android Gradle 8.5.1`. APK có binary AndroidManifest.xml; chưa decode minSdk/targetSdk/permissions/launcher component trong lượt này. GameBootActivity là boot path nhìn thấy từ source, chưa chứng minh Android LAUNCHER manifest entry.

## Ma trận hệ điều hành
| Môi trường | CLI + PC JAR headless | Android wrapper | EXE PC | X1 JAR |
|---|---|---|---|---|
| macOS ARM64 | Compile/help verified trên Darwin arm64; full runtime UNKNOWN | Cần Android runtime, chưa test | Windows bundle, không native Mac | Cần emulator; chưa test |
| macOS x86_64 | INFERRED Java portable; chưa test | Cần Android runtime | Không native | Chưa test |
| Linux ARM64 | INFERRED có thể với JDK java.desktop và resources; cần PoC | Cần Android runtime | Không native | Cần emulator; chưa test |
| Linux x86_64 | Tương tự, chưa test | Cần Android runtime | Không native | Chưa test |
| Windows | Launcher sh cần thay; JAR portability chưa test | Cần Android runtime | Artifact nhắm Windows, chưa chạy | Chưa test |

MICRO_NST.jar có native JNA cho Darwin x86-64/aarch64 (`.jnilib`), Linux và Windows; chưa chứng minh đường headless bắt buộc tải chúng. JDK có native của chính JDK; “Java portable” không đảm bảo mọi optional path portable.

## Khuyến nghị và giới hạn
Ưu tiên binary PC hiện được CLI sử dụng cho PoC có kiểm soát, không chọn toàn bộ PC source làm codebase build mới. Giữ Android/X1 làm reference theo component. Chưa đủ bằng chứng về gameplay, resource consumption, server compatibility hoặc ổn định 24/7. Không thay license thiếu bằng giả định được phép phân phối.

## Câu hỏi mở và liên quan
Nguồn build upstream? Quyền sử dụng/phân phối? Có test server nào được phép? Xem [CLI audit](nso-cli-audit.md), [buildability](buildability-report.md), [comparison](../reverse-engineering/cross-version-comparison.md), [risk register](risk-register.md).
