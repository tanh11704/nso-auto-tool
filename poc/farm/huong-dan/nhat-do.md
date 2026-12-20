# Nhặt đồ, luyện đá và dọn túi

[← Danh mục chức năng](../README.md) · Farm và vật phẩm

Mở **Nhặt / Lọc** trên ô Đánh quái. Ba công tắc dưới đây hoạt động riêng.

| Chức năng | Tác dụng | Mặc định profile mới |
|---|---|---|
| Nhặt đá | Lấy đá rơi từ cấp đã chọn, từ 1 đến 7 | Tắt, ngưỡng 1 |
| Luyện đá | Client dùng đá trong túi và yên, có thể rời bãi khi gần đầy túi | Tắt, đích 4 trong khoảng 4–7 |
| [Đập đồ](trang-bi.md) | Dùng nguyên liệu nâng trang bị | Tắt |

**Chỉ nhặt ID** được ưu tiên hơn bộ lọc nhóm. Xóa danh sách ID nếu muốn dùng nhóm. Luyện đá có thể dùng đá đã có dù tắt nhặt đá và không áp dụng dự trữ yên của Đập đồ. Khi chưa chắc nên giữ món nào, để dọn túi ở **Không xử lý**. Bán và vứt cả chồng có thể mất đồ vĩnh viễn.

## Kiểm soát đá và yên

**Chỉ bắt đầu khi yên cao hơn** là ngưỡng kiểm tra theo từng nhịp của ô. Giá trị 0 giữ nguyên hành vi cũ. Với giá trị 50.000, hệ thống chỉ bật cờ luyện khi đang farm, có trên 50.000 yên và không bận chuyến dọn túi hoặc đập đồ. Client vẫn có thể hoàn thành lô đã bắt đầu và tiêu xuống dưới 50.000. Nếu cần giữ số dư tuyệt đối, tắt luyện đá.

Trong **Dọn hành trang**, chọn **Cất rương**, bấm thêm đá cấp 4–7 hoặc 5–7, kiểm tra danh sách rồi bật **Tính năng → Khi hành trang đầy → Tự dọn**. Hệ thống ưu tiên đá cấp cao đủ điều kiện trước vật phẩm khác tới khi đủ chỗ trống. Các nút thêm ID không tự thay đổi chế độ bán hoặc vứt. Kiểm tra riêng các danh sách này để tránh chọn nhầm.

## Tìm nguyên liệu sự kiện

Mở **Nhặt / Lọc → Vật phẩm sự kiện và cấp quái**. Chọn theo tên hoặc ID từ danh mục của chính server. Danh sách gợi ý hiện tối đa 12 kết quả mỗi lần, ID lớn trước. Chọn một mục sẽ thêm ID vào bộ lọc hiện tại. Khi lọc theo ID, nhớ chọn cả những vật phẩm khác bạn muốn nhặt.

Đặt độ lệch cấp rồi bấm **Kiểm tra bãi hiện tại** khi nhân vật đã vào game. Mặc định ±5 là giá trị tham khảo do người dùng đề xuất. Kết quả dựa vào các mức cấp thấp nhất và cao nhất đã ghi nhận trên map cùng phiên bản. Công cụ không xác nhận luật rơi đồ hay tự ghép vật phẩm.

## Plan C · Đánh quái và hành trang

- **Nhặt / Lọc** có các nhóm Yên, bình, đồ, đá, nhiệm vụ và SVC. `B.b(aW)` đọc `aM.bR/bP/bT/bQ/bU/bV`, ngưỡng `eC/eD/eF`. `loot.filter` khác rỗng thay toàn bộ nhóm. Do `c.h` có nhánh nhặt đặc biệt, wrapper trong bộ nhớ kiểm tra thêm `bK.Q(I)` theo mã vật rơi trong `bP.S`. Không sửa JAR gốc.
- **Tính năng → Khi hành trang đầy → Tự dọn** sử dụng `inventory.whenFreeBelow` (dưới 3 ô theo mặc định). Cần chọn một hành động trong **Nhặt / Lọc** và danh sách tương ứng. `NONE` là mặc định. `keep` luôn ưu tiên. Không xử lý đồ khóa, có hạn, đã nâng cấp, đang mặc hoặc đang dùng trong giao dịch. Bán và vứt cả chồng, không thể hoàn tác.
- `FarmTrip` dừng đánh trước khi đi. Bán tại làng qua `bK.s(II)`, cất qua `bK.E(I)`, vứt tại bãi qua `bK.R(I)`. Xác minh ô, đối tượng và thông tin món trước mỗi lần gửi. Chỉ tiếp tục khi ô trống và số ô trống tăng một. Không xác nhận trong 15 giây thì tạm dừng. Không tự gửi lại lệnh. `INVENTORY_CLEANED` đếm số ô đã xác nhận theo sold/stored/dropped. Không sắp xếp túi trong lúc dọn.
- **Tàn sát** cần bật ít nhất một loại quái. `w.F` lấy mặt nạ từ `aM.bG/bH/bI`. `c` đọc `bM` (TATL), `bK` (đổi khu, không đổi map luyện), `bY` (phân thân), `bJ` (né gần) và `bL` (nhóm). Chỉ đi theo trưởng nhóm nhìn thấy cùng bãi. Plan B vẫn chọn map luyện.
- `B.aw` gọi `c.D()` theo thứ tự bốn mẫu đan gốc. `B.aU` đọc `aM.bN` khi không đủ MP. `B.aq` cho phép `c.a(true)` hồi sinh bằng Lượng khi còn Lượng, bật cả Remap cho worker. Tất cả mặc định tắt. Không bật cho Quạt.
- **Xử lý PK** dùng tín hiệu đối phương có `dh` trỏ tới ID nhân vật (thông báo 68). Né tại cửa map xét người có thể tấn công trong phạm vi 120 mỗi trục trong 5 giây đầu bãi/khu. `combat.onPk` có NONE, CHANGE_ZONE và RETURN_VILLAGE (về làng rồi tạm dừng). Giãn cách 120 giây. Không suy luận PK từ tụt HP.

