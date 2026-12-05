# Final PoC report — Phase 2: Headless runtime (macOS)

Ngày: 01/12/2026. Nền tảng: Apple M1, macOS 26.6.2, Temurin 21.0.13 / Corretto 17.0.20. Phạm vi nền tảng đã được người dùng điều chỉnh trong phiên: **macOS CLI, định hướng iOS; Linux de-scoped.** Code: [`poc/`](../../poc/README.md).

## 1. Executive summary
**PC binary + MicroEmulator 2.0.4 chạy được như một runtime headless thật trên macOS, không sửa một file gốc nào.** Game thật (hash pinned) đạt READY trong ~0,5 s, tạo frame ~25 fps không cần cửa sổ, nhận input, ghi RMS bền vững vào file và cô lập được theo từng process. Hai phát hiện quan trọng:
- Game **chủ động thử HTTP + DNS khi khởi động** (`bv.s`, đi ngoài GCF). Sandbox và audit đã chặn cả hai, game vẫn chạy tiếp offline.
- **Không thể dừng game trong JVM** (`destroyApp`/`pauseApp` rỗng; thread game kẹt sau destroy). Stop đáng tin cậy chỉ có ở mức process: 100/100 lần thành công.

Kết luận: đủ điều kiện chuyển sang **Single Worker Runtime trên macOS**, kèm điều kiện về lifecycle (process termination) và network policy. Khả năng chuyển sang iOS **chưa được chứng minh**, xem §15.

## 2. Experiment đã chạy
| Experiment | Kết quả | Tài liệu |
|---|---|---|
| Sandbox deny + canary 3 lớp | PASS | [headless](headless-experiment-report.md), [ADR-011](../adr/ADR-011-offline-network-isolation.md) |
| Baseline NSO-CLI gốc ×5 | PASS | [baseline](baseline-runtime-report.md) |
| Exp A headless true/false | PASS (0 window cả hai) | [headless](headless-experiment-report.md) |
| Exp B display dependencies | Đã lập ma trận | [display](display-dependency-report.md) |
| RMS contract/restart/isolation/corruption | PASS (legacy NPE với file hỏng → adapter) | [RMS](rms-persistence-report.md) |
| Lifecycle pause/resume/destroy/stop/restart/health | Pause/graceful: NOT SUPPORTED/FAIL; stop/restart theo process: PASS | [lifecycle](lifecycle-validation.md) |
| Reinit cùng JVM | Chạy được nhưng rò rỉ thread | [static state](static-state-isolation.md) |
| JDK 17 | PASS | [cross-platform](cross-platform-validation.md) |
| 100 cycles, 3 process, soak 30 phút | PASS | [benchmark](benchmark-report.md) |
| Fault matrix (crash, SIGKILL, SIGSTOP, hang, exception, missing resource, invalid config, hash mismatch) | PASS | [reliability](reliability-test-report.md) |

## 3. Experiment chưa chạy
Exp C (Xvfb, không cần trên macOS) · Exp D (không cần) · Linux x86_64/ARM64 (de-scoped) · macOS x86_64 · soak ≥1 h · crash trong lúc đang ghi RMS · gameplay/login/network thật (không được phép) · iOS.

## 4. Ma trận PASS/FAIL/BLOCKED
Đầy đủ: [acceptance criteria](acceptance-criteria.md). Tóm tắt: tiêu chí 1–13 **PASS** (tiêu chí 4 và 5 PASS ở mức process; graceful trong JVM là FAIL). Các tiêu chí phụ FAIL đúng sự thật: zero startup egress attempt, graceful stop.

## 5–9. Kết quả chính
| Hạng mục | Kết quả |
|---|---|
| Runtime feasibility | **VERIFIED**: startup trong worker p50 491 ms (p95 636), 100/100 |
| True headless | **VERIFIED** trên macOS |
| Virtual display | Không cần (macOS); NOT TESTED |
| RMS persistence | **VERIFIED**: `--rms file` + `-Duser.home` riêng mỗi runtime; preflight/quarantine cho file hỏng |
| Lifecycle | Init/start/health PASS; pause/resume NOT SUPPORTED; graceful stop FAIL; controlled termination PASS (p95 2,58 s) |
| Process isolation | **Bắt buộc**; state/RMS/socket/log tách theo process — PASS |
| Linux | NOT TESTED (de-scoped) |
| Performance | Idle: ~2% core, heap ~10 MB, 13 thread, 13 FD ổn định 30 phút; RSS đỉnh ~165 MB/JVM |

## 10. Technical blockers
| Blocker | Trạng thái |
|---|---|
| RMS memory-only | **Đã giải quyết** (không sửa source) |
| Shutdown lifecycle | Không giải quyết được trong JVM → kiến trúc dùng process termination |
| Static global state | Không giải quyết được trong JVM → one-process-per-runtime |
| Startup egress | Luôn phải bật deny + audit (ADR-011) |
| iOS (AWT, classloading động, không có subprocess) | OPEN (K19) |

