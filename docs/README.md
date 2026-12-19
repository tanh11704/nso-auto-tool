# NSO Automation Platform — Research & Design

**Cập nhật 19/12/2026.** Xem [đối chiếu website với client và cấu hình](roadmap/review-2026-12/I-doi-chieu-website.md). Xem [dashboard và vận hành](../poc/farm/README.md), [số đo VPS](../poc/deploy/README.md) và [checklist nghiệm thu live](runbooks/live-acceptance-checklist.md). Những mốc bên dưới mô tả các giai đoạn trước.

Bộ tài liệu tiếng Việt cho snapshot ngày **30/11/2026**. Bắt đầu bằng [báo cáo tổng kết](final-report.md), [trạng thái hiện tại](progress/current-status.md) và [NSO-CLI audit](discovery/nso-cli-audit.md).

**Cập nhật 01/12/2026 — PoC Phase 2 đã chạy runtime thật trên macOS:** xem [PoC Phase 2](poc/README.md) và [final PoC report](poc/final-poc-report.md). Mục tiêu nền tảng hiện tại: macOS CLI → iOS (Linux de-scoped).

**Phạm vi đã làm (30/11):** audit 4 projects, source/bytecode/archive analysis, CLI local compile/help/parser checks, architecture/reliability/testing/deployment design và roadmap. **Chưa làm:** actual game startup, PoC implementation, live/server connection, benchmark/soak, refactor source hoặc production deployment. Critical paths đã điều tra; toàn bộ gameplay/domain/method mapping chưa hoàn tất.

## Cách đọc evidence
- **VERIFIED:** nhìn thấy ở source/bytecode hoặc test local được ghi rõ; không mặc định runtime đã chạy.
- **INFERRED:** suy luận có reasoning và điều kiện; **UNKNOWN:** chưa đủ bằng chứng.
- Registry confidence VERIFIED/HIGH/MEDIUM/LOW/UNKNOWN phải đọc kèm variant/hash/descriptor.
- Kiến trúc, interfaces, timeouts, thresholds và 10 ADR ở trạng thái **Proposed**, cần review trước implementation.

## Đường đọc theo mục tiêu
| Mục tiêu | Tài liệu |
|---|---|
| Review kết luận và lựa chọn | [Final report](final-report.md), [options + weighted matrix](architecture/architecture-options.md), [target](architecture/target-architecture.md) |
| Hiểu source hiện tại | [Repo audit](discovery/repository-audit.md), [CLI audit](discovery/nso-cli-audit.md), [loop](reverse-engineering/game-loop-analysis.md), [mappings](reverse-engineering/class-mapping.md) |
| Quyết định PoC | [Headless feasibility](architecture/headless-feasibility.md), [PoC scope/gates](roadmap/proof-of-concept.md), [backlog B01](roadmap/backlog.md) |
| Đánh giá 24/7 | [FMEA](reliability/failure-mode-analysis.md), [recovery](reliability/recovery-strategy.md), [soak plans](testing/soak-test-plan.md), [production gates](deployment/production-deployment.md) |
| Tiếp tục session mới | [Current status](progress/current-status.md), [investigation log](progress/investigation-log.md), [unknowns](progress/open-questions.md), [next actions](progress/next-actions.md) |

## Navigation đầy đủ

### PoC Phase 2 — runtime evidence (macOS)

- [PoC Phase 2 index](poc/README.md)
- [Final PoC report](poc/final-poc-report.md)
- [Acceptance criteria PoC](poc/acceptance-criteria.md)
- [Experiment plan](poc/experiment-plan.md)
- [Baseline runtime report](poc/baseline-runtime-report.md)
- [Headless experiment report](poc/headless-experiment-report.md)
- [Display dependency report](poc/display-dependency-report.md)
- [RMS persistence report](poc/rms-persistence-report.md)
- [Lifecycle validation](poc/lifecycle-validation.md)
- [Static state & isolation](poc/static-state-isolation.md)
- [Cross-platform validation](poc/cross-platform-validation.md)
- [Benchmark report](poc/benchmark-report.md)
- [Reliability test report](poc/reliability-test-report.md)
- [ADR-011: Offline network isolation](adr/ADR-011-offline-network-isolation.md)

### Discovery / audit

- [Buildability report](discovery/buildability-report.md)
- [Dependency inventory](discovery/dependency-inventory.md)
- [Audit NSO-CLI](discovery/nso-cli-audit.md)
- [Audit repository thực tế](discovery/repository-audit.md)
- [Risk register](discovery/risk-register.md)

### Reverse engineering

- [Application lifecycle — PC runtime](reverse-engineering/application-lifecycle.md)
- [Class Mapping Registry](reverse-engineering/class-mapping.md)
- [Feature Compatibility Matrix](reverse-engineering/compatibility-matrix.md)
- [So sánh các phiên bản](reverse-engineering/cross-version-comparison.md)
- [Domain investigation — bằng chứng và khoảng trống](reverse-engineering/domain-investigation.md)
- [Kiểm kê chức năng legacy](reverse-engineering/feature-inventory.md)
- [Game architecture — lớp đã khảo sát](reverse-engineering/game-architecture.md)
- [Game loop và rendering loop](reverse-engineering/game-loop-analysis.md)
- [Method Mapping Registry](reverse-engineering/method-mapping.md)

### Architecture — Proposed

