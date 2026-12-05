# Thiết kế module và boundary — Proposed

## Phạm vi
Module logic trước, không tạo Maven/Gradle subproject chỉ vì tên. Hiện chỉ một source `NsoCli.java`; mọi interface dưới đây là đề xuất, không tồn tại trong repo. Lý do tách runtime/control: [target architecture](target-architecture.md).

| Module logic | Responsibility / public contract | Dependencies và direction | Lifecycle / configuration | Error / tests / extension | Non-goals |
|---|---|---|---|---|---|
| core + plugin-api | DTO, RuntimeSnapshot, RuntimeEvent, GameRuntime, TaskPlugin | Không import legacy/DB/OS; adapters implement ports | Immutable schema/API version | Typed errors, contract/serialization tests, capabilities | Không protocol game |
| cli | parse args, local control client; import parser phù hợp | → control DTO/client | Một request hoặc stream logs; endpoint, output mode | Exit codes, golden output/invalid input; command handlers | Không nuôi runtime |
| daemon + supervisor + scheduler | desired state, reconcile, PID owner, retry budgets, deadlines | → core/store/process adapter | OS service; single instance; limits/retry policies | Fenced commands, crash reconciliation test; launcher port | Không gameplay |
| worker + runtime + game-adapter | host engine, bridge MIDlet, map legacy; process isolated | → core, plugin SPI, pinned binary only here | One session/process; artifact/config revision/RMS dir | Lifecycle/error adapter, bytecode contract test; version adapter | Không quản host |
| engine | Task FSM, priority arbitration, deadlines/checkpoint | → GameRuntime/core, Clock port | Worker-owned single task command owner | Deterministic FakeRuntime tests; TaskPlugin | Không Thread.sleep loop riêng/plugin |
| persistence | SQLite repositories, migrations/backups/retention | implements StateStore core port | Daemon writer; DB path/revision | Transaction/restore tests; storage port | Không lưu toàn thế giới game |
| observability + notification | bounded events, counters, alerts dedup | core event sink; optional provider | Daemon/worker sinks; retention/redaction | Overflow/disk failure tests; sinks | Không log secrets/packet dumps |
| simulator | fake state/scheduled events/fault scripts | implements GameRuntime; test-only | Deterministic clock + seeded scenario | Contract replay; state fixtures | Không server clone/protocol emulator |
| dashboard | Future control API client | → versioned control API | Future, authentication required | API compatibility tests | Không truy cập game JVM |

## Gộp module ban đầu
Một control package cho daemon/supervisor/scheduler/persistence; một worker package gồm engine/adapter; shared contracts nhỏ. Notification chỉ event sink có thể tắt. Chưa cần `nso-scheduler` riêng, `nso-runtime` riêng hoặc database service. Plugin API chỉ public khi contract đã ổn định. Package hóa sẽ được quyết định sau PoC, không scaffold trong nghiên cứu.

## Ownership và invariant
- Daemon duy nhất ghi desired worker state; worker duy nhất quyết định observed runtime/task state.
- Mỗi worker một generation; mọi message và checkpoint có generation/config revision.
- Adapter sở hữu legacy references; snapshot immutable không chứa `MIDlet`, `Canvas` hoặc obfuscated objects.
- `close()` có deadline và idempotent contract; process kill là containment sau khi graceful hết hạn.

## Rủi ro và câu hỏi mở
Chưa biết legacy safe thread cho state reads. Port phải cho phép snapshot `UNKNOWN/STALE`, không che bằng default0. Mapping inventory/quest cần xác minh thêm trước mở API. Xem [domain](domain-model.md), [plugin](plugin-architecture.md).