Kiểm thử offline qua `poc/desktop/test.sh`, FarmTests, UISettingsTests và kiểm tra descriptor. Chưa nghiệm thu live. Các điểm cần kiểm tra nằm trong [bàn giao Plan C](../../../docs/roadmap/review-2026-12/C-danh-quai-con-do.md).

## Bán trang bị khác hệ

Trên ô Đánh quái, vào **Nhặt / Lọc → Dọn hành trang → Thao tác → Bán trang bị khác hệ**. Chọn hệ giữ lại, mặc định **Thủy**. Thêm ID ngoại lệ vào **Luôn giữ**. Đặt ngưỡng ô trống, chọn làng rồi bật **Tính năng → Khi hành trang đầy → Tự dọn** và lưu.

Khi số ô trống thấp hơn ngưỡng, nhân vật về làng và bán hết trang bị hợp lệ của hai hệ còn lại. Chọn Thủy sẽ bán Hỏa và Phong. Chế độ này bỏ qua danh sách **Cho phép bán** của chế độ bán theo ID. Giao dịch không thể hoàn tác.

Đồ khóa, có hạn, đã nâng, đang mặc, chưa rõ hệ, xếp chồng hoặc thuộc danh sách Luôn giữ được bảo vệ. Chọn **Không xử lý** và tắt Tự dọn để ngừng dọn túi. Việc nhặt đồ độc lập với chọn hệ.

## Đánh dấu bán khi hồi sinh

Mở **Hành trang**, chọn nhân vật đang chạy, mở món trong túi và chọn **Đánh dấu bán khi hồi sinh**. Kiểm tra số lượng trước khi xác nhận vì lệnh bán áp dụng cho cả chồng. Có thể chọn **Bỏ đánh dấu** trước khi bán. Nút chỉ xuất hiện với món đủ điều kiện. Khi bật bán khác hệ, hệ giữ lại và trang bị chưa rõ hệ vẫn được bảo vệ.

Dấu gắn với đúng món và ô túi trong phiên worker hiện tại. Khi đổi món, số lượng hoặc khởi động lại worker, hãy đọc lại túi và kiểm tra dấu. Món đánh dấu được dành cho lần hồi sinh ở làng, bỏ qua khi dọn túi thông thường. Hồi sinh tại bãi không kích hoạt bán. Chương trình chờ xác nhận từng ô trống trước khi gửi lệnh tiếp theo. Xem kết quả trong nhật ký MARKED_SALES.

### Khi chưa thấy hệ

Hành trang tự đọc chi tiết từng trang bị từ máy chủ theo vị trí trong túi hoặc trên người. Hai món cùng ID có thể khác hệ. Khi còn thiếu dữ liệu, giao diện kiểm tra mỗi 2 giây trong phút đầu, sau đó mỗi 10 giây khi cửa sổ còn mở. Mở món chưa tải hoặc bấm **Đọc lại thuộc tính** để kiểm tra ngay. Khi bật bán khác hệ, ô farm tự đọc trang bị trong túi ngay cả khi đóng web. Mỗi ô nhân vật gửi tối đa một yêu cầu tra hệ mỗi giây, tối đa ba lần cho cùng một món chưa có phản hồi trong phiên. Bộ lọc bán khác hệ giữ lại cả món chưa tải xong và món đã tải nhưng mã hệ không xác định.
