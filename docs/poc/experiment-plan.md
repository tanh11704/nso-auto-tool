# Kế hoạch thí nghiệm PoC Phase 2 — macOS

Ngày: 01/12/2026. Mục tiêu: chuyển từ phân tích tĩnh sang bằng chứng runtime cho candidate **B (PC binary + MicroEmulator Headless)**, phạm vi **macOS CLI** (định hướng iOS). Linux **de-scoped** theo quyết định của người dùng trong phiên này.

## Nguyên tắc
- Không sửa 4.226 file gốc; chỉ đọc `NSO-CLI/lib/*.jar` (hash pinned). Thử nghiệm missing-resource dùng **bản sao** game.jar trong `/private/tmp`.
- Mọi lần chạy game thật: `sandbox-exec` deny network (OS) + audit JVM (GCF/DNS/ProxySelector) + canary tự kiểm. Không credentials, không login, không server thật.
- Kết quả chưa chạy ghi **NOT TESTED**; kết quả chạy thất bại ghi **FAIL** kèm bằng chứng.

## Backlog thuộc phạm vi PoC
| ID | Nội dung | Trạng thái sau Phase 2 |
|---|---|---|
| B01 | Parent lifecycle harness + Fake MIDlet | DONE (macOS) — `poc/runtime-launcher`, `poc/test-fixtures` |
| B02 | Pin artifacts / validate | DONE một phần — SHA-256 + manifest + class entries; chưa javap descriptor gate cho adapter |
| B03 | Actual offline init/shutdown probe | DONE — init PASS, graceful FAIL (bằng chứng), containment PASS |
| B04 | Persistent RMS | DONE — `--rms file` + `user.home` riêng, restart roundtrip PASS |
| B07 | Structured logs | PARTIAL — JSON events/metrics; chưa redaction/rotation |
| B16 | Baseline/fault/soak | PARTIAL — 100 cycles + soak ngắn; 24/72/168 h NOT RUN |
| B20 | Reproducible build | PARTIAL — `poc/build.sh` offline, chưa pin toolchain/checksum |

## Ma trận thí nghiệm
| # | Thí nghiệm | Script / test | Output |
|---|---|---|---|
| E0 | Sandbox deny + canary | `scripts/deny-network.sb`, `NetAudit.canary` | worker log `net.canary` |
| E1 | Baseline NSO-CLI nguyên bản | `benchmarks/run-macos.sh baseline` | `results/baseline-nso-cli.csv` |
| E2 | Exp A — JVM headless true/false | `scripts/experiments-macos.sh` | `results/experiments/headless-*` |
| E3 | Exp B — display/input/audio/image/timer dependencies | đọc source + runtime threads/frame | [display report](display-dependency-report.md) |
| E4 | Exp C — virtual display | không cần nếu E2 PASS | [headless report](headless-experiment-report.md) |
| E5 | RMS contract + restart + isolation + corruption | `tests/…PocTests` (it.rms.*) | `tests/results/last-run.txt` |
| E6 | Lifecycle: pause/resume/destroy/stop/restart | it.lifecycle.*, `destroy-probe 9000` | worker JSON |
| E7 | Static state: reinit cùng JVM, nhiều JVM | `reinit`, it.rms.isolation, `run-macos.sh multi` | `results/experiments/reinit-*`, `results/multi-*` |
| E8 | JDK 17 | `experiments-macos.sh` | `results/experiments/jdk17-*` |
| E9 | 100 start/stop cycles game thật | `run-macos.sh cycles` | `results/cycles-game.csv` |
| E10 | Soak ngắn (30 phút) | `run-macos.sh soak` | `results/soak-game.csv` |
| E11 | Fault injection | it.fault.* + missing-resource | test report + `experiments/missing-resource-*` |

## Tiêu chí dừng / gate
Theo pasted plan mục 15: Gate A (baseline init) → B (headless) → C (lifecycle) → D (persistence/isolation) → E (đủ điều kiện Single Worker Runtime). Kết quả từng gate: [final PoC report](final-poc-report.md).
