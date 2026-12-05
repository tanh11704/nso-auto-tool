# So sánh các phiên bản

## Phạm vi và phương pháp

Đối chiếu source theo cấu trúc/call sites, không coi tên obfuscated là định danh xuyên phiên bản. Đếm file bằng `Path.rglob('*.java')`; so sánh bytes chỉ dùng để xác định trùng chính xác, không suy ra semantic equivalence. Binary ZIP được đọc offline; chưa chạy client.

## Kết quả VERIFIED

| Tiêu chí | APK game | PC game | X1 game |
|---|---|---|---|
| Java source | 192 | 192 | 191 |
| File `.case.java` | 84 | 84 | 83 |
| Launcher game | `nso.GameMidlet` | `nso.GameMidlet` | `nso.GameMidlet` |
| Lifecycle source | `nso/GameMidlet.java:21-45` | cùng path/lines | cùng path/lines, tên call khác |
| Canvas trong constructor | `cj` | `cj` | `ci` |
| Session + handler registration | `bD.a().a(bH.a())` | như APK | `bC.a().a(bG.a())` |
| Initial screen | `bX` | `bX` | `bW` |
| Startup hook | `cr.io/ip`, `B.aL` | như APK | `cq.in/io`, `B.aN` |
| Character references từ task | `aM.f()` | `aM.f()` | `aL.f()` |
| World / service / map references | `bP / bK / cF` | `bP / bK / cF` | `bO / bJ / cE` |
| Runtime platform | Android J2ME Loader wrapper | desktop MicroEmulator | J2ME emulator cần cung cấp |

Nguồn mapping: `game/nso/GameMidlet.java:21-45` mỗi bản; `game/p.java:11-15,97-127` mỗi bản. Mapping role từ các call này là HIGH, không đảm bảo mọi method cùng signature cùng behavior.

APK và PC có 192 relative path Java chung, chỉ **12 file giống bytes**. X1 và PC có 191 relative path chung, chỉ **1 file giống bytes**. Số byte khác không nói chức năng khác: synthetic keys, encrypted strings và decompiler artifacts làm diff nhiễu.

## Binary provenance

- `legacy/NST_APK_V1.apk` chứa `assets/game.jar`: 534 ZIP entries, 193 `.class`, tất cả major version 52 (Java 8). Manifest công bố CLDC-1.1/MIDP-2.0, entry `nso.GameMidlet`.
- `NSO-CLI/lib/game.jar`: cũng 534 entries / 193 Java-8 classes, nhưng **khác bytes** embedded APK. SHA-256 APK embedded: `06dbfc29aec868f4da719a69fe24032a081199328307fdd1570b7ce200c88c86`; CLI game: `aaf40eba6793fd1ad23c0acf81e73cd7b2fc5eca98ecc85b1a3677c06057d3de`.
- `legacy/NST_X1.jar`: 534 entries, 193 Java-8 classes, manifest MIDlet name X1 và `NST-GameID`; không đồng nhất với PC/APK chỉ vì entry name giống.
- Source export có 191/192 Java file trong khi binary có 193 classes; inner classes và API stubs làm quan hệ không 1:1. Không kết luận thiếu đúng 1/2 class bằng phép trừ này.

## Component candidate và trade-off

| Component | Candidate | Lý do / điều kiện |
|---|---|---|
| Worker binary ban đầu | CLI đi cùng `game.jar` + `MICRO_NST.jar` | Có launcher/source CLI và binary cùng workspace; phải pin hash, kiểm tra lifecycle offline trước; chưa chốt Accepted |
| Desktop bridge tham chiếu | PC microemu source | Có platform implementation; AWT/native phụ thuộc phải kiểm tra reachability |
| Android boot/reference | APK wrapper | `GameBootActivity.java:49-73,87-103` chứng minh display config và jar→dex. Không kéo Android dependency vào daemon Linux |
| Automation API/intent | `c`, `B`, `n`, `p` mỗi bản | Tận dụng qua adapter sau method mapping; không copy task chéo phiên bản không test |
| Packet handler đối chiếu | `tham-khao/*.java.txt` + `.javap.txt` | Tài liệu tự cảnh báo JADX tên/type có thể khác; bytecode là bước xác nhận khi source mâu thuẫn |
| Plugin core mới | Domain DTO riêng | Giảm tác động tên obfuscated đổi; hiện là đề xuất, không có source implementation |

## Unknown và công việc tiếp

Chưa xác minh packet compatibility với server, behavior parity mọi task, mọi resource path, mức ổn định qua soak test, version runtime thực tế tối thiểu của từng emulator. Không chọn nguyên một source làm “tốt nhất”; chọn binary PC candidate vì đường tích hợp hiện có và giữ X1/APK làm reference. Tính ổn định thấp/cao chưa đo được. Xem [feature inventory](feature-inventory.md), [ma trận](compatibility-matrix.md), [dependency inventory](../discovery/dependency-inventory.md).
