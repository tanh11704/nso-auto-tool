# Persistence và configuration — Proposed

## Bằng chứng và lựa chọn
`Headless.java:20-21` ép `--rms memory`; CLI README ghi rõ dữ liệu RMS mất khi thoát. SQLite quản lý control state không tự sửa RMS legacy. Cần hai plane storage: DB daemon cho desired/tasks/history; RMS per-worker bền riêng sau khi kiểm chứng provider/headless constructor phù hợp.

SQLite local là candidate một host, một daemon writer; không PostgreSQL/Redis/broker ban đầu. File JSON/TOML đủ cho config immutable export nhưng khó transaction desired/task/generation. In-memory chỉ transient snapshots. PostgreSQL chỉ xem lại nếu thật sự multi-host/concurrent writer.

```mermaid
erDiagram
    RUNTIME_PROFILE ||--o{ WORKER : selects
    WORKER ||--|| WORKER_OBSERVED : reports
    WORKER ||--o{ TASK : executes
    TASK ||--o{ CHECKPOINT : owns
    TASK ||--o{ TASK_HISTORY : records
    WORKER ||--o{ RECOVERY : attempts
    WORKER ||--o{ RUNTIME_EVENT : emits
    SYSTEM_SETTING ||--o{ CONFIG_REVISION : tracks
```

| Table | Key / fields / invariant |
|---|---|
| runtime_profile | id, gameHash, emulatorHash, adapterVersion, capabilities, configSchema |
| config_revision | revision PK, validated redacted config, createdAt; immutable |
| worker | id PK, desired, configRevision, generation, profileId; desired transaction trước IPC |
| worker_observed | workerId PK, generation, pid/startToken, state, seq, heartbeatAt; boot stale |
| task | id PK, workerId, plugin/version, status, deadline policy, priority, dependency IDs, idempotency key |
| checkpoint | taskId/version/sequence, runtimeEpoch, configRevision, payload, checksum; append hoặc atomic replace |
| task_history | eventId, taskId, transition, reason, timestamp; không credential |
| runtime_event | workerId/generation/sequence UNIQUE, kind, bounded redacted payload; retention |
| recovery | workerId, error class, attempt, budget window, nextRetryAt; giữ qua restart |
| system_setting | key, schemaVersion, value; secret chỉ reference |

## Transactions, migrations và backup
Transaction desired+generation+outbox command intent; dispatch sau commit. On restart reconcile outbox với worker commandId/result, không blindly replay. SQLite dùng single writer, busy timeout và bounded transactions; WAL chỉ local disk được hỗ trợ. WAL có một writer cùng thời điểm ([SQLite WAL](https://www.sqlite.org/wal.html)). Migrations có checksum/schema version, backup trước migrate, forward-only theo release, rollback binary chỉ khi schema tương thích hoặc restore backup đã test. Dùng online backup API hoặc dừng writer rồi copy toàn bộ consistent state; không copy đơn độc `.db` khi WAL đang hoạt động.

## Retention, restoration, configuration
Đề xuất ban đầu: metrics/log chi tiết7 ngày, runtime event14 ngày, task/recovery history30 ngày, daily backup7 bản và weekly4 bản; đây là policy thử nghiệm cần disk budget. Checkpoint active giữ cho đến task terminal+retention. Backup cả config/profile manifest và RMS consistent khi worker stopped; secret backup riêng encrypted. Restore vào môi trường offline với desired STOPPED, kiểm tra DB integrity/schema/hash rồi operator enable từng worker.

Config validate: unknown keys fail, duration bounds, maxWorkers, endpoint allowlist, artifact hash, resource/RMS path uniqueness, IPC permissions, secret reference tồn tại. Secret không trong args/process list, repo hoặc event payload. Hot reload chỉ log level/limits an toàn; endpoint/artifact/adapter đổi phải restart revision.

## Rủi ro và câu hỏi mở
RMS driver disk/corruption/namespace phải PoC; DB success không chứng minh game progress saved. Clock/retry window qua reboot cần conservative clamp tránh storm. Xem [recovery](../reliability/recovery-strategy.md), [ADR006](../adr/ADR-006-persistence-strategy.md).
