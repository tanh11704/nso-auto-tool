# Backlog triển khai — Proposed; PoC Phase 2 đã thực hiện một phần (01/12/2026)

## Ưu tiên sau rà soát A–H ngày 19/12/2026

- P0. Chạy bộ Linux 50 lượt với image sẵn có khi Docker hoạt động. Giữ gate nghiệm thu mạng, proxy thật và phiên một giờ.
- P1. Ghi bằng chứng cho [từng mục trên server](../runbooks/live-acceptance-checklist.md), đặc biệt Remap, Quạt, chuỗi Ameji, điểm và mua vật phẩm. Kiểm tra sức tải ở VPS thật trước khi tăng lên 16 ô.
- P2. Đánh khi Quạt rảnh còn khóa tới khi xác minh được ngắt đánh để hỗ trợ ngay.

Đã cập nhật [trạng thái A–G và hạ tầng H](../progress/current-status.md). Các epic bên dưới là kế hoạch ban đầu.

## Quy ước
Must/Should/Could theo MoSCoW; P0 là gate an toàn/đúng đắn, không nghĩa đã có exploit. Complexity S/M/L là tương đối, chưa gán ngày. Epic E1–E9 gom theo outcome; mỗi work item là Story/Task thực thi được. Expected source changes chỉ sau approval, không phải thay đổi đã thực hiện.

Won't Have scope đầu: rewrite client toàn bộ, broker/microservices/distributed cluster, bypass protection, live automation chưa được cấp phép, arbitrary untrusted plugins, feature parity trước lifecycle stability.

## B01 — Parent lifecycle harness + Fake MIDlet

**Trạng thái 01/12/2026: DONE (macOS).** `poc/runtime-launcher`, `poc/test-fixtures/FakeMidlet`; deadline bootstrap, escalation SIGTERM/SIGKILL, identity PID+start instant; integration tests PASS.

| Thuộc tính | Nội dung |
|---|---|
| Epic / priority | E1 Offline PoC; Must/P0 |
| Description / technical approach | Harness spawn fake child, deadline toàn bootstrap/stop, bounded pipes và process identity; chưa load game. |
| Dependencies | Approval PoC |
| Acceptance criteria | Fake startup/timeout/stop/control-lost deterministic; zero orphan; parent không bị System.exit child. |
| Estimated complexity | M |
| Expected source changes | Thư mục PoC/tooling mới; không sửa NSO-CLI/legacy |
| Testing requirements | Unit fake clock + child process integration |

## B02 — Pin artifacts và validate binary descriptors

**Trạng thái: DONE (farm adapter, 07/12/2026).** SHA-256 pin + manifest + class entries trong `nso-poc runtime probe`; negative test hash mismatch PASS. `tooling/check_legacy_descriptors.py` đối chiếu mọi tham chiếu member legacy trong mã farm/worker với `javap -p -s` của `game.jar` đã ghim (283 tham chiếu, 144 member, 0 sai lệch), ghim thứ tự đọc của `bH.c`/`bH.a`, có `--self-test` âm.

| Thuộc tính | Nội dung |
|---|---|
| Epic / priority | E1 Offline PoC; Must/P1 |
| Description / technical approach | Đối chiếu SHA256 game/emulator, member JVM descriptors, resource manifest; registry key theo profile. |
| Dependencies | B01 |
| Acceptance criteria | Hash/version mismatch fail trước class init; original integrity unchanged. |
| Estimated complexity | S |
| Expected source changes | Profile manifest và adapter contract mới |
| Testing requirements | Archive/descriptor contract; negative fixtures |

## B03 — Actual offline initialization/shutdown probe

**Trạng thái: DONE (macOS).** OFFLINE READY PASS; 100/100 cycles; graceful in-JVM FAIL (bằng chứng), containment PASS; no window/orphan. Zero-egress FAIL: game thử HTTP+DNS lúc khởi động (bị chặn).

| Thuộc tính | Nội dung |
|---|---|
| Epic / priority | E1 Offline PoC; Must/P0 |
| Description / technical approach | Deny external egress ở OS/container trước startup; observe Headless callback/thread/resources; inspect cleanup trước process exit. |
| Dependencies | B02 + network isolation evidence + approval actual run |
| Acceptance criteria | Actual OFFLINE_READY hoặc blocker có evidence;100cycles graceful≤10s đề xuất, forced kill tách verdict; no GUI/egress/orphan. |
| Estimated complexity | L |
| Expected source changes | Harness/adapter probe riêng, không sửa game binary |
| Testing requirements | Actual isolated lifecycle100cycles, startup hang injection |

