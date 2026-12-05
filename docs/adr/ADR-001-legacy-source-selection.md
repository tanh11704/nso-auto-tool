# ADR-001: Legacy Source Selection

- Status: **Proposed** — chưa được người dùng phê duyệt.
- Ngày: 30/11/2026.

## Context
CLI game/emulator JAR trùng byte với PC EXE; APK game khác; decompile invalid.

## Decision đề xuất
Chọn PC binary đã pin cho baseline PoC; reference source chọn theo component, không lấy trọn tree để build.

## Alternatives
APK Android runtime; X1 làm base; rebuild toàn PC source.

## Evidence
[Căn cứ source/analysis](../discovery/nso-cli-audit.md); [inventory](../evidence/inventory.json). Đây là lựa chọn thiết kế dựa trên khảo sát tĩnh, không kết quả runtime benchmark.

## Positive consequences
Ít thay behavior, biết exact binary provenance trong workspace.

## Negative consequences
Binary adapter phụ thuộc descriptor/version; chưa full source build.

## Risks
Game/server compatibility và license còn Unknown.

## Revisit conditions
PC PoC fail platform/lifecycle; có canonical source/build hoặc version mới. Chỉ cập nhật Accepted khi có quyết định phê duyệt rõ; ghi evidence PoC và lịch sử thay đổi.

## Related
[Roadmap](../roadmap/implementation-roadmap.md), [PoC gate](../roadmap/proof-of-concept.md), [target architecture](../architecture/target-architecture.md).

## Evidence update — PoC Phase 2 (01/12/2026)
Runtime evidence ủng hộ candidate B: game.jar + MICRO_NST.jar (hash pinned) khởi tạo READY trên macOS ARM64, JDK 21 và 17, không sửa binary. Decompiled source chỉ dùng làm tham chiếu, không cần rebuild. Khuyến nghị: **Accept B** (chờ người dùng duyệt). Evidence: [baseline](../poc/baseline-runtime-report.md).
