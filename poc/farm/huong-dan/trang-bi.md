# Trang bị và đập đồ

[← Danh mục chức năng](../README.md) · Farm và vật phẩm

Mở **Hành trang** khi ô đã vào game để lấy ID, số ô và đối chiếu với món đang mặc. Tại **Lên cấp**, chọn quy tắc thay đồ theo cấp hoặc chấm điểm MP, HP, công và thủ.

Trong **Đập đồ**, để ID và số ô đều là -1 và tắt tháo đồ đang mặc nếu muốn tự chọn từ túi. Để chỉ định món, điền cả hai và chọn đúng loại trang bị. Đồ đang mặc cần đúng ô 0–9 và chỗ trống trong túi.

Kiểm tra cấp đích, cấp đá tối đa, dự trữ yên, số lần thử và chuỗi thất bại. **Chỉ dùng yên** bật mặc định. Tắt tùy chọn này có thể tiêu xu. Cẩn thận có thể tiêu lượng. Tỉ lệ phụ thuộc bảng của server.

## Chấm điểm phòng thủ

Chọn **Lên cấp → Ưu tiên chỉ số cày chay** để chỉnh riêng trọng số phòng thủ, kháng, né tránh và giảm sát thương. Mỗi trọng số từ 0 đến 20. Giá trị 0 bỏ điểm của nhóm đó. Mỗi dòng chỉ tính một lần và phải đang kích hoạt. Profile cũ lấy trọng số kháng từ trọng số thủ cũ, né và giảm sát thương mặc định là 1. So sánh cũ có thể đổi thứ tự vì né đòn trước đây dùng chung hệ số với chí mạng. Quy tắc giữ HP/MP vẫn được kiểm tra trước khi thay đồ.

## Chi tiết triển khai

- **Thay trang bị theo chỉ số thực (`LegacyInventory.Option` + `EquipmentScore`):**
  - Đọc trực tiếp các dòng chỉ số từ `aT.F` (`aU` → `bq.E/a/n`) với đúng điều kiện kích hoạt theo cấp nâng (`+4/+8/+12/+14/+16` và dòng ẩn `type=2, n=1`) như `bP.case.java`.
  - Hỗ trợ `equip.rule = SUSTAIN_MP_HP` (mặc định trong preset, giữ nguyên `LEVEL_HIGHER` cho profile cũ): ưu tiên MP > HP > Công đúng hệ phái > Thủ, và bật `keepHpMp` để không bao giờ lấy đồ cấp cao hơn bị thiếu HP hoặc MP (ví dụ 4x chỉ có MP) thay đè lên đồ 3x có đủ cả HP + MP.
- **Auto đập đồ theo cài đặt (`AutoUpgradePlanner` + `AutoUpgradeController` + `POST /api/slots/<id>/forge`):**
  - Client gốc chỉ có giao diện đập tay (`bP.aw(10)` / `fb()` / `fc()` / packet 21, trừ bước nhiệm vụ `Auto 20` trong `r.java`). Bộ tự động mới chọn trang bị dưới `targetLevel`, chọn tổ hợp đá ≤ `maxStoneLevel` ít lãng phí nhất để đạt trần tỉ lệ của từng cấp theo bảng server (`W`, `X/Y/Z`, `ab/ac/ad`, `ae`, `af`), hỗ trợ Cẩn thận/Bảo hiểm, dự trữ yên/lượng, chặn khoá đồ chưa khoá/dư đá trừ khi bật cờ cho phép, và dừng khi đạt `maxAttempts` hoặc `stopOnFailStreak`.
  - **Kiểm thử:** `EquipForgeTests.java` (pure logic, `Profiles`, `FarmDaemon` API + chạy với `game.jar` thật trong sandbox deny-all) và toàn bộ 15 suite `UI*.js` (gồm `UIPresetsTests.js`, `UIEquipForgeTests.js`) đã VERIFIED offline. Thao tác đập đồ và thay đồ trên server thật vẫn cần người dùng nghiệm thu live.
