# Nhặt đồ, luyện đá và dọn túi

[← Danh mục chức năng](../README.md) · Farm và vật phẩm

Mở **Nhặt / Lọc** trên ô Đánh quái. Ba công tắc dưới đây hoạt động riêng.

| Chức năng | Tác dụng | Mặc định profile mới |
|---|---|---|
| Nhặt đá | Lấy đá rơi từ cấp đã chọn, từ 1 đến 7 | Tắt, ngưỡng 1 |
| Luyện đá | Client dùng đá trong túi và yên, có thể rời bãi khi gần đầy túi | Tắt, đích 4 trong khoảng 4–7 |
| [Đập đồ](trang-bi.md) | Dùng nguyên liệu nâng trang bị | Tắt |

**Chỉ nhặt ID** được ưu tiên hơn bộ lọc nhóm. Xóa danh sách ID nếu muốn dùng nhóm. Luyện đá có thể dùng đá đã có dù tắt nhặt đá và không áp dụng dự trữ yên của Đập đồ. Khi chưa chắc nên giữ món nào, để dọn túi ở **Không xử lý**. Bán và vứt cả chồng có thể mất đồ vĩnh viễn.

## Plan C · Đánh quái và hành trang

- **Nhặt / Lọc** có các nhóm Yên, bình, đồ, đá, nhiệm vụ và SVC. `B.b(aW)` đọc `aM.bR/bP/bT/bQ/bU/bV`, ngưỡng `eC/eD/eF`. `loot.filter` khác rỗng thay toàn bộ nhóm. Do `c.h` có nhánh nhặt đặc biệt, wrapper trong bộ nhớ kiểm tra thêm `bK.Q(I)` theo mã vật rơi trong `bP.S`. Không sửa JAR gốc.
- **Tính năng → Khi hành trang đầy → Tự dọn** sử dụng `inventory.whenFreeBelow` (dưới 3 ô theo mặc định). Cần chọn một hành động trong **Nhặt / Lọc** và danh sách tương ứng. `NONE` là mặc định. `keep` luôn ưu tiên. Không xử lý đồ khóa, có hạn, đã nâng cấp, đang mặc hoặc đang dùng trong giao dịch. Bán và vứt cả chồng, không thể hoàn tác.
- `FarmTrip` dừng đánh trước khi đi. Bán tại làng qua `bK.s(II)`, cất qua `bK.E(I)`, vứt tại bãi qua `bK.R(I)`. Xác minh ô, đối tượng và thông tin món trước mỗi lần gửi. Chỉ tiếp tục khi ô trống và số ô trống tăng một. Không xác nhận trong 15 giây thì tạm dừng. Không tự gửi lại lệnh. `INVENTORY_CLEANED` đếm số ô đã xác nhận theo sold/stored/dropped. Không sắp xếp túi trong lúc dọn.
- **Tàn sát** cần bật ít nhất một loại quái. `w.F` lấy mặt nạ từ `aM.bG/bH/bI`. `c` đọc `bM` (TATL), `bK` (đổi khu, không đổi map luyện), `bY` (phân thân), `bJ` (né gần) và `bL` (nhóm). Chỉ đi theo trưởng nhóm nhìn thấy cùng bãi. Plan B vẫn chọn map luyện.
- `B.aw` gọi `c.D()` theo thứ tự bốn mẫu đan gốc. `B.aU` đọc `aM.bN` khi không đủ MP. `B.aq` cho phép `c.a(true)` hồi sinh bằng Lượng khi còn Lượng, bật cả Remap cho worker. Tất cả mặc định tắt. Không bật cho Quạt.
- **Xử lý PK** dùng tín hiệu đối phương có `dh` trỏ tới ID nhân vật (thông báo 68). Né tại cửa map xét người có thể tấn công trong phạm vi 120 mỗi trục trong 5 giây đầu bãi/khu. `combat.onPk` có NONE, CHANGE_ZONE và RETURN_VILLAGE (về làng rồi tạm dừng). Giãn cách 120 giây. Không suy luận PK từ tụt HP.

Kiểm thử offline qua `poc/desktop/test.sh`, FarmTests, UISettingsTests và kiểm tra descriptor. Chưa nghiệm thu live. Các điểm cần kiểm tra nằm trong [bàn giao Plan C](../../../docs/roadmap/review-2026-12/C-danh-quai-con-do.md).
