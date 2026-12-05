# Baseline runtime report (Gate A)

## Kết luận Gate A: **PASS**
Candidate runtime (PC binary qua NSO-CLI) khởi tạo được trên macOS ARM64 trong sandbox chặn mạng, với `user.home` cô lập, không sửa file gốc. NSO-CLI nguyên bản chạy kịch bản idle 10 s và thoát mã 0 trong 5/5 lần.

## Artifact (pinned)
| File | SHA-256 | Ghi chú |
|---|---|---|
| `NSO-CLI/lib/game.jar` | `aaf40eba…57d3de` | 193 class, manifest `MIDlet-1: nsotien,/icon.png,nso.GameMidlet`, MIDP-2.0/CLDC-1.1, class version 52 |
| `NSO-CLI/lib/MICRO_NST.jar` | `400a19ae…867fd` | MicroEmulator **2.0.4** (pom.properties `microemu-javase-swing`, `microemu-midp`, `microemu-cldc`, `microemu-javase`, `microemu-jsr-75`) + JNA |
| `NSO-CLI/lib/nso-cli.jar` | `790e0c15…522c` | Không dùng trong PoC worker |

Probe tái lập: `poc/nso-poc runtime probe` (so hash pin, manifest, class MIDlet, class emulator cần thiết).

## Môi trường
Apple M1 (8 core, 8 GB), macOS 26.6.2, Temurin 21.0.13 (mise), Corretto 17.0.20. `poc/benchmarks/results/environment.json`.

## Entry point và initialization sequence (verified runtime + bytecode)
1. `org.microemu.app.Headless.main(args)` → thêm `--rms memory` trước args → `new Headless()` → `new Common(ctx)` (đăng ký GCF mặc định `ConnectorImpl`, `Common.java:92`).
2. `Common.initParams` (đối số sau ghi đè trước; `--rms file` được tôn trọng) → `Config.loadConfig` (đọc/ghi `${user.home}/.microemulator/`).
3. `Common.initMIDlet(true)` → `openMIDletUrl(jar)` → `MIDletClassLoader` (instrument bytecode) → `Launcher` → khởi tạo MIDlet đầu tiên.
4. `GameMidlet.<init>`: nạp resource ảnh, tạo Canvas `cj`, `a.c()` start game loop (`MIDletThread-0`).
5. `startApp` → `Display.setCurrent(cj)` → READY. `Headless.main` **trả về** ngay sau đó (đo: 0,2–3,1 s).
6. Ngay sau start: game ghi 6 RMS store `vj*`, thử 1 HTTP fetch (`bv.s`) — bị chặn, game tiếp tục.

## Classpath / dependency / native
| Kiểm tra | Kết quả |
|---|---|
| Classpath tối thiểu | `MICRO_NST.jar` (+ harness). game.jar truyền như đối số, nạp bởi `MIDletClassLoader` |
| Missing dependency | Không có `ClassNotFoundException`/`NoClassDefFoundError` trong mọi lần chạy |
| Platform-specific API | `MerKeyHook` (JNA user32), `SystemMonitor` (pdh/kernel32) chỉ trên nhánh Swing — **không được nạp** khi headless (không thấy thread/lỗi JNA) |
| Native libraries | Không nạp native ngoài JDK |
| Resource loading | PNG/font bitmap trong game.jar qua `getResourceAsStream` — OK; thiếu resource → NPE fail fast (thí nghiệm trên bản sao) |
| Java version | JDK 21 và 17 đều chạy được |
| Startup offline | PASS |

## Số liệu baseline NSO-CLI nguyên bản (5 lần, `wait 10000; quit`)
Nguồn: `poc/benchmarks/results/baseline-nso-cli.csv`, `summary.json`.
| Chỉ số | Giá trị |
|---|---|
| Wall time (10 s chờ + startup + exit) | p50 10,92 s (min 10,91, max 11,26) |
| CPU user / sys | p50 2,59 s / 0,17 s → ≈ 25% một core trong suốt phiên |
| Max RSS | p50 166 MB (152–176 MB) |
| Exit code | 0 (5/5) |
| Exceptions | Không có stack trace trong stdout/stderr |

Startup log thực tế:
```
Đang khởi động game ở chế độ headless…
Game sẵn sàng. Bắt đầu chạy kịch bản.
Dòng 1  wait 10000 ms
Dòng 2  quit
Đã thoát.
```
Thread count/heap của baseline đo qua worker PoC (cùng runtime, cùng entry): 13–14 thread live, heap used ~8–11 MB, xem [benchmark](benchmark-report.md).

## Hành vi baseline đáng chú ý
- NSO-CLI dùng `--rms memory` (mặc định của `Headless`) → mất RMS khi thoát (đã xác nhận runtime).
- NSO-CLI kết thúc bằng `System.exit` vì thread display MicroEmulator còn sống — nay có bằng chứng: `destroyApp` không dừng thread game.
- NSO-CLI không có network isolation riêng: chạy trực tiếp sẽ để game thử HTTP fetch thật lúc khởi động. PoC luôn chạy trong sandbox.
