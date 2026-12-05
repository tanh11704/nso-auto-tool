# Security và giới hạn sử dụng

## Phạm vi
Nghiên cứu mặc định offline. Ngoại lệ là lượt P5 direct ô01/Bisento ngày 05/12/2026 đã được người dùng duyệt và giới hạn thời gian ở mục cuối. Không bypass CAPTCHA/anti-cheat/access limits. Không sửa source gốc. Có binary mod/decompiled third-party code chưa xác minh trust/provenance đầy đủ; quyền sử dụng/phân phối game chưa được xác nhận. Không coi packaged JRE/JUnit licenses là license game.

## Controls đề xuất
| Rủi ro | Control |
|---|---|
| Secret leak qua scripts/key trace | Không log input keys/raw scripts, không credentials trong args; secret references + local protected store |
| Binary không rõ provenance | Hash pin, read-only copy; không execute trước OS egress denial và approval PoC |
| Network side effect khi bootstrap | Enforce deny-all outbound trước launch; login rỗng không đủ |
| IPC local unauthorized |0700 endpoint directory, socket permissions, peer identity; token file cho HTTP fallback, bind loopback only |
| Legacy packet/log payload | Redact trước sink; cap errors/dumps; no raw packet logging |
| Plugin arbitrary code | Chỉ trusted allowlist hash; không coi JVM SPI là sandbox |
| Worker compromise/resource runaway | Nonroot, private dirs, no host secrets, resource/process limits |
| Backup/dump chứa secret |0600/encrypted storage, retention, no public upload |
| Copyright/licensing unclear | Inventory notices, provenance request; không repackage/publish binary trước xác minh |

## Configuration và remote access
Tách game credentials khỏi DB config/checkpoint/history. Worker nhận qua protected channel/reference, không command line; clear ownership và lifetime, không hứa xóa triệt để Java String memory. Logs/metrics không ghi character/account identifiers nếu không cần. Notification chỉ khi operator cấp provider và quyền gửi; chưa có message nào được gửi trong nghiên cứu.

SSH tunnel/local socket là đường quản trị ban đầu; không expose daemon API lên Internet. Dashboard hiện tại bind loopback với bearer token, Host/Origin/CSP và giới hạn SSE; chưa thiết kế truy cập remote. No multi-tenant security claim.

## Residual risk và mở
Nguồn binary, dependency versions/license và secret entrypoints còn Unknown. Canary-secret test bắt buộc cho telemetry; snapshot/heap dump cũng nhạy cảm. Xem [dependency inventory](../discovery/dependency-inventory.md), [risk register](../discovery/risk-register.md), [PoC](../roadmap/proof-of-concept.md).

## Cập nhật adapter 05/12/2026 — gate P5 chưa mở

Adapter đã map login/select/activate và ALL_BUFF, chỉ được kiểm offline bằng binary thật + world/socket giả. Guard agent pin game hash và thay bv.s trong bộ nhớ trước HTTP/DNS. Worker farm tắt stdout/stderr thô của mod, giữ lifecycle/audit riêng; secret chỉ qua Keychain → UDS → packet API, không ghi bW.o hay RMS pass. Capability activate của worker không tự cấp quyền mạng; chế độ offline vẫn bị khóa bởi NETWORK_GATE_P5 và OS/JVM deny-all.

Chuẩn bị P5 ghi review và policy dự thảo 0600 (`approved=false`) gắn endpoint/profile/game hash, không spawn/connect/DNS/login. Xác nhận endpoint Bisento/tài khoản phụ ô 01 do người dùng cung cấp được lưu riêng; metadata Keychain có credential, chưa đọc mật khẩu. Đó là trạng thái trước quyết định mở lượt P5 được ghi ở mục cuối.

Đã triển khai đường P5 được kiểm bằng server loopback giả: GCF xác thực đúng URI → UDS riêng → relay ngoài sandbox game tới một numeric IP:port bất biến. OS trong worker **vẫn deny mọi INET**; DNS, HTTP, datagram và raw NIO TCP đều bị chặn. Không mở filter mọi host cùng port vì Seatbelt không nhận IP literal trên máy thử. Relay không phân tích đích từ payload, dùng `NO_PROXY`, không log payload; hạn độc lập ở relay/socket/worker và supervisor. Policy chỉ một ô/direct; sai slot/server/transport hoặc hết hạn sẽ từ chối. Profile hash giữ làm audit; theo yêu cầu bỏ duyệt lặp, đổi account/role/tùy chọn được dùng lại cửa sổ với `profileApprovalRequired=false`. Cần người dùng duyệt lượt cụ thể trước `--approve-p5`/`--mode p5`. Lượt proxy chưa triển khai. Xem [README adapter](../../poc/farm/README.md), [ADR-011](../adr/ADR-011-offline-network-isolation.md).

## P5 direct được duyệt 05/12/2026

Người dùng đã đồng ý ô01/Bisento `27.0.12.11:14444`, tối đa60 phút có giám sát; sau đó yêu cầu map14/khu tự chọn. Đã cấp policy và login/select đúng nhân vật qua Keychain→UDS→socket đã pin; không xuất mật khẩu. Cửa sổ 15:51:03–16:51:03 (Asia/Ho_Chi_Minh), không gia hạn qua các lần dừng/rebuild. Worker OS vẫn deny mọi INET; chỉ GCF→UDS→relay một đích được duyệt. `targetMap` không thay đổi endpoint/profile hash/expiry. Đây là ngoại lệ cụ thể cho lượt đã duyệt, không mở live mặc định hoặc proxy. [Hồ sơ triển khai/quan sát](../../poc/farm/README.md).

Ngày05/12 người dùng yêu cầu bỏ duyệt lặp: áp dụng riêng cho profile edit trong cửa sổ đã mở, không mở thêm server/slot/proxy hoặc gia hạn. Runtime bỏ yêu cầu secondary-account evidence theo hash mỗi lần sửa ở policy có flag false; xác nhận gốc và quyết định thay đổi được giữ trong evidence, không đánh dấu sai rằng profile mới đã được xác minh. Preflight không ghi đè/thu hồi/gia hạn policy đang được duyệt; cấu hình chưa hỗ trợ vẫn bị chặn trước spawn/login.

Bài thử mới được người dùng yêu cầu rõ ràng: một giờ auto nhóm/buff cho phanh117/map15, tạm tắt mục xa. Policy cho phép3600s đo và tối đa300s chuẩn bị, tổng3900s; validation bắt buộc có hai field và tổng khớp khi vượt3600. Script tự dừng khi đủ giờ hoặc lỗi, không tự gia hạn. Network endpoint/slot/direct/guard/audit không thay đổi; di chuyển map/khu dùng API bình thường của client và BUFFER không bật Tàn sát.
