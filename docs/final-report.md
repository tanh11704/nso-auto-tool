# NSO Automation Platform — Báo cáo nghiên cứu và thiết kế

Ngày: 30/11/2026, Asia/Ho_Chi_Minh. Phạm vi: audit tĩnh, kiểm tra local offline và thiết kế; không triển khai platform hoặc PoC game. ADR đều **Proposed**. Đây là kết quả nghiên cứu các critical paths, không tuyên bố đã giải mã toàn bộ source/game protocol.

## 1. Executive Summary
**Chưa có bằng chứng cần viết lại game client.** Đường khởi đầu ít thay đổi nhất là dùng binary PC đang được NSO-CLI chạy qua MicroEmulator Headless, kiểm chứng bằng PoC offline có network isolation. NSO-CLI tái sử dụng được parser, key mapping, manifest validation và ý tưởng bootstrap; hiện không phải daemon, automation engine hoặc session manager.

**Headless có cơ sở kỹ thuật nhưng chưa được chứng minh end-to-end.** Headless entry đã tồn tại và được đối chiếu bytecode; NoUi vẫn raster paint. `destroyApp()` rỗng và RMS headless dùng memory là hai blocker reliability trực tiếp. Full runtime Linux/macOS, graceful cleanup, state coherence và 24/7 vẫn **UNKNOWN**.

Target đề xuất: một daemon Java nhỏ, một process/JVM mỗi game session, ACL versioned trong worker, FSM task/scheduler bounded, SQLite local cho control state và RMS riêng nếu PoC chứng minh persistence. Chưa cần Spring Boot, microservices, broker, Redis hoặc database server.

## 2. Current Project Assessment
Workspace thực tế gồm `NSO-CLI/` và `legacy/{NST_APK_V1,NST_PC_V1,NST_X1}`; không có Git metadata tại root. Quét được 4.211 Java files: CLI 1, PC 717, APK 3.302, X1 191. Có APK, EXE tự chứa ZIP/JRE/JAR và X1 JAR. [Repository audit](discovery/repository-audit.md) đối chiếu 4 projects, 5 platforms, source/resource/license/build/test/config/logging.

Decompiled trees chưa phải project build được: cả ba entry `GameMidlet.java` fail syntax probe. Source có `.Class` references, duplicate names/descriptors, `.case.java` filenames và handler body không decompile. Binary và source phải được đối chiếu theo version, không sửa hàng loạt để ép compile. [Buildability](discovery/buildability-report.md), [inventory](evidence/inventory.json).

## 3. NSO-CLI Assessment
Một source Java 273 dòng, POSIX launcher và 3 JAR. Implemented: UTF-8/BOM/comments parser, `press/wait/quit`, key aliases, duration validation, manifest MIDlet lookup, Headless bootstrap, Display wait và input queue latch. EOF/quit dẫn đến destroy rồi `System.exit`; main và game cùng JVM. Chưa có daemon, multi-session, desired state, persistent config quản trị, recovery budgets, task checkpoint, bounded production logging/metrics.

**Đã chạy local:** compile --release8 trên Temurin21.0.13 PASS; help PASS; parser reflection cases PASS; packaged main-class disassembly khớp compiled source. Không có game startup. Chi tiết và classification [CLI audit](discovery/nso-cli-audit.md). Đề xuất vai trò management CLI + tái dùng bootstrap trong worker, giữ Java; không rewrite ngôn ngữ.

## 4. Legacy Source Assessment
| Bản | Giá trị đã thấy | Hạn chế |
|---|---|---|
| PC | Source desktop MicroEmulator; Headless/NoUi; CLI JARs trùng byte với JAR nhúng EXE | Native Windows code và JNA tồn tại; reachability headless chưa proof; source invalid |
| APK | Android loader, Activity/display config, jar→DEX conversion, resources/native payload | Android Context/Activity/ABI không phải Java SE VPS; game nhúng khác PC |
| X1 | Reference automation/config và handler mappings | Obfuscation shift; class/method tên giống không đảm bảo equivalence |

