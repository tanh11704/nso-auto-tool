# Phân tích loop và lịch công việc

## Những cadence khác nhau

| Thành phần | Evidence hiện có | Có thể event-driven? | Invariant phải giữ |
|---|---|---|---|
| Rendering FPS | `game/a.java:986–987`; NoUi vẫn paint; report cũ đo khoảng 26 frame/s ở màn offline | Có điều kiện: dirty frame, visible display, snapshot request | Paint không đổi state, callback/repaint barrier đúng semantics; cần chứng minh |
| Simulation update | `a.java:895–983`, count theo vòng và wall-clock checks, pacing `B.aJ` | Không chuyển toàn bộ sang “có event mới update” khi chưa mô hình hóa thời gian | Số tick, ordering, timer/cooldown, integer counters |
| Automation evaluation | `B.case.java:1689–1948`, khoảng 100 ms ở đường bình thường | State-change event cộng deadline cho cooldown; cần adapter owner | Cùng decisions, command order, deadlines và cancel; không chạy live trong nghiên cứu này |
| Network receive | `bz.java:119,149` blocking read | Đã có blocking I/O; tránh thêm polling | Parse đầy đủ từng frame, order và disconnect handling |
| Network send | `bC.case.java:50–61`, queue và sleep 10 ms | Ứng viên tốt cho queue blocking có capacity | FIFO, handshake `cm`, encryption state, stop-unblock |
| Persistence | RecordStore add/set đồng bộ saveChanges | Dirty signal + batch window được contract cho phép | Acknowledged durable state, RPO/restore; critical flush không coalesce tùy ý |
| UI refresh/telemetry | Adapter metrics chủ động gọi; không có tần suất UI sản phẩm đã đo | Coalesce latest status, observer chỉ khi có người xem | Không drop command/error trạng thái quan trọng |
| Health check | Launcher có wait deadline và worker metrics; chưa có cadence production chuẩn | Exit/event notification + watchdog thưa | Phát hiện stalled tick và process exit riêng; tránh false alarm do throttle |

FPS đo được ở report cũ không phải simulation tick rate đã chứng minh. UI shell, raster offscreen và GPU presentation là ba lớp khác nhau.

## Kiến trúc đề xuất cho implementation do owner thực hiện

```mermaid
flowchart LR
  NET[Blocking receive] --> Q[Bounded state event queue]
  INPUT[Input or control] --> Q
  CLOCK[Monotonic deadlines] --> Q
  Q --> OWNER[Single state owner]
  OWNER --> TICK[Preserve simulation contract]
  OWNER --> SEND[Bounded ordered sender]
  OWNER --> DIRTY[Dirty visual snapshot]
  DIRTY --> RENDER[Render on demand]
  OWNER --> SAVE[Dirty persistence with durability contract]
  POLICY[Thermal and lifecycle policy] --> RENDER
  POLICY --> OPTIONAL[Optional tasks]
```

Đây là thiết kế tương lai, không phải mô tả adapter hiện đã có single state owner. Legacy dùng shared static state; chuyển queue không tự chữa race.

## Đánh giá các kỹ thuật

| Kỹ thuật | Áp dụng có lợi | Giới hạn và kiểm chứng |
|---|---|---|
| Blocking event queue | Sender/control, đợi state thay vì scan rỗng | Predicate + publish dưới cùng lock/atomic protocol; close/cancel phải đánh thức waiter; test lost/spurious wake |
| Condition scheduling | Đợi handshake/completion | Luôn recheck predicate trong while; timeout monotonic, không block state owner đang cần xử lý completion |
| Adaptive polling | Tạm thời khi upstream không cung cấp event | Idle backoff có trần latency, reset khi có work; có thể tăng tail latency; smoke đã cho thấy trade-off |
| Monotonic clocks | Deadline, interval, latency | `System.nanoTime`/Swift continuous/monotonic clock phù hợp; timestamp wall dùng cho đối chiếu log; resume phải xét sleep behavior, không replay backlog tự động |
| Timer coalescing | Metrics, housekeeping, UI status ít khẩn | Native Timer tolerance/Dispatch leeway; không nới simulation hoặc protocol deadline. `Thread.sleep` không cung cấp API leeway tương đương |
| Batching | Queue drain giới hạn, metrics, network không nhạy deadline | Cap batch bytes/count/time; kiểm tra fairness, head-of-line blocking và crypto framing; flush per-command có thể thiết yếu |
| Backpressure | Ingress bounded theo count và bytes | Không drop state-changing event; overflow critical → stop admission/resync/fail-safe. UI/telemetry có thể latest-only |
| On-demand rendering | UI static, observer rời, headless snapshot yêu cầu | Side-effect audit + equivalence trước bỏ paint; clamp FPS của presentation riêng sau decoupling |
| Frame-rate cap | Interactive/passive display | Không đổi `B.aJ` để giảm FPS: biến này điều phối cả update loop |

Apple mô tả `Timer.tolerance` giúp hệ thống gom lịch; độ trễ được cho phép phải nằm trong SLO của từng loại công việc. [Apple Timer tolerance](https://developer.apple.com/documentation/foundation/timer/tolerance).

## Gate correctness

Owner cần fixture offline với log tick, event sequence, useful operation IDs, state hash, command bytes, callback order và checkpoint hash. Chạy legacy baseline và candidate trên cùng input/clock seed. So sánh exact logical output; cho phép khác timing chỉ trong tolerance được nêu rõ. Kiểm tra pause/resume, queue overflow, clock wall đổi, missing render/audio callbacks và exception trước pacing. Chỉ sau gate mới đưa workload thực tế được phép vào benchmark; kết quả synthetic không đủ chứng minh gate này.