## 11. Remaining unknowns
Hành vi sau khi login/gameplay; payload của `bv.s`; tần suất ghi RMS khi chơi; độ ổn định khi chạy hàng giờ/ngày; JDK ≥ 24; iOS AOT.

## 12. Source changes
- **Không sửa** file gốc nào: `python3 tooling/audit_snapshot.py --check` → 4.226/4.226, missing 0, added 0, changed 0.
- Code mới nằm trong `poc/`: `runtime-adapter` (worker, NetAudit, resolver SPI), `runtime-launcher` (NsoPoc, Bench), `persistence-adapter` (RmsStoreInspector), `test-fixtures` (FakeMidlet), `tests`, `scripts`, `benchmarks`.
- Docs: thêm `docs/poc/*`, `ADR-011`. Cập nhật ADR-001/002/003/004/006/007/008/010, risk register (K01–K20), backlog (B01–B24), roadmap, mapping registries, progress docs, `docs/README.md`.

## 13. Test coverage
34 test tự động (16 unit, 18 integration chạy JVM thật), tất cả PASS. Bao phủ: JSON, config, RMS parser (6 dạng hỏng), preflight/backup, artifact pin, lifecycle (start/stop/restart/pause/double start/cooperative), fault (hang/exception/crash/SIGKILL/SIGSTOP/invalid config), net canary, RMS (contract/restart/memory/isolation/corruption ×2). Chưa phủ: redaction log, event-thread exception tự động, crash giữa lúc ghi RMS.

## 14. ADR recommendations
Đề xuất **Accept** (cần người dùng quyết định; hiện vẫn để Proposed):
- ADR-001: candidate B.
- ADR-002: B, true headless trên macOS.
- ADR-004: one-process-per-runtime cho macOS.
- ADR-006: RMS dùng `--rms file`.
- ADR-007: UDS JSON line protocol.
- ADR-011: deny + audit.

ADR-008 cần viết lại theo mục tiêu macOS → iOS. Cần thêm một ADR mới cho chiến lược iOS sau spike AOT.

## 15. Recommended architecture revisions
1. Bỏ giả định "Linux VPS daemon 24/7" làm mục tiêu gần. Chuyển sang **macOS CLI quản lý một worker** (đã có khung trong `poc/`).
2. Stop phải theo trình tự `destroyApp` → `System.exit` → SIGTERM → SIGKILL. Không thiết kế pause/resume trên runtime legacy.
3. Network policy là một thành phần bắt buộc của runtime, không chỉ là việc của môi trường test.
4. **Rủi ro iOS**: kiến trúc process-per-runtime và host MicroEmulator dựa trên AWT **không chuyển được nguyên trạng** sang iOS. Trước khi đầu tư sâu, cần spike AOT (B21) để biết game bytecode có chạy trên một Java runtime cho iOS hay không.

## 16. Next implementation milestone
**M3 — Single Worker Runtime (macOS):**
- worker host ổn định (B10);
- snapshot ACL tối thiểu (B05);
- log có giới hạn kích thước và redaction (B07);
- atomic RMS (B23);
- soak 8–24 h (B24).

Song song: **B21 spike AOT**.

## Trả lời 10 câu hỏi
| # | Câu hỏi | Trả lời (theo evidence) |
|---|---|---|
| 1 | Dùng PC Binary + MicroEmulator làm runtime nền tảng? | **Có, trên macOS.** READY 100/100, chạy ổn định 30 phút, không sửa binary |
| 2 | True headless khả thi? | **Có (macOS).** 0 window, không cần display |
| 3 | Cần virtual display? | **Không** (macOS) |
| 4 | Cần chỉnh sửa legacy source? | **Không.** Mọi thứ đều làm qua adapter và đối số (`--rms file`), không đụng file gốc |
| 5 | Cần viết lại game client? | **Không** cho macOS. Với iOS chưa có evidence là cần, nhưng cần host mới (xem nghiên cứu iOS) |
| 6 | RMS lưu bằng gì? | **`FileRecordStoreManager` có sẵn** (format `.rs`), mỗi runtime một home + preflight/backup; không cần SQLite |
| 7 | Restart đáng tin cậy? | **Có ở mức process** (100/100); **không** trong cùng JVM |
| 8 | Process isolation bắt buộc? | **Có** |
| 9 | Linux VPS khả thi? | **NOT TESTED**, không còn là mục tiêu theo quyết định của người dùng |
| 10 | Đủ điều kiện chuyển sang Single Worker Runtime? | **Có cho macOS**, với 3 điều kiện: stop theo process, deny + audit mạng, preflight RMS. Chưa đủ cho iOS |
