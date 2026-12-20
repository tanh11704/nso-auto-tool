# Quản lý mod JAR

[← Danh mục chức năng](../README.md) · Sử dụng website

Vào **Mod & chơi trực tiếp**. Chọn **game.jar (gốc)** nếu bạn chỉ muốn cấu hình farm. Với JAR khác, admin nhập tên hiển thị, chọn tệp và tải lên. Kiểm tra tên MIDlet, kích thước và SHA-256 của bản vừa thêm.

| Bạn muốn làm gì | Thao tác |
|---|---|
| Gán mod cho ô đã có | Dừng ô, mở phần tài khoản của ô, chọn bản mod và lưu. |
| Chơi với tài khoản đã lưu | Chọn đúng server và tài khoản, rồi bấm [Chơi](choi.md). Thao tác này tạo ô mới. |
| Điều chỉnh hành vi nhân vật | Dùng [cài đặt client](client.md) hoặc cấu hình theo ô trong [danh mục](../README.md). |
| Thay bản JAR | Tải bản mới, chuyển ô sang bản mới rồi mới xóa bản cũ khi hết tham chiếu. |
| Xử lý tệp không tương thích | Xem danh sách thành phần thiếu và dùng bản gốc nếu cần tiếp tục. |

Website quản lý các bản JAR và cấu hình của từng ô. Website không có trình sửa mã nguồn JAR. Mod vượt qua kiểm tra cấu trúc vẫn cần được kiểm chứng khi chạy.

## 2. Tải mod qua web và quy tắc tương thích (fail closed)
- Chỉ `admin` được tải mod `.jar` qua mục **Mod & Chơi trực tiếp trên web** (`POST /api/mods`, `Content-Type: application/java-archive`, giới hạn 16 MiB) hoặc xoá mod chưa gán cho ô nào (`DELETE /api/mods/<sha>`).
- Trước khi lưu vào `<state>/mods/`, `ModCompat` mở JAR trực tiếp (không nạp class) để kiểm:
  - `META-INF/MANIFEST.MF` có `MIDlet-1` (class tồn tại trong JAR) và `MIDlet-Name` (tên suite RMS là `suite-<MIDlet-Name>`, **INFERRED** từ `FileRecordStoreManager.getSuiteFolder()` của MicroEmulator).
  - Toàn bộ member descriptor trong `poc/farm/resources/farm/legacy-members.json` (khớp bởi `tooling/check_legacy_descriptors.py --check-manifest`).
  - Các đích patch trong RAM của `LegacyGuardAgent` (`bv.s`, `bP.x`) và `ObservedPatch` (`bK.F`, `bK.b`, `bK.a`).
- Mod không khớp bị từ chối fail closed với mã `409 MOD_INCOMPATIBLE` kèm danh sách member thiếu; bản copy nguyên vẹn của `game.jar` bị từ chối với `MOD_IS_BUILTIN` (dùng luôn mục `game.jar (gốc)` có sẵn).
- Lưu ý: kiểm tra trên mới xác minh cấu trúc bytecode/descriptor offline (**VERIFIED** offline). Hành vi thực tế của mod tuỳ chỉnh trên server thật vẫn là **UNKNOWN / INFERRED** cho tới khi người dùng nghiệm thu live. Chạy mod tuỳ chỉnh thật yêu cầu daemon ở chế độ `--mode live` (không dùng `--mode offline`/`p5`).
