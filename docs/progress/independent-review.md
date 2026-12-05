# Independent review

## Phạm vi và phương pháp

Review độc lập ngày 2026-11-30, chỉ đọc source/artifacts và tài liệu; không chạy game/network. Đã đọc 13 tài liệu architecture, 4 tài liệu discovery, 9 tài liệu reverse-engineering hiện có tại thời điểm review. Lượt hai đã đọc thêm 5 reliability, 4 testing, 4 deployment, technology stack, risk register, 4 roadmap, 2 runbooks và variant checks. Lượt ba đã đọc backlog B01–B19 và 10 ADR; tất cả ADR Proposed, không áp đặt Accepted. Lượt cuối đã đọc README/index, final report đủ 19 mục, progress/unknown/next-actions, domain-investigation và B20 mới. Không có finding mới trong báo cáo tổng kết; Proposed và NOT RUN được giữ nhất quán. Review không phải chứng nhận behavior runtime.

Kiểm chứng trực tiếp bổ sung: ZIP entries JNA Darwin; tính lại weighted score bằng Python; source `Main.java:345-367`, `microemu/J.case.java:14-40`. Mọi sửa đổi đề nghị dưới đây gửi tác giả; reviewer không sửa tài liệu người khác.

## Findings ưu tiên

| ID | Mức | Finding / bằng chứng | Sửa đề nghị | Trạng thái |
|---|---|---|---|---|
| R01 | P1 | repository-audit nói không có Darwin native; ZIP MICRO_NST.jar có `com/sun/jna/darwin-x86-64/libjnidispatch.jnilib` và `darwin-aarch64/libjnidispatch.jnilib` | Sửa statement cho khớp dependency/compatibility docs; vẫn giữ startup native load UNKNOWN | FIXED, đọc lại statement mới |
| R02 | P1 | runtime-lifecycle cho desired PAUSED spawn từ STOPPED nhưng không có transition OFFLINE_READY→PAUSED; recovery có thể close process nhưng chỉ nối CONNECTING | Nêu policy offline-paused; phân biệt reconnect cùng JVM với respawn qua INITIALIZING; bổ sung transition tương ứng | FIXED, bảng và diagram có cả pause offline và respawn |
| R03 | P2 | architecture-options cộng sai A/C/D | Tổng đúng A2.72/B3.52/C2.20/D2.04/E3.74; bỏ resource rồi normalize A2.70/B3.57/C2.04/D1.87/E3.80 | FIXED, đã tính lại và đọc bảng mới |
| R04 | P2 | target-architecture nói HTTP chỉ dashboard; cli-design nói fallback Windows | Phân biệt hai liên kết CLI↔daemon và daemon↔worker; nêu default và Windows fallback nhất quán | FIXED, target đã tách hai kênh |
| R05 | P2 | headless-feasibility ghi Corretto17.0.20, CLI audit dùng Temurin21.0.13 | Ghi command/tool/môi trường từng kiểm tra, không gộp thành một JDK duy nhất; chưa có bằng chứng full runtime ở cả hai | FIXED, pc-bytecode-checks xác minh PATH Temurin21, java_home registry Corretto17 không phải tool đã dùng |
| R07 | P2 | automation-engine priority đặt recovery trước operator stop, không nhất quán global cancellation rule | Cho stop/safety cancellation ưu tiên recovery; desired STOPPED không được respawn | FIXED, priority row đã sửa |
| R06 | P2 | runtime-lifecycle PAUSED→RUNNING có stale→SYNCHRONIZING trong bảng nhưng chưa có cạnh diagram | Thêm cạnh hoặc ghi rõ diagram rút gọn cả re-synchronization | FIXED, có transition và guard riêng |
| R08 | P1 | Graceful shutdown recovery step1 ghi desired STOPPED; OS reboot gửi graceful signal nên boot sau có thể không resume desired RUNNING | Tách explicit operator stop với daemon/OS shutdown; preserve desired + drain intent cho reboot, reconnect vẫn policy-gated; chốt KillMode/orphan strategy | FIXED, recovery/production phân biệt trigger, observed và desired; KillMode control-group rõ |
| R09 | P2 | network none chứng minh blocked delivery, không chứng minh zero attempted egress | Trace connect/DNS/syscalls hoặc hook có coverage; thiếu observability thì INCONCLUSIVE cho zero-attempt gate | FIXED, PoC P2 và đoạn coverage nêu hai gate riêng |
| R10 | P2 | B18 gộp reproducible build với deployment, dependency production-gated cuối roadmap; roadmap/tech muốn build sớm M3 | Tách early build task/subtask khỏi production deployment gates | FIXED, B20 M2–M3 chỉ phụ thuộc B01/B02, B18 deployment phụ thuộc B20 |

