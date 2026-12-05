# Plugin architecture — Proposed

## Phạm vi và cơ sở
Cần mở rộng automation nhưng repo hiện chưa có plugin contract. [Engine](automation-engine.md) ưu tiên FSM; [feature inventory](../reverse-engineering/feature-inventory.md) chỉ là candidate reuse, không plugin sẵn có. Giai đoạn đầu dùng task classes đăng ký tĩnh, chưa hot reload JAR.

| Contract | Nội dung bắt buộc |
|---|---|
| Descriptor | pluginId/version, API version, config schema, capabilities, resource claims |
| Factory | Tạo task state từ config validated/checkpoint schema tương thích |
| Handler | Event/deadline/cancel deterministic; không socket/files/thread trực tiếp |
| Checkpoint codec | Versioned immutable data, max size, no credentials |
| Error | Typed permanent/transient/uncertain; safe diagnostic message |

## Lifecycle
Validate descriptor → resolve dependencies/capabilities → create task → arbiter READY → event handlers → checkpoint safe boundary → terminal/close. Disable không destroy pending server effect; đưa UNCERTAIN nếu thiếu ack. Timeout/quota: bounded events, bounded checkpoint, execution budget; breaker plugin lỗi liên tục. Plugin phải tuân session epoch và không giữ legacy object.

## Security và extension
Trusted local code trong worker JVM không phải sandbox. Chỉ nạp artifact allowlist/hash do operator chọn; không upload plugin từ dashboard. Untrusted code yêu cầu process/API hạn chế khác, ngoài scope. No hot reload cho plugin đã có task chạy; version pin theo task. Chỉ expose SPI sau conformance tests.

## Trade-off và câu hỏi
Đăng ký tĩnh dễ debug nhưng phải rebuild worker. Không dùng framework plugin trước nhu cầu thực tế. Chưa biết feature mod nào có entry point cancel an toàn; mặc định wrapper read-only hoặc unavailable. Xem [module](module-design.md), [security](../deployment/security.md).
