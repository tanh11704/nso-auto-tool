# Farm tự động trên PC

## Nhiệm vụ ngày

Mở **Auto → Nhiệm vụ ngày** và chọn NV hằng ngày, Tà Thú, Hang động, Danh vọng Ameji hoặc Nghỉ ở làng. Mỗi mục có giờ và thời lượng riêng. Mặc định lịch tắt. Chọn **Chạy ngay** để làm một lượt hoặc bật lịch và **Lưu** để tự chạy trong lúc farm. Khi trùng giờ PC ưu tiên theo thứ tự trong menu. Bảng điều khiển web cho sắp xếp và đặt nhiều giờ hơn.

Với **Danh vọng Ameji**, chọn map trường, mặc định 1. Sau mỗi lần trả hoặc hủy được xác nhận, auto nhận tiếp. Khi không nhận được nhiệm vụ mới trong 15 giây, auto kết thúc chuỗi và quay lại bãi. Mặc định bỏ boss, PK và vật phẩm đắt, tối đa 5 lần hủy. Có thể chọn **Giữ** hoặc **Bỏ** riêng từng loại. Giữ boss hoặc PK sẽ dừng để bạn tự làm.

**Mua vật phẩm Danh vọng** mặc định tắt. Đặt ngân sách Yên và bật cho phép mua để sử dụng. **Cấm mua từ cấp vật phẩm** mặc định 50, nên cấp 50 trở lên bị chặn. PC cần cửa hàng đúng vật phẩm được mở mới ở trường trong 30 giây khi báo `WAITING_SHOP`. Auto chỉ mua một vật phẩm có ID xác định, kiểm tra thay đổi hành trang và số Yên trước khi tiếp tục.

