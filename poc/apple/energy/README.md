# NSO Apple Energy Toolkit

Bộ công cụ độc lập, offline; không import game, không mở socket, không live automation và không chỉnh power settings. Tất cả output của script được giới hạn dưới thư mục này. Tài liệu tiếng Việt tại [docs/apple/energy](../../../docs/apple/energy/handoff.md).

## Thành phần

| File | Chức năng |
|---|---|
| `src/EnergyHarness.java` | Sáu workload hữu hạn, queue bounded, useful checksum/FIFO/duplicate guard, monotonic timeline |
| `run_bench.py` | Build riêng, chạy child tuần tự, 1 warm-up mỗi mode, rotated repetitions, CPU/heap/GC và wait4/libproc RSS raw |
| `measure.py` | Preflight tools/quyền, libproc process metrics và generic bounded collector; missing metric giữ lý do |
| `capture_jvm.py` | Opt-in jcmd snapshot/JFR với PID cụ thể, kiểm tra help/attach trước; không heap dump |
| `src/ThermalProbe.swift` | ProcessInfo thermal/Low Power chỉ đọc trên macOS |
| `policy.py` | Model quyết định thermal/modes, hysteresis/critical latch; không điều khiển runtime |
| `ios/EnergyInstrumentation.swift` | Reference notification/signpost cho owner iOS; chưa tích hợp app |
| `audit_snapshot.py` | Source hash/excerpts, không sửa source owner |
| `test_energy.py` | Kiểm tra fairness/backpressure, bounds, missing metrics, Mach CPU units và policy |

Python chỉ dùng standard library, Java cần JDK 17+ đầy đủ (`java`, `javac`); Swift probe cần compiler/SDK macOS có ProcessInfo Low Power (macOS 12+). Đã kiểm tra bằng Temurin 21 ARM64. Không dùng build script/JAR của PoC khác.

## Commands tái lập từ workspace root

Mỗi `--out` directory phải mới; script từ chối ghi đè dữ liệu cũ. `python3 -B` tránh tạo cache Python không cần thiết.

```sh
mkdir -p poc/apple/energy/build
swiftc -module-cache-path poc/apple/energy/build/swift-cache poc/apple/energy/src/ThermalProbe.swift -o poc/apple/energy/build/thermal-probe
python3 -B poc/apple/energy/measure.py preflight
python3 -B poc/apple/energy/test_energy.py
python3 -B poc/apple/energy/run_bench.py --profile smoke --repeats 3 --out poc/apple/energy/results/smoke-reproduction-01
```

Kiểm tra instrumentation APIs chung mà không sửa iOS project:

```sh
swiftc -typecheck -module-cache-path poc/apple/energy/build/swift-cache poc/apple/energy/ios/EnergyInstrumentation.swift
```

Lệnh này chỉ typecheck bằng macOS SDK, không xác nhận iOS target/device. Build/cache chỉ ở `build/`; có thể tái tạo bằng commands trên.

Khi operator đã hoàn tất manifest, baseline, quiet-host và thermal gates của [protocol](../../../docs/apple/energy/benchmark-protocol.md), có thể chạy **sau**:

```sh
python3 -B poc/apple/energy/run_bench.py --profile controlled --repeats 5 --cooldown 5 --quiet-host-confirmed --out poc/apple/energy/results/controlled-01
```

Không chạy lệnh controlled trong lúc agent khác build/benchmark hoặc khi contention chưa rõ. Runner không tự cấp quyền powermetrics, không tự thu pin và vẫn đánh dấu `energy_conclusion_valid=false` vì chỉ có CPU/resource measurements.

Generic process collector và JVM diagnostics, với PID được operator chọn:

```sh
python3 -B poc/apple/energy/measure.py collect --pid 12345 --seconds 30 --interval 1 --out poc/apple/energy/results/process-01
python3 -B poc/apple/energy/capture_jvm.py --pid 12345 --kind snapshot --out poc/apple/energy/results/jvm-01
python3 -B poc/apple/energy/capture_jvm.py --pid 12345 --kind jfr --seconds 30 --out poc/apple/energy/results/jfr-01
```

Các lệnh không khởi chạy game. JVM attach có thể bị sandbox/UID/policy từ chối; xem `diagnostics.json`. JFR được schedule async; đợi duration và kiểm tra file tồn tại/`jfr summary`, đừng xem start-success là đã có recording hoàn chỉnh. `measure.py` dừng nếu libproc cho biết PID không tồn tại hoặc start-abstime đổi. Không tự nâng quyền.

JFR config được tạo bằng `jfr configure` từ defaults và tắt environment values, initial system properties, process inventory events; `energy.jfc` được lưu cùng recording để tái lập. Startup self-test cũng dùng config này.

## Workload và metrics

Trực tiếp sau compile (runner/test đã compile), tham số lần lượt là mode/count/gap-ms/burst/rounds/queue-capacity/warmups:

```sh
java -Xms32m -Xmx128m -cp poc/apple/energy/build EnergyHarness event 48 25 4 2000 32 1
```

Modes: `busy fixed adaptive event render no-render`. Giữ mọi tham số còn lại giống nhau khi so. Giới hạn n=1..5000, gap=1..1000 ms, burst≤n, rounds≤100000, capacity≤5000, arrivals≤60 s và warmups≤3; consumer/producer deadline hữu hạn. Runner thêm timeout 280 s/child.

`process_cpu_seconds` đo measured workload trong JVM; `whole_child_rusage` CPU/peak RSS/context switches bao cả startup/warm-up. Libproc mean RSS time-weighted trên mẫu whole child; heap mean là arithmetic mean mẫu 20 ms. Timeline due/release/completion, useful checksum, consumer allocation và GC counters giữ scope riêng. Producer/sampler/JIT/native allocation không nằm trong `consumer_allocated_bytes`. Để có total allocation rate, dùng JFR/Allocations event đúng settings trong diagnostic run riêng.

`timed_wait_calls`, `blocking_take_calls`, `empty_polls` không phải timer wakeup OS. `package_idle_wakeups`/`interrupt_wakeups` của libproc cũng không phải tổng timer wakeups. Counter CPU raw ở schema collector mới là `*_abstime`, kèm `mach_timebase` và CPU seconds đã convert. `Energy Impact`, GPU process metrics, timer trace, watts và pin chưa được thu thì giữ unavailable/null.

## Kết quả đi kèm

- `results/smoke-v2-2026-12-01/`: 18 lượt smoke tuần tự, summary/command/raw timeline/process samples, dùng cho [report](../../../docs/apple/energy/synthetic-benchmark-report.md).
- `results/smoke-2026-12-01/`: vòng đầu giữ để audit; libproc field `*_ns` thực tế là Mach ticks và thermal probe chưa sẵn. Không dùng các CPU field libproc này như nanosecond, không gộp vào v2.
- `results/source-evidence.json`, `results/preflight-v2-2026-12-01.json`, `results/tests-2026-12-01.txt`: audit snapshot, quyền thực tế và test evidence. File preflight không có `v2` là snapshot trước khi sửa nhãn CPU libproc.
- `results/collector-selftest-2026-12-01/`, `results/jvm-selftest-*-2026-12-01/`, `results/jfr-launch-selftest-2026-12-01/`: kiểm thử collector, attach failure và startup JFR thành công (recording + summary); không phải energy comparison.

Smoke không có no-workload/NSO baseline và không kiểm soát host/display/charging/ambient, nên chỉ cho biết harness hoạt động và resource samples của workload này. Không suy thành mức tiết kiệm của NSO hoặc battery của iPhone.
