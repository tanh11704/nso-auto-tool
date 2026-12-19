# Đối chiếu 8 plan với NSO-Auto.jar ngày 19/12/2026

Đối tượng là [JAR desktop](../../../poc/desktop/NSO-Auto.jar), SHA-256 `93645c669373fc4c68001c10c5d887675230a87b8cf20b95a58bed8187db14c7`. Kiểm tra tĩnh manifest, danh sách file, bytecode bằng javap và mã nguồn tương ứng. Không đăng nhập, không chạy web, không build lại. Chỉ đánh giá phần mở rộng của dự án. Các chức năng gốc trong game.jar có thể có menu riêng.

## Đường chạy thực tế

[DesktopGame](../../../poc/desktop/nso/farm/DesktopGame.java) khởi động MicroEmulator, gắn menu và hẹn gọi [AutoMenu](../../../poc/desktop/nso/farm/AutoMenu.java). Bốn mục là chọn bãi và nâng cấp, bảng đá, tiến độ và hành trang, cách sử dụng. [StoneRoute](../../../poc/desktop/nso/farm/StoneRoute.java) dùng profile mặc định, gọi LegacyGamePort.activate với buff tắt và một map cụ thể. Vòng này kiểm tra ô trống, tự về làng, ghép, đập và quay lại bãi. Mất kết nối thì dừng. Không khởi động FarmDaemon, SlotManager hoặc vòng điều khiển LegacyBridge của worker.

## Kết quả theo mã plan

| Plan | Đã tìm thấy | Thiếu hoặc chưa nối vào bản PC |
|---|---|---|
| [A](A-van-hanh-24-7.md) | Có mã A1–A9 ở hệ thống quản lý ô. Farm đá dùng số ô trống tương tự A5. | A1–A4 thử lại, bảo trì, múi giờ, thông báo. A5 thiếu các chính sách đầy túi chung. A6–A9 giới hạn chết, quá hạn hồi sinh, Quạt trở lại, nhật ký từng ô. |
| [B](B-da-cap-do.md) | Có mã B1/B7 đổi và lùi map, B2 cộng điểm, B3 học sách và cài skill, B4 chấm điểm trang bị, B5 thống kê map, B8 nhiệm vụ đầu game. | Chưa nối các mục này vào luồng PC. Mặc lại vũ khí sau khi đập khác B4 chọn đồ tốt hơn. B6 mua HP/MP đã chủ động bỏ, Profiles loại autoBuyPotion khi đọc cấu hình cũ. Theo dõi thiếu thuốc thuộc luồng worker. |
| [C](C-danh-quai.md) | Đánh quái, bật nhặt đá và kiểm tra túi trong Farm đá. | C1 lọc nhặt tùy chỉnh, C2 bán/cất/vứt, C3 lọc loại quái, C4 TATL và đổi map, C5 đan/phân thân, C6 né PK, chống PK cửa map, theo nhóm và tự sát khi hết MP, C7 phản ứng PK phía daemon. Nhiều mục vẫn bị từ chối ngay khi kích hoạt ở lớp cầu nối. |
| [D](D-quat-buff.md) | Có BuffPolicy, BuffVisitController, FollowController, BuffRecovery và các lớp hỗ trợ. | Chưa có luồng PC cho D1 ưu tiên skill theo mục tiêu, D2 tự buff, D3 hồi MP Quạt, D4 vừa buff vừa luyện, D5 buff/hồi sinh xa độc lập, D6 bám đổi khu. D5 còn bị chặn nếu thiếu chế độ chuyến đi. |
| [E](E-nhiem-vu-ngay.md) | Có DailyQuestController và các cấu hình daily, taThu của worker. | Chưa nối E1 hang động, E2 nhiệm vụ ngoài đánh quái, E3 xử lý tranh Tà Thú, E4 lịch nhiều hoạt động. E5 là khảo sát. |
| [F](F-an-toan-mang.md) | Có Socks5, ConnectDiagnostics và lớp kết nối. | Chưa thấy đường chạy PC cho F1 proxy dự phòng, F2 giờ nghỉ, F3 cảnh báo chung IP, F4 phát hiện đổi phiên bản server. Kiểm tra hash JAR cục bộ chỉ xác nhận file client. |
| [G](G-dashboard.md) | Có lớp hỗ trợ daemon, sự kiện và thống kê. | G1–G9 thuộc dashboard web. Gói PC không chứa app.js hoặc HTML dashboard. Không tính là lỗi thiếu tính năng game khi web đang dừng. |
| [H](H-ky-thuat-nghiem-thu.md) | H3 đã thêm chờ màn hình đăng nhập trong PacketMappingTests. | H1–H2 cần số đo VPS và chi phí capture. H3 chưa có bằng chứng 50/50 trên cả macOS và Linux. H4 chưa thấy tooling/update_servers.py. H5 cần rà tài liệu và checklist live. Đây là công việc ngoài JAR. |

