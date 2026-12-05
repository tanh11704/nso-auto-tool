# ADR-004: Process Isolation

- Status: **Proposed** — chưa được người dùng phê duyệt.
- Ngày: 30/11/2026.

## Context
Static MIDlet/Canvas/transport, MIDletBridge global, System.exit chung JVM.

## Decision đề xuất
Một worker process/JVM mỗi session; một daemon quản lý, private state dirs và generation fencing.

## Alternatives
Multi-session chung JVM; classloader/session; threads-only isolation.

## Evidence
[Căn cứ source/analysis](../architecture/concurrency-model.md); [inventory](../evidence/inventory.json). Đây là lựa chọn thiết kế dựa trên khảo sát tĩnh, không kết quả runtime benchmark.

## Positive consequences
Cô lập static/crash, containment rõ.

## Negative consequences
RAM/startup/IPC overhead; orphan reconciliation mới.

## Risks
Process không tự giải quyết duplicate server effect hay shared RMS paths.

## Revisit conditions
Benchmark chứng minh overhead không chấp nhận và có proof isolation replacement. Chỉ cập nhật Accepted khi có quyết định phê duyệt rõ; ghi evidence PoC và lịch sử thay đổi.

## Related
[Roadmap](../roadmap/implementation-roadmap.md), [PoC gate](../roadmap/proof-of-concept.md), [target architecture](../architecture/target-architecture.md).

## Evidence update — PoC Phase 2 (01/12/2026)
Gate D: **process isolation bắt buộc** trên macOS. Re-init cùng JVM để lại thread game cũ (2 thread game sau 1 lần reinit), singleton MicroEmulator dùng chung; nhiều JVM độc lập cô lập đúng state/RMS. `destroyApp` không dừng game loop → stop = controlled process termination. 100/100 restart thành công ở mức process. Lưu ý: iOS không cho spawn process — ADR này không áp dụng nguyên trạng cho iOS. Khuyến nghị: **Accept one-process-per-runtime cho macOS CLI**. Evidence: [static state](../poc/static-state-isolation.md), [lifecycle](../poc/lifecycle-validation.md), [benchmark](../poc/benchmark-report.md).
