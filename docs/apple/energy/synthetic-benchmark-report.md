# Báo cáo benchmark synthetic

Ngày: 01/12/2026. **Chỉ smoke; không phải benchmark năng lượng/thermal có kiểm soát của NSO.** Không chạy game, không dùng JAR legacy, không làm live automation.

## Phạm vi và fairness

Sáu phương án độc lập: A busy spin, B poll cố định 5 ms, C poll adaptive 1→2→4→8→16→20 ms/reset khi có work, D bounded blocking event processing, E như D thêm render mảng 176×220, F như D không render. Mọi mode có 48 useful jobs, cùng integer kernel 2000 rounds/job và cùng lịch burst 4 jobs mỗi 25 ms. Queue capacity 32. E có thêm đúng 48 frame synthetic; checksum useful state phải giống A–F, visual checksum được ghi riêng. Không dùng GPU/AWT trong E, không coi đó là chi phí Java2D thực tế.

Mỗi JVM có một warm-up workload cùng mode/params, sau đó một measured window khoảng 0,3 s. Ba repetition, xoay thứ tự giữa các block; 18 child chạy tuần tự. Observer heap cùng cadence 20 ms, libproc ngoài child 50 ms, ProcessInfo coarse ở mỗi run. Producer có lịch monotonic và timeline due/released/completed để phát hiện scheduler lag. Do thread queue, producer và JIT cũng dùng CPU, process CPU có thể lớn hơn wall time ở busy mode.

## Môi trường và giới hạn

Darwin arm64, macOS 26.6.2, Temurin 21.0.13; `-Xms32m -Xmx128m`. Host được biết là Apple Silicon nhưng các truy vấn phần cứng/sysctl bị sandbox hạn chế; không tự lấy cấu hình từ giả định. `ps` không cho kiểm kê contention, vì vậy profile cố định là smoke, `quiet_host_confirmed=false`, `energy_conclusion_valid=false`. Brightness, charging/battery, ambient, network environment và no-workload baseline chưa được kiểm soát/thu đủ. Probe v2 đọc nominal ở các thời điểm lấy mẫu, không phải trace mọi thermal transition.

Vòng smoke đầu được giữ tại `results/smoke-2026-12-01/` để minh bạch: probe nhiệt còn đang build và libproc CPU fields mang nhãn `user_ns/system_ns/child_*_ns` chưa đổi Mach clock units. **Không dùng các field đó như nanosecond.** Sau khi sửa collector giữ raw abstime + timebase, thêm test đối chiếu getrusage, chạy lại smoke v2. Bảng dưới chỉ dùng `smoke-v2-2026-12-01`. Không gộp hai vòng thành n=6, không xóa raw để che lần hiệu chỉnh.

## Kết quả v2

Mỗi dòng n=3; CPU là seconds của process trong measured workload, gồm mọi JVM thread và observer trong JVM. Stddev là sample standard deviation; các số không phải CI.

| Mode | CPU median (s) | Min–max (s) | Stddev (s) | Median p95 latency (ms) | Median empty polls | Median timed wait calls |
|---|---:|---:|---:|---:|---:|---:|
| A busy | 0.566279 | 0.389951–0.594413 | 0.110821 | 10.038 | 10014165 | 0 |
| B fixed | 0.009722 | 0.006909–0.013733 | 0.003429 | 13.656 | 43 | 43 |
| C adaptive | 0.009620 | 0.008740–0.010540 | 0.000900 | 29.373 | 44 | 44 |
| D event | 0.006896 | 0.006648–0.007681 | 0.000539 | 10.058 | 0 | 0 |
| E render | 0.015504 | 0.009752–0.016472 | 0.003633 | 10.344 | 0 | 0 |
| F no-render | 0.009805 | 0.007062–0.010042 | 0.001656 | 10.162 | 0 | 0 |

Latency là **due→completed**, gồm producer scheduling lag và queue/compute; không chỉ service time. Mỗi event/take call không nhất thiết block và một wait call có thể return sớm. Không đồng nhất các counter trên với timer wakeups OS.

