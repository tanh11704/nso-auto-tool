# Target architecture — Proposed

## Quyết định đề xuất
Modular monolith cho control plane, subprocess JVM riêng mỗi game session. Tái dùng parser/key mapping của NSO-CLI; runtime runner thành worker adapter sau approval. Không viết lại game client trong giai đoạn đầu. Dùng binary pin SHA256 làm source of truth, source decompile làm bản đồ tham chiếu.

## Bằng chứng
`NsoCli.main:47` gọi System.exit; `Headless.main:20-21` ép RMS memory; `GameMidlet:13,31-32` có global MIDlet và destroy rỗng; PC `bD.case.java:27,39-44` singleton transport. Xem [audit](../discovery/nso-cli-audit.md), [mapping](../reverse-engineering/class-mapping.md). Những hiện tượng này đủ để tránh nhiều session chung một JVM, chưa chứng minh runtime 24/7.

## C4 Component và chiều dependency — Proposed
```mermaid
flowchart LR
    Cmd[CLI commands] --> Control[Control API]
    Control --> Desired[Desired state service]
    Desired --> Store[Persistence port]
    Loop[Reconciler / supervisor] --> Desired
    Loop --> Proc[Process launcher + fencing]
    Proc --> IPC[Worker protocol]
    Worker[Worker host] --> IPC
    Worker --> Engine[Task FSM + bounded scheduler]
    Engine --> Port[GameRuntime port]
    Adapter[Versioned legacy adapter] --> Port
    Adapter --> Legacy[Obfuscated binary + MicroEmulator]
    Fake[Fake runtime] --> Port
```
Port thuộc domain contract; adapter phụ thuộc port, domain không import legacy. Sơ đồ biểu diễn quan hệ sử dụng/implementation, không yêu cầu 11 deployables.

## Patterns được dùng và giới hạn
| Pattern | Áp dụng | Giới hạn |
|---|---|---|
| Ports/Adapters + ACL | GameRuntime, ProcessHandle, StateStore | Không tạo interface cho mọi class |
| Supervisor + reconciler | Daemon so desired/observed; giữ generation fence | OS quản daemon; daemon quản child |
| Event-driven | Worker event queue bounded, sequence/snapshot | Không event sourcing toàn bộ game |
| Plugin | Task SPI versioned, trusted local only | Chưa sandbox arbitrary JAR |
| Hexagonal | Contract để FakeRuntime test | Không ép legacy rewrite |
| Control/execution plane | Daemon khác worker PID/JVM | Một host trước, không cluster |

## ACL và tích hợp
Trong worker: Direct Java API giới hạn ở adapter; không shared library legacy vào CLI/daemon. Giữa daemon/worker: framed JSON stdin/stdout riêng, protocol stdout chỉ khả dụng nếu legacy output được redirect an toàn; nếu không, dùng local pipe/socket riêng. Worker gửi HELLO(version, workerId, generation, capabilities, artifactHash), daemon xác minh rồi mới điều khiển. Mỗi request có ID, timeout, deadline, result hoặc error typed; frame max64KiB đề xuất, snapshot lớn phải giới hạn/paginate. Nếu dùng stdin/stdout, đọc stdout/stderr liên tục để tránh pipe full, stdin EOF là control-lost và vào safe pause/stop theo policy. Tách hai kênh: CLI↔daemon đề xuất Unix Domain Socket trên Linux/Mac, loopback HTTP có auth làm fallback Windows hoặc khi dashboard cần; không bind0.0.0.0. Daemon↔worker đề xuất framed stdio; nếu legacy output không tách an toàn thì dùng socket riêng. Chốt transport sau PoC; đây chưa là implementation.

| Tích hợp | Đánh giá |
|---|---|
| Direct API cùng JVM control | Dễ gọi nhưng static/global/System.exit lan lỗi: không chọn |
| Shared library | Dùng cho DTO/SPI; không chứa game class |
| Subprocess + stdio | Đơn giản, portable; cần tách protocol/log và backpressure |
| Unix socket | Tách log rõ, permission tốt; thêm reconnect/endpoint cleanup |
| Local HTTP | Tooling dễ; thêm server/auth/port overhead, trì hoãn |

## Vòng đời và cấu hình
Daemon không giữ credentials trong DB events; worker nhận secret reference qua kênh hạn chế. Worker config immutable theo revision; thay revision quan trọng phải restart. Runtime state chỉ adapter ánh xạ và snapshot có epoch, sequence, freshness. Unsupported/unknown state ngăn task có side effect.

## Trade-off, rủi ro, điều kiện xem lại
Binary giữ compatibility nhưng adapter bị ảnh hưởng obfuscation; conformance tests và hash gate bắt buộc. Process có overhead chưa đo. Legacy có thể chỉ expose UI chứ không game readiness. Không hứa no thread leaks trước PoC/soak. Xem [module](module-design.md), [runtime lifecycle](runtime-lifecycle.md), [ADR010](../adr/ADR-010-legacy-integration.md).
