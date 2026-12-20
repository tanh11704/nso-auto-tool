# Truy bắt Tà Thú

[← Danh mục chức năng](../README.md) · Lịch và nhiệm vụ

Tìm khu, thời gian chờ, hết lượt và về bãi.

## Tránh chết lặp

Ba lần chuyển từ còn HP sang hết HP tại cùng map nhiệm vụ và khu, không có tiến độ mới, sẽ kích hoạt thử khu kế tiếp sau khi hồi sinh. Giữ HP ở 0 qua nhiều nhịp chỉ tính một lần. Tiến độ mới hoặc đổi bãi đặt lại bộ đếm. Số lần thử dùng chung giới hạn tìm khu. Nếu đã hết, lượt săn dừng với CONTESTED và chuyển sang quy trình về bãi. Không có lịch tự quay lại sau 15 phút.

## Truy bắt Tà Thú (tự chạy theo giờ, hết lượt thì về map up)

Dùng chính auto Tà Thú có sẵn trong client PC, tức task `v` ("Auto Tà Thú") mà lệnh chat `att` bật (`v.al(); B.a(v)`). Đọc từ bytecode của `game.jar` đã ghim (VERIFIED bằng `javap` và giải mã chuỗi/hằng số của chính class, không sửa jar):

- Không giữ nhiệm vụ Tà Thú (`aM.a(1)` trả null): nếu đang ở trường (`cF.p(cF.W)`) thì chọn menu hiệu trưởng `bP.e(25,2,0)`, chờ 2 giây rồi đọc lại nhiệm vụ; nếu không thì đi về map 1 trước.
- Có nhiệm vụ (`bn`: quái `cc`, map `bS`, tiến độ `bR`/`a`): tới map nhiệm vụ, đánh quái `cc`, tự dùng bình HP/MP như auto thường. Khi `bR>=a` thì báo "Xong Tà Thú" và tự rời ngăn xếp (`B.az()`). Task này **không** có bước trả nhiệm vụ riêng (khác task `o` của NV hằng ngày gọi `bP.e(25,1,3)`).
- Nếu hiệu trưởng không giao nhiệm vụ, task sẽ gặp lỗi null ở lượt kế tiếp; `B.run` bắt mọi `Exception` nên task cứ thế hỏi lại hiệu trưởng mãi. Vì vậy daemon tự phát hiện trường hợp này (xem dưới).
- Lượt còn lại: `aM.cT`, khớp nhãn "Truy bắt Tà Thú còn: " trong bảng Danh vọng của client (`bM.am[12]`; INFERRED từ thứ tự nhãn, server điền giá trị qua packet thông tin nhân vật).

Cách nối vào hệ thống:

- **Chỉ dành cho ô Đánh quái.** Profile có thêm mục `taThu`: `{"schedule":false,"time":"HH:MM","returnMap":-1}`, kiểm tra giống `daily` (`TA_THU_TIME_REQUIRED`, `INVALID_TA_THU_TIME`, `TA_THU_GRINDER_ONLY`). Profile cũ được tự bổ sung mục này khi đọc.
- **Chạy:** tab cài đặt **Tà Thú**, nút **Làm Tà Thú** / **Dừng Tà Thú** trên thẻ ô (`POST /api/slots/<id>/ta-thu {"action":"start"|"stop"}`), hoặc tự chạy mỗi ngày từ giờ đã chọn. Kết quả lưu chung file `daily.json` (`taThuDate`, `taThuResult`), nên mỗi ngày chạy một lần kể cả khi daemon khởi động lại.
- **Không chạy song song với NV hằng ngày:** đang làm cái này thì bắt đầu cái kia bị từ chối (`QUEST_ALREADY_RUNNING`). Hai lịch cùng tới giờ: NV hằng ngày trước, xong và bật lại đánh quái rồi mới tới Tà Thú.
- **Luồng (daemon, `DailyQuestController` với `Spec.TA_THU`):** ghi nhớ map/khu đang up (hoặc `returnMap`) → worker kiểm tra còn lượt (`aM.cT>0`) hoặc đang giữ nhiệm vụ, nếu không thì từ chối `TA_THU_NO_TURNS` → tắt đánh quái, đặt task `v` lên ngăn xếp rỗng → mỗi lần task tự rời ngăn xếp là xong một lượt; nếu vẫn còn lượt **và** lượt vừa rồi thực sự trừ đi một lượt thì đặt task lại (tối đa 20 vòng); nếu không thì về map rồi khu cũ và bật lại đánh quái.
- **Dừng an toàn:** task chạy mà không có nhiệm vụ quá 90 giây (hiệu trưởng không giao: hết lượt, chưa đủ cấp…) → `NO_QUEST`; 10 phút không tiến triển → `STALLED`; quá 3 giờ → `TIMEOUT`. Tất cả đều gỡ task rồi về map up. Vòng không trừ lượt (ví dụ nhiệm vụ cũ đã xong sẵn) không được lặp lại, nên không có vòng lặp vô hạn.
- **Đã kiểm offline:** logic thuần và luồng đủ với fake worker (`FarmTests`: NV ngày trước rồi Tà Thú, làm hết 2 lượt, về map up, không chạy lần 2 trong ngày, giữ qua khởi động lại daemon, từ chối khi hết lượt, `NO_QUEST` khi không được giao). Trên `game.jar` thật dưới sandbox chặn mạng (`PacketMappingTests`): task `v` thật nằm một mình trên ngăn xếp, đọc được bộ đếm lượt, bị từ chối khi `aM.cT=0` hoặc với Quạt, dừng sạch. UI test `UITaThuTests.js`.
- **Chưa kiểm trên server thật (UNKNOWN):** menu `bP.e(25,2,0)` có đúng nhận Tà Thú trên mọi server TeamObi không; phần thưởng có được trao ngay khi giết Tà Thú hay còn phải trả nhiệm vụ với hiệu trưởng (engine của client không trả, hệ thống làm đúng như engine); Tà Thú ở map đông người / bị người khác giết trước (sẽ rơi vào `STALLED` sau 10 phút).