| Mode | Median peak RSS lifetime child (bytes) | Median time-weighted mean RSS mẫu whole child (bytes) |
|---|---:|---:|
| A | 75300864 | 52039503 |
| B | 50020352 | 43796947 |
| C | 49922048 | 43935370 |
| D | 49905664 | 43891489 |
| E | 50364416 | 44562948 |
| F | 49217536 | 42953893 |

RSS bao startup và warm-up; peak từ `wait4`, mean là mẫu libproc 50 ms trên đoạn quan sát, không bao chính xác khoảng cuối sau mẫu cuối. Heap peak/mean sampled, consumer allocation, GC count/time và voluntary/involuntary context switches có trong raw/summary. Chênh RSS vài process ngắn chưa chứng minh memory growth/leak được cải thiện.

Libproc v2 có cumulative **package-idle wakeups** và **interrupt wakeups**. Raw snapshot từng run giữ cả hai; chưa có phase-aligned timer-wakeup trace. Ví dụ D có delta interrupt 58/56/59 trên các cửa sổ mẫu khoảng 0,62–0,67 s bao startup/warm-up; B là 140/138/134 trên khoảng 0,63–0,65 s. Đây là observed counter đúng scope, không phải số timer wakeups trên measured workload. Không lấy package wakeups=0 để kết luận process không đánh thức scheduler.

## Những gì đã kiểm chứng

- 18/18 lượt v2 hoàn thành đúng 48 jobs và cùng useful checksum; giữ FIFO, không mất/trùng, render count E=48 và các mode khác=0.
- 5 tests PASS: queue capacity=1/burst contention trên cả sáu mode; từ chối workload vượt bound; unavailable không thành 0; CPU Mach timebase khớp getrusage trong tolerance test; thermal hysteresis/stop/restart/clock order.
- `ThermalProbe.swift` build và chạy đọc state; `EnergyInstrumentation.swift` typecheck với macOS SDK. Chưa kiểm chứng iOS device build.
- Collector generic thu được 4 mẫu libproc từ child tự tạo. Jcmd attach thất bại ở handshake và có raw error; startup JFR trên fixture độc lập thành công với config tắt environment/system-property/process-inventory events, `jfr summary` exit 0. Config/recording/raw invocation được giữ lại; diagnostic fixture này không nhập vào bảng benchmark.

Raw: [runs.jsonl](../../../poc/apple/energy/results/smoke-v2-2026-12-01/runs.jsonl), [summary.json](../../../poc/apple/energy/results/smoke-v2-2026-12-01/summary.json), [environment.json](../../../poc/apple/energy/results/smoke-v2-2026-12-01/environment.json), các file `*.process.json`, `*.stdout.json`, `*.stderr.txt`, [test log](../../../poc/apple/energy/results/tests-2026-12-01.txt). Command chính xác mỗi child nằm trong `runs.jsonl`.

## Diễn giải được phép

Trong workload tổng hợp có idle gaps này, busy spin dùng nhiều CPU hơn các phương án chờ. Event mode loại poll rỗng ở counter ứng dụng, adaptive đánh đổi latency p95 cao hơn. E/F cho thấy phụ phí raster synthetic, nhưng độ dài cửa sổ, noise và khác warm-up khiến chưa thể suy mức chi phí renderer NSO.

**Chưa thể kết luận event-driven cải thiện workload NSO thực tế**, hoặc công bố % giảm CPU/wakeup/memory/năng lượng của NSO. Chưa có timer trace, Energy Impact, watts, joules hay % pin/giờ hợp lệ. Không chuyển các số CPU trên thành điện năng. Cần controlled run với baseline, idle/burst/saturated scenario, latency SLO và replay correctness của implementation owner.

## Tái lập

```sh
python3 -B poc/apple/energy/test_energy.py
python3 -B poc/apple/energy/run_bench.py --profile smoke --repeats 3 --out poc/apple/energy/results/smoke-reproduction-01
```

Mỗi output directory phải mới; runner từ chối ghi đè. Build thermal probe theo README trước nếu muốn thu state; thiếu probe phải ghi unavailable. Dùng [protocol](benchmark-protocol.md) để chuẩn bị controlled run, không chạy dài khi agent khác đang dùng CPU.
