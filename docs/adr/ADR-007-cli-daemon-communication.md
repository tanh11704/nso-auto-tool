# ADR-007: CLI and Daemon Communication

- Status: **Proposed** — chưa được người dùng phê duyệt.
- Ngày: 30/11/2026.

## Context
CLI hiện cùng process game; cần độc lập terminal. Legacy stdout có prints dễ phá protocol.

## Decision đề xuất
CLI-daemon UDS candidate Mac/Linux; authenticated loopback HTTP fallback Windows/dashboard; daemon-worker framed stdio nếu log tách an toàn, socket riêng fallback.

## Alternatives
Direct API control/game chung JVM; HTTP mọi channel; broker.

## Evidence
[Căn cứ source/analysis](../architecture/target-architecture.md); [inventory](../evidence/inventory.json). Đây là lựa chọn thiết kế dựa trên khảo sát tĩnh, không kết quả runtime benchmark.

## Positive consequences
Local đơn giản, versioned contract, không message infrastructure.

## Negative consequences
Hai channel có lifetime/backpressure/version handling; portability cần tests.

## Risks
Protocol/log mixing, socket permission, orphan EOF semantics.

## Revisit conditions
PoC output routing không khả thi, Windows requirement hoặc dashboard thật xuất hiện. Chỉ cập nhật Accepted khi có quyết định phê duyệt rõ; ghi evidence PoC và lịch sử thay đổi.

## Related
[Roadmap](../roadmap/implementation-roadmap.md), [PoC gate](../roadmap/proof-of-concept.md), [target architecture](../architecture/target-architecture.md).

## Evidence update — PoC Phase 2 (01/12/2026)
PoC dùng **Unix Domain Socket** (JDK 16+ `UnixDomainSocketAddress`), giao thức 1 dòng lệnh → 1 dòng JSON, giữa launcher và worker; chạy được bên trong `sandbox-exec` (cho phép UDS dưới `/private/tmp/nso-poc/`). Không cần daemon cho PoC: launcher stateless + state dir (pid + start instant). Evidence: [lifecycle](../poc/lifecycle-validation.md), `poc/runtime-launcher`.
