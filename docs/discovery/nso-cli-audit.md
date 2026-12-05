# Audit NSO-CLI

## Mục đích và phạm vi

Audit implementation hiện tại, khả năng tái sử dụng và khoảng cách tới nền tảng 24/7. Chỉ đọc source và chạy kiểm tra offline; không khởi tạo game. Ngày kiểm tra: 2026-11-30. VERIFIED = bằng chứng source/bytecode hoặc kiểm tra đã chạy; INFERRED = kết luận thiết kế từ bằng chứng; UNKNOWN = chưa kiểm tra runtime.

## Kết luận

**VERIFIED:** NSO-CLI là Java launcher cho MicroEmulator Headless và bộ chạy kịch bản phím tuần tự, gồm một source 273 dòng. Chưa có daemon, worker supervisor, multi-session, state observation theo domain hoặc automation engine phản hồi trạng thái. **INFERRED:** nên giữ ngôn ngữ Java và tách thành management CLI cùng worker adapter thử nghiệm; chưa có lý do viết lại toàn bộ client hoặc CLI.

## Bằng chứng implementation

| Thành phần | Bằng chứng | Hành vi đã xác minh | Phân loại |
|---|---|---|---|
| Shell launcher | `NSO-CLI/nso-cli:4-7` | Tính đường dẫn tuyệt đối, exec Java headless, truyền game.jar cố định và script | ADAPT |
| Entry | `src/NsoCli.java:45-58` | `System.exit(run(args))`, mã 2 khi sai tham số; help là tham số thứ hai sau game path nội bộ | REFACTOR |
| Parser | `src/NsoCli.java:103-159` | UTF-8/BOM, comment #, case-insensitive commands, press/wait/quit, dừng đọc ở quit | REUSE |
| Duration | `src/NsoCli.java:161-170` | Chấp nhận long không âm, không giới hạn thời lượng thực tế | ADAPT |
| Key mapping | `src/NsoCli.java:173-200` | Số, hướng, soft keys, FIRE/SELECT, STAR/*, POUND; dấu # là comment | REUSE |
| Manifest | `src/NsoCli.java:203-215` | Đọc MIDlet-1 và lấy tên class cuối chuỗi; đóng JarFile bằng try-with-resources | REUSE |
| Runtime bootstrap | `src/NsoCli.java:72-83` | `Headless.main`, đợi Display, chạy script, destroy MIDlet trong finally | ADAPT |
| Startup polling | `src/NsoCli.java:218-231` | Poll 25 ms, deadline 5 s tính bằng nanoTime | REFACTOR |
| Dispatch | `src/NsoCli.java:234-263` | press/release, release trong finally; wait/hold dùng sleep; chỉ PRESS kiểm tra MIDlet identity | ADAPT |
| Event synchronization | `src/NsoCli.java:266-270` | callSerially + CountDownLatch deadline 5 s | REUSE có contract test |
| Error handling | `src/NsoCli.java:67-92` | IOException/input→2; interrupt→130; RuntimeException/LinkageError→1 | ADAPT |
| Logs | `src/NsoCli.java:68,73,77,84,238-249` | stdout/stderr plain text; log cả phím và thời gian | REFACTOR |

Các đường dẫn `src/...` trong bảng tương đối với `NSO-CLI/`. Không có component nào có đủ bằng chứng để phân loại REMOVE; không nên xóa code trong giai đoạn nghiên cứu.

## Build và artifact provenance

**VERIFIED, đã chạy:**

```sh
javac -encoding UTF-8 --release 8 -cp NSO-CLI/lib/MICRO_NST.jar \
  -d /tmp/nso-cli-audit/classes NSO-CLI/src/NsoCli.java
./NSO-CLI/nso-cli --help
```

Biên dịch thành công trên Temurin JDK 21.0.13, có ba cảnh báo target/source Java 8 obsolete. `javap -verbose` cho packaged NsoCli.class có major version 52 (Java 8). `javap -p -c` của NsoCli freshly compiled và packaged giống nhau hoàn toàn; đây là parity disassembly main class, không khẳng định bit-identical toàn JAR hoặc tất cả nested classes. README:28-33 hướng dẫn build thủ công; không tìm thấy Maven/Gradle hoặc test suite trong NSO-CLI.

Kiểm tra ZIP byte equality: `NSO-CLI/lib/game.jar` và `MICRO_NST.jar` bằng đúng hai ZIP entries cùng tên trong `legacy/NST_PC_V1.exe`. EXE là Windows PE32 Mono/.Net assembly có ZIP nối vào; không cần chạy EXE để dùng JAR.

| Artifact | Bytes | SHA-256 |
|---|---:|---|
| game.jar | 1402914 | `aaf40eba6793fd1ad23c0acf81e73cd7b2fc5eca98ecc85b1a3677c06057d3de` |
| MICRO_NST.jar | 2419291 | `400a19ae08919bba072ea8b0afb6dbbd7a32416c2f41d396adae44fa331867fd` |

Game manifest khai báo MIDlet `nso.GameMidlet`, CLDC-1.1, MIDP-2.0. Emulator Main-Class là `org.microemu.app.Main`; launcher chọn Headless trực tiếp. README:3 nói đã kiểm tra Java21/macOS là tuyên bố lịch sử của tác giả, chưa phải bằng chứng runtime trong audit này.

## Kiểm tra offline đã thực hiện

| Probe | Kết quả | Giới hạn |
|---|---|---|
| Biên dịch source | PASS | Chỉ CLI, không build legacy decompile |
| Packaged help | PASS | Không gọi Headless.main |
| parseMillis qua reflection: 0,100 | Trả 0,100 | Không đo sleep |
| parseMillis: -1, overflow long | IllegalArgumentException | Không kiểm thử mọi input |
| readScript BOM/comment/quit rồi lệnh invalid | Trả 2 steps | Xác minh parser bỏ qua phần sau quit |
| Main-class disassembly parity | PASS | Không phải runtime parity |

Harness tạm ở `/tmp/nso-cli-audit/ParserProbe.java`, không thêm test hoặc build output vào source. Không khởi tạo game, không gửi input game, không kết nối mạng. CPU, RSS, thread/resource leak, headless full lifecycle và Linux compatibility đều **UNKNOWN**.

## State, threading và lifecycle

```mermaid
sequenceDiagram
    participant Shell
    participant CLI as NsoCli
    participant Headless
    participant Display
    Shell->>CLI: game.jar + script
    CLI->>CLI: parse toàn script + đọc manifest
    CLI->>Headless: main(gamePath)
    CLI->>Display: poll current MIDlet/Display (5s)
    loop mỗi step
        CLI->>Display: keyPressed / keyReleased
        CLI->>Display: callSerially(latch)
        Display-->>CLI: countDown
    end
    CLI->>Headless: destroyApp(true)
    CLI->>CLI: System.exit(code)
```

Không tự tạo Thread trong source CLI; chạy tuần tự trên main thread, MicroEmulator và game quản lý threads riêng. `MIDletBridge` là static bridge (`legacy/NST_PC_V1/microemu/org/microemu/MIDletBridge.java:17,56-70`); `GameMidlet` có static mutable fields (`legacy/NST_PC_V1/game/nso/GameMidlet.java:10-19`). Đây là lý do không dùng nhiều session trong một JVM trước khi chứng minh isolation.

RMS không bền vững: `legacy/NST_PC_V1/microemu/org/microemu/app/Headless.java:20-21` tự chèn `--rms memory`; đã đối chiếu bytecode trong packaged MICRO_NST.jar. Không phải mọi cấu hình game đều đã được xác định là RMS; cần inventory call sites trước khi thiết kế migration.

## Khoảng trống reliability và rủi ro

- `GameMidlet.destroyApp` rỗng tại source PC:31-32; `System.exit` tại CLI:47 chỉ chấm dứt process, không chứng minh graceful cleanup. Startup await thất bại xảy ra trước finally destroy, nên runtime có thể đã tạo một phần mà không được destroy.
- `Headless.main` không được bao deadline; timeout 5 s chỉ bắt đầu khi phương thức này trả về. Lifecycle không có shutdown hook hoặc cancellation API.
- `readScript` nạp tất cả steps vào RAM, không hạn chế file size; duration cho phép long cực lớn. Đây là config validation debt cho service.
- WAIT không xác nhận game còn hoạt động; Display tồn tại không chứng minh network ready, authenticated hoặc world synchronized.
- Press logs có thể tái tạo dữ liệu nhạy cảm nếu script nhập thông tin đăng nhập bằng phím. Không giữ key trace mặc định trong thiết kế production.
- Chưa có desired/observed state, session IDs, checkpoint, recovery budget, persistent config, process lease, bounded event queue hoặc metrics.
- Không tìm thấy license riêng trong NSO-CLI; quyền phân phối bundled legacy binaries **UNKNOWN**, không suy từ việc đang có source/JAR.

## Vai trò khuyến nghị và trade-off

| Vai trò | Đánh giá |
|---|---|
| Core runtime | Chưa phù hợp: implementation hiện tại không có domain/runtime API |
| Management CLI | Phù hợp sau khi thêm IPC client; giữ Java, parser lỗi và exit conventions |
| Worker runtime | Tái sử dụng bootstrap/key dispatch trong worker process cô lập |
| Shared library | Chỉ parser/manifest validation sau khi tách khỏi System.exit và static bridge |
| Kiến trúc khác | Một repo Java, CLI và worker entry point khác nhau; daemon tương lai phụ thuộc kết quả PoC |

Ưu tiên first task sau phê duyệt: offline fake MIDlet lifecycle harness, xác minh startup/shutdown/restart không network và không phụ thuộc GUI. Chưa triển khai trong audit này.

## Câu hỏi mở và liên quan

Có callback/snapshot domain nào đủ ổn định? Có cần giữ script compatibility? JVM threads dừng ra sao nếu không System.exit? Persistent RMS backend có hoạt động với packaged emulator? Xem [CLI design](../architecture/cli-design.md), [headless feasibility](../architecture/headless-feasibility.md), [PoC](../roadmap/proof-of-concept.md).
