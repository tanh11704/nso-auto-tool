# Proposed ADR — iOS runtime strategy

Tài liệu này nằm trong `docs/apple/ios-portability/` (không sửa các ADR chung). Nếu được chấp nhận, nên chuyển thành `docs/adr/ADR-012-ios-runtime-strategy.md`.

## ADR-012 (đề xuất): iOS Runtime Strategy

- Status: **Proposed**, chưa được phê duyệt.
- Ngày: 01/12/2026.

### Context
- Logic game chỉ tồn tại ở dạng **bytecode** `game.jar` (Java 8, obfuscated). Source decompile không compile được: javac báo 435 lỗi cú pháp, J2ObjC dừng ở 100 lỗi và không sinh file nào. Ngoài ra có 84 cặp class trùng tên khi bỏ phân biệt hoa/thường.
- Game có bề mặt nền tảng nhỏ: khoảng 25 class MIDP, 13 method `Graphics`, không reflection động, không audio, không AWT.
- Host hiện tại (MicroEmulator) dựa vào AWT và classloading/bytecode rewrite lúc runtime, nên không dùng được trên iOS.
- iOS không có HotSpot/JIT, không cho sinh code lúc runtime, không cho spawn process.
- PoC: Swift port của shared core cho output trùng Java trên macOS và iOS Simulator. J2ObjC dịch được code sạch, nhưng toolchain phải tự build và đã vướng lỗi với Xcode 27.

### Decision đề xuất
1. **Game chạy bằng bytecode qua AOT** (GraalVM Native Image/Gluon là ứng viên đầu, MobiVM là ứng viên phụ), trên **MIDP host mới viết bằng Java thuần, không AWT**. Host này dùng chung cho macOS (JVM) và iOS (AOT).
2. **Shared core viết bằng Java (canonical)** nếu bước I1/I3 của roadmap PASS. Nếu không, chuyển shared core sang Swift (đã chứng minh khả thi).
3. **Không dùng J2ObjC cho game.** J2ObjC chỉ là phương án tuỳ chọn cho shared core khi cần tích hợp Objective-C/Swift sâu.
4. **Không rewrite toàn bộ game client.**
5. UI và lifecycle riêng cho từng nền tảng (SwiftUI/UIKit trên iOS; CLI và worker process trên macOS).

### Alternatives
J2ObjC toàn bộ (bị loại vì source hỏng); MobiVM làm chính (rủi ro bảo trì với iOS mới); viết lại bằng Swift (chi phí rất cao, không có evidence cần làm); C/C++/Rust core (không giải quyết được việc chạy bytecode).

### Consequences
- Tích cực: giữ đúng hành vi game; một host MIDP dùng cho cả hai nền tảng; shared core không bị nhân đôi.
- Tiêu cực: toolchain AOT cho iOS phức tạp, chưa kiểm chứng; phải tự viết host MIDP (renderer, form UI); lifecycle iOS cần cơ chế dừng game loop mới.

### Evidence
[Source audit](source-portability-audit.md), [API inventory](incompatible-api-inventory.md), [technology comparison](technology-comparison.md), [PoC report](portability-poc-report.md), macOS PoC (`docs/poc/final-poc-report.md`).

### Revisit conditions
- Spike I1 (GraalVM trên macOS) FAIL vì classloading/AOT: đánh giá lại MobiVM hoặc selective port.
- Tìm được source gốc compile được của game: J2ObjC trở lại thành ứng viên.
- Apple đổi chính sách liên quan tới interpreter/AOT.
