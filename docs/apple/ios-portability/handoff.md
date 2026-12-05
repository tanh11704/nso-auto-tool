# Handoff — iOS portability investigation

Ngày: 01/12/2026. Phạm vi file đã ghi: chỉ `poc/apple/ios-portability/` và `docs/apple/ios-portability/`. Không sửa tài liệu chung, ADR chung hay source gốc.

## Đọc theo thứ tự
1. [Source portability audit](source-portability-audit.md)
2. [Incompatible API inventory](incompatible-api-inventory.md)
3. [Technology comparison](technology-comparison.md)
4. [Portability PoC report](portability-poc-report.md)
5. [Shared core design](shared-core-design.md)
6. [iOS port roadmap](ios-port-roadmap.md)
7. [Proposed ADR-012](proposed-adr.md)

## Tái lập
```sh
cd poc/apple/ios-portability
./build-j2objc.sh   # chỉ lần đầu; build J2ObjC 3.1 từ tools/j2objc-src (cần mạng cho Maven), ~10 phút
./run-poc.sh        # Java → Swift (macOS, Simulator CLI, Simulator .app, iphoneos build) → J2ObjC (macOS, Simulator); in PASS/FAIL
```
- Xcode dùng qua `DEVELOPER_DIR=/Applications/Xcode.app/Contents/Developer`. Máy vẫn để `xcode-select` trỏ vào CommandLineTools; không thay đổi.
- Simulator mặc định: thiết bị iPhone khả dụng đầu tiên. Có thể đặt `NSO_SIM_UDID`.
- Lần chạy cuối: `logs/run-poc.log` → `TOTAL pass=5 fail=0`.

## Trạng thái
| Hạng mục | Trạng thái |
|---|---|
| Swift shared core: macOS / Simulator CLI / Simulator `.app` | VERIFIED |
| J2ObjC shared core: macOS / Simulator | VERIFIED |
| Build iPhoneOS (Swift) | VERIFIED compile+link; chạy BLOCKED vì không có signing identity |
| J2ObjC / javac trên source game decompile | FAIL (có log) |
| GraalVM/Gluon, MobiVM | NOT TESTED (không được phép tải) |
| Game legacy chạy trên iOS | NOT TESTED; cần spike AOT (roadmap I1) |

## Việc cần người dùng quyết định
1. Có cho phép tải **GraalVM** (và Gluon Substrate) để chạy spike I1 trên macOS không?
2. Có muốn cấu hình **signing** (Personal Team hoặc tài khoản developer) để thử trên iPhone 13 không? Mình không tự làm việc này.
3. Có chấp nhận ADR-012 (đề xuất) không?

## Lưu ý cho agent macOS PoC
- Fixture RMS lấy từ `/private/tmp/nso-poc/r1/home/.microemulator/suite-nsotien/` (game tạo khi chạy offline). Đã bỏ `vjNJlink.rs` vì có thể chứa địa chỉ server.
- Một phát hiện liên quan tới macOS: 84 cặp class trùng tên theo hoa/thường trong game.jar. Bung jar ra APFS (mặc định không phân biệt hoa/thường) sẽ làm mất file. MicroEmulator đọc thẳng từ jar nên không bị ảnh hưởng, nhưng mọi công cụ bung class ra đĩa đều sẽ gặp lỗi này.
- `tools/j2objc-src/` nặng khoảng 265 MB source cộng thêm phần build; có thể xoá nếu không tiếp tục hướng J2ObjC (`build-j2objc.sh` tái tạo được).
