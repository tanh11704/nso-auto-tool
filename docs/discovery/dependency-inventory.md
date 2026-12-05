# Dependency inventory

## Mục đích và nguồn chứng cứ

Inventory **có sẵn trong workspace**, không resolve Maven/Gradle hay tải mạng. [Inventory máy đọc](../evidence/inventory.json), [hash gốc](../evidence/source-hashes.json), ZIP directory và source import là nguồn chứng cứ. Package xuất hiện không chứng minh version, đầy đủ license hoặc được load khi chạy.

## Thành phần và dependency direction

```mermaid
flowchart LR
 CLI[NSO-CLI Java source] --> ME[MICRO_NST.jar / MicroEmulator]
 CLI --> Game[game.jar / Java 8 classfiles]
 Game --> MIDP[MIDP LCDUI RMS IO API]
 ME --> MIDP
 ME --> AWT[AWT Swing ImageIO desktop]
 ME -. native reachability UNKNOWN .-> JNA[JNA packaged native dispatch]
 APK[APK Android wrapper] --> Loader[J2ME Loader classes]
 Loader --> DEX[Embedded game.jar -> converted.dex]
 Loader --> Android[Activity Context AndroidX]
 Loader -. optional paths UNKNOWN .-> Native[Android JNI audio 3D FFmpeg camera]
 X1[X1 JAR] --> MIDP
```

## Dependency table

| Component | Evidence | Version / runtime / completeness | Đánh giá |
|---|---|---|---|
| NSO-CLI | `NSO-CLI/src/NsoCli.java`, launcher `nso-cli`, `lib/*.jar` | Một Java source; binary CLI và runtime đi kèm; chi tiết [CLI audit](nso-cli-audit.md) | Không có Maven/Gradle dependency lock; pin SHA256 thay version tên file |
| Game MIDP | Manifest `NSO-CLI/lib/game.jar`, `legacy/NST_X1.jar`, APK `assets/game.jar` | Manifest CLDC-1.1/MIDP-2.0; classfiles **major 52 = Java 8** | Không đồng nhất Java8 bytecode với khả năng chạy thiết bị CLDC truyền thống |
| MicroEmulator | `NSO-CLI/lib/MICRO_NST.jar`, PC `microemu/org/microemu/**` | Manifest Main-Class `org.microemu.app.Main`; version chính xác UNKNOWN | `Main.java:19-51` import Swing/display; source reference, không mặc định rebuild được |
| MIDP implementation | PC `microemu/javax/microedition/{lcdui,midlet,io,rms,media,pki}` | Có source subset/implementation | JDK Java SE không cung cấp MIDP mặc định; classpath phải có emulator |
| JNA | PC `microemu/com/sun/jna/**`, MICRO_NST entries | Linux x86/x86-64/arm/aarch64 và nhiều ABI; Darwin x86-64/aarch64; Windows x86/x86-64/aarch64 payload | Presence VERIFIED; việc load khi startup và version matching UNKNOWN. Không quy thành native bắt buộc cho game core |
| Android J2ME Loader | APK `app-android/ru/playsoftware/j2meloader/**` | 3,110 Java wrapper files; `GameBootActivity.java:87-103` copy jar, dex conversion | Runtime Android; không thể dùng Android .so như Linux-host libraries |
| AndroidX / Kotlin / coroutines | APK source `androidx`, `kotlinx`, `defpackage`; ZIP META-INF `.version` | Package/metadata có; full dependency graph và exact versions chưa lập hết | Có nhiều transitive/decompiled classes; không mang cả wrapper sang VPS |
| Android FFmpeg | `com/arthenica/mobileffmpeg/Config.java:83-114` | Nạp cpufeatures/avutil/avcodec/mobileffmpeg tùy nhánh | JNI reachability từ game 2D UNKNOWN; không gán dependency FFmpeg bắt buộc |
| Android 3D/audio/camera | `javax/microedition/m3g/Platform.java:45`, `com/mascotcapsule/micro3d/v3/Utils.java:14`, `org/billthefarmer/mididriver/MidiDriver.java:8`, `androidx/camera/core/ImageProcessingUtil.java:12` | APK 56 `.so` trong 4 ABI: arm64-v8a, armeabi-v7a, x86, x86_64 | Optional capabilities theo code path; chưa thử native load |
| PC executable package | `legacy/NST_PC_V1.exe` | ZIP/self-extracting package; xem [repository audit](repository-audit.md) để biết JRE bundle | EXE Windows không phải executable macOS/Linux |
| Testing libraries trong APK | `LICENSE-junit.txt`, junit asset entries | Third-party bundled JUnit; không phải project test suite | Không coi presence JUnit là có automated tests |

## Resources, config, logging

Game jar có icon và binary/resource entries; source tree game chủ yếu `.java`, `tham-khao` text và `.DS_Store`, không chứa đầy đủ resource tree đã trích xuất. Thiếu resource ở **source export** không có nghĩa thiếu trong binary. Chưa inventory mọi `getResourceAsStream` và đối chiếu dynamic tên resource; completeness UNKNOWN.

RMS record serialization ví dụ `game/nso/GameMidlet.java:75-95`; X1 config `game/y.java:40...`. Android `GameBootActivity.java:50-73` ghi profile qua `Lp.d`, SharedPreferences, overrides `nst.analog`/`pb.log.buff`; `BuildConfig.java:8-15` embedded/full emulator true, server dex false. Logging: Java stack traces; Android `Log.w` tại `GameBootActivity.java:134`; MicroEmulator `org.microemu.log`. Rotation/redaction/durability chưa chứng minh.

## License và quyền sử dụng

**VERIFIED artifact** APK có `assets/licenses.html` (liệt kê Android support/Room với Apache License 2.0 trong phần đầu đã đọc), `LICENSE-junit.txt` (Eclipse Public License v1.0). Không tìm thấy file LICENSE/COPYING trong export source legacy; X1 và MICRO_NST ZIP không có tên entry license/copying/notice. Điều này không chứng minh không có nghĩa vụ license; cần đọc đầy đủ notices và xác nhận quyền game code trước khi phân phối. Manifest vendor là metadata, không phải cấp phép. Chưa đưa ra diễn giải pháp lý.

## Khuyến nghị, rủi ro, câu hỏi

Giữ artifact gốc và checksum, lập SBOM component/version/license khi có canonical upstream; không đoán version từ package. Trước PoC chỉ cần JDK + binary emulator/game đã pin, không cần Android SDK nếu đi desktop route. Chưa có dependency tải thêm. Native architecture phù hợp là điều kiện cần, chưa đủ chứng minh host compatibility. Liên quan: [buildability](buildability-report.md), [compatibility](../reverse-engineering/compatibility-matrix.md), [headless](../architecture/headless-feasibility.md).
