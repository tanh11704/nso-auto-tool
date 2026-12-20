# Nhiệm vụ hằng ngày

[← Danh mục chức năng](../README.md) · Lịch và nhiệm vụ

Nhận, thực hiện, trả nhiệm vụ và quay lại map farm.

## Gặp nhiệm vụ ngoài phạm vi

Khi client cung cấp nhiệm vụ, hệ thống kiểm tra tên, mô tả và mã quái. Các từ khóa nâng cấp, lôi đài, chiến trường hoặc mua khiến nhiệm vụ chưa hoàn thành dừng sớm với UNSUPPORTED_QUEST_KIND. Cách nhận diện này có thể nhầm nếu từ khóa chỉ xuất hiện trong mô tả phụ. Hệ thống chưa tự bấm hủy tại hiệu trưởng vì chưa xác nhận được số lượt còn lại và menu hủy. Hãy kiểm tra nhiệm vụ trong game trước khi chạy lại.

## Nhiệm vụ hằng ngày (tự chạy theo giờ, xong về map up)

Dùng chính auto nhiệm vụ có sẵn trong client PC, tức task `o` mà lệnh chat `anv` bật (`o.ab(); B.a(o)`). Task này tự đi tới trường/làng, nhận nhiệm vụ của hiệu trưởng (`bP.e(25,1,…)`), đánh quái theo nhiệm vụ (`bn`: map `bS`, quái `cc`, tiến độ `bR`/`a`), trả nhiệm vụ, tối đa 20 lượt mỗi ngày. Bộ đếm `o.g` đồng bộ từ lời hiệu trưởng ("Đây là lần nhận nhiệm vụ thứ N…"). Khi server báo "Hôm nay con đã làm hết nhiệm vụ…", bộ đếm thành 21 và task tự rời ngăn xếp `B.c` (`B.az()`).

- **Chỉ dành cho ô Đánh quái.** Profile có thêm mục `daily`: `{"schedule":false,"time":"HH:MM","returnMap":-1}`. Bật lịch mà thiếu giờ, giờ sai dạng, hoặc bật lịch cho Quạt đều bị từ chối (`DAILY_TIME_REQUIRED`, `INVALID_DAILY_TIME`, `DAILY_GRINDER_ONLY`). Profile cũ được tự bổ sung mục này khi đọc.
- **Chạy:** bấm **Làm NV ngày** trên thẻ ô đang chạy (`POST /api/slots/<id>/daily {"action":"start"|"stop"}`), hoặc tự chạy mỗi ngày từ giờ đã chọn (múi giờ daemon) cho tới nửa đêm. Ô vào game muộn thì vẫn chạy bù trong ngày. Mỗi ngày chạy một lần; kết quả lưu ở `daily.json`, nên daemon khởi động lại không chạy lặp.
- **Luồng (daemon, `DailyQuestController`):** ghi nhớ map/khu đang up (hoặc `returnMap`) → tắt đánh quái, đặt task `o` lên ngăn xếp rỗng → chờ task tự kết thúc → đi về map rồi khu cũ (lệnh `daily travel/zone` của worker, chỉ khi không đánh quái) → bật lại đánh quái bằng đường activate thường.
- **Dừng an toàn:** 5 phút không tiến triển với mục tiêu đánh quái hoặc 10 phút khi chưa rõ loại → `STALLED`; quá 3 giờ → `TIMEOUT`. Cả hai đều gỡ task rồi vẫn về map up. Kết nối lại giữa chừng thì task được đặt lại, bộ đếm đồng bộ lại từ lời hiệu trưởng. Dừng ô hoặc chuyển sang điều khiển từ app sẽ huỷ lượt đang chạy.
- **Đã kiểm offline:** logic thuần (`FarmTests`); luồng đủ với fake worker: tới 06:00 thì chạy, về map up, bật lại đánh quái, không chạy lần 2, giữ qua khởi động lại daemon, ngày sau chạy tiếp. Trên `game.jar` thật (`PacketMappingTests`): task `o` nằm một mình trên ngăn xếp; bộ phân tích lời hiệu trưởng của client (`o.j`, được `bH` gọi khi nhận lời thoại từ server) đặt bộ đếm 7 từ câu thật, và vòng auto thật (`B.run`) tự gỡ task sau câu "đã làm hết". Có thêm UI test `UIDailyTests.js`.
- **Chưa kiểm trên server thật (UNKNOWN):** những loại nhiệm vụ mà auto của client làm được (auto chỉ đánh quái `cc`; loại không có mã quái hợp lệ dừng sớm), đường đi khi nhân vật chưa vào trường, và việc `aM.cS` có đúng là "Hoàn thành NV mỗi ngày: N/20" hay không (INFERRED từ nhãn hiển thị; chỉ để xem, không dùng để điều khiển).
- Hang động và Danh vọng dùng bộ điều phối riêng của Plan E bên trên.
