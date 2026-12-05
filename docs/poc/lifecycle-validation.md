# Runtime lifecycle validation

Wrapper: `poc/runtime-adapter` (worker) + `poc/runtime-launcher` (`nso-poc runtime …`). Nguyên tắc: gọi callback legacy thật, đo trạng thái thật, **không báo thành công giả**.

## Ma trận operation
| Operation | Legacy hỗ trợ? | Hành vi đo được (game thật) | Wrapper làm gì | Verdict |
|---|---|---|---|---|
| Initialize | Có (`Headless.main` → `initParams` → `initMIDlet`) | READY, xem số liệu ở [benchmark](benchmark-report.md) | Deadline bao trọn bootstrap (mặc định 30 s); fail fast khi MicroEmulator báo `Error starting MIDlet` | PASS |
| Start | Có (`startApp`) | Display current = `cj` | Launcher spawn JVM riêng, chờ READY qua UDS | PASS |
| Pause | **Không** — `GameMidlet.pauseApp()` rỗng | Frame trước/sau `pauseApp`: 39/39 trong 1,5 s | Gọi thật, báo `PAUSE_NOT_SUPPORTED` | NOT SUPPORTED (phát hiện, không giả) |
| Resume | Không có trạng thái pause để thoát | — | Trả `ok:false, supported:false`; không gọi lại `startApp` (sẽ chạy lại init) | NOT SUPPORTED |
| Stop (graceful in-JVM) | **Không** — `destroyApp()` rỗng | Sau `destroyApp(true)`: frame dừng, nhưng thread game `MIDletThread-0` vẫn sống, kẹt ở `EventDispatcher.serviceRepaints`; vẫn sống sau 9 s (> grace 5 s + `interrupt()` của `MIDletThreadsTerminator`) | Báo `graceful_in_jvm=false` | **FAIL** (graceful) |
| Stop (controlled termination) | — | Worker `System.exit(0)` sau probe; shutdown hook chạy; socket được dọn | Launcher chờ, leo thang SIGTERM → SIGKILL | **PASS** (containment) |
| Destroy | Như Stop | Non-daemon còn lại sau destroy: `main` (PoC), `InputKeyReleasedDelayTimer`, `Timer-1` (MicroEmulator) → JVM không tự thoát | — | Cần process exit |
| Restart | Không trong JVM (xem [static state](static-state-isolation.md)) | Restart = process mới; xem cycles trong [benchmark](benchmark-report.md) | stop + start | PASS (process-level) |
| Health | Legacy không có API | `health`: event-thread latency (callSerially), frame progress, số thread game | Tách liveness / readiness offline / progress | PASS |

## Phân tích shutdown
| Hạng mục | Quan sát | Evidence |
|---|---|---|
| Game loop termination | `while(k)` trong `a.run`; destroyApp không set `k=false`; catch Exception + sleep 1 s → `interrupt()` không thoát được | `game/a.java:883-1008`, `destroy-probe 9000` |
| Background threads | `MIDletThread.contextDestroyed` → `MIDletThreadsTerminator` chờ 5 s rồi `interrupt()` | `microemu/org/microemu/app/util/MIDletThread.java` |
| Timer cancellation | `Timer-1`, `InputKeyReleasedDelayTimer` (non-daemon) không bị huỷ | `threads` sau destroy |
| Executor shutdown | Game không dùng executor | grep |
| Open streams / FD | FD ổn định khi idle; `getResourceAsStream` không close (`GameMidlet.java:60-72`) — xem xu hướng FD trong soak | [benchmark](benchmark-report.md) |
| Shutdown hooks | Legacy không đăng ký; PoC đăng ký hook ghi `worker.exit` + xoá socket | worker log |
| Blocking operations | Thread game block trong `serviceRepaints` sau destroy | thread dump |
| NSO-CLI hiện tại | Đã dùng `System.exit` vì “MicroEmu keeps its display thread alive” | `NSO-CLI/src/NsoCli.java:46` — nay có bằng chứng runtime |

## Fault/escalation đã kiểm
| Kịch bản | Kết quả | Test |
|---|---|---|
| Startup treo (Fake hang) | Launcher hết deadline 3 s → kill, không còn child | `it.fault.startup-hang-times-out-and-contained` |
| Startup exception | FAILED, process bị kết thúc | `it.fault.startup-exception-fails-fast` |
| Worker `halt(137)` | `status` = DEAD (stale pid), restart PASS | `it.fault.crash-detected-then-restart` |
| SIGKILL từ ngoài | DEAD, restart PASS | `it.fault.sigkill-detected-then-restart` |
| Worker bị `SIGSTOP` (control không phản hồi) | stop leo thang tới SIGKILL | `it.fault.unresponsive-control-escalates-to-signal` |
| Double start | Bị từ chối | `it.lifecycle.double-start-rejected` |
| Fake cooperative (đối chứng) | `graceful_in_jvm=true` → probe phân biệt đúng | `it.lifecycle.cooperative-midlet-is-graceful` |
| Thiếu resource (bản sao game.jar bỏ 31 file HUD/font) | FAILED sau ~0,5 s: `NullPointerException ... Image.getWidth()`; launcher kết thúc process | `experiments/missing-resource-*` |

## Kết luận Gate C
Runtime **không hỗ trợ graceful shutdown trong JVM** (bằng chứng runtime, không chỉ tĩnh). Theo Gate C: chọn **process isolation + controlled termination**. Trình tự stop khuyến nghị: `destroyApp(true)` (MicroEmulator dọn display) → chờ ngắn → `System.exit(0)` trong worker → launcher SIGTERM → SIGKILL theo deadline.
