# Bộ đo macOS

## Availability và quyền thực tế

[Preflight](../../../poc/apple/energy/results/preflight-v2-2026-12-01.json) ghi macOS 26.6.2, Darwin arm64, Temurin 21.0.13, Command Line Tools. Có `java/javac/jcmd/jstack/jfr`, `top/ps/sample/vm_stat/powermetrics`, Swift/Clang. `xcrun --find xctrace` thất bại vì developer directory đang chọn là CommandLineTools. `ps` bị sandbox chặn; có binary không đồng nghĩa được phép đọc process. `sysctl` phần cứng cũng bị chặn trong phiên này. Không đổi `xcode-select`, không chạy sudo.

Libproc đọc được process tự tạo/child trong smoke; ProcessInfo probe đọc được system thermal nominal và Low Power false tại thời điểm chụp. Trạng thái sau smoke không chứng minh cả lượt đo đều mát; xem trace từng lượt v2.

```sh
python3 -B poc/apple/energy/measure.py preflight
mkdir -p poc/apple/energy/build
swiftc -module-cache-path poc/apple/energy/build/swift-cache poc/apple/energy/src/ThermalProbe.swift -o poc/apple/energy/build/thermal-probe
```

## Bản đồ metric và scope

| Metric | Nguồn sử dụng/đề nghị | Scope, đơn vị và giới hạn |
|---|---|---|
| CPU utilization | ps/top/Activity Monitor; hoặc delta CPU seconds / delta monotonic seconds ×100 | Process % theo một core, có thể >100; ps rolling % không thay delta chính xác; hiện ps unavailable |
| CPU time | ProcessCpuTime MXBean; `wait4`; libproc đã đổi Mach ticks bằng timebase | MXBean đo workload, wait4 đo cả child, libproc process snapshot. Không cộng child vào parent hai lần |
| Energy Impact | Activity Monitor Energy, powermetrics process energy khi available | Chỉ số quy ước, không joule/watt; Activity Monitor là UI đọc thủ công, không scrape cột thành watt |
| Timer wakeups | System Trace/powermetrics tasks khi có quyền | Wakeup timer OS riêng; chưa thu trong phiên. `timed_wait_calls` là counter ứng dụng |
| Package/interrupt wakeups | `proc_pid_rusage` V2 | Cumulative process counters; khác tổng timer wakeups và context switches. Delta chỉ hợp lệ cùng PID/start time |
| Context switches | `wait4` cho child; System Trace cho timeline | Voluntary/involuntary counts cả đời child; không xem như timer wakeups |
| Threads | ThreadMXBean, jcmd Thread.print; top nếu quyền cho phép | JVM live/daemon/peak không bao mọi OS/native thread; sample ngoài để đối chiếu |
| RSS / physical footprint | Libproc, ps; wait4 peak RSS | Bytes; RSS khác footprint, heap. Mean RSS của runner là time-weighted mẫu 50 ms trong cửa sổ whole child; peak wait4 là lifetime high-water |
| Heap/allocation/GC | MXBean, JFR, GC logs, jcmd GC.heap_info | Heap sampled 20 ms không phải exact peak; consumer allocation không bao producer/JIT/native; allocation rate = bytes đúng scope / thời gian cùng scope |
| Disk I/O | Libproc `disk_read_bytes/disk_written_bytes`, JFR file events; Instruments | Physical process accounting khác logical writes; pagecache có thể che I/O, không thay durability proof |
| Network I/O | Instruments, powermetrics process-netstats/nettop khi permitted; JFR socket event | Process bytes không suy từ `net_attempts`; system network không tự quy NSO; offline harness không mở socket |
| GPU activity | Instruments GPU/System Trace, powermetrics gpu nếu supported | System GPU power khác process GPU duration; Java2D có thể CPU raster; không gán GPU=0 khi thiếu trace |
| Thermal/Low Power | ProcessInfo probe và notifications của owner | System state/Boolean; không °C, không riêng NSO |
| Uptime | JVM RuntimeMXBean, jcmd VM.uptime, ps etime | Process/JVM start khác đầu workload; clock monotonic cho khoảng thời gian |
| VM pressure/page counters | vm_stat | Toàn hệ thống, page size từ header; không coi VM pages là RAM riêng process |

Collector giữ CPU raw `*_abstime`, timebase numer/denom và `cpu_seconds`. Trên Apple Silicon không được mặc định Mach tick bằng nanosecond. Test so delta collector với `getrusage` trên process tự tạo. Các snapshot libproc vòng smoke đầu dùng nhãn `user_ns/system_ns` sai đơn vị; xem ghi chú trong báo cáo synthetic và chỉ dùng v2 cho phân tích libproc.

## Thu process đã được operator chọn

Các lệnh dưới đây không khởi chạy game. Thay PID bằng đúng worker/helper cần đo; không dùng PID tìm theo pattern mơ hồ. Tạo output path mới cho mỗi lượt.

