# ADR-009: Observability

- Status: **Proposed** — chưa được người dùng phê duyệt.
- Ngày: 30/11/2026.

## Context
Current prints/key trace thiếu rotation/correlation và có secret exposure risk.

## Decision đề xuất
Bounded structured logs/redaction từ PoC; OS/JVM metrics; Micrometer/Prom/Grafana optional về sau.

## Alternatives
Full monitoring stack từ đầu; unbounded debug logs; raw packet logs.

## Evidence
[Căn cứ source/analysis](../reliability/observability.md); [inventory](../evidence/inventory.json). Đây là lựa chọn thiết kế dựa trên khảo sát tĩnh, không kết quả runtime benchmark.

## Positive consequences
Có evidence triage mà ít overhead/infrastructure ban đầu.

## Negative consequences
Legacy prints cần routing/redaction; sampling có thể bỏ detail.

## Risks
Cardinality/disk/diagnostic secret leak; measured overhead chưa có.

## Revisit conditions
History/query/dashboard needs vượt local files hoặc perf impact cao. Chỉ cập nhật Accepted khi có quyết định phê duyệt rõ; ghi evidence PoC và lịch sử thay đổi.

## Related
[Roadmap](../roadmap/implementation-roadmap.md), [PoC gate](../roadmap/proof-of-concept.md), [target architecture](../architecture/target-architecture.md).
