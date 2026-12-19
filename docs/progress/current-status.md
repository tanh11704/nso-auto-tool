# Trạng thái ngày 19/12/2026

Đối chiếu [review A–H](../roadmap/review-2026-12/README.md) với [mã và hướng dẫn farm](../../poc/farm/README.md).

| Plan | Đã có trong mã và kiểm tra offline | Còn phải xác nhận |
|---|---|---|
| A | Quản lý mất kết nối, bảo trì, múi giờ, cảnh báo, hành trang và giới hạn chết | Kênh thông báo, hành vi server khi gián đoạn |
| B | Đổi map theo cấp, cộng điểm, tự trang bị và dùng sách theo dữ liệu đã ghi nhận | Xác nhận giao dịch và điều kiện trên từng server |
| C | Lọc nhặt, xử lý hành trang, quái, PK và phân thân | Đối chiếu vật phẩm và di chuyển thật |
| D | Quạt tự buff, ưu tiên kỹ năng, đến nhiều mục tiêu rồi về | Hiệu ứng và vị trí thật. Đánh khi rảnh vẫn bị khóa |
| E | Lịch ngày, Tà Thú, hang động, chuỗi Ameji và ngưỡng chặn mua | Menu, tiến độ và lượt thực tế |
| F | SOCKS5 dự phòng tùy chọn, hạn mức nghỉ, cảnh báo IP và phiên bản | Proxy thật và lời thoại server |
| G | Bảng, lịch sử, lô, mẫu, áp nóng, giao diện hai kích thước điện thoại | ETA và thông báo trên thiết bị thực |
| H | Đo worker, kiểm danh mục, kiểm thử packet và checklist | Docker Linux chưa chạy lại, VPS và live còn mở |

Xem [checklist](../runbooks/live-acceptance-checklist.md). Những phần từ ngày 05/12 trở về trước là lịch sử, kể cả phạm vi nền tảng cũ.

## Cập nhật 05/12/2026 — ALL_BUFF / login / activate và gate P5

[Adapter triển khai](../../poc/farm/README.md) đã có scheduler ALL_BUFF từ learned model class6/type2–4, không bỏ ID 67–72; login nonblocking, chọn nhân vật qua J(String), activate/deactivate buffer và legacy grinder. Kiểm packet bằng game.jar thật với world/socket giả trong deny-all; bv.s được block trong bộ nhớ, không sửa binary. Daemon chờ đúng login/map signal, đọc secret qua Keychain/UDS, giữ terminal errors không retry.

**Người dùng đã chấp nhận kết quả chức năng và yêu cầu dừng test**; log giữ33 lần gửi buff, đoạn liên tục dài nhất33m30s và4 retry. Nhận định server lag được ghi là thông tin do người dùng cung cấp. Đã hoàn thiện/đưa auto buff bám mục tiêu vào build chạy: follow phanh117/map15 được bật sẵn, ô01 vẫn CONFIGURED, không tự chạy lại. Follow14/mapping10/farm21/packet13/bridge9 và network16 PASS; dashboard hiển thị tìm khu/tiếp cận/nhóm/số lần buff. Bám theo mới chưa được thử lại live sau lệnh dừng. Xem [README](../../poc/farm/README.md).

Kiểm tra 05/12: mapping 10, packet 10 (thêm map14), bridge 9, farm 21 (thêm frame repaint và preflight/profile edit), PoC 34, P5 local 15 — tổng 99 PASS; 4.226 file gốc không đổi.

Theo yêu cầu người dùng, đã bỏ duyệt lại theo profile trong cửa sổ P5 đang mở; vẫn giữ slot01/Bisento/direct/deadline. Preflight không ghi đè policy được duyệt, UI ẩn nút gate và báo rõ tùy chọn chưa hỗ trợ.

Người dùng tiếp tục yêu cầu test một giờ auto nhóm/buff cho phanh117/map15, đồng ý tạm tắt mục xa. Đã vào map15/khu5 và ghi buff packet; bắt đầu đo16:35:40, đang theo dõi đến17:35:40, chưa có verdict cuối. Adapter có telemetry nhóm/cast/mục tiêu và di chuyển BUFFER không bật Tàn sát. Packet12, bridge9, local-network16 PASS sau bổ sung; các bộ trước giữ kết quả, tổng102 kiểm tra.

