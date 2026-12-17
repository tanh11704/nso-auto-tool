# 2. Làm quen giao diện

## Màn hình đăng nhập

Hiện ô nhập token khi chưa kết nối. Xem [bài 1](01-bat-dau-nhanh.md#bước-4-đăng-nhập-dashboard). Góc phải trên cùng có nhãn trạng thái kết nối (**Chưa kết nối** / đã kết nối).

## Thanh trên cùng

- **Hướng dẫn**: mở cửa sổ hướng dẫn nhanh (3 bước tạo ô, bảng cộng điểm 6 phái, mẹo cày chay).
- **Nhãn kết nối**: cho biết dashboard có đang nhận dữ liệu từ daemon.

## Bảng điều khiển chính

### Dải tổng quan

Phía trên là các số tổng hợp về các ô (đang chạy, cần chú ý…). Dùng để lướt nhanh tình hình.

### Thanh công cụ

| Nút | Tác dụng |
|---|---|
| **Chung IP / IP riêng** | Lọc ô theo nhóm mạng: dùng IP máy, hoặc dùng proxy riêng. |
| **Thẻ / Bảng** | Đổi kiểu hiển thị. Lựa chọn được nhớ cho lần sau. |
| Ô tìm kiếm | Tìm theo ô, nhân vật, server, phái (không cần gõ dấu). |
| **Chạy lại** | Chỉ hiện khi có ô đang chạy trước lúc daemon tắt. Bấm để chạy lại chúng. |
| **Bắt đầu tất cả** | Bắt đầu mọi ô đang hiển thị. |
| **Dừng tất cả** | Dừng mọi ô. |
| **Tra cứu ID** | Tra map, item, quái, NPC. |
| **Thông báo** | Cấu hình cảnh báo Telegram/Discord. |
| **Quản lý proxy** | Danh sách proxy SOCKS5. |
| **+ Thêm ô** | Tạo ô mới. |

### Thẻ ô

Mỗi ô là một thẻ cho biết: tên nhân vật, phái, server, trạng thái (đang đăng nhập, trong game, lỗi, dừng…), cấp, EXP, yên, số lần chết, hành trang còn trống, và dòng trạng thái của **NV ngày** và **Tà Thú**. Trên thẻ có các nút nhanh:

- Bắt đầu / Dừng / **Bắt đầu lại** (dừng rồi chạy lại, dùng để nhả trạng thái “dừng đánh quái” sau khi chết quá nhiều).
- **Làm NV ngày** và **Làm Tà Thú**: chạy thêm ngay một lần.
- Bấm vào thẻ để mở bảng cấu hình.

### Bảng cấu hình ô (trượt từ bên phải)

Có 4 tab chính:

| Tab | Dùng để |
|---|---|
| **Cài đặt** | Sửa toàn bộ cấu hình ô. Xem [bài 3](03-cai-dat-tung-tab.md). |
| **Chức năng app** | Điều khiển menu game gốc ngay trên web. |
| **Xem game** | Xem màn hình game trực tiếp. |
| **Nhật ký** | Lịch sử sự kiện của ô. |

Chân bảng có các nút:

| Nút | Tác dụng |
|---|---|
| **Lưu** | Lưu cấu hình (chưa áp dụng cho game đang chạy nếu là thiết lập khởi động như màn hình). |
| **Bắt đầu** | Đăng nhập và chạy ô. |
| **Dừng** | Dừng ô. |
| **Nhân bản ô** | Tạo ô mới giống ô này (nhớ đổi tài khoản). |
| **Xoá ô** | Xoá ô và cấu hình của nó. |

## Link chỉ xem (viewer)

Khi vào bằng link chỉ xem, các nút Thêm ô, Proxy, Cài đặt, Chức năng app, Lưu/Bắt đầu/Dừng/Xoá bị ẩn. Chỉ xem được thẻ, game và nhật ký. Xem [bài 5](05-truy-cap-tu-xa-va-vps.md).
