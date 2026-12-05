# Headless experiment report — macOS ARM64

Ngày chạy: 01/12/2026. Môi trường: Apple M1, 8 GB, macOS 26.6.2, Temurin 21.0.13 (chính), Corretto 17.0.20 (phụ). Mọi lần chạy game thật nằm trong `sandbox-exec` deny network + audit JVM. Raw output: `poc/benchmarks/results/experiments/`.

## Kết luận
**True headless trên macOS: PASS.** Game thật (`nso.GameMidlet`, hash pinned) khởi tạo tới trạng thái `READY` (Display current = Canvas `cj`), game loop tạo frame liên tục (~26 frame/s đo bằng `DisplayRepaintListener`), event thread phản hồi, nhận phím, **0 cửa sổ AWT**, không cần display server, không cần Xvfb. Không sửa source/binary gốc.

Phân biệt rõ:
| Loại runtime | Trạng thái trên macOS |
|---|---|
| True headless (`java.awt.headless=true`, NoUi, không cửa sổ) | **VERIFIED** — đây là cấu hình PoC |
| Virtual-display (Xvfb) | **NOT NEEDED / NOT TESTED** — không áp dụng cho macOS; chỉ liên quan Linux (de-scoped) |
| GUI-dependent (`org.microemu.app.Main` Swing) | Không dùng; chỉ có trong nhánh không `--headless` |

## Experiment A — JVM headless mode
| Chỉ số (sau ~5 s READY) | `headless=true` | `headless=false` |
|---|---|---|
| Khởi tạo | READY | READY |
| `HeadlessException` | 0 | 0 |
| `java.awt.Window.getWindows()` | 0 | 0 |
| Thread live | 14 | 15 |
| FD mở | 13 | 14 |
| Frame tạo ra / game thread | 149 / 1 | 157 / 1 |

Evidence: `experiments/headless-true-*.json`, `headless-false-*.json`.

Nhận xét:
- Đường `Headless.main` → `NoUiDisplayComponent` không tạo cửa sổ kể cả khi `headless=false`; flag chủ yếu ngăn AWT nạp Toolkit đồ hoạ. Vẫn khuyến nghị đặt `headless=true` (ít thread/FD hơn, đúng ý định).
- Trên macOS vẫn xuất hiện thread daemon `AppKit Thread` ngay cả khi `headless=true` (thấy trong `threads`). Đây là hành vi JDK macOS khi lớp AWT được nạp; không tạo cửa sổ. **Không suy ra** điều này đúng trên iOS.
- Resource loading (PNG qua `Image.createImage` → `J2SEImmutableImage`/`java.awt.Image`) hoạt động ở headless; font bitmap của game (`font/number`, `x1/font/*.png`) không cần font hệ thống.
- **JVM headless ≠ game headless** được xác nhận: vẫn có raster rendering đầy đủ mỗi frame (Java2D vào `BufferedImage` 176×220). Chi phí CPU này có thật, xem [benchmark](benchmark-report.md).

## Game loop offline
- Thread game loop: `MIDletThread-0` (daemon) chạy `a.run` — MicroEmulator rewrite `new Thread` của game thành `MIDletThread` (classloader instrumentation).
- Frame counter: `health.frames_progress` > 0 trong mọi lần đo; CRC32 của frame buffer thay đổi theo thời gian (`frame` command).
- Input: `press 5 100` đi qua `DisplayAccess.keyPressed/keyReleased` và `callSerially` latch — PASS (không kiểm chứng hiệu ứng gameplay).

## Phát hiện mạng khi khởi động (quan trọng)
Audit ghi nhận **game chủ động thử egress lúc khởi động** dù chưa login: `layer=jdk-proxyselector kind=http` rồi `layer=dns`, thread `MIDletThread-0`, caller `bv.s`. Static evidence: `legacy/NST_PC_V1/game/bv.java:236-249` (`HttpURLConnection` tới URL hằng số bị mã hoá, timeout ngắn), gọi từ `bv.cK()` (`bT.case.java:73`). Exception bị nuốt → `s()` trả `null` → game tiếp tục offline.

Hệ quả:
- “Zero attempted egress” khi khởi động: **FAIL** (đúng sự thật) — 2 attempt/lần khởi động, đều bị chặn (DNS deny ở JVM + EPERM ở sandbox).
- Đường này dùng `java.net.HttpURLConnection` **không đi qua GCF** của MIDP; chỉ hook GCF là không đủ — đã có hook DNS/ProxySelector bắt được.
- Đích chỉ lưu SHA-256 rút gọn (`target_sha256_12`), không ghi URL.

## Experiment C — Virtual display
Không cần vì true headless PASS. Xvfb không tồn tại trên macOS; Linux de-scoped. **NOT TESTED.**

## Experiment D — Selective runtime extraction
Không cần thực hiện: Gate B PASS với runtime nguyên vẹn. Không mở rộng sang rewrite.

## Giới hạn
- Chỉ macOS ARM64. Không suy ra iOS: iOS không có JVM HotSpot/AWT tiêu chuẩn — xem [cross-platform](cross-platform-validation.md).
- “READY” = Display offline sẵn sàng, **không** phải gameplay/login ready.
- Không kiểm chứng gameplay sau màn hình đầu.