- [Các phương án và Weighted Decision Matrix](architecture/architecture-options.md)
- [Automation engine — Proposed](architecture/automation-engine.md)
- [Thiết kế CLI quản trị — Proposed](architecture/cli-design.md)
- [Concurrency và isolation — Proposed](architecture/concurrency-model.md)
- [Domain model và ACL — Proposed](architecture/domain-model.md)
- [Headless feasibility — kết luận có điều kiện](architecture/headless-feasibility.md)
- [Thiết kế module và boundary — Proposed](architecture/module-design.md)
- [Persistence và configuration — Proposed](architecture/persistence-design.md)
- [Plugin architecture — Proposed](architecture/plugin-architecture.md)
- [State machine runtime / worker — Proposed](architecture/runtime-lifecycle.md)
- [System overview](architecture/system-overview.md)
- [Target architecture — Proposed](architecture/target-architecture.md)
- [Technology stack evaluation — Proposed](architecture/technology-stack.md)

### Reliability — Proposed

- [Failure Mode and Effects Analysis — Proposed](reliability/failure-mode-analysis.md)
- [Logs, metrics và notification — Proposed](reliability/observability.md)
- [Performance benchmark plan — NOT RUN](reliability/performance-benchmark.md)
- [Reliability và self-healing — Proposed](reliability/recovery-strategy.md)
- [Resource management — Proposed](reliability/resource-management.md)

### Testing — plans

- [Fault injection và chaos có giới hạn — Proposed / NOT RUN](testing/fault-injection.md)
- [Offline simulator / Fake Game Runtime — Proposed](testing/simulator-design.md)
- [Soak test plan — tất cả NOT RUN](testing/soak-test-plan.md)
- [Testing strategy](testing/testing-strategy.md)

### Deployment — plans

- [Deployment architecture — Proposed](deployment/deployment-architecture.md)
- [Local development](deployment/local-development.md)
- [Production deployment plan — chưa triển khai](deployment/production-deployment.md)
- [Security và giới hạn sử dụng](deployment/security.md)

### Architecture Decision Records — Proposed

- [ADR-001: Legacy Source Selection](adr/ADR-001-legacy-source-selection.md)
- [ADR-002: Headless Runtime Strategy](adr/ADR-002-headless-runtime-strategy.md)
- [ADR-003: Programming Language and Runtime](adr/ADR-003-programming-language-runtime.md)
- [ADR-004: Process Isolation](adr/ADR-004-process-isolation.md)
- [ADR-005: Automation Engine](adr/ADR-005-automation-engine.md)
- [ADR-006: Persistence Strategy](adr/ADR-006-persistence-strategy.md)
- [ADR-007: CLI and Daemon Communication](adr/ADR-007-cli-daemon-communication.md)
- [ADR-008: Deployment Strategy](adr/ADR-008-deployment-strategy.md)
- [ADR-009: Observability](adr/ADR-009-observability.md)
- [ADR-010: Legacy Integration](adr/ADR-010-legacy-integration.md)
- [ADR-011: Offline Network Isolation và Attempt Audit](adr/ADR-011-offline-network-isolation.md)

### PoC / roadmap / backlog

- [Plan treo đánh quái + Quạt buff + menu quản lý — Proposed](roadmap/auto-grind-buff-plan.md)
- [Plan sửa theo review 09/12/2026 (nhóm A–H) — Proposed](roadmap/review-2026-12/README.md)
- [Acceptance criteria và Definition of Done](roadmap/acceptance-criteria.md)
- [Backlog triển khai — Proposed, chưa bắt đầu](roadmap/backlog.md)
- [Implementation roadmap — Proposed](roadmap/implementation-roadmap.md)
- [Proof of Concept plan — chưa triển khai, cần phê duyệt](roadmap/proof-of-concept.md)
- [Technical debt và kế hoạch xử lý](roadmap/technical-debt.md)

### Runbooks — Proposed

- [Runbook backup / restore — Proposed](runbooks/backup-restore.md)
- [Runbook xử lý sự cố — Proposed](runbooks/incident-response.md)

### Progress / continuation

- [Current status — 30/11/2026](progress/current-status.md)
- [Independent review](progress/independent-review.md)
- [Investigation log](progress/investigation-log.md)
- [Next actions](progress/next-actions.md)
- [Open questions và blockers](progress/open-questions.md)

### Evidence tái lập

- [CLI checks — bằng chứng offline tái lập](evidence/cli-checks.md)
- [Validation tài liệu và integrity snapshot](evidence/documentation-validation.md)
- [66 benign feature labels + checksums](evidence/feature-labels.json)
- [Lexical class completeness](evidence/class-completeness.json)
- [Inventory machine-readable](evidence/inventory.json)
- [PC bytecode checks — 2026-11-30](evidence/pc-bytecode-checks.md)
- [SHA256 baseline original files](evidence/source-hashes.json)
- [Variant checks — bằng chứng offline](evidence/variant-checks.md)

## Tooling offline

- [audit_snapshot.py](../tooling/audit_snapshot.py): inventory stdout, `--check` so original hashes không ghi lại baseline.
- [check_cli_offline.py](../tooling/check_cli_offline.py): temp-only compile/help/parser/disassembly parity; không load game.jar.
- [decode_feature_labels.py](../tooling/decode_feature_labels.py): static byte transform+checksum cho benign menu labels, không execute game.
- [check_class_completeness.py](../tooling/check_class_completeness.py): so lexical top-level types với binary ZIP class names; không load class.
- [check_docs.py](../tooling/check_docs.py): required paths/relative links/unfinished marker check; `--matrix` kiểm arithmetic.

Không dùng launcher example để audit runtime: startup có thể gây network side effect. PoC actual run chỉ sau approval và OS network-deny + attempt-audit coverage gate. Original files được giữ nguyên; xem [validation](evidence/documentation-validation.md).
