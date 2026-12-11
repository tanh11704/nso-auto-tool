# NSO — Plan B: các mục chưa xong

**Chốt lúc 18:10 ngày 10/12/2026 (giờ Việt Nam).** Đối chiếu phản hồi Codex lúc 17:56 và cập nhật 10/12 trong [Plan B](B-da-cap-do.md). Có mã và kiểm thử thành phần không đồng nghĩa đã nghiệm thu runtime hoặc server thật.

| Mục | Đã có | Còn thiếu để chốt |
|---|---|---|
| B3 · Tự dùng sách học kỹ năng | Đã viết luồng dùng sách theo danh sách cho phép hoặc dữ liệu quan sát, có xác nhận thay đổi. | Chạy kiểm thử packet/runtime cho dùng sách; xác nhận đúng sách → đúng kỹ năng trên từng server/phái bằng thao tác có kiểm soát. Không tự dùng nếu thiếu hoặc mâu thuẫn dữ liệu. |
| B4 · Tự mặc đồ | Đã viết luồng mặc đồ qua handler gốc và đối chiếu trạng thái trang bị. | Chạy kiểm thử packet/runtime; xác nhận đúng ô, đúng điều kiện trang bị và không đổi đồ khi thiếu bằng chứng. Chưa nghiệm thu live. |
| B6 · Tự mua bình HP/MP | Đã nối đếm bình, dừng khi hết bình và tra giá/loại tiền mới trước khi mua. | Chạy kiểm thử packet/runtime cho mua bình; nghiệm thu đúng hàng, đúng loại tiền/giá và số lượng thực nhận trên server được phép. Không mua nếu dữ liệu thiếu hoặc giá thay đổi ngoài cấu hình. |
| Thống kê và ưu tiên kỹ năng | Đã có thống kê EXP/giờ và tách số liệu theo cấu hình; Codex báo ưu tiên diện rộng theo số mục tiêu. | DPS vẫn **UNKNOWN**: chưa có dữ liệu sát thương đủ để tính, không dùng số mục tiêu thay cho DPS. |
| Nghiệm thu các luồng đã triển khai | Build, test thuần và Node đạt theo cập nhật Plan B. | Chưa có kết quả cuối cho các ca packet/runtime mới; bộ duyệt quyền từng timeout. Chưa nghiệm thu đổi map, cộng điểm hoặc nhiệm vụ đầu game trên server thật. |

### Điều kiện nghiệm thu lại

- Chạy các ca offline còn thiếu trên build riêng với dữ liệu giả; ghi rõ ca chạy được, ca bị chặn và bằng chứng.
- Chỉ nghiệm thu live sau khi được cấp quyền; dùng dữ liệu quan sát thật của đúng server, không bật tự động khi điều kiện chưa được xác minh.
- Không lấy báo cáo Plan B cũ để kết luận các thay đổi mới đã PASS hoặc daemon đang chạy đã được cập nhật.

File này chỉ bàn giao phần còn dở của Plan B. Plan C nằm riêng tại [C-danh-quai.md](C-danh-quai.md).
