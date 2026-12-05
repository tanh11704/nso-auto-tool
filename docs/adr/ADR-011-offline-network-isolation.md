# ADR-011: Offline Network Isolation và Attempt Audit

- Status: **Proposed** — dựa trên bằng chứng PoC Phase 2, chưa được người dùng phê duyệt.
- Ngày: 01/12/2026.

## Context
PoC phải chạy game thật mà không kết nối server. Runtime cho thấy game **chủ động thử egress khi khởi động** (`bv.s`: `HttpURLConnection` + DNS, trước login), và đường này không đi qua GCF của MIDP. Network deny ở OS chặn delivery nhưng không tự chứng minh “có/không có attempt”; trên macOS không đọc được log kernel của Sandbox từ user thường.

## Decision đề xuất
Mọi runtime game trong giai đoạn offline chạy với **hai lớp**:
1. **OS deny**: macOS `sandbox-exec -f poc/scripts/deny-network.sb` (deny network-outbound/inbound/bind, chỉ cho phép UDS dưới `/private/tmp/nso-poc/`).
2. **JVM audit + deny**: GCF delegate cho mọi scheme mạng (socket, http, https, ssl, datagram, sms, …), `InetAddressResolverProvider` (JDK 18+) chặn DNS, `ProxySelector` ghi nhận `java.net.Socket`/`URLConnection`. Đích chỉ lưu SHA-256 rút gọn.
3. **Canary** mỗi lần start tới RFC 5737 TEST-NET / `.invalid` (hostname duy nhất) — chứng minh từng lớp ghi nhận và chặn.

## Coverage đã biết
| Đường | Bắt được | Ghi chú |
|---|---|---|
| `Connector.open` (game: `bw.java:81`, `bE.case.java:51`) | Có (GCF) | Kiểm `gcf_unhooked_schemes=[]` sau READY |
| `HttpURLConnection` / `java.net.Socket` | Có (ProxySelector) | Thấy attempt thật từ `bv.s` |
| DNS | Có (SPI) trên JDK ≥ 18 | Không có trên JDK 17; negative cache 10 s ẩn lookup lặp |
| NIO `SocketChannel.connect` tới IP literal | **Không** (chỉ OS chặn) | Game không dùng (grep) |

## Alternatives
`docker --network none` (Linux, de-scoped); `pf` firewall (cần root); SecurityManager (deprecated, không phải sandbox đáng tin); dtruss (cần tắt SIP).

## Consequences
+ Tái lập được, không cần root, không sửa legacy. − `sandbox-exec` là API deprecated của Apple; − coverage audit không tuyệt đối (NIO); − không áp dụng cho iOS (iOS có app sandbox riêng).

## Evidence
[Headless report](../poc/headless-experiment-report.md), test `it.net.canary-all-layers-denied-and-recorded`, `poc/runtime-adapter/src/nso/poc/worker/NetAudit.java`.

## Revisit conditions
Khi được cấp phép kết nối test server: thay deny bằng allowlist đích cụ thể và giữ audit.

## Bổ sung 05/12/2026 — thiết kế P5 đã kiểm cục bộ, chưa duyệt live

Thử `(remote tcp "IP:port")` trên macOS hiện tại bị Seatbelt từ chối với `host must be * or localhost in network address`. Không mở `*:port`. Worker giữ deny INET như offline; ngoại lệ duy nhất là UDS riêng. GCF chỉ nhận URI game đúng numeric IP:port và chuyển bytes qua UDS tới `GameEgressRelay` bên ngoài sandbox. Relay có đích bất biến từ policy đã duyệt, không nhận địa chỉ qua giao thức, không DNS/proxy, tối đa hai kết nối và đóng ở deadline. Socket wrapper/worker/supervisor cũng hết hạn độc lập. Đây là enforcement kết hợp OS + adapter/relay, **không phải** OS lọc trực tiếp IP đích.

`P5Policy` khóa slot/profile/game hash/catalog, shared/direct, max 3600 giây. Prepare tạo `approved=false`; xác nhận endpoint/tài khoản phụ không phải cấp quyền mạng. Chỉ sau quyết định lượt cụ thể mới dùng CLI duyệt và mode P5. Chưa kết nối Bisento; hiệu lực live và proxy còn mở. [Test](../../poc/farm/tests/P5NetworkTests.java) dùng hai TCP server loopback, GCF exact URI/deny, raw NIO bypass, DNS, expiry relay/socket và boot/stop worker thật. [Kết quả](../../poc/farm/results/p5-network-last-run.txt).

## Quyết định operator và P5 live (05/12/2026)

Người dùng đã duyệt riêng ô01/Bisento/direct trong tối đa60 phút. Policy có hạn 15:51:03–16:51:03 giờ Việt Nam; đã login/select đúng nhân vật và bật grinder ở map14 theo yêu cầu bổ sung. Có dừng/rebuild để thêm map đích/sửa frame; hạn không được gia hạn, chưa đạt gate 1h liên tục. OS vẫn deny INET và DNS, relay cố định một đích; không mở proxy hoặc mạng mặc định. Quan sát/audit private theo [README](../../poc/farm/README.md).

## Bỏ xác nhận lặp theo profile (05/12/2026)

Người dùng yêu cầu bỏ bước duyệt khi sửa tài khoản/vai trò/tùy chọn. Policy mới khóa endpoint/slot/game hash/cửa sổ, có `profileApprovalRequired=false`; profileSha256 là audit. Policy cũ thiếu flag giữ behavior strict. Lượt hiện tại được chuyển theo quyết định này, deadline không đổi. Secondary-account confirmation không kiểm lại theo hash với flag false; endpoint evidence, literal IP, shared/direct, một ô, hết hạn và validation tính năng vẫn kiểm. Preflight chỉ chẩn đoán, không ghi đè policy được duyệt; mode offline vẫn không có quyền chạy. UI không đặt nút chuẩn bị gate trong đường chạy P5 đã mở.
