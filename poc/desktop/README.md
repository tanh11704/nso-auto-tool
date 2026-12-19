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

## Vận hành 24/7 trên PC (Plan A)

Vào nhân vật, mở **Auto → Vận hành 24/7** hoặc **F7**. Trên một số bàn phím Mac dùng **Fn + F7**. Nhấn **Bật** để bắt đầu, F7 để xem trạng thái, nhật ký, cấu hình thông báo hoặc dừng. Chỉ quản lý một nhân vật trong cửa sổ này. Cần giữ JAR chạy và máy thức.

| Chế độ | Cách dùng |
|---|---|
| Theo dõi / Farm đá | Bật trước, sau đó dùng F6 chọn bãi, vũ khí và mức cộng. Có thể bật theo dõi mà chưa farm. |
| Đánh quái tại bãi hiện tại | Đứng ở bãi, dừng tác vụ cũ rồi bật. Chọn về làng nếu muốn tự hồi sinh và quay lại bãi. |
| Quạt tại chỗ | Đứng ở điểm chờ, nhập tên đồng đội và bật. Chỉ dùng với nhân vật Quạt. Khi chết, tạm dừng buff, mặc định chờ 30 giây, tự về làng rồi trở lại điểm chờ trước khi tiếp tục. |

- **A1–A2**. Tự đăng nhập lại chỉ bật khi nhập đủ tài khoản và mật khẩu trong F7. Để trống cả hai để tắt. Chỉ dùng server đang chơi có trong danh sách của JAR và chọn đúng tên nhân vật. Chờ 2, 4, 8, 16, 32 giây cho tối đa 5 lượt thử lại, tối thiểu 30 giây khi bị từ chối đăng nhập. Sai mật khẩu, tài khoản bị khóa hoặc cần xác minh sẽ dừng. Sau 5 phút ổn định bộ đếm lỗi liên tiếp về 0. Nếu server báo bảo trì, thử lại mỗi 5 phút tối đa 8 giờ. Khi muốn tự đăng xuất hãy dừng F7 trước.
- **A3**. Múi giờ áp dụng cho trạng thái, giờ thử lại, nhật ký và thông báo. Có thể đặt bằng `java -jar poc/desktop/NSO-Auto.jar --time-zone Asia/Ho_Chi_Minh` hoặc `NSO_FARM_TZ`. Cờ dòng lệnh ưu tiên khi mở JAR. Không có lịch nhiệm vụ ngày của Plan E trong màn hình này.
- **A4**. Mở **Thông báo** để chọn Telegram hoặc Discord, nhập khóa rồi lưu. Tắt mặc định. **Gửi thử** dùng kênh đã lưu. Mật khẩu đăng nhập lại và khóa thông báo chỉ giữ trong RAM. Dừng 24/7 xóa mật khẩu. Khóa thông báo giữ tới khi tắt kênh, đổi nhân vật trong menu hoặc thoát ứng dụng. Bật kênh sẽ cho phép gửi cảnh báo ra ngoài, không kèm tên nhân vật. Các sự kiện giống nhau được gộp trong 5 phút, tối đa 20 tin/giờ.
- **A5–A6**. Mặc định báo một lần khi còn tối đa 1 ô trống, giới hạn chết tắt. Nếu chọn dừng tác vụ thì phải dừng và bật lại 24/7 để chạy tiếp. Khi farm đá, nên đặt ngưỡng dừng thấp hơn ngưỡng về làng của F6. Không tự bán hoặc vứt đồ.
- **A7–A8**. Khi bật về làng, nếu vẫn chết sau thời gian chờ (10–600 giây, đánh quái mặc định 60), chỉ gửi một lệnh. Sau thêm 60 giây vẫn chết thì báo lỗi và dừng tác vụ.
- **A9**. Nhật ký hiển thị tối đa 200 sự kiện của phiên. File riêng theo server và nhân vật tại `~/.nso-auto/<mã>/events/slot-01.jsonl` trên macOS, quyền 0600, xoay khi vượt 1 MiB. Không ghi mật khẩu, tên tài khoản hay địa chỉ server trong sự kiện.

Nếu mất mạng trong lúc ghép, tháo, đập hoặc mặc lại, chương trình dừng để bạn đối chiếu túi, trang bị và số dư. Khi chỉ đang di chuyển hoặc farm, chương trình có thể tiếp tục sau đăng nhập nếu vũ khí vẫn khớp. Không tự gửi lại giao dịch còn thiếu phản hồi.

Kiểm thử ngoại tuyến bằng `poc/desktop/test.sh` và `java -jar poc/desktop/NSO-Auto.jar --verify`. Chưa nghiệm thu bảo trì thật, đăng nhập lại trên Bisento, hồi sinh và trở về bãi thực tế hoặc gửi Telegram/Discord thật.
