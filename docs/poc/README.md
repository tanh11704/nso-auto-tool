# PoC Phase 2 — Headless runtime trên macOS

Ngày: 01/12/2026. Nền tảng: macOS ARM64 (mục tiêu: CLI macOS, định hướng iOS). Code: [`poc/`](../../poc/README.md).

**Đọc trước:** [Final PoC report](final-poc-report.md) → [Acceptance criteria](acceptance-criteria.md).

| Tài liệu | Nội dung |
|---|---|
| [Experiment plan](experiment-plan.md) | Phạm vi, backlog liên quan, ma trận thí nghiệm |
| [Baseline runtime](baseline-runtime-report.md) | Gate A: artifact, entry, init sequence, số liệu NSO-CLI gốc |
| [Headless experiment](headless-experiment-report.md) | Experiment A/C/D, phát hiện network khi khởi động |
| [Display dependency](display-dependency-report.md) | Experiment B: Graphics/Canvas/Display/Input/Audio/Image/Timer |
| [RMS persistence](rms-persistence-report.md) | `--rms file`, contract tests, corruption, adapter |
| [Lifecycle validation](lifecycle-validation.md) | init/start/pause/resume/stop/destroy/restart/health |
| [Static state & isolation](static-state-isolation.md) | reinit cùng JVM vs process isolation |
| [Cross-platform](cross-platform-validation.md) | macOS JDK 21/17; Linux de-scoped; ràng buộc iOS |
| [Benchmark](benchmark-report.md) | Startup/CPU/RSS/heap/thread/FD/GC/stop/restart/soak |
| [Reliability tests](reliability-test-report.md) | Fault matrix, test coverage |

Raw data: `poc/benchmarks/results/` (CSV/JSON), `poc/tests/results/last-run.txt`.
