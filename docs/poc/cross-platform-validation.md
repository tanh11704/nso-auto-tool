# Cross-platform validation

Phạm vi được người dùng điều chỉnh trong phiên (01/12/2026): **mục tiêu hiện tại là CLI chạy trên macOS để có khả năng chuyển sang iOS; Linux chưa cần test.** Vì vậy Linux được đánh dấu NOT TESTED (de-scoped), không phải FAIL.

## Ma trận
| Nền tảng | JDK | Trạng thái | Evidence |
|---|---|---|---|
| macOS ARM64 (M1, macOS 26.6.2) | Temurin 21.0.13 | **Verified on real environment** — init, headless, RMS file, lifecycle, 34/34 test, benchmark | `poc/tests/results/last-run.txt`, `poc/benchmarks/results/*` |
| macOS ARM64 | Corretto 17.0.20 | **Verified on real environment** — READY, health, frame progress, stop (graceful=false như JDK 21). Lớp audit DNS (SPI JDK 18+) không có trên 17; DNS vẫn bị sandbox OS chặn | `experiments/jdk17-*` |
| macOS x86_64 | — | NOT TESTED (không có máy) | — |
| Linux x86_64 | — | NOT TESTED — de-scoped | Script sẵn: `poc/scripts/linux-container.sh` (chưa chạy) |
| Linux ARM64 | — | NOT TESTED — de-scoped | Image `apache/kafka:4.1.2` (Alpine + Temurin 21) có sẵn local; daemon OrbStack không chạy tại thời điểm thử |
| Windows | — | NOT TESTED | Có code native Windows chỉ trên nhánh Swing |
| **iOS** | — | **NOT TESTED / chưa có runtime** | Xem dưới |

## Ghi chú JDK
- Worker/launcher biên dịch `--release 17`; `AuditResolverProvider` biên dịch `--release 21` (JDK 17 không nạp → thiếu một lớp audit).
- MicroEmulator 2.0.4 dùng `AccessController.doPrivileged` (deprecated) — chạy bình thường trên JDK 17/21 khi không có SecurityManager. Chưa thử JDK 24+.
- MicroEmulator instrument bytecode MIDlet (`org.microemu.Injected`): bản mod này **chỉ có** `getProperty(String)`; MIDlet gọi `System.getProperty(k, def)` sẽ `NoSuchMethodError` (phát hiện khi viết Fake MIDlet). Không ảnh hưởng game.jar hiện tại.

## Hướng iOS — các ràng buộc đã biết (chưa kiểm chứng runtime)
| Ràng buộc | Ảnh hưởng tới kiến trúc hiện tại | Trạng thái |
|---|---|---|
| iOS không cho JIT/HotSpot tiêu chuẩn; Java chạy trên iOS cần AOT (vd. GraalVM Native Image qua Gluon, RoboVM fork, hoặc chuyển mã) | Binary JAR + MicroEmulator phải được AOT; classloading động (`MIDletClassLoader` instrument bytecode lúc runtime) **có thể không khả thi** dưới AOT | UNKNOWN — rủi ro cao |
| AWT/Java2D không có (hoặc rất hạn chế) trên iOS | Toàn bộ `org.microemu.device.j2se` dựa AWT → cần adapter display/image/font thay thế | UNKNOWN |
| Không spawn process con | One-process-per-runtime và controlled termination qua `System.exit` không áp dụng | Kiến trúc khác cần thiết |
| App sandbox filesystem | `user.home` → thư mục container app; RMS file vẫn có thể dùng | INFERRED khả thi |
| Network policy | Không liên quan PoC offline | — |

Kết luận: **macOS CLI khả thi (đã chứng minh)**; **khả năng chuyển sang iOS chưa có bằng chứng** và có ít nhất hai blocker kiến trúc tiềm năng (classloading/instrumentation động và AWT). Đề xuất một spike riêng: chạy MicroEmulator + game.jar dưới GraalVM Native Image trên macOS trước (bước trung gian kiểm tra AOT), trước khi nói tới iOS.
