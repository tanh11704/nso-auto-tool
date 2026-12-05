# ADR-005: Automation Engine

- Status: **Proposed** — chưa được người dùng phê duyệt.
- Ngày: 30/11/2026.

## Context
CLI input script không state-driven; legacy automation có waiting loops/global state.

## Decision đề xuất
FSM + bounded event/deadline scheduler + resource claims; FakeRuntime; plugin trusted sau contract.

## Alternatives
Behavior Tree từ đầu; rules framework; monolithic while loop; Thread.sleep synchronization.

## Evidence
[Căn cứ source/analysis](../architecture/automation-engine.md); [inventory](../evidence/inventory.json). Đây là lựa chọn thiết kế dựa trên khảo sát tĩnh, không kết quả runtime benchmark.

## Positive consequences
Deterministic cancellation/timeout/recovery test; ít framework.

## Negative consequences
Phải thiết kế transitions/uncertain semantics cẩn thận.

## Risks
Thiếu authoritative state mapping/ack, plugin block thread.

## Revisit conditions
Task tree quá phức tạp hoặc FSM state explosion có bằng chứng. Chỉ cập nhật Accepted khi có quyết định phê duyệt rõ; ghi evidence PoC và lịch sử thay đổi.

## Related
[Roadmap](../roadmap/implementation-roadmap.md), [PoC gate](../roadmap/proof-of-concept.md), [target architecture](../architecture/target-architecture.md).
