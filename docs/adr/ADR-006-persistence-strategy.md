# ADR-006: Persistence Strategy

- Status: **Proposed** — chưa được người dùng phê duyệt.
- Ngày: 30/11/2026.

## Context
Memory RMS không survive restart; control plane chưa có durable desired/checkpoint.

## Decision đề xuất
SQLite local single daemon writer + versioned config; RMS per-worker riêng sau PoC; secret reference.

## Alternatives
File-only tất cả; PostgreSQL; embedded alternative; Redis/broker.

## Evidence
[Căn cứ source/analysis](../architecture/persistence-design.md); [inventory](../evidence/inventory.json). Đây là lựa chọn thiết kế dựa trên khảo sát tĩnh, không kết quả runtime benchmark.

## Positive consequences
Transactions/restore nhỏ cho một host; không DB server mới.

## Negative consequences
JDBC native/ABI, migrations/backup/WAL/quota cần tests.

## Risks
DB commit không proof server effect; RMS consistency còn gate.

## Revisit conditions
Nhu cầu multi-host/concurrent writers hoặc SQLite platform limitations được đo. Chỉ cập nhật Accepted khi có quyết định phê duyệt rõ; ghi evidence PoC và lịch sử thay đổi.

## Related
[Roadmap](../roadmap/implementation-roadmap.md), [PoC gate](../roadmap/proof-of-concept.md), [target architecture](../architecture/target-architecture.md).

## Evidence update — PoC Phase 2 (01/12/2026)
RMS game: dùng **FileRecordStoreManager có sẵn** qua `--rms file` (đối số sau ghi đè `--rms memory` của Headless) + `-Duser.home` riêng mỗi runtime. Restart roundtrip, isolation, contract CRUD PASS. Legacy NPE với file hỏng và ghi không atomic → adapter preflight/quarantine/backup. Không cần SQLite cho RMS; SQLite cho control state vẫn là đề xuất riêng chưa kiểm. Evidence: [RMS](../poc/rms-persistence-report.md).