PC/ APK game có 192 Java files; X1 191. Binary game có 193 major52 classes mỗi artifact, manifest MIDP2/CLDC1.1 không chứng minh full JDK/CLDC compatibility. Không chọn toàn bộ một bản là “tốt nhất”; chọn candidate theo component. [Cross-version](reverse-engineering/cross-version-comparison.md), [dependencies](discovery/dependency-inventory.md).

## 5. Existing Feature Inventory
Đã lập 11 nhóm feature candidates: Auto nhận đồ, Đổi chữ, repeated item/quantity operations, loot/attack configuration, group/buff, level/quest menu labels, boss labels, task chain, task threads và config/RMS. Có 66 nhãn được giải mã offline với checksum; **nhãn không là bằng chứng feature hoạt động đầy đủ**.

Hành vi có source proof gồm `p` task flow và các loop/service calls; nhiều semantics packet/ack/preconditions vẫn Unknown. Không chấp nhận feature parity/runtime success trước test. [Feature inventory](reverse-engineering/feature-inventory.md) ghi entry/input/output/dependencies/preconditions/UI/limitation/testability cho từng nhóm; [compatibility](reverse-engineering/compatibility-matrix.md).

## 6. Headless Feasibility
VERIFIED: `Headless.main` khởi tạo NoUi context và MIDlet; Main có headless branch; CLI đặt `java.awt.headless=true`. VERIFIED: NoUi vẫn tạo mutable image/paint; loop update/repaint/serviceRepaints cùng đường; `Headless.java:20-21` ép RMS memory; `GameMidlet.java:31-35` destroy/pause rỗng, đã đối chiếu bytecode.

INFERRED: có thể chạy không cửa sổ mà không viết lại core. UNKNOWN: actual game offline init, image/font/Toolkit behavior, native reachability, Linux no DISPLAY, no resource/thread leaks và safe snapshot. Không tắt repaint trước behavior tests. [Headless report](architecture/headless-feasibility.md), [loop](reverse-engineering/game-loop-analysis.md).

## 7. Recommended Base Runtime
**Candidate B: PC binary từ NSO-CLI/lib**, pin game+emulator hashes, process riêng. Lý do: đã có đường CLI compile/help kiểm chứng và Headless entry thật, binary trùng artifact PC. Không dùng invalid decompiled source làm prerequisite rebuild. APK/X1 giữ làm reference cho feature/mapping, không trộn class mù. Đây là đề xuất, chưa Accepted và chưa runtime certified. [Weighted matrix](architecture/architecture-options.md), [ADR001](adr/ADR-001-legacy-source-selection.md).

## 8. Recommended Architecture
**Target E tối giản:** control plane modular monolith một daemon; workers process/session; ACL giấu obfuscated classes; immutable snapshots/events/errors; engine task FSM+claims/deadlines; SQLite cho desired/history/checkpoints. CLI không giữ process game sống và không import legacy. CLI-daemon local socket candidate; daemon-worker framed stdio nếu log tách an toàn, socket fallback.

Daemon chạy dưới OS manager; đóng terminal/IDE/SSH/CLI không là stop intent. Operator explicit stop khác OS reboot drain: desired STOPPED chỉ explicit stop, OS shutdown giữ desired/restart policy. Một active generation/workerId, stale messages bị fence. [Target](architecture/target-architecture.md), [modules](architecture/module-design.md), [lifecycle](architecture/runtime-lifecycle.md), [concurrency](architecture/concurrency-model.md).

## 9. Recommended Technology Stack
Giữ Java; Java21 candidate cho code mới vì toolchain có sẵn, worker JDK riêng nếu actual PoC chứng minh cần. M2 chỉ JDK+pinned artifacts+isolated harness/FakeRuntime; sau đó chọn một build tool (Maven candidate), test framework phù hợp JDK. SQLite/codec/Picocli/structured logging thêm khi cần thật; Micrometer/Prometheus/Grafana/dashboard để sau baseline. Không mặc định Spring Boot/Quartz/Resilience4j/Testcontainers cho runtime đầu.