## B04 — Persistent RMS feasibility

**Trạng thái: DONE (macOS).** `--rms file` + `user.home` riêng; restart roundtrip, isolation, CRUD contract PASS; adapter preflight/quarantine cho file hỏng.

| Thuộc tính | Nội dung |
|---|---|
| Epic / priority | E1 Offline PoC; Must/P1 |
| Description / technical approach | Kiểm provider/bootstrap semantics từ bytecode, synthetic RMS namespace per worker, restart roundtrip. |
| Dependencies | B03 |
| Acceptance criteria | Byte value roundtrip sau JVM restart; namespace không collision; memory-only không pass. |
| Estimated complexity | M |
| Expected source changes | Adapter bootstrap và temp state config mới sau approval |
| Testing requirements | RMS read/write/restart/corruption fixtures |

## B05 — Snapshot ACL và inbound confirmation mapping

| Thuộc tính | Nội dung |
|---|---|
| Epic / priority | E2 Worker adapter; Must/P1 |
| Description / technical approach | Trace bH binary/refs, đọc state owner-thread; capability/freshness/epoch và descriptor gate; không expose chưa map. |
| Dependencies | B03 |
| Acceptance criteria | Read-only snapshot coherent; stale/UNKNOWN blocks effect; fixtures pin theo version. |
| Estimated complexity | L |
| Expected source changes | Worker game-adapter mới; registry/docs mở rộng |
| Testing requirements | Fake + actual adapter contract/no-network |

## B06 — FSM task và FakeRuntime deterministic

| Thuộc tính | Nội dung |
|---|---|
| Epic / priority | E3 Engine; Must/P1 |
| Description / technical approach | Single command owner, Clock port, claims arbiter/priority/dependencies/deadline; implement one read-only task trước. |
| Dependencies | B05 contract; fake development có thể bắt đầu sớm |
| Acceptance criteria | All lifecycle/cancel/pause/timeout guards tested; unknown epoch không command. |
| Estimated complexity | L |
| Expected source changes | Engine/core/test simulator mới |
| Testing requirements | State transition matrix, fake clock, conflict/starvation |

## B07 — Structured bounded logs và secret redaction

**Trạng thái: PARTIAL.** Worker phát JSON events; đích mạng hash SHA-256. Chưa có rotation/bounded queue/canary-secret test.

| Thuộc tính | Nội dung |
|---|---|
| Epic / priority | E2 Worker adapter; Must/P1 |
| Description / technical approach | Tách protocol/log, disable raw key/script traces khi integration; correlation và bounded queues. |
| Dependencies | B01 |
| Acceptance criteria | Canary-secret không xuất log/JSON/dump metadata; log flood không deadlock control. |
| Estimated complexity | M |
| Expected source changes | Observability port/worker sinks; sửa CLI trace chỉ sau approval |
| Testing requirements | Redaction/flood/backpressure integration |

## B08 — Script compatibility và validation bounds

| Thuộc tính | Nội dung |
|---|---|
| Epic / priority | E4 CLI; Should/P2 |
| Description / technical approach | Tách parser compile được, giới hạn script bytes/steps/duration, giữ press/wait/quit semantics đã test; deadline/cancel. |
| Dependencies | B01 |
| Acceptance criteria | BOM/comments/quit behavior retained; invalid inputs có line/error và no runtime init. |
| Estimated complexity | M |
| Expected source changes | NSO-CLI source chỉnh riêng sau approval; parser tests |
| Testing requirements | Parser boundary + cancellation no game |

## B09 — Checkpoint, UNCERTAIN và reconciliation

| Thuộc tính | Nội dung |
|---|---|
| Epic / priority | E3 Engine; Must/P1 |
| Description / technical approach | Versioned intent/confirmation checkpoint; lost ack tạo UNCERTAIN; reconcile authoritative fresh state. |
| Dependencies | B05 + B06 |
| Acceptance criteria | Không resend side effect khi unknown; mismatched plugin/epoch/config fails safe. |
| Estimated complexity | L |
| Expected source changes | Engine checkpoint codec + store port mới |
| Testing requirements | Crash before/after ack fixtures; codec migration |

## B10 — Single worker host và process ownership

