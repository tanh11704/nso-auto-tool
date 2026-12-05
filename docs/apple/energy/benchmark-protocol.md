# Protocol benchmark có kiểm soát

## Hai cấp evidence

**Smoke** xác nhận tools, bounds, correctness, raw schema và failure paths. Có thể chạy khi host contention unknown, thời gian ngắn. **Controlled** dùng khi operator xác nhận host rảnh, điều kiện ổn định, baseline đầy đủ và instrumentation scope được kiểm tra. Cờ `--quiet-host-confirmed` là xác nhận điều kiện của operator, không phải bằng chứng năng lượng hay phép nâng quyền.

Trong phiên này chỉ smoke. `ps` bị chặn nên không kiểm kê tải từ agent khác; không chạy game/soak hoặc energy benchmark dài.

## Manifest bắt buộc trước controlled run

| Nhóm | Ghi nhận |
|---|---|
| Thiết bị | Model/chip/RAM/device ID nội bộ, cùng thiết bị A/B; thiếu quyền đọc thì operator nhập |
| Phần mềm | OS build, JDK vendor/version/arch/GC/heap hoặc native compiler/SDK/flags, artifact/source hashes |
| Điều kiện | Charging state, battery state/level nếu có, Low Power, thermal, brightness/display, network/radio, ambient nếu có cảm biến |
| Workload | Input trace/hash/seed, useful operations, arrival/burst pattern, queue bytes/count, output checksum, latency SLO |
| Observer | Tool/version/permissions, sampling cadence, JFR settings, phase boundaries, metric units/scope |
| Run | Start/end wall timestamps, monotonic duration, warm-up, repetition/order, cooldown, baseline references, failures/outliers |

Không suy physical temperature từ thermal state. Không tự thay brightness, charging hoặc global power settings; operator thiết lập điều kiện cần giữ.

## Trình tự

1. Chạy preflight. Nếu nhiều agent CPU nặng, build/index hoặc contention unknown, chỉ smoke và chuẩn bị command cho sau. Không chạy A/B đồng thời, kể cả hai JVM khác nhau. Không chạy compiler/JFR profile song song với primary comparison.
2. Khi có cửa sổ host rảnh, ghi baseline **không workload** cùng observer, khoảng thời gian và system condition. Lặp baseline trước/sau block để phát hiện drift. Baseline hệ thống khác baseline idle của app: báo cáo cả hai khi đánh giá idle energy.
3. Warm-up cùng policy cho mọi candidate; harness có một warm-up workload trong mỗi JVM. Controlled mặc định 600 jobs, burst 4 mỗi 200 ms, khoảng 30 s/cửa sổ; cold start báo riêng. Thời lượng và warm-up này là cấu hình thí nghiệm, không phải energy budget production.
4. Ít nhất một block lặp đủ để thấy noise; command ví dụ dùng 5 repetitions, xoay thứ tự candidate giữa block, cooldown hữu hạn. Không cherry-pick best run. Với pin cần thời lượng dài hơn tùy resolution tool.
5. Gate nhiệt trước launch và trong run. Serious/critical dừng; unknown thermal phải ghi thiếu dữ liệu, không claim thermal safety. Chờ nominal ổn định và ghi cooldown; 5 s cooldown mẫu không đảm bảo ổn định nhiệt.
6. Verify operation count, FIFO/no duplicates/checksum, latency và observed producer schedule. Không so throughput nếu producer bị trễ/backpressure khác nhau mà chưa giải thích; `producer_max_release_lag_ms` và timeline giúp phát hiện điều đó.
7. Báo median, min/max/range, sample standard deviation, số lượt hợp lệ và invalid. Nếu candidate effect nhỏ hơn variation, kết luận chưa phân biệt được; không dùng một tỷ lệ % như bằng chứng causal.
8. Lưu raw trước summary. Gắn failure/thermal-abort vào run manifest, không bỏ im lặng. Báo unavailable bằng null/reason, không zero.

## Các phép tính

- CPU/op = process CPU delta / số operation hoàn thành, cùng cửa sổ. CPU utilization = CPU seconds / wall seconds ×100 theo một core; đa thread có thể vượt 100%.
- Wakeups/s = delta **cùng loại counter OS** / delta thời gian. Poll/wait/take count chỉ là counter của chương trình. Process start ID đổi → không tính delta qua PID recycle.
- Mean RSS time-weighted = tổng RSS mẫu trước × khoảng đến mẫu sau / tổng khoảng quan sát. Report sample cadence/missing interval; peak RSS lifetime và peak heap sample là hai chỉ tiêu khác nhau.
- Memory growth = slope sau warm-up trong scenario dài/lifecycle lặp; peak khác nhau giữa vài JVM không chứng minh leak đã giảm.
- Disk/network bytes/op dùng counter đúng scope/interval. Disk physical bytes không thay logical durability, network attempts không phải bytes.
- Chỉ tính joule từ tích phân watts khi tool thực sự cung cấp watts với scope hợp lệ. System baseline-adjusted energy là phép ước lượng chênh lệch hệ thống, không phải process energy tuyệt đối.
- Nếu dùng battery fraction/time từ Power Profiler hoặc mức pin thực, giữ nguyên units, resolution, charging condition và attribution. Không chuyển Energy Impact hay CPU time thành watts hoặc % pin.

## Commands để chạy sau

Từ workspace root, khi operator đã ghi manifest/baseline và xác nhận điều kiện:

```sh
python3 -B poc/apple/energy/run_bench.py --profile controlled --repeats 5 --cooldown 5 --quiet-host-confirmed --out poc/apple/energy/results/controlled-01
```

Runner chỉ benchmark synthetic, không đo battery/power tự động. Baseline không workload có thể thu `vm_stat`, ProcessInfo và powermetrics hữu hạn nếu có quyền theo [guide macOS](macos-profiling-guide.md); app-idle baseline phải do owner chạy đúng fixture ở nhiệm vụ riêng. Thiếu một baseline này thì ghi giới hạn tương ứng; không tự coi controlled flag đã đáp ứng mọi gate.

Muốn sparse/burst/saturated variants, gọi `EnergyHarness` trực tiếp với cùng tham số giữa modes; giới hạn n≤5000, lịch arrivals≤60 s, rounds≤100000, queue capacity≤5000, warmups≤3. Có timeout child và bound consumer. Thay workload phải tạo manifest mới, không nhập chung summary với workload cũ.
