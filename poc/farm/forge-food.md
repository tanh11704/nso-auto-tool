# Nâng cấp trang bị và mua thức ăn trong Java

Tỷ lệ dùng trần của từng mức cộng, đọc lại từ bảng server sau mỗi lần đập. Thiết lập phần trăm cố định cũ được bỏ qua.

## Chọn một món để nâng cấp

Đọc danh sách `forgeItems` trong snapshot khi nhân vật ở làng. Dùng `id`, `slot`, `worn` và `kind` của cùng một dòng. Ô bắt đầu từ 0. Trong phần `forge` của profile, đặt các trường sau theo món đã chọn. Ví dụ minh họa chỉ dùng ID giả của bài kiểm thử.

```json
{
  "enabled": true,
  "runAtVillage": false,
  "yenOnly": true,
  "targetItem": 800,
  "targetSlot": 1,
  "fromEquipment": true,
  "itemKinds": [1],
  "targetLevel": 1,
  "useCareful": false,
  "reserveYen": 50000,
  "maxAttempts": 1,
  "stopOnFailStreak": 1
}
```

- `runAtVillage=false` yêu cầu lệnh Java `forge` với `action=start`. Khi bật, nhân vật cày thực hiện sau bước tiếp tế tại làng.
- `fromEquipment=true` chỉ tháo trang bị đã khóa, không có hạn dùng và còn chỗ trống trong túi. Chương trình chờ đúng món chuyển sang túi rồi mới đập. Khi kết thúc bình thường, chương trình gửi lệnh mặc lại và kiểm tra ô cũ.
- Với đồ trong túi, đặt `fromEquipment=false`. Đặt cả `targetItem` và `targetSlot` bằng -1 để quay lại chế độ chọn theo loại. Mỗi phiên nhận diện món theo ID và ô lúc bắt đầu, sau đó theo đối tượng của client. Cần kiểm tra lại ô nếu đã sắp xếp túi trước khi bắt đầu phiên khác.
- `yenOnly=true` là mặc định mới. Chế độ này không dùng Xu để bù chi phí, từ chối đập cẩn thận và kiểm tra số dư sau phản hồi. Profile cũ đã bật đập cẩn thận giữ chế độ cũ. Client không có trường chọn tiền trong lệnh nâng cấp. Máy chủ quyết định số tiền thực trừ.
- Khi gặp `FORGE_DOWNGRADED`, chương trình dừng đập và thử mặc lại. Nếu mất kết nối, không nhận phản hồi hoặc gặp `FORGE_RESTORE_REQUIRED`, hãy kiểm tra hành trang, đồ đang mặc và số dư trước khi chạy lại. Không thể mặc lại khi mất mạng.

## Mua thức ăn

Với `support.autoBuyFood=true`, client gốc chỉ thử mua một lần trong mỗi lần ghé map nếu `foodPurchase.enabled=false`. Khi bật `foodPurchase.enabled`, cần có dữ liệu cửa hàng đã ghi nhận, ID đúng cấp và giá tối đa. Chương trình kiểm tra Yên dự trữ, mua một món và đối chiếu túi cùng số dư. Mỗi bước chờ cửa hàng hoặc chờ kết quả mua có hạn 30 giây. `SHOP_NOT_READY` là thiếu phản hồi cửa hàng, `BUY_NO_ACK` là chưa xác nhận được giao dịch. Kiểm tra số dư và dữ liệu cửa hàng trước khi bỏ chặn.

## Kiểm thử ngày 19/12/2026

Trên Bisento tại map 22, client đã mua một thức ăn ID 23 với giá 200 Yên. Khi cửa hàng dùng lại danh sách cũ, chương trình yêu cầu cập nhật giá và chờ dữ liệu mới. Không mua khi đã có thức ăn cùng cấp.

Lần thử mở khung nâng cấp cục bộ không có phản hồi. Sau khi mở NPC 6, vũ khí cấp 10 ID 94 đã lên +1 với một đá cấp 3 và 540 Yên. Client tự mặc lại thành công nhưng báo nhầm trạng thái vì đối tượng trang bị thay đổi. Bản sửa tự mở NPC, chờ khung mới trước khi tháo đồ và xác nhận ô đích bằng ID, thuộc tính, mức cộng và thay đổi trong túi.

Đăng nhập lại bằng JAR cuối đã xác nhận thức ăn, vũ khí +1 đang mặc và 21.555 Yên. Phần tự mở NPC và xác nhận mặc lại sau sửa đã được kiểm thử giả lập, chưa lặp lại giao dịch trên server. Các bộ ObservedTests, PacketMappingTests và EquipForgeTests đạt 9, 43 và 5 bài.
