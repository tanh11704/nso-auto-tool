# Automation engine — Proposed

## Mục tiêu và bằng chứng
Tái dùng behavior đã xác minh qua adapter, không sao chép mọi mod loop. Current script runner dùng sleep theo thời gian và key event (`NsoCli.java:235-271`), không task recovery/state feedback. Legacy loop có coupling UI; [feature inventory](../reverse-engineering/feature-inventory.md) xác định từng candidate, chưa chứng minh tự động hóa an toàn trong production.

## Lựa chọn engine
| Cách | Vai trò | Trade-off |
|---|---|---|
| FSM | Runtime/task lifecycle mặc định | Rõ guard/recovery, nhiều state cần tách |
| Hierarchical FSM | Shared cancellation/recovery parent | Chỉ thêm khi state tăng; không framework ban đầu |
| Behavior Tree | Optional cho decision phức tạp sau contract | Khó checkpoint node/version; trì hoãn |
| Priority queue | Ready tasks + deadlines, FIFO cùng priority | Cần aging chống starvation |
| Event-driven | Wake theo snapshot/event/deadline | Phải handle duplicate/out-of-order |
| Rules | Guard nhỏ thuần hàm, không full rules engine | Tránh rule conflict khó audit |
| Plugin | Trusted task SPI có capabilities/resource claims | Isolation security không đảm bảo trong JVM |

```mermaid
stateDiagram-v2
    [*] --> PENDING
    PENDING --> READY
    READY --> RUNNING
    RUNNING --> WAITING
    WAITING --> READY
    RUNNING --> PAUSING
    PAUSING --> PAUSED
    PAUSED --> READY
    RUNNING --> SUCCEEDED
    RUNNING --> FAILED
    RUNNING --> UNCERTAIN
    UNCERTAIN --> RECONCILING
    RECONCILING --> READY
    RECONCILING --> FAILED
    READY --> CANCELLED
    WAITING --> CANCELLED
    RUNNING --> CANCELLING
    CANCELLING --> CANCELLED
```
Global timeout/cancel áp dụng mọi nonterminal state; cancellation chỉ hoàn tất sau release claims/input hoặc worker bị contain. Không đánh dấu CANCELLED khi effect bên server vẫn chưa rõ; ghi UNCERTAIN và ngăn resume tự động.

## Task contract
`start(context)`, `onEvent(event)`, `onDeadline()`, `requestCancel(reason)`, `checkpoint()` trả về transition/intent, không tự spawn thread. Đây là API dự kiến, chưa implement. Context chứa Clock, fresh snapshot, capabilities và bounded command port. Scheduler dùng deadlines monotonic, không Thread.sleep làm synchronization. Task phải yield, per-tick budget và watchdog; trusted plugin vẫn có thể block JVM nên process containment là fallback.

| Vấn đề | Quy tắc |
|---|---|
| Priority/conflict | Operator stop/safety cancellation > session recovery > task; recovery không override desired STOPPED; claims movement/combat/inventory/session; FIFO+aging |
| Dependencies | DAG validate cycle, downstream fail/skip theo policy; không tự retry dependency permanent |
| Pause/resume | Pause ở safe boundary, ghi schema/version checkpoint; resume revalidate identity/epoch/capability |
| Timeout/interruption | Per-task overall deadline và per-command acknowledgement deadline; cooperative cancel rồi contain |
| Checkpoint | Persist intent + last observed confirmation, không object graph legacy |
| Recovery | Retry pure reads; writes cần authoritative state check hoặc proven idempotency key |
| Idempotency | commandId dedup ở worker chỉ chặn dispatch trùng local, không đảm bảo exactly-once server |
| Unknown after restart | UNCERTAIN; reconcile fresh state; manual nếu không chứng minh |
| Version upgrade | Plugin/checkpoint version mismatch: migration được test hoặc fail closed |

## Offline testability và giới hạn
FakeRuntime + fake monotonic clock kiểm tra pause/deadline/cancel/retry/fencing deterministically. Không replay packet vào server. Mọi gameplay action phải capability+authorization gated. Rủi ro lớn là thiếu authoritative state mapping; ưu tiên read-only snapshot và lifecycle trước task side effect. Xem [simulator](../testing/simulator-design.md), [plugin](plugin-architecture.md).