| Thuộc tính | Nội dung |
|---|---|
| Epic / priority | E2 Worker adapter; Must/P1 |
| Description / technical approach | Worker entry tách CLI, one JVM/session, private RMS/workdir, handshake generation/version. |
| Dependencies | B03 + B04 + B05 + B07 |
| Acceptance criteria | Worker observed lifecycle đúng; artifacts gated; graceful vs containment có metrics. |
| Estimated complexity | L |
| Expected source changes | Worker entry/core protocol mới; tái dùng CLI bootstrap qua adapter |
| Testing requirements | Lifecycle/resources/IPC contract, duplicate generation |

## B11 — SQLite state/config và migrations/backup

| Thuộc tính | Nội dung |
|---|---|
| Epic / priority | E5 Reliability; Must/P1 |
| Description / technical approach | Single writer transaction desired/generation/outbox/checkpoints; bounded retention; checksum schema; consistent backups. |
| Dependencies | B09 contract + B10 |
| Acceptance criteria | Restart roundtrip + corrupt state fail closed; restore offline desired STOPPED; no secrets DB. |
| Estimated complexity | L |
| Expected source changes | Persistence/control packages và SQL mới |
| Testing requirements | Transaction/crash/busy/disk/backup restore tests |

## B12 — Bounded recovery policy và watchdog

| Thuộc tính | Nội dung |
|---|---|
| Epic / priority | E5 Reliability; Must/P1 |
| Description / technical approach | Liveness/readiness/progress, typed errors, jitter budgets persisted, breaker, deadline cleanup. |
| Dependencies | B10 + B11 |
| Acceptance criteria | Transient bounded; denied/unknown/permanent no retry; budget survives daemon reboot. |
| Estimated complexity | L |
| Expected source changes | Supervisor/recovery policy mới |
| Testing requirements | Fake disconnect/deadlock/crash/clock tests |

## B13 — Daemon reconciler, fencing và orphan policy

| Thuộc tính | Nội dung |
|---|---|
| Epic / priority | E6 Control plane; Must/P1 |
| Description / technical approach | Singleton lock, process start token+generation, desired-first transaction, drain pipes, adopt only verified child. |
| Dependencies | B11 + B12 |
| Acceptance criteria | Client/daemon crash không tạo dual generation; stop ngăn respawn; no orphan sau cleanup. |
| Estimated complexity | L |
| Expected source changes | Daemon/supervisor/process launcher mới |
| Testing requirements | Concurrent start + daemon crash commit/ack boundaries |

## B14 — Management commands và local control API

| Thuộc tính | Nội dung |
|---|---|
| Epic / priority | E4 CLI; Must/P1 |
| Description / technical approach | Picocli nếu có giá trị, CLI↔daemon UDS candidate, HTTP loopback fallback; JSON schema/exit codes/deadlines. |
| Dependencies | B13 |
| Acceptance criteria | Kill CLI/log tail không dừng workers; accepted khác ready; idempotent request IDs. |
| Estimated complexity | M |
| Expected source changes | CLI control client/daemon handler mới; giữ Java |
| Testing requirements | Fake daemon client contract/permission/timeouts |

## B15 — Multi-worker isolation và admission limits

| Thuộc tính | Nội dung |
|---|---|
| Epic / priority | E7 Multi-worker; Must/P1 |
| Description / technical approach | Independent process/RMS/log/config, reject duplicate IDs, cap startup concurrency; measure before maxWorkers. |
| Dependencies | B13 + B14 |
| Acceptance criteria | 2+ fake workers isolated; stale event rejected; one crash không ảnh hưởng session khác. |
| Estimated complexity | L |
| Expected source changes | Supervisor configuration/admission policies mới |
| Testing requirements | Multi-child fault tests,72h tier |

## B16 — Baseline, fault matrix và soak gates

**Trạng thái: PARTIAL.** Baseline NSO-CLI ×5, 100 cycles, 3 process đồng thời, soak 30 phút, fault matrix (crash/kill/stop/hang/missing resource/corrupt RMS). 1/8/24/72/168 h NOT RUN.

| Thuộc tính | Nội dung |
|---|---|
| Epic / priority | E5 Reliability; Must/P1 |
| Description / technical approach | JFR/OS samples + reproducible scenarios;100cycles và1/8/24/72/168h staged; no sizing until measured. |
| Dependencies | B10; full tiers sau B15 |
| Acceptance criteria | Raw metrics/verdict per platform/workload; no forced kill hidden as graceful; leak/resource gates satisfied. |
| Estimated complexity | L |
| Expected source changes | Benchmark harness/report artifacts; không game behavior edits |
| Testing requirements | Performance/pressure/network fake/crash/restore tests |

