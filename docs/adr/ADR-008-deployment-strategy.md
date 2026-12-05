# ADR-008: Deployment Strategy

- Status: **Proposed** — chưa được người dùng phê duyệt.
- Ngày: 30/11/2026.

## Context
24/7 yêu cầu OS process management; MacBook sleep không phải continuous availability.

## Decision đề xuất
Sau gates: một Linux host nonroot systemd daemon+children, immutable release/state; launchd cho local Mac khi cần.

## Alternatives
Terminal/nohup/tmux production; Kubernetes; Docker bắt buộc.

## Evidence
[Căn cứ source/analysis](../deployment/deployment-architecture.md); [inventory](../evidence/inventory.json). Đây là lựa chọn thiết kế dựa trên khảo sát tĩnh, không kết quả runtime benchmark.

## Positive consequences
Ít infrastructure, boot/restart/resource policies rõ.

## Negative consequences
Một host không HA; phải backup/restore/rollback và giám sát host.

## Risks
Linux compatibility/capacity/licensing chưa verified.

## Revisit conditions
Multi-host availability thực sự cần; containerization có lợi được chứng minh. Chỉ cập nhật Accepted khi có quyết định phê duyệt rõ; ghi evidence PoC và lịch sử thay đổi.

## Related
[Roadmap](../roadmap/implementation-roadmap.md), [PoC gate](../roadmap/proof-of-concept.md), [target architecture](../architecture/target-architecture.md).

## Evidence update — PoC Phase 2 (01/12/2026)
Người dùng điều chỉnh mục tiêu (01/12/2026): **macOS CLI, định hướng iOS**; Linux VPS chưa phải target, Linux NOT TESTED. Network isolation trên macOS: `sandbox-exec` profile `poc/scripts/deny-network.sb` (deprecated API của Apple nhưng hoạt động trên macOS 26.6.2). Cần ADR mới cho chiến lược iOS khi có spike AOT. Evidence: [cross-platform](../poc/cross-platform-validation.md).