[Technology evaluation](architecture/technology-stack.md) đánh giá tất cả candidates về use case/compatibility/overhead/alternatives/phase, có primary-source references. Không có dependency tải/cài hoặc version lock mới trong source.

## 10. Reusable Components
| Component | Mức reuse | Điều kiện |
|---|---|---|
| CLI parser, key aliases, manifest validation | REUSE/ADAPT | Tách khỏi exit/runtime ownership; giữ compatibility tests |
| Input queue latch | ADAPT | Deadline/owner/fresh state guard, no key-secret trace |
| Headless MicroEmulator + game binary | ADAPT/INVESTIGATE | Startup/cleanup/native/RMS PoC, pin hashes |
| Legacy automation/config | ADAPT từng entry | Version mapping, preconditions/ack/cancel proof; no wholesale copy |
| Decompile + tham-khao bytecode | REUSE research evidence | Không coi source compileable hoặc handler complete |

## 11. Components Requiring Modification
Sau approval: CLI management transport, entry ownership thay System.exit-driven workflow, startup deadline bao bootstrap, script size/duration bounds, redacted logs và cancellation. Legacy integration qua adapter riêng; không refactor game source hiện tại. Persistent RMS cần bootstrap/provider test; không giả định SQLite tự sửa RMS. [Technical debt](roadmap/technical-debt.md).

## 12. Components Requiring New Implementation
Parent harness/Fake MIDlet, worker host/ACL contracts, read-only snapshots, engine/FakeRuntime, control store/migrations, supervisor/reconciler/generation fencing, management API/CLI client, metrics/rotation/backups và release/service packaging. Gộp package ban đầu; không tạo15 deployables. [Module boundaries](architecture/module-design.md), [backlog20 tasks](roadmap/backlog.md).

## 13. Reliability Strategy
Desired/observed tách biệt; liveness/readiness/progress khác nhau; heartbeat không proof game thread khỏe. Typed errors, bounded jittered retries/breaker, persistent budgets, stop priority, graceful deadline+containment, state uncertainty after lost ack, startup reconcile/orphan ownership, bounded queues/log/disk, consistent backup/restore. Permanent rejection/credentials/CAPTCHA/unknown không auto retry vô hạn.

Exactly-once server effect chưa chứng minh; local request dedup không thay authoritative reconciliation. [FMEA](reliability/failure-mode-analysis.md), [recovery](reliability/recovery-strategy.md), [resource](reliability/resource-management.md), [observability](reliability/observability.md).

## 14. Deployment Strategy
Candidate một Linux VPS/mini server nonroot+systemd, một daemon và child JVM, private state dirs, immutable releases, limits calibrated sau benchmark, log rotation, backup+restore drills và rollback compatible schema. MacBook cho dev; sleep không đảm bảo24/7. Docker optional cho offline isolation/reproducible tests, không mandatory production. Linux VPS **có cơ sở khả thi nhưng chưa verified**.

Systemd KillMode control-group proposal ngăn child tồn tại sau unit stop; daemon crash startup vẫn phải fence theo generation/start token. Không triển khai service trong nghiên cứu. [Deployment](deployment/deployment-architecture.md), [production gates](deployment/production-deployment.md), [runbooks](runbooks/incident-response.md).

## 15. Major Technical Risks
Memory RMS, empty destroy/pause, startup thiếu overall deadline, static shared state, partial decompile/handler holes, update-render coupling, native/Toolkit dependencies, unmapped state/ack, log secret exposure và duplicate worker sau crash. Resource/capacity/leak/MTTR chưa đo. [Risk register16 entries](discovery/risk-register.md), [FMEA](reliability/failure-mode-analysis.md).

## 16. Unknowns and Blockers
Chưa giải mã toàn bộ character/world/inventory/NPC/quest/skill/equipment; registry giữ Confidence thay giả certainty. Chưa resolve toàn bộ dynamic resources/dependency exact versions/license/provenance. Chưa actual startup Linux/Mac, persistence RMS hoặc graceful cleanup/soak. Chưa có endpoint/test credentials/authorization cho server; không cần chúng để review kế hoạch fake/offline đầu.