Với **Hang động**, đi một mình và chỉ bật lệnh bài nếu muốn dùng khi hết lượt. Xem [phạm vi đã kiểm tra](../farm/README.md#plan-e--lịch-ngày-và-nhiệm-vụ-ameji).

## Farm và Quạt

Mở **Auto → Quạt buff**, nhập tên đồng đội và chọn **Bật Quạt**. Mặc định Quạt đứng tại chỗ, luân phiên skill đã học, tắt tự buff, dự trữ 25% MP và tự uống bình dưới 20%. Có thể đặt thứ tự ID riêng cho đồng đội và bản thân. Để trống danh sách để dùng mọi skill phù hợp.

Chọn **Đến buff rồi về** khi thấy đồng đội trong cùng khu. **Bám theo tên** cho phép dò khu, mặc định 20 lượt mỗi giờ. Chọn **Lưu** để dùng lại các cài đặt này trong **Vận hành 24/7**. Muốn phục vụ nhiều ô, dùng bảng điều khiển farm.

Đến bãi quái, mở **Auto → Farm tự động → Bắt đầu tại bãi**. Muốn dừng, vào lại mục này và chọn **Dừng farm**. Không yêu cầu vũ khí đủ điều kiện nâng cấp. Cấu hình được lưu riêng theo nhân vật và máy chủ.

| Nhóm | Mặc định lần đầu |
|---|---|
| Đánh quái | Thường, tinh anh và thủ lĩnh. Tầm tự do. Tắt săn TATL và đổi khu. |
| Nhặt đồ | Yên, bình HP/MP và trang bị từ cấp 1, tầm 150. Tắt vật phẩm nhiệm vụ và SVC. |
| Nhặt đá | Tắt. Khi bật, nhặt từ cấp 1. Không ghép hay đập. |
| Hồi phục | HP dưới 50%, MP dưới 20%. |
| Kỹ năng và né PK | Tắt kỹ năng hỗ trợ, đan, phân thân, né PK, TTTT và TTTC. |
| Nhóm và hồi sinh | Tắt theo nhóm, tự sát hết MP và hồi sinh bằng Lượng. |
| Lọc ID và dọn túi | Nhặt theo nhóm, không dọn. Ngưỡng dưới 3 ô, làng Tone 22. |
| Xử lý PK | Tắt né lúc vào bãi, không tự đổi khu hay về làng. |

Chạm từng nhóm, đổi từng mục rồi **Lưu** ngay trong lúc farm. **Mặc định nhóm → Lưu** chỉ đặt lại nhóm đang mở. Khi farm, bộ lọc nhóm tạm thay danh sách ID của game trong bộ nhớ. Dừng farm trước khi sửa Lọc đồ gốc.

Bắt đầu nhanh dùng thiết lập hồi sinh, túi và giới hạn chết đã lưu trong **Vận hành 24/7**. Lần đầu chờ 60 giây rồi về làng và quay lại, báo khi còn 1 ô, không giới hạn số lần chết. Để tự đăng nhập lại, bật qua **Vận hành 24/7 → Đánh quái tại bãi hiện tại** và nhập thông tin phiên. **Lên cấp** có thể đổi bãi nếu đã bật.

## Lọc vật phẩm, dọn túi và PK

- **Chỉ nhặt ID** nhận nhiều ID cách nhau bằng dấu cách hoặc dấu phẩy. Khi có ID, danh sách thay cho nhóm nhặt, kể cả đá. Xóa hết ID để quay lại lựa chọn theo nhóm.
- **Lọc ID và dọn túi** cho phép chọn một trong ba thao tác, mỗi thao tác có danh sách riêng. **Luôn giữ** ưu tiên cao nhất. Nhân vật bán hoặc cất tại làng rồi về bãi cũ. Vứt tại bãi. Khi bật dọn, ngưỡng dọn ưu tiên hơn lựa chọn dừng khi đầy túi của 24/7.
- **Bán và vứt áp dụng cho cả chồng, không thể hoàn tác.** Kiểm tra ID trước khi Lưu. Không sắp xếp túi hoặc giao dịch thủ công khi auto đang dọn. Nếu chờ 15 giây mà ô túi chưa trống, auto tạm dừng. Kiểm tra túi rồi dừng và mở lại farm.
- **Nhóm và hồi sinh** chỉ bám trưởng nhóm nhìn thấy cùng bãi. Hồi sinh bằng Lượng có thể tiêu Lượng ngay khi chết. Tắt để dùng thời gian chờ hồi sinh thông thường.
- **Xử lý PK** nhận biết người đang nhắm PK vào nhân vật. Bật né lúc vào bãi để kiểm tra người có thể tấn công trong 5 giây đầu. Đổi khu chọn khu 0 hoặc 1 khác khu hiện tại. Về làng sẽ tạm dừng cho đến khi bạn dừng và bật lại. Hai lần xử lý cách nhau ít nhất 120 giây.

Đã kiểm thử offline với dữ liệu giả trên client PC. Chưa xác nhận giao dịch, hành trình và PK trên server thật.

## Farm đá và nâng vũ khí

Đây là quy trình riêng có thể tiêu Yên. Dừng farm thường trước khi chạy. Quy trình này tự nhặt đá từ cấp 1 và có thể đưa nhân vật về làng để ghép hoặc đập. Khi chỉ muốn tích đá, bật **Nhặt đá** trong **Farm tự động**.

Chạy bằng Java 21 từ thư mục NSO với `java -jar poc/desktop/NSO-Auto.jar`. Bản này dùng client PC đi kèm, không cần chạy web.

Chọn kích thước màn hình game bằng `--size RỘNGxCAO` (240x240 đến 1920x1440), ví dụ `java -jar poc/desktop/NSO-Auto.jar --size 528x491 --time-zone Asia/Ho_Chi_Minh`. Không có `--size` thì dùng kích thước lần trước (nút **Resize**). Màn hình càng lớn, nút cảm ứng và bàn phím trên màn hình càng dễ chạm.

## Điều khiển cảm ứng

Mọi màn hình Auto dùng được hoàn toàn bằng chạm, không cần F6, F7, F8 hay bàn phím. Các phím F vẫn giữ làm phím tắt.

- **Mở**: chạm **Auto** trong menu game (Farm tự động, Farm đá, Vận hành 24/7, Lên cấp) hoặc nút **Auto** trên thanh menu cửa sổ để mở màn hình **Tự động**.
- **Chọn**: chạm một dòng để mở. Dòng **Tắt/Bật** đổi trạng thái ngay khi chạm. Dòng có nhiều lựa chọn (map, chế độ, cấp đá, phái…) mở danh sách, chạm mục muốn chọn hoặc **Quay lại** để giữ nguyên.
- **Nhập**: chạm ô số hoặc chữ để mở bàn phím trên màn hình. Ô số có bàn phím số. Ô chữ có **ABC** (hoa/thường), **#+=** (ký hiệu), **Cách**, **⌫**, **Xóa**. **Xong** để lưu, **Hủy** để bỏ. Mật khẩu hiện dạng •••.
- **Cuộn**: vuốt lên/xuống, kéo thanh cuộn bên phải hoặc dùng phím mũi tên. Vuốt không kích hoạt dòng đang chạm.
- **Nút**: thanh dưới cùng có **Quay lại/Về game** bên trái và nút chính bên phải (**Xem trước**, **Bắt đầu**, **Bật**, **Lưu**, **Xong**; nút **Dừng** màu đỏ). Thao tác phụ như **Nhật ký**, **Thông báo**, **Gửi thử**, **Xóa bãi** nằm cuối danh sách.
- **Thông báo** hiện trong cùng khung, chạm **Đóng** để quay lại màn hình đang mở.

Các hướng dẫn bên dưới nhắc F6, F7, F8 là phím tắt tương ứng với Farm đá, Vận hành 24/7 và Lên cấp.

1. Mặc vũ khí khóa cấp 10 trở lên, không hạn dùng. Dừng các auto khác. Đến bãi quái muốn farm.
2. Mở **Auto → Farm đá** hoặc nhấn **F6**. Chọn **Chọn bãi và nâng cấp**, kiểm tra ID map và làng có Kenshinto.
3. Chọn mức cộng đích và để cấp đá tối đa ở **Tự chọn từng bước**. Mặc định về khi còn 4 ô trống, giữ 5.000 Yên, tối đa 10 lượt và dừng sau 3 lần trượt liên tiếp. Lần thử đầu nên đặt 1 lượt với vũ khí rẻ.
4. Nhấn **Xem trước**, kiểm tra tên và ID vũ khí, rồi **Bắt đầu**. F6 mở tiến độ và nút dừng. Nếu đã gửi giao dịch, hãy chờ phản hồi.

Khi đủ điểm hoặc túi chạm ngưỡng, nhân vật về làng. Nếu đủ điểm trong số ô cho phép, nhân vật tháo vũ khí, đập bằng Yên rồi mặc lại. Nếu cần thu gọn đá, ghép 4 viên khóa cùng cấp thành 1 viên cấp kế tiếp. Ghép có phí và giữ nguyên điểm. Thiếu điểm thì tiếp tục farm. Túi chật và không ghép được thì dừng để bạn dọn túi. Đá vượt giới hạn được giữ lại.

Khi nhân vật chết lúc đang ra bãi, farm hoặc về làng, auto chờ rồi tự về làng hồi sinh và quay lại bãi (hoặc về làng đập nếu đã đủ đá hay túi chạm ngưỡng). Thời gian chờ lấy từ **Vận hành 24/7 → Về làng rồi quay lại** nếu đang bật, nếu không thì 60 giây. Chỉ gửi một lệnh về làng; sau 60 giây vẫn chưa hồi sinh thì dừng và báo lỗi.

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
| Quạt buff | Đứng ở điểm chờ, nhập tên đồng đội và bật. Chỉ dùng với nhân vật Quạt. Khi chết, tạm dừng buff, mặc định chờ 30 giây, tự về làng rồi trở lại điểm chờ trước khi tiếp tục. |

- **A1–A2**. Tự đăng nhập lại chỉ bật khi nhập đủ tài khoản và mật khẩu trong F7. Để trống cả hai để tắt. Chỉ dùng server đang chơi có trong danh sách của JAR và chọn đúng tên nhân vật. Chờ 2, 4, 8, 16, 32 giây cho tối đa 5 lượt thử lại, tối thiểu 30 giây khi bị từ chối đăng nhập. Sai mật khẩu, tài khoản bị khóa hoặc cần xác minh sẽ dừng. Sau 5 phút ổn định bộ đếm lỗi liên tiếp về 0. Nếu server báo bảo trì, thử lại mỗi 5 phút tối đa 8 giờ. Khi muốn tự đăng xuất hãy dừng F7 trước.
- **A3**. Múi giờ áp dụng cho trạng thái, giờ thử lại, nhật ký và thông báo. Có thể đặt bằng `java -jar poc/desktop/NSO-Auto.jar --time-zone Asia/Ho_Chi_Minh` hoặc `NSO_FARM_TZ`. Cờ dòng lệnh ưu tiên khi mở JAR. Không có lịch nhiệm vụ ngày của Plan E trong màn hình này.
- **A4**. Mở **Thông báo** để chọn Telegram hoặc Discord, nhập khóa rồi lưu. Tắt mặc định. **Gửi thử** dùng kênh đã lưu. Mật khẩu đăng nhập lại và khóa thông báo chỉ giữ trong RAM. Dừng 24/7 xóa mật khẩu. Khóa thông báo giữ tới khi tắt kênh, đổi nhân vật trong menu hoặc thoát ứng dụng. Bật kênh sẽ cho phép gửi cảnh báo ra ngoài, không kèm tên nhân vật. Các sự kiện giống nhau được gộp trong 5 phút, tối đa 20 tin/giờ.
- **A5–A6**. Mặc định báo một lần khi còn tối đa 1 ô trống, giới hạn chết tắt. Nếu chọn dừng tác vụ thì phải dừng và bật lại 24/7 để chạy tiếp. Khi farm đá, nên đặt ngưỡng dừng thấp hơn ngưỡng về làng của F6. Không tự bán hoặc vứt đồ.
- **A7–A8**. Khi bật về làng, nếu vẫn chết sau thời gian chờ (10–600 giây, đánh quái mặc định 60), chỉ gửi một lệnh. Sau thêm 60 giây vẫn chết thì báo lỗi và dừng tác vụ.
- **A9**. Nhật ký hiển thị tối đa 200 sự kiện của phiên. File riêng theo server và nhân vật tại `~/.nso-auto/<mã>/events/slot-01.jsonl` trên macOS, quyền 0600, xoay khi vượt 1 MiB. Không ghi mật khẩu, tên tài khoản hay địa chỉ server trong sự kiện.

Nếu mất mạng trong lúc ghép, tháo, đập hoặc mặc lại, chương trình dừng để bạn đối chiếu túi, trang bị và số dư. Khi chỉ đang di chuyển hoặc farm, chương trình có thể tiếp tục sau đăng nhập nếu vũ khí vẫn khớp. Không tự gửi lại giao dịch còn thiếu phản hồi.

Kiểm thử ngoại tuyến bằng `poc/desktop/test.sh` (gồm `tests/TouchTests.java`: chạm, bật/tắt, chọn, bàn phím trên màn hình, vuốt và mở cả ba chức năng không dùng phím F) và `java -jar poc/desktop/NSO-Auto.jar --verify`. Chưa nghiệm thu bảo trì thật, đăng nhập lại trên Bisento, hồi sinh và trở về bãi thực tế hoặc gửi Telegram/Discord thật.

## Lên cấp trên PC (Plan B)

1. Vào nhân vật và dừng các tác vụ F6, F7 trước khi sửa. Mở **Auto → Lên cấp** hoặc **F8** (trên Mac có thể cần **Fn + F8**). Mặc định tắt.
2. Chọn **Đang tắt · Chạm để bật**. Vào **Bãi theo cấp** để thêm, sửa hoặc xóa từng bãi. Có thể lưu danh sách làm mẫu dùng chung theo server. Những thiết lập khác lưu riêng từng nhân vật.
3. Chọn các tính năng muốn dùng, bấm **Xong** từng màn hình rồi **Xem lại và lưu → Lưu**. Thoát trước khi lưu sẽ bỏ các thay đổi tạm. Lưu mẫu bãi là thao tác riêng.
4. Mở **F7 → Đánh quái** khi đang ở bãi. Để vừa lên cấp vừa đập đồ, bật **F7 → Theo dõi / Farm đá**, sau đó vào **F6** chọn vũ khí và bãi ban đầu. F8 không tự khởi động nhiệm vụ khi đang Farm đá hoặc điều khiển Quạt.

### Bãi, giới hạn chết và số liệu

- **B1**. Tối đa 30 khoảng cấp từ 1 đến 150, không chồng lấn. Chọn tên bãi đọc từ client hoặc nhập ID. Khu −1 để client chọn, 0–29 để chọn khu cụ thể. Cấp phải ổn định ít nhất 60 giây, sau một lần chuyển thành công phải chờ 10 phút để tự chuyển theo cấp lần nữa. Ngoài bảng thì giữ bãi hiện tại. Nếu quá 3 phút chưa tới bãi hoặc khu, tác vụ dừng và ghi lỗi. Khi về làng đập đồ, bãi đã chuyển thành công trở thành bãi quay lại của F6.
- **Tạo bãi từ quái đã gặp**. Khi đã mở Auto trong phiên, auto ghi cấp quái thấp nhất và cao nhất mà server gửi về ở mỗi bãi nhân vật đứng ít nhất vài giây (không tính làng/trường). Dữ liệu lưu theo server tại `~/.nso-auto/catalog/<mã>-mob-levels.json`. Vào **Bãi theo cấp → Tạo từ quái đã gặp** để xem bảng gợi ý: mỗi bãi dùng từ cấp quái thấp nhất của nó tới trước bãi kế tiếp, bãi đầu từ cấp 1, bãi cuối tới 150, khu do client chọn. Chạm **Dùng bảng này**, sửa nếu cần rồi **Xem lại và lưu**. Có thể **Lưu các bãi thành mẫu server** để nhân vật khác dùng lại. Cấp quái đọc từ `cC.U` theo thứ tự đọc gói tin map của client (INFERRED, chưa nghiệm thu live).
- **B7**. Trong F7, bật **Về làng rồi quay lại**, đặt giới hạn chết lớn hơn 0 và chọn **Lùi bãi theo F8**. Khi đạt giới hạn, nhân vật chờ hồi sinh rồi về bãi dự phòng hoặc khoảng cấp trước. Bãi gây chết bị tránh trong 2 giờ. Thiếu bãi an toàn thì dừng.
- **B5**. Mở F8 → **So sánh EXP/giờ** trong lúc chạy. Cần ít nhất 2 phút dữ liệu liên tục cùng bãi. Xem trung vị EXP/giờ, chết/giờ và phút đã đo theo nhóm 5 cấp. Số liệu chỉ để tham khảo. Không tự sửa bảng, không suy đoán DPS.

### Điểm, sách và trang bị

- **B2**. Nhập trọng số theo thứ tự Sức mạnh, Thân pháp, Thể lực, Chakra. Mỗi đợt tối đa 10 điểm tiềm năng. Tăng kỹ năng lần lượt theo thanh đánh. Sau 30 giây chưa xác nhận thì ngưng loại điểm đó. Hãy kiểm tra trước khi bật vì điểm đã dùng có thể không hoàn lại.
- **B3**. Giữ nguyên thanh đánh, xếp theo cấp, ưu tiên diện rộng hoặc nhập tối đa 5 ID kỹ năng đánh đã học. Thanh mới được lưu qua giao diện gốc. Chỉ nhập ID sách đã xác nhận đúng cho phái hiện tại. Để trống để tắt. Chờ xác nhận trước khi dùng món khác.
- **B4**. Tự mặc theo cấp hoặc ưu tiên MP/HP. Mặc đồ có thể làm khóa món mới. Bỏ qua món đang mặc đã khóa, đồ có hạn dùng và vũ khí thiếu bằng chứng phù hợp. Không gửi lại thao tác dùng đồ khi mất kết nối giữa chừng.
- **B6**. Chỉ báo thiếu hoặc dừng đánh khi số bình HP hay MP dùng được còn bằng hoặc dưới ngưỡng. Không tự mua HP/MP.
- **B8**. Cho nhân vật cấp thấp, bật nhiệm vụ và đặt cấp dừng trong khoảng 2–20, thêm bãi cho cấp đích rồi bật **F7 → Đánh quái**. Mặc định dừng khi cần chọn phái. Chỉ chọn sẵn phái nếu đã chắc chắn. Khi nhiệm vụ kết thúc hoặc đạt cấp đích, chương trình chuyển sang luyện tại bãi phù hợp.

Kiểm thử bằng client thật với dữ liệu giả, không đăng nhập. Các ca F8 trong `tests/LevelTests.java` kiểm tra lưu cấu hình, đổi bãi/khu, dừng giữa lúc chuyển bãi, cộng điểm, lùi bãi sau khi hồi sinh, nhiệm vụ và đo EXP. Các ca dùng sách và tự mặc đồ kiểm tra handler trong `PacketMappingTests`. Cần nghiệm thu trên server thật với nhân vật và vật phẩm ít giá trị.
