# Tra cứu dữ liệu game

[← Danh mục chức năng](../README.md) · Sử dụng website

Map, khu, NPC, quái, vật phẩm, kỹ năng và dữ liệu riêng từng server.

## Đối chiếu website và dữ liệu tra cứu

- Mở **Đối chiếu chức năng** để tra menu client và tab web gần nhất. Cấu hình chia theo Farm, Vật phẩm, Hoạt động và Khác. Mục chỉ có trong app cần client đang chạy.
- Trong **Nhặt / Lọc**, nhặt đá có công tắc riêng và mặc định tắt. Danh sách ID có ưu tiên cao hơn các nhóm nhặt. Đập đồ mặc định tắt, chỉ dùng yên. Để tự chọn trong túi, đặt cả ID lẫn số ô là -1 và bỏ chọn tháo đồ đang mặc. Bỏ giới hạn chỉ dùng yên có thể tiêu xu. Cẩn thận có thể tiêu lượng.
- **Hành trang** chỉ đọc khi nhân vật trong game. Người có quyền điều khiển ô xem được số ô, ID và thuộc tính, đối chiếu với trang bị cùng loại. Viewer không được đọc.
- **Tra cứu** dùng dữ liệu theo server. Menu NPC lấy từ danh mục client, có thể khác menu động. Vị trí và cấp quái chỉ được ghi nhận sau khi nhân vật ở ổn định trong map và khu. Dữ liệu số lưu trong `atlas/<server>.json` theo phiên bản bản đồ. Giá quan sát có thể đã đổi. Danh sách kỹ năng giới hạn ở kỹ năng hỗ trợ có trong snapshot.
- [Bảng đối chiếu](../../../docs/roadmap/review-2026-12/I-doi-chieu-website.md) có thể kiểm tra offline bằng `python3 tooling/audit_web_mapping.py --check` từ thư mục gốc. Khi sửa giao diện, xem lại thay đổi trước khi cập nhật bằng `--write`. Kiểm thử giao diện dựng cả hai vai trò với dữ liệu giả và kiểm tra thêm chế độ ưu tiên HP/MP.

## Website L–P

- **L · Cài đặt client** nhóm mười mục trong Chiến đấu, Giao tiếp và Tiện ích. Chọn ô rồi bật Điều khiển app để dùng biểu mẫu HTML. Danh sách dài có tìm không dấu. Mục menu động vẫn cần khung hình client khi không có biểu mẫu. Chọn Trở lại farm / buff để trả quyền. Dữ liệu đã lưu trong app và profile web có vòng đời riêng.
- **M · Nhặt / Lọc → Luyện đá** dành cho ô Đánh quái. Mặc định tắt, cấp đích 4, chọn từ 4 đến 7. Cờ `aM.bS` và mức `aM.eE` của PC tách khỏi nhặt đá `aM.bQ`. Client quyết định khi nào rời bãi và luyện theo điều kiện túi, vị trí và nguyên liệu. Chức năng có thể dùng yên và đá đang giữ, không tuân theo ngân sách của Đập đồ. Không bật nếu cần giữ nguyên vật liệu. Lộ trình chọn một vũ khí và tính chi phí riêng của StoneRoute vẫn thuộc desktop.
- **N · Lên cấp → Tìm bãi theo quái, NPC hoặc tên map**. Bấm Tải vị trí đã thấy, chọn cấp và khu, thêm khung. Danh sách ưu tiên cấp quái đã quan sát gần cấp bắt đầu. Không suy ra quái luôn có ở mọi khu trên map. Chỉ sau khi bật Tự chuyển map khi lên cấp và lưu thì bộ điều hướng theo khung mới dùng bảng này. Thao tác thêm khung không bật tự động. Không có dữ liệu liên kết cổng để tính đường ngắn nhất.
- **O · Dữ liệu từng server** hiển thị số mẫu trong danh mục và số map đã quan sát cùng phiên bản. Không sao chép vị trí từ server khác. Danh mục phiên bản 1 thiếu menu NPC sẽ được nhập lại khi một ô của server đó vào game qua bản mới. Không tự đăng nhập để thu thập.
- **P · Kiểm thử** bằng `bash poc/farm/test-visit.sh`, `bash poc/farm/test-mods.sh`, `bash poc/farm/test-app-mapping.sh` trong môi trường offline cô lập. Kiểm thử đọc lại cờ client và cấu hình không xác nhận kết quả luyện đá trên server thật.

## Danh mục map / item / quái (Tra cứu ID)

Không tải danh sách từ Internet. Tên lấy từ chính dữ liệu server gửi cho client, mà client cache trong RMS sau khi đăng nhập (`vjmap`, `vjitem`). Mỗi server có thể khác nhau.

- Định dạng bám đúng loader của client: `bH.c(DataInputStream)` gồm tên map (`cF.bm`), NPC (`cD.a`) và quái (`cC.a`); `bH.a(DataInputStream)` gồm nhãn option (`bP.a`) và mẫu item (`aX`). ID là chỉ số mảng như client gán. `check_legacy_descriptors.py` ghim thứ tự đọc của hai hàm này trong `game.jar`.
- Sau khi một ô vào game, daemon tự đọc cache RMS của worker đó và ghi `catalog/<server>.json` (0600). API: `GET /api/catalog/<server>`. Nhập từ cache có sẵn, không cần mạng: `poc/nso-farmd --import-catalog <thư mục suite-nsotien> --server <tên>`.
- UI: card hiện tên map; "Map điểm chờ" chọn theo tên; "Chỉ nhặt ID" chọn theo tên hoặc ID; nút **Tra cứu ID** tìm map/item/quái/NPC theo tên (bỏ dấu) hoặc theo ID. Server chưa có dữ liệu thì UI giữ ô nhập số như cũ.
- Bisento (cache từ lượt live 05/12): 183 map, 1159 item, 283 quái, 38 NPC; map 14 là "Rừng Aokigahara".
