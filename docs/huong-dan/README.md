# Hướng dẫn sử dụng NSO dành cho người mới

Bộ tài liệu này giải thích từng chức năng của **bảng điều khiển NSO** (dashboard quản lý auto farm và Quạt buff cho game Ninja School Online) và công cụ dòng lệnh **NSO-CLI**. Tài liệu viết cho người chưa biết gì về dự án.

## Đọc theo thứ tự

| # | Tài liệu | Nội dung |
|---|---|---|
| 1 | [Bắt đầu nhanh](01-bat-dau-nhanh.md) | NSO là gì, cài đặt, chạy dashboard, tạo ô đầu tiên trong 10 phút |
| 2 | [Làm quen giao diện](02-giao-dien.md) | Màn hình chính, thẻ ô, thanh công cụ, trạng thái, bảng cấu hình |
| 3 | [Cài đặt từng tab](03-cai-dat-tung-tab.md) | Giải thích mọi tab: Tính năng, Lên cấp, Nhóm / Buff, Nhặt / Lọc, NV hằng ngày, Tà Thú, Màn hình, Đập đồ… |
| 4 | [Công cụ phụ](04-cong-cu-phu.md) | Xem game, Chức năng app, Nhật ký, Proxy, Thông báo, Tra cứu ID, Hướng dẫn nhanh |
| 5 | [Truy cập từ xa và treo VPS](05-truy-cap-tu-xa-va-vps.md) | Link chỉ xem, SSH tunnel, Tailscale, Caddy, systemd |
| 6 | [Xử lý sự cố và câu hỏi thường gặp](06-xu-ly-su-co.md) | Bảng mã lỗi hay gặp và cách xử lý |
| 7 | [NSO-CLI](07-nso-cli.md) | Chạy game bằng kịch bản phím trong Terminal |

## Từ điển nhanh

| Thuật ngữ | Nghĩa |
|---|---|
| **Ô (slot)** | Một nhân vật được quản lý. Mỗi ô chạy một tiến trình game riêng. |
| **Đánh quái (GRINDER)** | Vai trò ô tự đi đánh quái, lên cấp. |
| **Quạt buff (BUFFER)** | Vai trò ô dùng nhân vật phái Quạt để buff và hồi sinh cho các ô Đánh quái. |
| **Daemon** | Chương trình nền `nso-farmd` chạy farm và phục vụ dashboard. |
| **Cày chay** | Cày không tốn xu/lượng, chỉ dùng yên. |
| **Remap** | Chết thì về làng rồi quay lại map/khu đang up. |
| **Chung IP / IP riêng** | Ô dùng IP máy bạn, hoặc dùng một proxy SOCKS5 riêng. |
| **NV ngày** | Nhiệm vụ hằng ngày (tối đa 20 lượt/ngày). |
| **Tà Thú (TA/TL)** | Nhiệm vụ truy bắt Tà Thú. |
| **Viewer** | Link chỉ xem, không sửa được gì. |

> [!IMPORTANT]
> Dùng tự động hoá có thể vi phạm điều khoản của nhà phát hành game. Bạn tự chịu trách nhiệm với tài khoản của mình. Tài liệu này chỉ hướng dẫn cách dùng công cụ.

> [!NOTE]
> Nội dung dựa trên mã nguồn dashboard và README kỹ thuật hiện có trong repo (`poc/farm/README.md`, `poc/deploy/README.md`). Nếu giao diện thay đổi, nhãn nút có thể khác đôi chút.
