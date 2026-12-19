# Nghiệm thu trên server thật

**Mọi lượt live do người dùng quyết định và bấm chạy.** Chỉ đánh dấu đạt khi có bằng chứng của đúng bản đang xét. Các thử nghiệm offline và lần chạy của bản cũ được ghi riêng. Trạng thái có ba giá trị Chưa làm, Đạt, Không đạt.

Ghi ngày giờ, múi giờ daemon, mã ô, phiên bản và thiết lập liên quan. Trong bảng, metrics là `metrics/slot-XX.jsonl`, events là `events/slot-XX.jsonl`, frame là ảnh màn hình game do người vận hành lưu. Che thông tin tài khoản, token, tên nhân vật và địa chỉ mạng trước khi chia sẻ. Không lưu thông tin đăng nhập vào báo cáo.

| Việc kiểm tra | Dấu hiệu đạt | Bằng chứng cần giữ | Trạng thái |
|---|---|---|---|
| Chạy liên tục một giờ | Nhân vật còn trong game, tiến triển, không rò tài nguyên hoặc đăng nhập lặp | metrics đủ giờ, events, frame đầu và cuối | Chưa làm |
| Proxy thật | Đúng proxy đã chọn, máy chủ nhận phiên qua tunnel | Nhật ký relay đã che địa chỉ, events, frame | Chưa làm |
| Quạt nhiều mục tiêu | Phục vụ đúng danh sách và thứ tự, từng mục tiêu nhận hiệu ứng | events, metrics buff, frame từng ô | Chưa làm |
| Remap đi bộ | Sau khi chết nhân vật quay về đúng map và khu, tiếp tục đánh | events, frame dọc đường | Chưa làm |
| Mua thức ăn | Đúng món, cấp và giá trần, yên và số lượng thay đổi đúng một lần | events, frame trước và sau | Chưa làm |
| VPS Linux | Dịch vụ chạy dưới user riêng, AppArmor cho phép unshare, worker có namespace mạng riêng | Nhật ký systemd đã lọc, metrics | Chưa làm |
| Bảo trì | Chờ theo lịch thử lại, quay lại game khi server mở | events và metrics qua thời gian bảo trì | Chưa làm |
| Về làng | returnToVillage đến đúng làng và thực hiện hành động đã chọn | events, frame map trước và sau | Chưa làm |
| Quạt tự về | Sau lượt buff hoặc hồi sinh, trở về đúng điểm neo | metrics vị trí, frame | Chưa làm |
| Thông báo | Sự kiện đến đúng kênh, không lặp mỗi giây và không lộ bí mật | events và ảnh thông báo đã che | Chưa làm |
| Đổi map theo cấp | Sang đúng map và khu của khung cấp kế tiếp | metrics cấp, events và frame | Chưa làm |
| Cộng điểm | Số điểm giảm đúng lượng, dừng khi thiếu xác nhận | events và frame bảng điểm | Chưa làm |
| Lọc nhặt | Chỉ nhận nhóm, cấp và ID đã chọn, nhặt đá tắt vẫn đánh | events, frame hành trang | Chưa làm |
| Hang động | Vào đúng lượt, hoàn thành hoặc thoát có lý do, tiếp tục farm | events, frame lượt và map về | Chưa làm |
| Danh vọng Ameji | Nhận, thực hiện, trả rồi nhận tiếp. Bỏ đúng loại và không mua từ cấp chặn | events, frame hội thoại và yên | Chưa làm |
| Đổi proxy | Mất proxy chuyển sang proxy còn chỗ, sai mật khẩu dừng, không kết nối thẳng | events PROXY_FAILOVER, nhật ký relay đã lọc | Chưa làm |
| Giờ nghỉ | Worker thoát, ô giữ yêu cầu chạy, tự vào lại đúng giờ và không tăng retry | events và metrics hai phía khoảng nghỉ | Chưa làm |
| Cập nhật phiên bản | Khi xuất hiện thông báo yêu cầu nâng cấp, ô dừng và không tự thử lại | frame thông báo thật, events | Chưa làm |
| Đánh giá ETA | Phần trăm khớp thanh EXP và thời gian ước tính có cơ sở sau 10 phút | metrics, frame và bảng dashboard | Chưa làm |

Xem [hướng dẫn farm](../../poc/farm/README.md) và [triển khai VPS](../../poc/deploy/README.md).
