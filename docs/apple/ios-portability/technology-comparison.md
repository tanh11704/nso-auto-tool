# Technology comparison — Java/J2ME runtime trên iOS

Ngày: 01/12/2026. Môi trường thử: Apple M1, macOS 26.6.2, Xcode 27.2 (iOS SDK 27.2, Simulator iOS 27.2 "iPhone 18 Pro"), Swift 6.3.2, Temurin 21.0.13. Toolchain được tải theo quyết định của người dùng: **chỉ J2ObjC** (build từ source). GraalVM/Gluon và MobiVM **không tải** → NOT TESTED.

Nguyên tắc: không công bố số hiệu năng chưa đo; không giả định APK có thể biên dịch thẳng thành IPA (APK = DEX + Android framework; không có toolchain chính thống nào làm việc này).

## 1. Trạng thái bảo trì / license (tra cứu 01/12/2026)
| Phương án | Trạng thái | License | Nguồn |
|---|---|---|---|
| A. J2ObjC | Còn hoạt động (repo cập nhật 30/11/2026); 3.1 là pre-release (08/2025); **không còn phát hành binary** — phải build từ source (JDK 21, Maven, Xcode, protobuf C++ cho thư viện protobuf) | Apache-2.0 (translator/jre_emul) | GitHub releases, guide "Building J2ObjC", thread "J2ObjC 2025 Roadmap" |
| B. GraalVM Native Image + Gluon Substrate | GraalVM tiếp tục phát hành (25.x năm 2026); iOS qua Gluon (GraalVM fork + Substrate). Chưa thấy nguồn 2026 xác nhận AWT trên iOS | GPLv2+CPE (CE) / Gluon có điều khoản riêng | gluonhq/substrate, tài liệu GraalVM |
| C. RoboVM/MobiVM | Fork cộng đồng; bản 2.3.23 (2025), repo đẩy gần nhất 04/2025; README nêu iOS 16/Xcode 14; có báo cáo app không chạy trên iOS 26 | GPLv2 (compiler) / Apache (runtime) — cần kiểm lại | github.com/MobiVM/robovm, Apple Developer Forums |
| D. Java ME runtime/emulator cho iOS | Không tìm thấy runtime J2ME duy trì, phân phối hợp lệ cho iOS; J2ME Loader chỉ có Android | — | — |
| E. Swift native selective port | Toolchain Apple chính thống | — | Đã build/chạy |
| F. C/C++ shared lib | Toolchain có sẵn (clang) | — | Không thử |
| G. Rust + C ABI | Cần cài rustup (không có) | — | Không thử |

## 2. Kết quả thực nghiệm
| Phương án | Build | Chạy macOS ARM64 | Chạy iOS Simulator | Chạy iPhone thật | Ghi chú |
|---|---|---|---|---|---|
| A. J2ObjC | **VERIFIED** build từ source (sau 2 lỗi `-Werror` mới của Xcode 27, xử lý bằng knob `WARNINGS`) | **VERIFIED** — trùng Java | **VERIFIED** (`simctl spawn`, cần `-framework UIKit`) — trùng Java | **NOT TESTED** (0 signing identity) | Dịch shared core: VERIFIED. Dịch source game decompile: **FAIL** (dừng ở 100 lỗi front-end, 0 file sinh ra) |
| B. GraalVM/Gluon | NOT TESTED (không tải) | — | — | — | Dùng được bytecode; cần cấu hình closed-world |
| C. MobiVM | NOT TESTED | — | — | — | Dùng được bytecode; rủi ro tương thích iOS mới |
| D. J2ME runtime iOS | Không có ứng viên | — | — | — | — |
| E. Swift port | **VERIFIED** | **VERIFIED** — output trùng Java byte-by-byte | **VERIFIED** — CLI (`simctl spawn`) và `.app` (resource trong bundle, ghi Documents trong sandbox) | Compile+link `arm64-apple-ios17.0`: VERIFIED; chạy: **BLOCKED** (signing) | 42/42 dòng trùng, digest `c6afa6c85af8105f` |
| F/G | NOT TESTED | — | — | — | — |

## 3. So sánh theo tiêu chí
Thang: ✅ tốt · ◐ một phần/có điều kiện · ✗ không · ? chưa kiểm. Mục có (V) = verified trong PoC; còn lại INFERRED từ tài liệu/kiến trúc.

