# Benchmark report — macOS ARM64

Raw data (tái lập được): `poc/benchmarks/results/` — `baseline-nso-cli.csv`, `cycles-game.csv`, `multi-3-proc-{1,2,3}.csv`, `soak-game.csv`, `summary.json` (sinh bởi `poc/benchmarks/summarize.py`), `environment.json`. Lệnh: `CYCLES=100 SOAK_S=1800 INTERVAL_MS=10000 poc/benchmarks/run-macos.sh all`.

## Môi trường
| Mục | Giá trị |
|---|---|
| Hardware | Apple M1, 8 core, 8 GB RAM |
| OS | macOS 26.6.2 (Darwin 25.6.0) arm64 |
| JVM | Temurin 21.0.13 (mặc định, không `-Xmx`, G1) |
| Runtime | game.jar + MICRO_NST.jar pinned, `java.awt.headless=true`, `--rms file` (PoC) / `memory` (baseline), `sandbox-exec` deny network |
| Workload | **Offline idle**: game ở màn hình đầu (không login, không input), game loop vẽ liên tục |
| Sampling | Worker tự đo (JMX) + launcher đo RSS/%CPU bằng `ps` từ ngoài sandbox |
| Ngày chạy | 01/12/2026 |

## 1. Baseline NSO-CLI nguyên bản (5 lần, `wait 10000; quit`)
| Chỉ số | p50 | min–max |
|---|---|---|
| Wall time | 10,92 s | 10,91–11,26 |
| CPU user | 2,59 s | 2,51–2,97 |
| CPU sys | 0,17 s | 0,15–0,31 |
| Max RSS | 166 MB | 152–176 |
| Exit | 0 (5/5) | |

## 2. Start/stop cycles — game thật, 100 lần
| Chỉ số | p50 | p95 | min | max |
|---|---|---|---|---|
| Startup thấy từ launcher (spawn → READY) | 596 ms | 716 ms | 537 | 1.734 |
| Startup trong worker (JVM main → READY) | 491 ms | 636 ms | 461 | 1.553 |
| Stop (lệnh → process đã thoát) | 2.566 ms | 2.581 ms | 2.546 | 2.600 |
| RSS lúc READY | 164 MB | 171 MB | 100 | 175 |
| Thread lúc READY | 14 | 14 | 14 | 15 |
| Frame trong 500 ms (health) | 13 | 14 | 12 | 16 |

- **Restart success rate: 100/100 (1,0)**; 0 orphan; kết thúc bằng self-exit cả 100 lần (không cần SIGTERM/SIGKILL).
- `graceful_in_jvm=true`: **0/100** — đúng với phát hiện lifecycle.
- Stop ≈ 2,5 s chủ yếu là cửa sổ quan sát 2.000 ms sau `destroyApp` (cấu hình `--grace-ms`); vì graceful không bao giờ xảy ra, production có thể rút ngắn.
- Max 1.734 ms startup là lần đầu (cold file cache).

## 3. Ba process đồng thời (game thật, 120 s mỗi process, mẫu 10 s)
| Process | RSS p50 | RSS max | Thread p50 | Heap max |
|---|---|---|---|---|
| 1 | 73 MB | 148 MB | 13 | 13,9 MB |
| 2 | 74 MB | 140 MB | 13 | 13,0 MB |
| 3 | 75 MB | 153 MB | 13 | 13,9 MB |

Cả ba READY và chạy độc lập; không lỗi sampling. Overhead mỗi runtime ~ 1 JVM (RSS đỉnh ~150 MB lúc khởi động, sau đó macOS thu hồi trang).

## 4. Soak 30 phút (1 process, offline idle)
| Chỉ số | Giá trị |
|---|---|
| Mẫu / thời lượng | 180 / 1.791 s |
| Thread live | 13 suốt (min 13, max 15 chỉ ở mẫu đầu) |
| FD mở | **13 cố định** |
| Heap used | p50 9,9 MB, max 13,9 MB; slope −1,0 MB/h (**không tăng**) |
| GC | 146 lần, tổng 414 ms trong 30 phút |
| CPU process | trung bình **2,08% một core** (`process_cpu_ms`); `ps` p50 1,7% |
| Frame rate | 25,25 fps trung bình (45.231 frame) |
| RSS (ps) | 162 MB lúc đầu → p50 38 MB; slope −73 MB/h |
| Network attempts | 5 = 3 canary + 2 của game lúc khởi động; **không có attempt mới** trong 30 phút |
| Stop cuối soak | self-exit; `graceful_in_jvm=false` |

Diễn giải: không có dấu hiệu rò rỉ thread/FD/heap trong 30 phút idle. RSS giảm là do macOS nén/thu hồi trang khi máy 8 GB chịu áp lực bộ nhớ (cùng lúc chạy IDE/OrbStack) — **RSS macOS không phải chỉ số footprint đáng tin**; dùng heap/thread/FD làm chỉ báo rò rỉ.

## 5. So sánh
| Runtime | Startup | Steady CPU | Memory | Ghi chú |
|---|---|---|---|---|
| Baseline NSO-CLI (memory RMS) | READY ≈ 0,5–1,3 s (log) | ~25% core trong 10 s đầu (gồm startup JIT) | Max RSS 166 MB | Không isolation mạng |
| True headless PoC worker | p50 491 ms | ~2% core (idle steady) | Heap ~10 MB; RSS đỉnh ~165 MB | Sandbox + audit + control UDS |
| Virtual-display runtime | NOT TESTED (không cần trên macOS) | — | — | — |
| Process-isolated (3 process) | READY cả 3 | — | RSS p50 ~74 MB mỗi process | — |

## Giới hạn
- Workload chỉ là idle offline ở màn hình đầu; không có gameplay/network/login → **không suy ra capacity** cho vận hành thật.
- Một máy, một lần chạy cho mỗi kịch bản; chưa có khoảng tin cậy.
- `process_cpu_load` của JMX trả 0 trong sandbox (không dùng); CPU lấy từ `process_cpu_ms` và `ps`.
- Worker-side `rss_kb` = −1 vì `ps` bị chặn trong sandbox; RSS lấy từ launcher.
- Soak 1 h/24 h/72 h/168 h: NOT RUN.
