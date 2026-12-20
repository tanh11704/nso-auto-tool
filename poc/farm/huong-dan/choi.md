# Chơi trực tiếp

[← Danh mục chức năng](../README.md) · Sử dụng website

Khởi động ô, điều khiển bằng bàn phím hoặc cảm ứng, FPS và kích thước màn hình.

## 4. Chơi trực tiếp trên web (`/play.html#slot=XX`)
- Nút **Chơi** trên mỗi dòng mod gọi `POST /api/play` tạo một ô trống mới (`01`..`16`) gán mod + tài khoản đã chọn, khởi động ô và mở link `/play.html#slot=XX` ở tab mới; các ô auto khác chạy độc lập, thao tác tay không tạm dừng auto của ô.
- Luồng hình liên tục `GET /api/slots/<id>/stream?fps=5|10|15|20` (mặc định 15 FPS, nhớ theo trình duyệt, bản ghi 4-byte độ dài big-endian + PNG chỉ gửi khi đổi frame, keepalive 0-byte mỗi 2 giây) vẽ lên `<canvas>`.
- Điều khiển thật (`play-key`, `play-pointer`, `play-release`, giới hạn 40 lệnh/giây mỗi ô, worker tự nhả phím giữ quá 15 giây):
  - Bàn phím: mũi tên (`UP/DOWN/LEFT/RIGHT`), `Enter`/`Space` (`FIRE`), `0`–`9` và numpad, `*` (`STAR`), `#` (`POUND`), `F1`/`Q` (`SOFT1`), `F2`/`E` (`SOFT2`); nhả toàn bộ khi mất focus/chuyển tab (`blur`/`visibilitychange`).
  - Chuột/chạm: `pointerdown` / `pointermove` / `pointerup` trên `<canvas>`, cộng thêm bàn phím ảo cho điện thoại.
- **Kiểm thử offline (`poc/farm/test-mods.sh`):** chạy `ModPlayTests`, `FarmTests`, `MappingTests`, `node --check` và toàn bộ các suite `UI*Tests.js` (bao gồm `UIPlayTests.js`, `UIModsTests.js`) ở chế độ fake/offline với build cô lập; log lưu tại `poc/farm/results/mods-last-run.txt`.

## Màn hình game: kích thước và ẩn thông tin phụ (08/12/2026)

- **Cài đặt → Màn hình** của từng ô: kích thước màn hình game (176×220 gốc, 240×320, 360×640, 480×640, 480×800, 640×360, 800×480, 1280×720) và “Ẩn thông tin phụ”. Áp dụng khi worker khởi động (bắt đầu/chạy lại ô); kích thước khác danh sách bị từ chối (`INVALID_SCREEN_SIZE`).
- Kích thước: worker chạy MicroEmulator với `--resizableDevice W H`; client tự dàn giao diện theo kích thước canvas (`cj.T()/S()` = `getWidth/getHeight`, hệ số zoom 1), nên màn hình lớn hơn thấy nhiều map hơn. Không sửa jar.
- Ẩn thông tin phụ: `LegacyGuardAgent` thay thân `bP.x(LaL;)V` (cột chữ bên trái: biểu tượng hiệu ứng, trạng thái auto, Quái/TA/TL, gợi ý nhiệm vụ, thông báo) bằng `return`, chỉ trong bộ nhớ, ghim theo tên + descriptor + non-static; không khớp thì worker dừng (exit 78). Snapshot báo `hudHidden`; ô bật tuỳ chọn mà game không có bản vá thì dừng với `HUD_PATCH_FAILED`.
- Frame lớn: chỉ lệnh `frame` được nhận phản hồi tới 8 MiB (các lệnh khác vẫn giới hạn JSON 64 KiB).
- **Đã kiểm:** `PacketMappingTests` vá `bP` thật và JVM xác minh được class; offline (sandbox chặn mạng) worker có agent chạy 800×480 và báo `hudHidden=true`. **Live 08/12/2026:** ô 01 chạy 800×480 + ẩn thông tin phụ, vào game, làm xong NV hằng ngày, về Núi Ontake khu 0 và đánh quái; frame 800×480 khoảng 90 KB.
