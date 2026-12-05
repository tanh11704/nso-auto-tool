# Display dependency report (Experiment B)

Phạm vi: các phụ thuộc hiển thị/nền tảng trên đường `Headless.main` của MicroEmulator 2.0.4 (MICRO_NST.jar) + game.jar. Nguồn: decompiled source `legacy/NST_PC_V1`, `javap` trên JAR pinned, và runtime trên macOS.

## Ma trận phụ thuộc
| Thành phần | Implementation đang chạy | Phụ thuộc nền tảng | Coupling với runtime state | Evidence |
|---|---|---|---|---|
| Graphics | `J2SEDisplayGraphics` / `J2SEMutableImage` → `java.awt.Graphics` vào `BufferedImage` | AWT/Java2D | Cao: game vẽ mỗi vòng loop (`a.java:986-987` repaint + serviceRepaints) | `microemu/org/microemu/device/j2se/*`; runtime `frame` CRC đổi |
| Canvas | Game `cj extends Canvas`, `paint` delegate `bY.a(Graphics)` | MIDP lcdui (MicroEmulator) | Cao: update và render cùng thread | `game/cj.java:72-77` |
| Display | `NoUiDisplayComponent` — giữ 1 `J2SEMutableImage` 176×220, `repaintRequest` vẽ vào đó | AWT image, không cửa sổ | Trung bình: có `DisplayRepaintListener` (PoC dùng để đếm frame) | `noui/NoUiDisplayComponent.java:34-55`; event `frame.counter.installed` |
| Input events | `DisplayAccess.keyPressed/Released` → event-thread; `InputKeyReleasedDelayTimer` (non-daemon Timer) | Thuần Java | Thấp: inject được từ ngoài | runtime `press` PASS |
| Audio | Game **không** dùng `javax.microedition.media` | — | Không | grep game: 0 file |
| Image resources | `Image.createImage` (9 file game) → `J2SEImmutableImage` (`java.awt.Image`, Toolkit) | AWT | Cao ở khởi tạo: thiếu ảnh → `NullPointerException` trong constructor MIDlet | Experiment missing-resource |
| Fonts | Game dùng font bitmap (PNG), không gọi `Font.getFont`; MicroEmulator có `J2SESystemFont` (java.awt.Font) cho lcdui mặc định | AWT (chỉ khi dùng font hệ thống) | Thấp | grep `Font.getFont`: 0 file game |
| Timers | Game không dùng `java.util.Timer`; MicroEmulator tạo `Timer-1` và `InputKeyReleasedDelayTimer` (non-daemon) | Thuần Java | Ảnh hưởng shutdown (giữ JVM sống) | `threads` sau destroy: 2 non-daemon còn lại |
| Native | JNA / `user32` (`MerKeyHook`), `pdh/kernel32` (`SystemMonitor`) — chỉ trên nhánh Swing | Windows | Không chạm trong headless macOS: 0 lỗi native, không có `jna` thread | runtime logs |
| Network | GCF `Connector.open` (socket/sms) + `HttpURLConnection` trực tiếp (`bv.s`) | java.net | Startup có HTTP attempt | [headless report](headless-experiment-report.md) |
| RMS | `FileRecordStoreManager` khi `--rms file` | java.io | Game ghi store `vj*` ngay khi khởi động | [RMS report](rms-persistence-report.md) |

## Đánh giá coupling rendering ↔ runtime state
- Update và render chạy **cùng thread** game loop; `serviceRepaints` đồng bộ với event-thread. Sau `destroyApp`, thread game kẹt trong `EventDispatcher.serviceRepaints` — chứng minh coupling ảnh hưởng cả lifecycle.
- Toàn bộ đường vẽ của MicroEmulator dựa trên **AWT/Java2D**. Trên macOS/Linux JDK đầy đủ: không vấn đề (headless). **Với mục tiêu iOS**, đây là phụ thuộc lớn nhất: iOS không có AWT trên các JVM AOT phổ biến → cần thay lớp `org.microemu.device.j2se` bằng adapter vẽ khác (ví dụ raster thuần Java vào `int[]`) — chưa thực hiện, chưa có evidence khả thi.
- Có điểm cô lập tự nhiên: interface `DisplayComponent`, `DeviceDisplay`, `EmulatorContext`, `FontManager`, `InputMethod` của MicroEmulator. Adapter thay thế có thể bám vào các interface này mà không sửa game.jar (Experiment B khả thi về kiến trúc; chưa implement).

## Không làm trong PoC
- Không thay paint bằng no-op (sẽ đổi hành vi; repaint là một phần vòng loop).
- Không viết adapter display mới — true headless đã PASS trên macOS với implementation hiện có.