Theo chỉ dẫn tiếp theo, đã chuẩn bị bám theo trong build biệt lập trong lúc bài 1h vẫn chạy: follow12/mapping10/farm21/packet13 PASS, JAR active giữ nguyên hash. `followTarget` mặc định false, tìm khu có throttle/ack và tiếp cận trong map; buff vẫn theo tầm thật. Chưa deploy/acceptance live phần bám theo.

Người dùng đã dừng test và chấp nhận kết quả chức năng (nhận định server lag). Log giữ33 lần buff, đoạn liên tục dài nhất33m30s và4 retry. Theo yêu cầu sửa auto buff, đã hoàn thiện bám theo có map cấu hình, tìm khu xáo trộn có ack/throttle, tiếp cận rồi buff; kiểm67 trường hợp liên quan PASS trong build riêng. Bản cập nhật được đưa vào build chạy với cấu hình phanh117/map15/follow bật; ô vẫn dừng và không chạy lại test live.

## Cập nhật 01/12/2026 — PoC Phase 2 (macOS)
Đã chạy runtime thật (offline, sandbox chặn mạng) trên macOS ARM64. Kết quả: [final PoC report](../poc/final-poc-report.md).

| Nhóm | Kết quả Phase 2 | Gate còn mở |
|---|---|---|
| Baseline runtime | Gate A PASS — game.jar + MicroEmulator 2.0.4 READY trên JDK 21/17 | — |
| Headless | Gate B PASS — true headless macOS, 0 window, không cần Xvfb | iOS (AWT/AOT) |
| Lifecycle | Gate C — graceful in-JVM FAIL; controlled process stop PASS 100/100 | — |
| RMS / isolation | Gate D PASS — `--rms file` + home riêng; process isolation bắt buộc | Atomic write (K17) |
| Tests | 34/34 PASS (16 unit, 18 integration) | Soak dài |
| Nền tảng | Người dùng chốt mục tiêu macOS CLI → iOS; Linux de-scoped | Spike AOT (B21) |

Nội dung dưới đây là snapshot 30/11/2026 (giữ để đối chiếu).


## Trạng thái tổng thể
Hoàn tất bộ nghiên cứu tĩnh và thiết kế theo critical paths cho snapshot workspace hiện có. **Chưa hoàn tất reverse engineering mọi class/method/gameplay domain.** Nghiên cứu runtime tiếp theo cần PoC được phê duyệt. Không sửa source gốc, không đổi binary, không game startup/live automation/deploy. Tooling chỉ hỗ trợ audit offline.

| Nhóm | Kết quả | Gate còn mở |
|---|---|---|
| Discovery4 projects | Counts/hash/import/archive/native/manifest, buildability, license observations | Full provenance/SBOM exact versions/resources |
| CLI deep audit | Compile/help/parser+bytecode parity thực chạy, component classification | Runtime startup/lifecycle/RMS persistence |
| Legacy architecture | Lifecycle/update/render/socket/static analysis + class/method registry | Full handler/domain mapping, race/runtime behavior |
| Cross-version/features | APK/PC/X1 roles và method shift;11 feature groups/66 label evidence | Menu≠full behavior, ack/preconditions chưa đủ |
| Headless | Entry bytecode verified; NoUi raster/RMS/lifecycle risks | Actual offline/Linux/Mac/native/cleanup chưa test |
| Target/reliability/testing/deploy | Proposed contracts+FMEA+benchmark/soak/runbooks | Implementation và runtime validation |
| Roadmap/ADRs | M0–M10,20 work items,10 Proposed ADRs | Operator review/approval |

## Đã chạy và chưa chạy
Đã: CLI compile/help/parser offline, javap/ZIP/source comparisons, three GameMidlet syntax probes FAIL, benign label checksum decode, integrity/docs-link/matrix checks theo [validation](../evidence/documentation-validation.md). Chưa: actual game startup, connection/login, PoC harness, Linux execution, performance/soak hoặc production.

Confidence: VERIFIED=source/bytecode/test trong scope đã ghi; INFERRED=judgment có reasoning; UNKNOWN=chưa đủ evidence. Registry HIGH/MEDIUM/LOW không chuyển thành runtime success. Architecture/ADR Proposed không có nghĩa đã được phê duyệt.

## Đề xuất tiếp theo
Dừng ở reviewable docs đúng authorization boundary. [B01](../roadmap/backlog.md) fake lifecycle harness là first implementation sau approval; [PoC](../roadmap/proof-of-concept.md) actual run có isolation+attempt-audit gate. Đọc [final report](../final-report.md), [next actions](next-actions.md), [open questions](open-questions.md), [independent review](independent-review.md) trước tiếp tục session mới.
