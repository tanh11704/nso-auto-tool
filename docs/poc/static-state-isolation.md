# Static state và process isolation

## Kết luận
**Process isolation là bắt buộc** (Gate D): khởi tạo lại runtime trong cùng JVM *chạy được* nhưng **rò rỉ thread game cũ** và chia sẻ singleton của MicroEmulator. Nhiều JVM độc lập cô lập đúng cả state lẫn storage. Overhead mỗi JVM: xem [benchmark](benchmark-report.md) (RSS đo từ ngoài sandbox).

## Phân loại static mutable state (quét lexical, PC source)
| Loại | Ví dụ / số lượng | Ảnh hưởng multi-session cùng JVM |
|---|---|---|
| Immutable constants | Field `static final`; bảng giải mã obfuscator `$s_*`/`$np_*` (synthetic, khởi tạo một lần) | Không |
| Game runtime/session state | **~1.531** khai báo static không-final trong game (448 String, 320 int, 228 boolean, 98 String[], 57 int[], 52 long, 50 Image, …) — ví dụ `bD.cx`, `a.a`, `cj.a` (Canvas tĩnh) | Có — nhưng mỗi lần init dùng **MIDletClassLoader mới** nên class game được nạp lại (static mới) |
| Platform singletons (MicroEmulator) | `MIDletBridge` (current MIDlet/emulator), `DeviceFactory` (device), `Config` (configPath, emulatorID, tabId…), `ImplFactory` (GCF registry), `Common` (static `a`, Launcher `b`), `Launcher` (suite name) | **Có — chia sẻ toàn JVM**, không thể có 2 runtime đồng thời trong 1 JVM |
| Shared configuration | `Config.getConfigPath()` cache `user.home` lần đầu | Một JVM = một thư mục RMS/config |
| Cached resources | `Image` tĩnh trong game (~50) | Theo classloader |
| Thread-related | `MIDletThread` registry tĩnh (WeakHashMap theo context), `Timer-1`, `InputKeyReleasedDelayTimer` | Thread cũ không bị dừng |

Số liệu lexical là đếm khai báo (dòng có `static`, không `final`, không `$`, không method), dùng để định cỡ, không phải phân tích dataflow đầy đủ.

## Thí nghiệm
### 1. Re-init trong cùng JVM (`reinit`)
Evidence: `poc/benchmarks/results/experiments/reinit-result.json`.
| Quan sát | Giá trị |
|---|---|
| `destroyApp` trên runtime 1 | NOT_GRACEFUL (thread game kẹt `serviceRepaints`) |
| Gọi `Headless.main` lần 2 | Không lỗi; READY sau 270 ms |
| Class `GameMidlet` lần 2 | Class object khác, `MIDletClassLoader` khác |
| Thread game sau re-init | **2**: `MIDletThread-0` (cũ, kẹt) + `MIDletThread-2` (`a.run` mới) |
| Health sau re-init | READY, event-thread phản hồi, frame tăng |

→ Re-init “hoạt động” nhưng mỗi lần restart trong JVM để lại một thread rò rỉ + đối tượng giữ bởi nó (classloader cũ không GC được). Không chấp nhận cho vận hành dài.

### 2. Restart trong cùng JVM
Không có cơ chế an toàn (hệ quả của 1 + `destroyApp` rỗng). **FAIL** cho in-JVM restart; dùng restart process.

### 3. Runtime trong các JVM độc lập
| Kiểm tra | Kết quả | Evidence |
|---|---|---|
| Hai worker đồng thời (Fake), state dir khác nhau | PASS — PID khác, mỗi bên store `shared-name` id=1, dữ liệu riêng | `it.rms.isolation-between-processes` |
| 3 worker game thật đồng thời | Xem [benchmark](benchmark-report.md) (`multi-3-proc-*.csv`) | `benchmarks/run-macos.sh multi` |
| Storage isolation | `user.home` riêng → `.microemulator/suite-nsotien/` riêng | `rms-selftest.suite_folder` |
| Control channel isolation | UDS riêng `<state>/control.sock` | launcher |

## Kiến trúc isolation đề xuất
**One-process-per-runtime** (đã cài trong PoC): launcher/daemon không nạp class legacy; mỗi runtime một JVM với `user.home`, state dir, socket, log riêng; identity = PID + start instant. Chưa triển khai multi-account production.

Lưu ý mục tiêu iOS: iOS không cho app spawn process con — mô hình one-process-per-runtime **không chuyển trực tiếp** sang iOS. Trên iOS sẽ chỉ có một runtime trong process app; vì restart in-JVM rò rỉ thread, cần giải pháp lifecycle khác (ví dụ restart app, hoặc adapter dừng game loop) — UNKNOWN, cần nghiên cứu riêng.