P1 ở đây nghĩa cần sửa kết luận/contract trước dùng tài liệu làm implementation specification, không phải runtime vulnerability đã tái hiện.

## Điểm kiểm tra đạt trong phạm vi tĩnh

- Không nhầm menu label với feature thực thi đầy đủ; feature inventory phân biệt VERIFIED nhãn/UNKNOWN behavior.
- Source decompile không được xem là buildable; lỗi syntax đã kiểm tra local; ưu tiên original pinned binary là đề xuất có điều kiện.
- Không có capacity/CPU/RAM claim thực nghiệm; weighted matrix ghi rõ judgment, resource chưa đo.
- Modern control plane không import obfuscated model; process/session có bằng chứng static state và System.exit.
- Security boundary rõ: không live server, không credential logs, plugin local trusted không được gọi sandbox.
- Exactly-once không bị hứa quá mức: engine phân biệt local dedup và server effect; UNCERTAIN/reconciliation có mặt.
- Headless không bị đồng nhất với render-free; NoUi vẫn paint, native reachability chưa chứng minh.
- Deployment module count tối giản bằng package trước; không broker/microservice/framework quá sớm.

## Các gate còn bắt buộc trước implementation

Các contracts/gates này đã có trong tài liệu: OS deny-egress + attempt audit trước actual run; shutdown/thread/FD/leak acceptance, daemon crash/orphan fencing, SQLite backup/WAL restore, disk-full và UNCERTAIN effects. Chúng chưa được implementation/runtime validation. Tất cả 10 ADR vẫn Proposed.

## Lượt hai: nhận xét kiểm tra thêm

Các soak tiers được trình bày NOT RUN và có thresholds dự kiến, không nhầm với measurements. Fake và actual runtime verdict tách riêng; cleanup forced kill không bị gọi graceful. Fault suite bao disk full, lost ack, orphan, clock jump và bounded queues. Backup có WAL consistency và restore desired STOPPED. Deployment không tạo/cài service hoặc tự sửa firewall. PoC không dùng SecurityManager để hứa sandbox, không chuyển sang live server khi offline fail. R08/R09 đã được tác giả làm rõ và reviewer đọc lại; đây là sửa specification, không bằng chứng đã kết nối hoặc có lỗi production.

## Evidence CLI bổ sung

Đã tạo và chạy [check_cli_offline.py](../../tooling/check_cli_offline.py), PASS; compiler/temp-only, packaged và rebuilt targets kiểm riêng, game.jar không classpath, không startup/network. Output và giới hạn lưu tại [CLI checks](../evidence/cli-checks.md). Đây là script nghiên cứu tái lập, không implementation PoC.

## Kết luận review cuối

R01–R10 đều FIXED và đã đọc lại nội dung sửa; không còn finding P1/P2 mở trong phạm vi review tài liệu này. B20 khắc phục dependency build sớm, B18 giữ deployment/release gate muộn. README/final report/current status không tuyên bố runtime Linux, headless end-to-end hoặc 24/7 đã đạt. Báo cáo phân biệt audit critical paths với reverse engineering đầy đủ chưa hoàn tất.

Residual blockers cho **actual runtime PoC**, không chặn bàn giao nghiên cứu: approval scope implementation; môi trường OS network-deny và attempt-audit coverage có bằng chứng; artifact/descriptor gate; thread/lifecycle/native/RMS behavior chỉ được kết luận sau actual tests. Chưa có môi trường isolation phù hợp thì chỉ fake suite, không thử client ad hoc.

Open research unknowns: safe coherent snapshots/ack, full character/inventory/map/NPC/quest/skill semantics, dynamic resources, dependency exact versions/provenance/license và performance/soak/capacity. Chúng đã có backlog/gate theo dependency; không cần credentials/test-server để bắt đầu fake lifecycle harness. Rights/server authorization và production approval là gates khi tới đúng scope, không coi sở hữu binary là đã được cấp quyền.

Root báo final validation đã chạy PASS: 68 Markdown, 379 relative links, weighted arithmetic, 4.226 original hashes không đổi và tooling/evidence syntax/JSON checks. Reviewer trực tiếp chạy CLI offline checks PASS; không tự nhận đã lặp toàn bộ root validation trong lượt cuối. Không game startup, live connection, PoC runtime hoặc soak được chạy trong review.
