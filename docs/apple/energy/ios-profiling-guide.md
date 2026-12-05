# Đo iOS trên thiết bị thật

Trạng thái: phương án benchmark và reference instrumentation; chưa build app iOS, chưa gắn thiết bị, chưa có battery/power results. Không sửa project portability của agent khác. Simulator chỉ kiểm tra logic/instrumentation, không dùng kết luận pin iPhone.

## Công cụ và điều kiện

| Công cụ | Dùng cho | Gate/giới hạn |
|---|---|---|
| Xcode Energy Impact/gauges | Triage CPU/network/display của app | Kiểm tra phiên bản Xcode/device và gauge hiện có; qualitative indicator không phải năng lượng tuyệt đối |
| Instruments Power Profiler | Correlate power impact với phase, display, charging và thermal | Apple hỗ trợ iPhone iOS 26+/iPad iPadOS 26+; overall power là system-level, không tự suy thành watts riêng app |
| Time Profiler/System Trace | CPU hot stacks, thread scheduling, timer/IO | Diagnostic run có overhead, cần full Xcode và device pairing/Developer Mode |
| MetricKit | Xu hướng field theo phiên bản/scenario, CPU, memory, disk/network và diagnostics | Báo cáo aggregate theo kỳ, không phải realtime wattmeter hoặc bảng cho mỗi benchmark ngắn |
| XCTest performance | Regression CPU/time/memory/storage, signpost intervals | Test scheme Release, physical device, đúng target/process; không có battery metric tuyệt đối tự động |
| ProcessInfo | Thermal state, Low Power notifications | System pressure state và Boolean; không vật lý °C |
| os_signpost | Đánh dấu useful batch/update/render/checkpoint/resume | Interval ID tương ứng begin/end; tránh log mỗi operation quá dày gây observer workload |

Apple cho biết Power Profiler hiển thị overall system consumption theo phần dung lượng pin/giờ; khi đang sạc giá trị overall được báo là 0, nên không coi đó là ứng dụng không tiêu thụ điện. Khi cần trace không bị pairing giữ chip thức, làm theo quy trình trace trên thiết bị không gắn Xcode. [Apple Power Profiler](https://developer.apple.com/documentation/xcode/measuring-your-app-s-power-use-with-power-profiler).

MetricKit API hiện hành cần kiểm tra SDK: tài liệu mới có `MetricManager` thay `MXMetricManager`; target cũ vẫn cần availability phù hợp. Daily aggregate không thay benchmark A/B có marker. [Apple MetricKit updates](https://developer.apple.com/documentation/updates/metrickit), [MXMetricManager](https://developer.apple.com/documentation/metrickit/mxmetricmanager). Không đưa reference code chưa availability-check vào app đang port.

## Reference instrumentation

[EnergyInstrumentation.swift](../../../poc/apple/energy/ios/EnergyInstrumentation.swift) quan sát notification và mở/đóng UsefulBatch signpost theo ID; callback state chạy trên main queue. Owner gọi start/stop và begin/end trên owner queue được quy định, bổ sung bridge tới coordinator; đếm useful operations trong cùng phase. Code đã typecheck với macOS SDK cho APIs chung, **chưa compile/verify target iOS hoặc device**. Không có checkpoint, background entitlement hay runtime control ẩn trong component.

Các phase nên gắn marker: launch/cold resources, idle, update, render, receive/send batch, checkpoint commit và recovery validate. Chỉ tăng operation count khi đã hoàn thành useful work; cancellation là outcome riêng, không tính thành công. Không ghi token, username, payload hoặc endpoint vào signpost.

XCTest owner có thể dùng `measure(metrics: [XCTClockMetric(), XCTCPUMetric(), XCTMemoryMetric(), XCTStorageMetric()])` quanh fixture hữu hạn đồng bộ và verify checksum ở mỗi iteration. Với async operation, block đo phải chờ completion có timeout, không chỉ đo enqueue. Chốt baseline sau warm-up; regression thresholds xuất phát từ variation thực. [Apple performance tests](https://developer.apple.com/documentation/xctest/performance-tests).

## Quy trình physical-device benchmark

1. Ghi model, iOS build, Xcode/SDK, artifact hash, build optimization, room temperature nếu đo, battery/charging, Low Power, thermal, brightness, radio/network và screen state. Giữ cùng thiết bị và scenario giữa A/B.
2. Chọn offline input replay trước. Giữ số useful operations, ordering/checksum và latency SLO giữa runtime/candidate. Không live game automation; networking nếu cần phải dùng fixture/môi trường được phép ở nhiệm vụ khác.
3. Để máy ổn định nominal, có idle baseline trước/sau, warm-up riêng. Tắt debug overhead bằng scheme phù hợp, giữ instrumentation nhất quán. Không tự đổi global power settings từ agent.
4. Chạy lần lượt Interactive/Passive/no-render candidate đủ gate; repeated runs và counterbalance order. Ghi raw `.trace`, `.xcresult` trong energy subtree cùng manifest scope/units. Không chạy đồng thời benchmark Mac/iOS nếu chúng cạnh tranh cùng host instrumentation.
5. Theo dõi serious/critical bằng notifications. Dừng benchmark, lưu trạng thái nếu có budget; cooldown theo thermal state ổn định. Không chủ động ép máy nóng để chứng minh policy.
6. Đo suspend/resume bằng transition lifecycle trên thiết bị: durable sequence trước background, process có thể bị kết thúc, resume validate/hash/resync. Không giả định timer chạy trong suspended; không replay nhiều giờ tick trong một burst.
7. Nếu đo `% pin/giờ`, dùng cửa sổ đủ dài vượt quantization, raw start/end/time và lặp; chỉ hợp lệ khi thực sự đọc battery trên thiết bị thật, charging phù hợp và điều kiện ổn định. Không nội suy từ vài trăm ms synthetic hoặc simulator.

## Acceptance

Chấp nhận candidate chỉ khi cùng useful result, không thêm dropped/duplicate event, recovery đúng và latency trong contract, rồi CPU/memory/power evidence cải thiện vượt noise. Không có trace Power Profiler hợp lệ thì trường energy vẫn unavailable. So native iPhone với JVM Mac chỉ để hiểu hai sản phẩm trên hai thiết bị, không kết luận nguyên nhân do ngôn ngữ/runtime.
