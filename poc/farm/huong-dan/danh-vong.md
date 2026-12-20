# Danh vọng Ameji

[← Danh mục chức năng](../README.md) · Lịch và nhiệm vụ

Mở **Danh vọng** trên ô Đánh quái. Đặt giờ, chọn trường có Ameji và map quay lại. Đường đi trong menu là **Ameji → Nhiệm vụ Danh Vọng → Nhận nhiệm vụ**. Khi hoàn thành, nhân vật quay lại trả rồi nhận nhiệm vụ kế tiếp. Chọn các loại muốn bỏ và giới hạn số lần hủy. Nếu muốn tránh tiêu tiền, bật bỏ nhiệm vụ mua và tắt mua vật phẩm.

## Danh vọng Ameji

Chọn trường có Ameji trong tab **Danh vọng** (mặc định map 1). Auto chạy chuỗi nhiệm vụ, tìm mục tiêu theo `aM.D` và `bn`, gọi `B.e(mob,map)`, theo dõi tiến độ rồi về trường trả. Nếu đang giữ nhiệm vụ nhận diện được thì tiếp tục. Chỉ gửi khi tìm thấy tên NPC và đủ hai lựa chọn nhận, trả trong cùng menu. Mỗi thao tác gửi một lần qua `bP.e`. Chờ nhiệm vụ biến mất hoặc đổi sau khi trả hay hủy, rồi nhận nhiệm vụ tiếp theo sau một giây. Không nhận được nhiệm vụ mới sau 15 giây thì kết thúc bằng `NO_QUEST`. Không tự gửi lại yêu cầu chưa được xác nhận.

- Chọn loại muốn bỏ trong **Danh vọng → Bỏ nhiệm vụ**. Mặc định bỏ boss, PK và vật phẩm đắt. Các mục quái thường, quái tại bãi ban đầu, tinh anh, thủ lĩnh, thu thập, vật phẩm hiếm và mua vật phẩm có tùy chọn riêng. Server quyết định thứ tự giao, auto phân loại từ lời nhiệm vụ. Tạm bật nhặt nhiệm vụ khi thu thập và khôi phục cờ đánh, nhặt sau đó.
- Cần một lựa chọn hủy rõ ràng trong menu Ameji. Nếu thiếu hoặc hết hạn mức hủy (mặc định 5 lần mỗi chuỗi), auto dừng. Giữ boss hoặc PK sẽ chờ người chơi xử lý bằng tay.
- Mua vật phẩm Danh vọng mặc định tắt. Cần bật `buyItems`, đặt `maxSpendYen` dương và không đánh dấu bỏ yêu cầu mua. `noBuyFromLevel` chặn từ cấp đã chọn trở lên, mặc định 50. Chỉ mua khi còn thiếu đúng một món với ID rõ ràng, cửa hàng mới mở tại trường, đủ chỗ và đủ Yên. Có thể dùng đường mở shop đã ghi nhận cùng server hoặc mở shop khi báo `WAITING_SHOP`. Không dùng Xu hay Lượng. Nếu không xác nhận được thay đổi Yên và vật phẩm thì dừng. Bộ đếm ngân sách và lượt hủy tính theo lần chạy trong tiến trình, không lưu qua khởi động lại.

**UNKNOWN live** — kiểm thử dùng client thật với menu và nhiệm vụ giả lập. Chưa xác minh từng server có cung cấp đúng menu tĩnh `bf.a`, tên nhiệm vụ chứa “Danh vọng” hoặc “Ameji”, mã quái và map trong model này. Menu động, giao nhiều món, vật phẩm không có ID rõ ràng và lựa chọn phần thưởng chưa được tự động hóa.

### Khảo sát E5

| Hoạt động | Bằng chứng client PC | Đề xuất |
|---|---|---|
| Lôi đài | VERIFIED lời mời `bM.eL`. UNKNOWN engine đấu theo lịch | Chưa bật tự nhận lời |
| Chiến trường | VERIFIED nhãn điểm `bM.w`. UNKNOWN luồng đăng ký và tham chiến | Cần khảo sát thời gian và phe |
| Nhiệm vụ và điểm danh gia tộc | VERIFIED `bM.eU`, `bM.gI` cho trạng thái và lời mời. UNKNOWN thao tác điểm danh | Chờ menu xác nhận |
| Quà online và quà cấp | UNKNOWN handler nhận thưởng riêng trong các task đăng ký ở `B` | Chờ dữ liệu menu và xác nhận nhận quà |
| Sự kiện | VERIFIED `z.toString()` là Auto vpsk, có `z.F()`. UNKNOWN khả năng áp dụng cho từng sự kiện | Khảo sát từng sự kiện |
| Danh vọng | VERIFIED `NativeApp.reputation` đọc chỉ số. Auto Ameji được bổ sung theo yêu cầu riêng | Đối chiếu menu trên server trước khi treo dài |
