# NSO PoC — Headless runtime trên macOS (offline)

PoC Phase 2: chạy **binary PC (game.jar) + MicroEmulator 2.0.4 (MICRO_NST.jar)** không GUI, trong sandbox chặn mạng, có lifecycle/health/metrics và RMS bền vững — **không sửa file gốc nào**. Báo cáo: [docs/poc/](../docs/poc/README.md).

Nền tảng mục tiêu hiện tại: **macOS (CLI), định hướng iOS sau này**. Linux không thuộc phạm vi (NOT TESTED theo quyết định của người dùng).

Bổ sung 05/12/2026: [auto farm / Quạt buff offline](farm/README.md), daemon `poc/nso-farmd --mode fake`. Chưa bật automation tài khoản thật.

## Cấu trúc

| Thư mục | Nội dung |
|---|---|
| `runtime-adapter/` | Worker JVM (`nso.poc.worker.WorkerMain`): bootstrap `Headless.main`, control server Unix Domain Socket, health/metrics/frame counter, lifecycle probes, net audit (GCF + DNS SPI + ProxySelector) |
| `runtime-launcher/` | CLI PoC `nso-poc runtime …` (`nso.poc.launcher.NsoPoc`): probe/doctor/start/status/stop/restart/logs/metrics/health/call/sample/cycle |
| `persistence-adapter/` | `RmsStoreInspector`: đọc/validate file `.rs` của MicroEmulator, preflight + quarantine store hỏng, backup offline |
| `test-fixtures/` | `FakeMidlet` (game-like / cooperative / hang-startup / throw-startup) |
| `tests/` | Test runner không phụ thuộc thư viện ngoài (unit + integration spawn JVM thật) |
| `scripts/` | `deny-network.sb` (sandbox-exec), `run-tests.sh`, `experiments-macos.sh`, `linux-container.sh` (không dùng — de-scoped) |
| `benchmarks/` | `run-macos.sh` + `results/` (CSV/JSON thô) |

## Yêu cầu
- macOS ARM64, JDK 21 (`javac`, `jar`). Không tải dependency nào.
- `/usr/bin/sandbox-exec` (có sẵn trên macOS) — lớp chặn mạng ở OS.

## Lệnh

```sh
poc/build.sh                                   # build nso-poc.jar + fake-midlet.jar
poc/nso-poc runtime probe                      # hash pin, manifest, classes — không khởi chạy game
poc/nso-poc runtime doctor --state /private/tmp/nso-poc/dev
poc/nso-poc runtime start  --state /private/tmp/nso-poc/dev     # --rms file (mặc định) | memory
poc/nso-poc runtime status --state /private/tmp/nso-poc/dev
poc/nso-poc runtime health --state /private/tmp/nso-poc/dev
poc/nso-poc runtime call   --state /private/tmp/nso-poc/dev -- press 5 100
poc/nso-poc runtime logs   --state /private/tmp/nso-poc/dev -n 20
poc/nso-poc runtime stop   --state /private/tmp/nso-poc/dev
poc/scripts/run-tests.sh all
poc/scripts/experiments-macos.sh
CYCLES=100 SOAK_S=1800 poc/benchmarks/run-macos.sh all
```

Lệnh `call` của worker: `status metrics health threads net canary frame press pause resume destroy-probe stop crash throw-in-event-thread reinit rms-selftest rms-put rms-get rms-list rms-open`.

## Thiết kế quan trọng
- **Một runtime = một JVM**; launcher không giữ runtime sống (worker sống sau khi CLI thoát). Identity = PID + start instant (chống PID reuse).
- **Network deny 2 lớp**: OS (`sandbox-exec`, chỉ cho phép UDS dưới `/private/tmp/nso-poc/`) + audit JVM (GCF, DNS SPI, ProxySelector). Canary tới RFC 5737 TEST-NET / `.invalid` chứng minh mỗi lớp ghi nhận và chặn. Đích thật chỉ ghi SHA-256 rút gọn.
- **RMS**: `--rms file` + `-Duser.home=<state>/home` → `FileRecordStoreManager` có sẵn, mỗi runtime một namespace. Preflight quarantine store hỏng (legacy NPE khi gặp file hỏng).
- **Stop**: gọi `destroyApp(true)` thật, đo thread game; báo `graceful_in_jvm` đúng sự thật; sau đó `System.exit(0)` trong worker; launcher leo thang SIGTERM → SIGKILL nếu cần.
- State dir phải nằm dưới `/private/tmp/nso-poc/` (giới hạn sandbox + độ dài UDS path).

## Giới hạn
Không login, không kết nối server, không automation. Không có Maven/JUnit (offline): test runner tự viết. Xem [final PoC report](../docs/poc/final-poc-report.md).
