# Domain model và ACL — Proposed

## Bằng chứng và phạm vi
Legacy model chưa có semantic API ổn định. Xem [class registry](../reverse-engineering/class-mapping.md); singleton transport `bD`, MIDlet và Canvas không là domain contract. Các DTO dưới đây là thiết kế, không tuyên bố tên field obfuscated tương ứng đã được chứng minh.

```mermaid
classDiagram
    class WorkerSpec {
      workerId
      desiredState
      configRevision
      runtimeProfileId
    }
    class RuntimeSnapshot {
      epoch
      sequence
      freshness
      availability
    }
    class CharacterView {
      characterId
      healthOptional
      positionOptional
    }
    class WorldView {
      mapIdOptional
      entitiesVersion
    }
    class InventoryView {
      revision
      slots
    }
    class RuntimeProfile {
      artifactHash
      adapterVersion
      capabilities
    }
    WorkerSpec --> RuntimeProfile
    RuntimeSnapshot --> CharacterView
    RuntimeSnapshot --> WorldView
    RuntimeSnapshot --> InventoryView
```

| Model | Semantics/constraints | Mapping hiện tại |
|---|---|---|
| WorkerSpec | Stable UUID; desired RUNNING/PAUSED/STOPPED; generation riêng | Mới |
| RuntimeProfile | Hash game/emulator, adapter/protocol version, permitted endpoint reference | JAR hashes đã inventory; port mới |
| Character/World/Map | ID opaque theo profile; snapshot timestamp/epoch | Chưa hoàn thành field mapping; không dùng class name bằng nhau để match version |
| Inventory/Item/Equipment | Server-confirmed revision, item instance khác template, slot nullable | Chưa chứng minh coherence của snapshot |
| NPC/Skill/Quest | Capability-gated read model, unknown explicitly | Chỉ expose khi mapping + fixtures được xác minh |
| RuntimeEvent | workerId, generation, sequence, kind, causal commandId | Proposed |
| TaskCheckpoint | task schema/plugin version, config revision, intent; không proof server effect | Proposed |
| TypedError | category, code, safeMessage, retryable, recoveryScope, correlationId | Proposed |

## Chuẩn hóa
Optional/UNKNOWN khác “không có item” hoặc HP0. Freshness dùng monotonic age trong process; wall timestamp chỉ audit. Restart thay epoch, task không lấy snapshot epoch cũ để ra lệnh. Money/quantity/IDs giữ representation sau khi kiểm chứng, không tự đổi int sang float hoặc suy ra unit. Payload decoder/protocol không đưa vào domain.

## Rủi ro, testing và câu hỏi
Snapshot đọc trên game owner thread hoặc adapter có consistency protocol; không iterate collection mutable từ daemon. Test immutable copy và stale/epoch guards trước gameplay. Chưa rõ nhận diện character, quest completion và server acknowledgement; giữ unknown cho đến bytecode/callsite proof. Xem [engine](automation-engine.md), [persistence](persistence-design.md).
