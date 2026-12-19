# Farm đá và nâng vũ khí trên PC

Chạy bằng Java 21 từ thư mục NSO với `java -jar poc/desktop/NSO-Auto.jar`. Bản này dùng client PC đi kèm, không cần chạy web.

1. Mặc vũ khí khóa cấp 10 trở lên, không hạn dùng. Dừng các auto khác. Đến bãi quái muốn farm.
2. Mở **Auto → Farm đá** hoặc nhấn **F6**. Chọn **Chọn bãi và nâng cấp**, kiểm tra ID map và làng có Kenshinto.
3. Chọn mức cộng đích và để cấp đá tối đa ở **Tự chọn từng bước**. Mặc định về khi còn 4 ô trống, giữ 5.000 Yên, tối đa 10 lượt và dừng sau 3 lần trượt liên tiếp. Lần thử đầu nên đặt 1 lượt với vũ khí rẻ.
4. Nhấn **Xem trước**, kiểm tra tên và ID vũ khí, rồi **Bắt đầu**. F6 mở tiến độ và nút dừng. Nếu đã gửi giao dịch, hãy chờ phản hồi.

Khi đủ điểm hoặc túi chạm ngưỡng, nhân vật về làng. Nếu đủ điểm trong số ô cho phép, nhân vật tháo vũ khí, đập bằng Yên rồi mặc lại. Nếu cần thu gọn đá, ghép 4 viên khóa cùng cấp thành 1 viên cấp kế tiếp. Ghép có phí và giữ nguyên điểm. Thiếu điểm thì tiếp tục farm. Túi chật và không ghép được thì dừng để bạn dọn túi. Đá vượt giới hạn được giữ lại.

Đạt trần vẫn có thể trượt. Khi tụt cấp, mất kết nối hoặc phản hồi bất thường, kiểm tra lại đồ đang mặc, túi và số dư trước khi chạy lại. Mất kết nối giữa chừng có thể khiến vũ khí còn trong túi.

## Bảng tham khảo cho vũ khí Bisento

Dữ liệu từ bảng client nhận trong phiên Bisento. Khi chạy, menu đọc lại bảng của phiên hiện tại. Auto ưu tiên đúng công thức trong bảng. Nếu thiếu loại đá, giới hạn cấp đá hoặc số ô không cho phép, auto mới tìm cách phối khác đủ trần. Nếu server thay đổi điểm chuẩn, trọng số đá hoặc trần, auto tính lại theo dữ liệu mới. Luôn kiểm tra báo giá trước khi gửi. Ví dụ 2×Đ3 nghĩa là hai viên đá cấp 3. Phí chỉ tính một lần đập, chưa gồm ghép đá.

| Đích | Trần | Điểm cần | Đá tối đa tự chọn | Phối ưu tiên | Yên |
|---|---:|---:|---:|---|---:|
| +1 | 80% | 15 | 3 | 1×Đ3 | 540 |
| +2 | 75% | 32 | 3 | 2×Đ3 | 1.260 |
| +3 | 70% | 93 | 4 | 1×Đ4 + 2×Đ3 | 3.960 |
| +4 | 65% | 408 | 5 | 1×Đ5 + 3×Đ4 | 18.810 |
| +5 | 60% | 519 | 5 | 2×Đ5 + 1×Đ3 | 25.920 |
| +6 | 55% | 748 | 5 | 3×Đ5 | 40.800 |
| +7 | 50% | 1408 | 6 | 1×Đ6 + 2×Đ5 | 84.480 |
| +8 | 45% | 6221 | 7 | 1×Đ7 + 2×Đ6 + 1×Đ5 | 414.720 |
| +9 | 40% | 7117 | 7 | 1×Đ7 + 3×Đ6 | 533.760 |
| +10 | 35% | 9408 | 7 | 2×Đ7 + 1×Đ6 + 1×Đ5 | 806.400 |
| +11 | 30% | 16205 | 8 | 1×Đ8 | 1.620.480 |
| +12 | 25% | 66816 | 9 | 1×Đ9 + 1×Đ7 | 8.017.920 |
| +13 | 20% | 63079 | 9 | 1×Đ9 | 9.461.760 |
| +14 | 15% | 73421 | 9 | 1×Đ9 + 2×Đ7 | 14.684.160 |
| +15 | 10% | 103220 | 9 | 1×Đ9 + 2×Đ8 + 1×Đ7 + 1×Đ6 | 22.026.240 |
| +16 | 5% | 229376 | 10 | 3×Đ9 + 2×Đ8 | 33.039.360 |
