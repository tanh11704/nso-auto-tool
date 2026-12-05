# Offline simulator / Fake Game Runtime — Proposed

## Mục đích
Kiểm tra engine/supervisor không cần server. Không mô phỏng wire protocol, anti-cheat hay gameplay đầy đủ. GameRuntime là port proposed; hiện CLI chỉ input events, nên fake implementation là component mới.

```mermaid
sequenceDiagram
    participant T as Test driver + FakeClock
    participant E as Task engine
    participant F as FakeRuntime
    T->>F: Seed snapshot(epoch=1,seq=1)
    T->>E: Submit task with resource claims
    E->>F: Command(id,expectedEpoch)
    F-->>E: Pending acknowledgement
    T->>T: Advance monotonic time
    T->>F: Inject disconnect before acknowledgement
    F-->>E: Snapshot STALE / event gap
    E->>E: Mark UNCERTAIN, stop side effects
    T->>F: Restore fresh authoritative snapshot(epoch=2)
    F-->>E: Reconciliation evidence
    E->>E: Resume only with proven safe outcome
```

## Contract và scenarios
FakeClock quản deadlines, không sleep. Scenario data có seed/schema, initial snapshot, timeline events, command expected preconditions, ack mode và failure points. FakeRuntime record commands để assert “không gửi”, không chỉ cuối task success. Snapshot có availability/freshness/epoch/sequence/capabilities; payload bounded và immutable giống adapter thật.

Scenarios bắt buộc: startup failure, paused offline start/resume, delayed/duplicate/out-of-order events, sequence gap, unknown world, lost ack, task conflict/cancel, permanent denial, reconnect budget, worker respawn generation fence, checkpoint version mismatch, disk write failure qua fake store. Mỗi scenario có expected transitions và maximum commands, zero unintended effects.

## Boundaries và trade-off
Fake có thể quá lạc quan; chạy cùng contract suite với adapter snapshot fixtures để giữ semantics. Không dùng fake HP/inventory structure suy ra legacy fields. Chỉ map domain mà bytecode/call sites xác minh. Mọi result đang NOT RUN; implement simulator cần approval scope M2. Xem [domain](../architecture/domain-model.md), [engine](../architecture/automation-engine.md).
