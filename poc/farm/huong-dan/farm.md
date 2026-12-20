# Chiến đấu và hồi sinh

[← Danh mục chức năng](../README.md) · Farm và vật phẩm

Chọn vai trò **Đánh quái**. Trong **Tàn sát**, chọn quái thường, tinh anh hoặc thủ lĩnh, rồi kiểm tra kỹ năng, tầm đánh, đánh theo nhóm và xử lý PK. Trong **Tính năng**, đặt hồi HP/MP, hồi sinh và hành vi khi đầy túi.

Để treo cơ bản, bật quái thường và [nhóm đồ cần nhặt](nhat-do.md). Có thể để tắt luyện đá, dọn túi và đập đồ. Nếu muốn đổi bãi theo cấp, thêm [khung map và khu](len-cap.md).

## Chết thì về làng rồi quay lại (Remap)

Đọc từ bytecode của `game.jar` đã ghim (VERIFIED bằng `javap`; nhãn từ menu Tự động gốc: `aM.bW` = "Remap", `aM.bL` = "Đánh theo nhóm"):

- Task đánh quái `w.F()`: nếu nhân vật chết (`c.a(aM)`: `cz<=0` hoặc trạng thái 14/5) thì **chỉ khi `aM.bW` bật** mới gọi `c.a(true)`; tắt thì `return` luôn, nhân vật nằm chết mãi. Trước đây website khoá Remap ở "chưa hỗ trợ", nên ô Đánh quái chết là đứng yên (đã gặp trên server thật: HP 0 nhiều phút ở map 16 khu 5).
- `c.a(true)`: nếu "Đánh theo nhóm" bật và trong nhóm có Quạt (phái 6) còn sống thì báo "Chờ hồi sinh" và đợi; nếu không thì về làng (`bK.di()`, gói lệnh -9). Sau khi hồi sinh, task `w` tự đi lại map `c.F` và khu `c.G`, là map và khu lúc bắt đầu up (`B.e(-1,map)` → `w.a(-1,map,cF.Y)`).
- Website: mục **"Chết thì về làng rồi quay lại map/khu up (Remap)"** trong Tính năng, chỉ cho ô Đánh quái. Quạt không chạy task của client nên bật cho Quạt bị từ chối (`REMAP_GRINDER_ONLY`).
- Task Tà Thú `v` cũng chỉ xử lý chết khi `aM.bW` bật. Task NV hằng ngày `o` luôn về làng (`c.a(false)`).
- Đã kiểm trên `game.jar` thật dưới sandbox chặn mạng (`PacketMappingTests`): `w.F()` thật với nhân vật HP 0 không gửi gì khi tắt, gửi đúng một lệnh về làng khi bật, task giữ map/khu. **Chưa kiểm trên server thật:** đường đi bộ từ làng về map up.
- **Quạt hồi sinh:** game chỉ cho hồi sinh **đồng đội**, nên Quạt chỉ đi hồi sinh ô Đánh quái khi hai nhân vật cùng nhóm. Nếu không cùng nhóm, ô Đánh quái chết thì Quạt không có skill hợp lệ để dùng và đứng ở điểm chờ. Lập nhóm bằng Nhóm / Buff (tự lập nhóm: ô Đánh quái mời, Quạt xin vào), hoặc bật Remap để ô Đánh quái tự về.