## B17 — Provenance, licenses và dependency SBOM

| Thuộc tính | Nội dung |
|---|---|
| Epic / priority | E8 Release; Must/P0 release |
| Description / technical approach | Read all packaged notices, identify exact upstream versions where possible, confirm rights before redistribution. |
| Dependencies | M0 evidence + operator source information |
| Acceptance criteria | Unknown rights không publish; checksum/version/license source recorded; no unsupported legal conclusions. |
| Estimated complexity | M |
| Expected source changes | SBOM/provenance docs mới |
| Testing requirements | Manifest completeness and release review |

## B18 — Linux deployment và rollback

| Thuộc tính | Nội dung |
|---|---|
| Epic / priority | E8 Release; Must/P1 |
| Description / technical approach | Dùng artifact reproducible từ B20; immutable release/state; systemd plan tested trên authorized host; backup/rollback drill. |
| Dependencies | B15 + B16 + B17 + B20 + production approval |
| Acceptance criteria | Linux no-display/platform gates,168h evidence, boot/restore/rollback; no public API. |
| Estimated complexity | L |
| Expected source changes | Service/release files mới sau approval; runtime original intact |
| Testing requirements | Cross-platform contract, host reboot staging, restore |

## B19 — Optional metrics history/dashboard/plugins

| Thuộc tính | Nội dung |
|---|---|
| Epic / priority | E9 Extensions; Could/P3 |
| Description / technical approach | Chỉ thêm metrics exporter/dashboard hoặc task plugin có nhu cầu và capability proof; no arbitrary upload. |
| Dependencies | B18 + stable SPI approval |
| Acceptance criteria | Telemetry không block runtime; auth/redaction; plugin contract fixtures và version pin. |
| Estimated complexity | L |
| Expected source changes | Optional observability/dashboard/plugin code mới |
| Testing requirements | API/security/cardinality/plugin conformance |

## B20 — Reproducible build sớm cho modern code

**Trạng thái: PARTIAL.** `poc/build.sh` offline (javac/jar, release 17 + SPI 21), test runner không phụ thuộc ngoài. Chưa pin toolchain checksum/deterministic jar.

| Thuộc tính | Nội dung |
|---|---|
| Epic / priority | E2 Worker adapter; Must/P1, M2–M3 |
| Description / technical approach | Chọn một build tool và pin toolchain/dependency/plugin versions cho harness/modern code; không rebuild legacy source. Local offline unit/fake suite trước; CI private chỉ khi rights/config được duyệt. |
| Dependencies | B01 + B02; không phụ thuộc B15/B16/production approval. Cài/tải dependency chưa có theo scope implementation approval. |
| Acceptance criteria | Clean temp checkout/workdir build được cùng source+inputs; deterministic artifact metadata hoặc documented reproducibility bounds; no implicit game startup/external game network; manifest hashes và command recipe. |
| Estimated complexity | M |
| Expected source changes | Build wrapper/config/modern test wiring mới sau approval; chưa publish binaries/CI assets game. |
| Testing requirements | Clean local rebuild, unit/fake suite, dependency checksum verification; optional private CI tách gate publication/licensing. |

## Work items mới từ PoC Phase 2
| ID | Nội dung | Priority | Phụ thuộc |
|---|---|---|---|
| B21 | Spike AOT: MicroEmulator + game.jar dưới GraalVM Native Image trên macOS (bước trước iOS) — classloading/instrumentation, AWT | Must/P0 (hướng iOS) | B03 |
| B22 | Display adapter không AWT (raster `int[]`) bám `DisplayComponent`/`DeviceDisplay`/`FontManager` | Should/P1 (nếu B21 cho thấy AWT là blocker) | B21 |
| B23 | Atomic RMS writer (custom RecordStoreManager: temp+fsync+rename) + crash-during-write test | Should/P1 | B04 |
| B24 | Soak dài trên macOS (`caffeinate`), 8/24 h | Should/P1 | B10 |

## Suggested first implementation task
B01: parent harness với Fake MIDlet trước khi actual game. Các subtask theo thứ tự: fake child lifecycle protocol → bounded output/deadlines → cancellation/reap assertions → fault fixtures → review network isolation plan cho B03. Không implement daemon hay refactor legacy trước PoC. Xem [PoC](proof-of-concept.md), [roadmap](implementation-roadmap.md), [criteria](acceptance-criteria.md).