## Điểm cần lưu ý khi đọc hồ sơ cũ

- [B còn dở](B-da-cap-do-con-do.md) ghi B6 theo trạng thái cũ. Không đưa mua thuốc trở lại danh sách cần làm nếu vẫn giữ yêu cầu bỏ tính năng.
- [C còn dở](C-danh-quai-con-do.md) mô tả commit 0fe692d ở thư mục khác. Trong JAR này, [LegacyBridge](../../../poc/farm/src/nso/farm/LegacyBridge.java) vẫn có UNSUPPORTED_LOOT_FILTER, UNSUPPORTED_MOB_FILTER, UNSUPPORTED_FAR_BUFF và danh sách khóa huntTatl, usePill, useClone, dodgePk, followParty, changeMapWhenNoBoss, suicideWhenOutOfMp, antiPkAtMapEntry.
- Có lớp trong JAR chỉ chứng minh đã đóng gói. Các mục chưa nối PC không đồng nghĩa toàn bộ logic chưa từng được viết. Chưa nghiệm thu hành vi server thật trong lần rà soát này.

## Cập nhật sau khi tích hợp Plan A

Bảng ở trên mô tả JAR trước khi tích hợp. Bản desktop SHA-256 `ecee87ce2f34d4fa45c58a9cab6465f85297594d061cb830c97215b99fed8b7b` đã thêm **Auto → Vận hành 24/7** (F7) cho một nhân vật. Xem [hướng dẫn và giới hạn](../../../poc/desktop/README.md) cùng [kiểm thử phiên desktop](../../../poc/desktop/tests/SessionTests.java). A1–A9 đã có luồng PC cho phiên đang chạy. Nhật ký và cảnh báo chỉ áp dụng cho sự kiện PC đang hỗ trợ. Các sự kiện nhiệm vụ, proxy và quản lý nhiều ô vẫn thuộc luồng riêng. Đã kiểm thử ngoại tuyến, chưa nghiệm thu máy chủ thật.

## Cập nhật sau khi tích hợp Plan B

Bản [NSO-Auto.jar](../../../poc/desktop/NSO-Auto.jar) SHA-256 `e5258cb824f6b6568d52f4c11ce8271800703effdb434a0307a8c698f2461df5` đã thêm **Auto → Lên cấp** (F8). B1–B5, B7 và B8 dùng chung phiên F7. B6 chỉ theo dõi và cảnh báo hoặc dừng đánh khi thiếu bình theo yêu cầu bỏ tự mua. Mặc định tắt các thao tác tự động. Xem [hướng dẫn F8](../../../poc/desktop/README.md) và [kiểm thử kết hợp với F6, F7](../../../poc/desktop/tests/LevelTests.java). Đã kiểm thử ngoại tuyến với dữ liệu giả và kiểm tra menu của bản JAR đã đóng gói. Chưa nghiệm thu server thật.
