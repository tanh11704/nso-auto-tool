# Acceptance criteria — PoC Phase 2

Nền tảng đánh giá: **macOS ARM64** (mục tiêu đã được người dùng xác định). Trạng thái: PASS / FAIL / BLOCKED / NOT TESTED.

| # | Tiêu chí | Trạng thái | Bằng chứng / ghi chú |
|---|---|---|---|
| 1 | Candidate runtime khởi tạo trong môi trường thử nghiệm | **PASS** | READY 100/100 cycles; JDK 21 + 17; [baseline](baseline-runtime-report.md) |
| 2 | Xác định chính xác dependency ảnh hưởng headless | **PASS** | [display dependency](display-dependency-report.md): AWT/Java2D raster, AppKit thread macOS, timers non-daemon, resource ảnh, network startup; native Windows không nạp |
| 3 | Kết luận thực nghiệm true headless hoặc fallback | **PASS** | True headless VERIFIED macOS, không cần virtual display; [headless](headless-experiment-report.md) |
| 4 | Shutdown hoặc terminate có kiểm soát | **PASS** (containment) / graceful in-JVM **FAIL** | 100/100 stop kết thúc bằng self-exit, 0 orphan; `destroyApp` không dừng game loop; [lifecycle](lifecycle-validation.md) |
| 5 | Runtime có thể restart | **PASS** (process-level) / in-JVM **FAIL** | restart success rate 1.0 (100 cycles); reinit cùng JVM rò rỉ thread |
| 6 | RMS persistence hoạt động | **PASS** | `--rms file` + home riêng; restart roundtrip; [RMS](rms-persistence-report.md) |
| 7 | Runtime state cô lập giữa các process | **PASS** | it.rms.isolation-between-processes; 3 game process đồng thời; [static state](static-state-isolation.md) |
| 8 | Có CPU/RAM/thread metrics thực tế | **PASS** | `poc/benchmarks/results/*.csv`, `summary.json`; [benchmark](benchmark-report.md) |
| 9 | Automated tests cho component mới | **PASS** | 34 test (16 unit, 18 integration) pass; `poc/tests/results/last-run.txt` |
| 10 | Hướng tích hợp với NSO-CLI | **PASS** (hướng) | Launcher PoC riêng `nso-poc runtime …` + UDS JSON; NSO-CLI không bị sửa; [final report](final-poc-report.md) §9 |
| 11 | Source gốc không bị thay đổi | **PASS** | `python3 tooling/audit_snapshot.py --check` (xem final report) |
| 12 | Không kết nối server không được cấp phép | **PASS** | Sandbox deny + audit; mọi attempt (2 attempt khởi động của game) bị chặn trước delivery; không credentials |
| 13 | Tái lập experiment bằng scripts + tài liệu | **PASS** | `poc/build.sh`, `scripts/run-tests.sh`, `scripts/experiments-macos.sh`, `benchmarks/run-macos.sh`, `summarize.py` |

Tiêu chí phụ trong PoC plan cũ:
| Tiêu chí | Trạng thái |
|---|---|
| Zero external network *attempts* khi khởi động | **FAIL** (game tự thử HTTP+DNS; bị chặn) — đúng sự thật, không phải lỗi harness |
| Zero GUI window | PASS (0 window cả headless=true/false) |
| Graceful stop ≤ 10 s | FAIL (không graceful); controlled stop p95 2,58 s |
| 100 cycles không orphan | PASS |
| Soak 1 h | NOT TESTED (đã chạy 30 phút) |
| Soak 24/72/168 h | NOT TESTED |
| Linux x86_64 / ARM64 | NOT TESTED (de-scoped bởi người dùng) |
| iOS | NOT TESTED (chưa có runtime) |