[Domain investigation](reverse-engineering/domain-investigation.md), [open questions](progress/open-questions.md), [independent review](progress/independent-review.md). Các unknown được chuyển backlog và gate cụ thể; không dùng như lý do tự triển khai vượt scope.

## 17. Proof of Concept Plan
P1 parent harness+fake child → P2 policy deny egress **và attempt-audit coverage** → P3 hash/descriptor gate → actual binary offline stage → snapshot → graceful vs forced verdict →100 cycles/metrics → RMS restart roundtrip → platform matrix. Network policy ngăn delivery không đủ chứng minh zero attempted egress; thiếu DNS/connect audit coverage thì INCONCLUSIVE.

PoC **chỉ là kế hoạch**, chưa sửa source/khởi tạo game. Approval đề nghị P1–P3 trước; actual run có gate riêng. [PoC details](roadmap/proof-of-concept.md), [acceptance](roadmap/acceptance-criteria.md).

## 18. Implementation Roadmap
M0 audit/M1 critical reverse-engineering snapshot → approved M2 offline PoC → M3 single read-only worker → M4 FSM/FakeRuntime → M5 persistence/recovery → M6 daemon/supervisor/CLI → M7 multi-worker → M8 Linux deployment+168 h gate → M9 optional metrics/dashboard → M10 plugin/optimization. Basic logs/metrics không chờ M9.

20 backlog work items có ID/priority/dependencies/approach/acceptance/complexity/source-change/test requirements. 10 ADR Proposed; no implementation claimed. [Roadmap](roadmap/implementation-roadmap.md), [backlog](roadmap/backlog.md), [soak tiers](testing/soak-test-plan.md).

## 19. Suggested First Implementation Task và các quyết định cần duyệt
**B01: parent lifecycle harness với Fake MIDlet**, deadline/bootstrap/stop, bounded output, child identity/reap, deterministic failure/cancellation; chưa load actual game. Đây là việc đầu tiên giảm rủi ro bằng test độc lập thay vì scaffold platform hoặc viết lại client.

Cần bạn review/phê duyệt: B baseline PC và target E có điều kiện; scope PoC P1–P3 rồi gate actual run; process/session; Java/JDK compatibility strategy; config/RMS persistence semantics; local IPC channels; desired state khi reboot; retry/error/uncertain-action policy. Production/test-server endpoints, credentials/rights, deployment và live behaviors cần approval riêng khi thực sự tới giai đoạn đó. ADR không được chuyển Accepted trước quyết định rõ.

## Trả lời trực tiếp các câu hỏi quyết định
| Câu hỏi | Kết luận |
|---|---|
| Có cần viết lại game client? | Chưa có evidence cần; ưu tiên binary+adapter và PoC. |
| CLI tái dùng mức nào? | Parser/key/manifest/bootstrap có giá trị; role management CLI + một phần worker adapter, chưa core 24/7. |
| Nguồn nền tảng nào? | PC binary hiện có cho PoC vì đường Headless và CLI trùng artifact; reference theo component, không chọn toàn tree. |
| Headless khả thi? | Entry có thật; actual initialization/cleanup/Linux và 24/7 chưa được chứng minh. |
| Trở ngại lớn nhất? | RMS memory, lifecycle no-op, state/ack mapping, decompile invalid và native/render coupling. |
| Tách runtime khỏi CLI? | CLI local client → daemon OS service → isolated worker JVM/ACL; terminal không sở hữu runtime. |
| Linux VPS chạy được? | Candidate có lý do kỹ thuật; cần offline no-display/platform/soak gates trước xác nhận. |
| 24/7 ổn định thế nào? | Persist desired/retry/checkpoint, health+progress, bounded recovery, generation fencing, limits/log/backup/restore và staged soak. Chưa đạt hiện tại. |
| Kiến trúc đơn giản nhất? | Một host, một daemon modular, process/session, SQLite, FSM+FakeRuntime; không broker/cluster. |
| Implement đầu tiên? | B01 fake lifecycle harness; actual game sau isolation/audit gate. |
| Cần duyệt gì? |10 ADR Proposed và PoC scope trước implementation; production/live permission riêng. |
