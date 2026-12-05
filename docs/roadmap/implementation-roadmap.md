# Implementation roadmap — Proposed

## Trạng thái
M0 và M1 có kết quả nghiên cứu snapshot, vẫn có follow-up mapping/dependency unknown. M2–M10 chưa implement. Gate runtime/network/rights không được coi đóng chỉ bằng tài liệu. Complexity chỉ tương đối, không ước lượng ngày khi blockers còn lớn.

```mermaid
flowchart LR
    M0[Audit snapshot] --> M1[Mapping critical paths]
    M1 --> M2[Approved offline PoC]
    M2 --> M3[Single worker read-only]
    M3 --> M4[FSM engine + FakeRuntime]
    M3 --> M5[Persistence / recovery]
    M4 --> M5
    M5 --> M6[Daemon / supervisor / CLI]
    M6 --> M7[Multi-worker isolation]
    M7 --> M8[Production gates]
    M6 --> M9[Metrics / optional dashboard]
    M8 --> M10[Plugins / optimization]
    M9 --> M10
```
Basic observability/persistence không chờ M9: log/state/metrics tối thiểu từ M2/M5. M9 là productization/optional services. M4 có thể phát triển fake song song nhưng actual integration vẫn phụ thuộc M3 snapshot contract.

| Milestone | Objective / scope / deliverables | Out of scope | Dependencies / risk | Acceptance + Definition of Done | Rollback |
|---|---|---|---|---|---|
| M0 | Audit4 projects, hashes/build results/docs | Runtime execution | Workspace availability; source incomplete | Evidence+status+unknown list+links check; review findings fixed | Docs/tooling revert riêng |
| M1 | Lifecycle/loop/transport + versioned mappings/feature registry | Every obfuscated field fully decoded | M0; handler holes | Critical paths path:line/bytecode; confidence; labels≠behavior; review | Registry version snapshot |
| M2 | Approved fake/actual offline PoC, lifecycle/RMS/native metrics | Server login/task gameplay | M1+approval; network init/cleanup | [PoC gates](proof-of-concept.md), exact actual/fake verdict,100cycles | Stop/reap temp children; original intact |
| M3 | One worker, profile hash, adapter read-only state port | Multi-session, full legacy extraction | M2 PASS; snapshot coherence | Freshness/epoch/owner contract, unsupported fail-closed, graceful gate | Previous binary/profile |
| M4 | FSM task lifecycle, claims/deadlines/cancel, simulator | Boss/quest feature completeness, arbitrary plugins | M3 contract; lost ack | Deterministic state/fault suite; no stale action | Disable task admission/plugin |
| M5 | Durable desired/checkpoint, recovery budget, FMEA fixes | Infinite retry / exactly-once promise | M3/M4; storage/uncertain effects | Restore test, bounded retries, fault suite,1/8/24h tiers | Restore compatible DB/profile offline |
| M6 | Daemon, process supervisor, CLI commands/JSON/local IPC | Public dashboard/distributed cluster | M5; orphan/IPC | Kill CLI không dừng fake workers, crash reconcile, single-instance lock | Stop service, prior compatible release |
| M7 | Multiple independent worker processes, resource admission | N sessions/JVM, advertised capacity | M6; JVM overhead/RMS collision | Two+ fake workers isolated; no duplicate generation,72h tier | maxWorkers=1, drain extras |
| M8 | Linux service, boot,backup/log rotation,168h gate | Auto deploy without review | M7+rights+benchmark; host limits | Staged Linux tests+restore+rollback+soak report; operator approval | Stop/fence, restore verified release/state |
| M9 | Metrics history/alerts; optional dashboard | Mandatory Prom/Grafana/Spring | M6; cardinality/security | Redaction/retention verified; auth if HTTP; observability cannot block runtime | Disable optional sinks/API |
| M10 | Trusted SPI, selected features, measured optimization | Rewrite whole client/anti-cheat bypass | M8/M9; obfuscation updates | Contract/regression+benchmark improvement with unchanged invariants | Pin previous plugin/adapter |

## Priorities
Must Have: offline lifecycle correctness, state guard, persistent config/desired, bounded recovery, independent daemon, process isolation, logs/backup/tests. Should Have: structured CLI, portable Linux/Mac gates, clear metrics/notifications. Could Have: TUI/Web/BT/Quartz/remote worker. Won't Have trong scope đầu: microservices/broker/cluster, arbitrary untrusted plugin upload, client rewrite, server protection bypass, full feature parity trước stability.

Chi tiết work items trong [backlog](backlog.md); acceptance liên kết [criteria](acceptance-criteria.md). Mọi implementation milestone cần approval hiện tại; ADR Proposed chưa phải quyết định Accepted.


## Cập nhật sau PoC Phase 2 (01/12/2026)
- **M2 offline PoC: hoàn thành cho macOS ARM64** — xem [final PoC report](../poc/final-poc-report.md). Gate A/B/C/D đạt trên macOS (C theo nhánh process termination).
- Mục tiêu nền tảng được người dùng điều chỉnh: **macOS CLI → iOS**; M8 “Linux deployment + 168 h” bị hạ ưu tiên/de-scoped.
- Milestone kế tiếp đề xuất: **M3 Single Worker Runtime trên macOS** (worker hiện tại + snapshot ACL B05 + logs B07) song song **spike B21 (AOT/GraalVM)** để đánh giá khả năng iOS trước khi đầu tư sâu vào kiến trúc process-per-runtime (không chuyển được sang iOS).