| Tiêu chí | A J2ObjC | B GraalVM/Gluon | C MobiVM | D J2ME iOS | E Swift port | F C/C++ | G Rust | H Hybrid (B/C cho game + Swift UI) |
|---|---|---|---|---|---|---|---|---|
| Tái dùng Java source | ✅ cho code sạch (V); ✗ cho game decompile (V) | ✅ | ✅ | — | ✗ (dịch tay) | ✗ | ✗ | ✅ |
| Tái dùng bytecode (game.jar) | ✗ (cần source) | ✅ (AOT từ bytecode) | ✅ | ✅ nếu có | ✗ | ✗ | ✗ | ✅ |
| Tương thích J2ME (MIDP) | ✗ tự viết MIDP | ✗ tự viết MIDP | ✗ tự viết MIDP | ✅ | ✗ | ✗ | ✗ | Tự viết MIDP subset (~25 class) |
| Reflection | ◐ (cần metadata) | ◐ (closed-world config) | ✅ | — | — | — | — | Game gần như không dùng (V) |
| Threading | ✅ (NSThread) | ✅ | ✅ | — | ◐ (viết lại) | ✅ | ✅ | ✅ |
| Resource loading | ✅ (bundle) | ✅ (resource config) | ✅ | — | ✅ (V bundle) | ✅ | ✅ | ✅ |
| Runtime size | ? (jre_emul lớn) | ? | ? | — | Nhỏ (binary Swift; chưa đo bằng số) | — | — | ? |
| Native ARM64 | ✅ | ✅ | ✅ | — | ✅ (V) | ✅ | ✅ | ✅ |
| iOS device | ◐ | ◐ | ◐ (iOS mới?) | — | ◐ (compile V, chạy BLOCKED) | — | — | ◐ |
| Simulator | ✅ (V) | ? | ? | — | ✅ (V) | — | — | ? |
| macOS | ✅ | ✅ | ◐ | — | ✅ (V) | ✅ | ✅ | ✅ |
| AOT compatibility với host hiện tại (MicroEmulator) | ✗ (AWT/classloader) | ✗ nguyên trạng (classloader động, AWT) | ◐ | — | — | — | — | Phải thay host |
| Build complexity | Cao (tự build toolchain, lỗi Xcode 27 đã gặp) | Cao (Gluon/Maven/GraalVM fork) | Trung bình–cao | — | Thấp (V) | Trung bình | Trung bình | Cao |
| Maintainability | ◐ (mã sinh ra) | ◐ | ✗ (cộng đồng nhỏ) | — | ✅ nhưng nhân đôi logic | ◐ | ◐ | ◐ |
| Debugging | ◐ (debug ObjC sinh ra) | ◐ | ◐ | — | ✅ Xcode/LLDB | ✅ | ✅ | ◐ |
| Energy overhead | Chưa đo | Chưa đo | Chưa đo | — | Chưa đo | Chưa đo | Chưa đo | Chưa đo |
| Thời gian tới prototype chạy game | Rất dài (cần source game sửa tay) | Trung bình–dài (MIDP host + config AOT) | Trung bình–dài | — | Rất dài (viết lại game) | Rất dài | Rất dài | Trung bình–dài |

## 4. Đánh giá
- **Muốn chạy chính game legacy trên iOS thì phải đi đường bytecode → AOT (B hoặc C), cộng với một MIDP host mới không dùng AWT.** Lý do (VERIFIED): source decompile không compile được (cả javac lẫn J2ObjC front-end), 84 cặp class trùng tên theo hoa/thường, và game không dùng reflection nên rất hợp với AOT closed-world. B/C chưa được thử, nên đây vẫn là **INFERRED**. Bước tiếp theo nhỏ nhất là spike GraalVM Native Image trên macOS (B21).
- **Cho shared core mới viết (lifecycle, codec, contract):** J2ObjC và Swift **đều đã được chứng minh end-to-end trên iOS Simulator**, cho output trùng Java byte-by-byte. Swift có toolchain nhẹ và binary nhỏ (~160 KB) nhưng phải dịch tay. J2ObjC giữ được một nguồn Java nhưng toolchain phải tự build, đã gặp 2 lỗi `-Werror` với Xcode 27, và binary chưa tối ưu ~42 MB.
- **D không có ứng viên.** F/G không đem lại lợi ích, vì không giải quyết được việc chạy bytecode game.
- **Độ phức tạp thấp nhất để có code chạy trên iOS: E (Swift)**, nhưng chỉ cho phần core/platform, không cho game. **Độ phức tạp thấp nhất để chạy game: H** = AOT bytecode (B) + MIDP host + UI Swift. Phương án này chưa được kiểm chứng.

## Nguồn tham khảo
- J2ObjC releases: https://github.com/google/j2objc/releases
- Building J2ObjC: https://developers.google.com/j2objc/guides/building-j2objc
- J2ObjC 2025 Roadmap: https://groups.google.com/g/j2objc-discuss/c/RbdLUtfSqys
- Bazel support for J2ObjC: https://groups.google.com/g/j2objc-discuss/c/m6CgxblV6wY
- Gluon Substrate: https://www.github.com/gluonhq/substrate
- GraalVM AWT/Swing native libs: https://bugs.openjdk.org/browse/JDK-8267234
- MobiVM: https://github.com/MobiVM/robovm, iOS/Xcode compatibility wiki: https://github.com/MobiVM/robovm/wiki/ongoing-iOS-and-XCode-compatibility
- Apple forum (MobiVM 2.3.23 trên iOS 26): https://developer.apple.com/forums/thread/840677
