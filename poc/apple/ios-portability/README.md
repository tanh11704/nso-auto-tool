# iOS portability PoC

Chứng minh shared core viết bằng Java (subset sạch) chạy đúng bit trên macOS ARM64 và iOS Simulator qua hai đường: **Swift port** và **J2ObjC**. Báo cáo: [docs/apple/ios-portability/](../../../docs/apple/ios-portability/handoff.md).

| Thư mục/file | Nội dung |
|---|---|
| `java-core/src/nso/core/` | Canonical Java: `Bytes`, `Codecs` (RMS `.rs`, frame, literal), `Runtime` (FSM, timer port, store contract), `CoreSelfTest` |
| `swift-core/Sources/` | Swift port 1:1 + CLI runner; `swift-core/AppMain/` là runner dạng `.app` + `Info.plist` |
| `j2objc-harness/main.m` | Entry point cho code do J2ObjC sinh ra |
| `fixtures/` | 6 file RMS `.rs` thật (store cài đặt do game tạo offline) + `manifest.txt` |
| `evidence/` | Phân tích bytecode game.jar: jdeps, external classes/members, phân loại class, case collisions, javac log |
| `build-j2objc.sh` | Build J2ObjC 3.1 từ source (arm64 Simulator + arm64 macOS) |
| `run-poc.sh` | Chạy toàn bộ và so khớp với output Java |
| `results/` | Output từng đích + `build-artifacts.txt` (phiên bản toolchain, kích thước, digest) |
| `logs/` | Log build/translate/link/run |
| `tools/j2objc-src/` | Source J2ObjC (đã tải, không sửa) và `dist/` build ra |

Kết quả lần chạy cuối: `TOTAL pass=5 fail=0`; tất cả có digest `c6afa6c85af8105f`.
