# Reliability test report

Môi trường: macOS ARM64, Temurin 21.0.13. Tests: `poc/scripts/run-tests.sh all` → `poc/tests/results/last-run.txt` (**34 pass / 0 fail**, lần chạy cuối 01/12/2026). Integration test spawn JVM thật trong sandbox, dùng Fake MIDlet; thí nghiệm game thật ghi riêng.

## Ma trận
| Kịch bản | Cách kiểm | Kết quả | Evidence |
|---|---|---|---|
| Repeated initialization (game thật) | 100 chu kỳ start→READY→health→stop | **PASS 100/100**, 0 orphan | `benchmarks/results/cycles-game.csv` |
| Repeated startup/shutdown (Fake) | it.lifecycle.restart, start/stop | PASS | test report |
| Process crash | `crash` → `Runtime.halt(137)` | PASS — status DEAD, restart OK | it.fault.crash-detected-then-restart |
| Runtime exception | `throw-in-event-thread` (game thật, thủ công) + Fake `throw-startup` | Startup exception: FAILED đúng; event-thread exception: xem ghi chú | it.fault.startup-exception-fails-fast |
| Invalid configuration | game jar không tồn tại; `--rms sqlite`; option lạ | PASS — fail trước khi spawn, exit code 2 | it.fault.invalid-config-missing-game, unit.config.* |
| Artifact sai hash | bản sao game.jar thêm 1 byte | PASS — probe báo `hash mismatch` | unit.launcher.probe-detects-hash-mismatch |
| Missing resources | bản sao game.jar bỏ 31 file HUD/font | FAILED sau ~0,5 s (`Image.getWidth()` NPE), process bị kết thúc — fail an toàn | `experiments/missing-resource-*` |
| Corrupted local storage | file `.rs` hỏng | Legacy: NPE khi mở. Adapter: phát hiện + quarantine/strict refuse | it.rms.corrupted-* |
| Forced termination | SIGKILL từ ngoài | PASS — DEAD, restart OK | it.fault.sigkill-detected-then-restart |
| Unresponsive worker | SIGSTOP rồi stop | PASS — leo thang SIGKILL | it.fault.unresponsive-control-escalates-to-signal |
| Startup hang | Fake treo trong `startApp` | PASS — deadline, kill, không còn child | it.fault.startup-hang-times-out-and-contained |
| Restart after failure | sau crash/kill | PASS | như trên |
| Thread leak detection | `threads_live` trong 100 cycles + soak; reinit cùng JVM | Process-level: ổn định. In-JVM reinit: **rò rỉ 1 thread game/lần** | [static state](static-state-isolation.md), [benchmark](benchmark-report.md) |
| Memory leak indicators | slope RSS/heap trong soak 30 phút | xem [benchmark](benchmark-report.md) | `soak-game.csv` |
| Network attempt audit | canary 3 lớp mỗi lần start + audit liên tục | PASS (ghi nhận + chặn); game có 2 attempt khi khởi động | worker logs |

Ghi chú event-thread exception: `throw-in-event-thread` là lệnh thủ công, chưa nằm trong suite tự động; chưa ghi PASS.

## Soak
| Tier | Trạng thái |
|---|---|
| Smoke (vài phút) | PASS (nhiều lần trong quá trình phát triển) |
| 30 phút offline idle (game thật) | xem [benchmark](benchmark-report.md) |
| 1 h / 8 h / 24 h / 72 h / 168 h | **NOT RUN** — kế hoạch sau khi Single Worker ổn định; lệnh: `SOAK_S=86400 INTERVAL_MS=60000 poc/benchmarks/run-macos.sh soak` |

Lưu ý: MacBook sleep sẽ dừng soak; cần `caffeinate -i` khi chạy dài.

## Giới hạn
- Fake MIDlet dùng cho fault matrix; game thật dùng cho init/cycles/soak/missing-resource/reinit.
- Không kiểm crash *trong lúc* ghi RMS (non-atomic write) — rủi ro mở.
- Không có load gameplay (offline, chưa login).