```sh
python3 -B poc/apple/energy/measure.py collect --pid 12345 --seconds 30 --interval 1 --out poc/apple/energy/results/worker-measure-01
python3 -B poc/apple/energy/capture_jvm.py --pid 12345 --kind snapshot --out poc/apple/energy/results/jvm-snapshot-01
python3 -B poc/apple/energy/capture_jvm.py --pid 12345 --kind jfr --seconds 30 --out poc/apple/energy/results/jfr-01
```

`capture_jvm.py` kiểm tra `jcmd PID help` trước từng nhóm command; attach permission, UID/sandbox/JVM policy có thể khiến thất bại. Không xem attach fail là ứng dụng không có heap/threads. JFR được lên lịch với duration và maxsize 32 MiB; đợi file hoàn tất rồi `jfr summary PATH`, dùng `jfr metadata`/event availability để kiểm tra allocation/socket/file events thực sự có bật. Toolkit dùng `jfr configure` tạo `energy.jfc` từ defaults, tắt InitialEnvironmentVariable/InitialSystemProperty/SystemProcess để không thu giá trị environment và command lines process khác. Defaults không đảm bảo thu mọi allocation; profile/custom settings phải là lượt chẩn đoán riêng, ghi overhead. [Oracle jcmd](https://docs.oracle.com/en/java/javase/21/docs/specs/man/jcmd.html).

`jstack PID` có thể dùng thay Thread.print khi available/attach permitted. `sample PID 5 -file PATH` lấy stack native ngắn nếu quyền cho phép; chỉ dùng ở diagnostic run, không gom cùng primary energy comparison. Chưa chạy attach vào NSO trong nhiệm vụ này.

Self-test trên một JVM synthetic do bộ công cụ tự tạo: generic collector thu được 4 mẫu libproc và timebase 125/3; `jcmd PID help` cho cả snapshot/JFR trả `AttachNotSupportedException` với lý do process chưa sẵn sàng tham gia attach handshake. Không suy riêng nguyên nhân là sandbox hoặc cố nâng quyền. Raw ở `results/collector-selftest-2026-12-01/` và `results/jvm-selftest-*-2026-12-01/`. Kiểm thử startup JFR trên child synthetic riêng được lưu tại `results/jfr-launch-selftest-2026-12-01/`; đây là chẩn đoán, không ghép vào benchmark CPU.

Khi attach không dùng được, operator có thể bật `-XX:StartFlightRecording` ngay khi launch **fixture họ sở hữu** và giới hạn duration/maxsize. Không restart/thay flags NSO của owner để thử. Command đầy đủ và trạng thái recording của startup self-test có trong `invocation.json`; chỉ khi có `recording.jfr` và `jfr summary` hợp lệ mới coi recording thành công.

GC logs cho **child synthetic hoặc fixture do operator sở hữu** có thể bật khi launch: `-Xlog:gc*:file=poc/apple/energy/results/gc.log:time,uptime,level,tags:filecount=3,filesize=4m`. Không tự thêm flags vào runtime agent khác; log GC không cho RSS hoặc năng lượng.

## Instruments và powermetrics

Khi operator có full Xcode: kiểm tra `xcrun xctrace list templates`, chọn template thực có tên Time Profiler/System Trace rồi record PID với time limit và output trong energy subtree. Time Profiler định vị stack CPU; System Trace xem scheduler/timers/I/O và tương tác thread. Không có xctrace hiện tại nên không tạo trace giả hoặc tuyên bố đã profile.

`powermetrics --help` trong preflight xác nhận sampler/options của host. Nếu operator đã có quyền phù hợp, một lệnh hữu hạn để họ tự chạy là:

```sh
powermetrics --samplers tasks,cpu_power,gpu_power,thermal --show-process-energy -i 1000 -n 30 -o poc/apple/energy/results/powermetrics-01.txt
```

Tool thường yêu cầu đặc quyền; lệnh trên có thể báo thiếu quyền. Script không gọi `sudo` hay thử nâng quyền. CPU/GPU power là ước lượng subsystem/system; process Energy Impact không phải process watts. Chỉ ghép timeline theo workload markers, không quy toàn bộ mức tiêu thụ host cho NSO. Help của host cũng cảnh báo estimated power không phù hợp so giữa thiết bị.

## Kiểm soát overhead

Primary run dùng observer cadence giống nhau ở A/B. Tách stack/JFR profile/heap dump khỏi primary energy run; đo observer-only baseline. `measure.py` generic ghi từng sample để giữ raw evidence, có I/O observer riêng; runner benchmark lấy mẫu trong RAM rồi ghi sau child. Không dùng thời gian của collector làm CPU workload. Heap dump cần lý do riêng vì overhead lớn; toolkit không tự dump.
