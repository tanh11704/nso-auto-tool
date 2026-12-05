# ADR-010: Legacy Integration

- Status: **Proposed** — chưa được người dùng phê duyệt.
- Ngày: 30/11/2026.

## Context
Obfuscated names/descriptors khác version, decompile không compile được và static model không an toàn public.

## Decision đề xuất
Versioned ACL trong worker; immutable snapshot/event/error contract; binary hash+descriptor gate; modern modules không import legacy.

## Alternatives
Expose obfuscated classes; shared legacy library in daemon; rewrite protocol/client.

## Evidence
[Căn cứ source/analysis](../architecture/module-design.md); [inventory](../evidence/inventory.json). Đây là lựa chọn thiết kế dựa trên khảo sát tĩnh, không kết quả runtime benchmark.

## Positive consequences
Giữ upgrade boundary và FakeRuntime testability.

## Negative consequences
Adapter maintenance/semantic mapping có chi phí; không full feature parity ngay.

## Risks
Snapshot coherence/ack unknown; descriptor match không chứng minh semantics.

## Revisit conditions
Canonical API/source xuất hiện hoặc adapter contract thiếu semantics cần thiết. Chỉ cập nhật Accepted khi có quyết định phê duyệt rõ; ghi evidence PoC và lịch sử thay đổi.

## Related
[Roadmap](../roadmap/implementation-roadmap.md), [PoC gate](../roadmap/proof-of-concept.md), [target architecture](../architecture/target-architecture.md).

## Evidence update — PoC Phase 2 (01/12/2026)
Tích hợp không sửa legacy đã chứng minh qua API public MicroEmulator: `MIDletBridge`, `MIDletAccess`, `DisplayAccess`, `ImplFactory.registerGCF`, `Message.addListener`, `DisplayRepaintListener`; một reflection đọc field private `J2SEDeviceDisplay.c` (EmulatorContext) để gắn frame counter. Lưu ý: MICRO_NST.jar bị obfuscate mất thuộc tính `throws` → adapter phải xử lý checked exception thủ công; MicroEmulator instrument bytecode MIDlet (`org.microemu.Injected`). Evidence: `poc/runtime-adapter`.
