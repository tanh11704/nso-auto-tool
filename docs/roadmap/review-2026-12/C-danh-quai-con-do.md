# NSO — Plan C · Bàn giao 19/12/2026

Đã ghép C1–C7 vào mã desktop và worker. Bản [NSO-Auto.jar](../../../poc/desktop/NSO-Auto.jar) có SHA-256 `e8e3e54c215b4538d7ffd5e70f91271d221fb317da35566a3e0ddb7b55ea33a7`. Xem [hướng dẫn PC](../../../poc/desktop/README.md) và [dashboard](../../../poc/farm/README.md). Chưa triển khai daemon hoặc nghiệm thu server thật.

| Phạm vi | Đã kiểm tra offline | Cần xác nhận trên server |
|---|---|---|
| C1 | Lọc theo nhóm, đổi cấp đá trong lúc đánh, chặn ID ngoài danh sách ngay tại lệnh nhặt, khôi phục danh sách cũ | Vật phẩm đặc biệt, vật phẩm nhiệm vụ và nhiều người nhặt cùng lúc |
| C2 | Gói bán, cất, vứt, bảo vệ đồ khóa, ID giữ, đổi ô trùng ID, mô phỏng chuyến bán quay lại map, dừng khi thiếu phản hồi | Đứng gần NPC, phí, rương đầy, dồn chồng, mất kết nối. Ưu tiên thử cất đồ rẻ trước. Bán và vứt mất cả chồng |
| C3–C4 | Kiểm tra cấu hình loại quái, từ chối bỏ cả ba, cờ TATL và đổi khu trong client | Bãi đặc biệt, mục tiêu thực tế và tương tác với đổi bãi theo cấp |
| C5 | Thứ tự dùng đan gốc khi có đủ bốn loại, túi hết đan, đọc lại cờ phân thân | Hiệu quả EXP và phân thân trong nhóm có Quạt |
| C6–C7 | Gói hồi sinh Lượng, cờ nhóm và MP, tín hiệu PK, mô phỏng về làng và thời gian chờ | Bám trưởng nhóm trong cùng bãi, PK ở cửa map, đổi khu có chỗ trống, hồi sinh khi hết MP |

Kiểm thử đạt 64 bài FarmTests, 18 bộ UI, bộ desktop gồm 45 bài PacketMappingTests và kiểm tra 629 tham chiếu trên game.jar. Hành trình được mô phỏng. Không bật dọn túi, tự sát, dùng đan hay tiêu Lượng theo mặc định.

## Lịch sử trước khi tích hợp

Đối chiếu bản Plan C tại commit `0fe692d` trong `~/Desktop/NSO-plan-C-offline` (10/12/2026). Bản này đã qua kiểm thử offline; chưa ghép với công việc Plan B và chưa nghiệm thu trên server thật.

| Mục | Chưa làm được hoặc chưa xác nhận |
|---|---|
| C1 · Lọc nhặt theo ID | Chưa hỗ trợ lọc độc quyền theo ID. Kiểm thử cho thấy client vẫn có thể nhặt một món ngoài danh sách ID. Hiện chỉ xác nhận lọc theo nhóm. |
| C2 · Tự dọn hành trang | `SELL`, `STORE`, `DROP` và `CLEAN` vẫn khóa. Chưa chứng minh có thể nhận diện đúng món khi thứ tự ô túi thay đổi mà không đụng đồ khóa, đồ đang mặc hoặc đồ cần giữ. Chưa có chuyến dọn rồi quay lại map luyện, chưa phát sự kiện `INVENTORY_CLEANED`. Mặc định `NONE`. |
| C3 · Map có quy tắc riêng | Lọc thường/tinh anh/thủ lĩnh đã qua kiểm thử offline cho luồng chung; chưa xác nhận hành vi ở các map có quy tắc riêng. |
| C4 · TATL và đổi khu | Đổi khu khi hết mục tiêu đã qua kiểm thử offline; chưa nghiệm thu live hoặc xác nhận tương tác với đổi map của Plan B và luồng quay về map sau nhiệm vụ. |
| C5 · Đan và phân thân | Quyết định dùng đã qua kiểm thử offline. Chưa đo hiệu quả EXP thật hoặc xác nhận tương tác với Quạt buff trong cùng nhóm. |
| C6 · Chống PK cửa map, theo nhóm | Hai tùy chọn này vẫn chưa hỗ trợ. Chưa xác nhận được tín hiệu riêng ở cửa map; chưa chứng minh bám trưởng nhóm mà vẫn giữ đúng map luyện và luồng chờ hồi sinh. Né PK ở gần chỉ mới được kiểm thử offline. |
| C7 · Phản ứng ở daemon khi bị PK | Chưa triển khai đổi khu/về làng theo tín hiệu daemon. Tụt HP không xác định được nguồn tấn công; hiện chỉ dùng hành vi né đã kiểm thử ở client. |

### Các việc được ghi nhận ở bản cũ

- Ghép Plan C với Plan B khi các thay đổi Plan B sẵn sàng, rồi chạy lại kiểm thử ở các điểm giao nhau: điều hướng, hành trang và dashboard.
- Nghiệm thu live riêng khi được phép. Không coi kiểm thử offline là bằng chứng đã cập nhật daemon hoặc đã xác nhận hành vi trên server thật.
- Bằng chứng offline: `~/Desktop/NSO-plan-C-offline/poc/farm/results/plan-c-last-run.txt`. Xem thêm [Plan C](C-danh-quai.md).
