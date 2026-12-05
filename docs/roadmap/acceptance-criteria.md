# Acceptance criteria và Definition of Done

## Nghiên cứu snapshot hiện tại
- [x] Audit4 projects theo đường dẫn thực; source/binary metadata và hashes.
- [x] CLI compile/help/parser offline, bytecode parity kiểm tra; result/giới hạn được ghi.
- [x] Decompiled source syntax probes có kết quả thực tế FAIL, không giả build success.
- [x] Critical lifecycle/loop/transport/headless paths có file:line, version mapping, Unknown rõ.
- [x] Feature inventory phân biệt menu labels/source behavior/runtime validation.
- [x] Options/weighted matrix/target/reliability/testing/deploy/roadmap và ADR Proposed.
- [ ] Exhaustive mapping mọi class/method, resource và transitive dependency: chưa đạt, không cần để chốt PoC; giữ backlog.
- [ ] Runtime/game startup/headless/Linux/cleanup/persistence benchmarks: chưa chạy, là gates implementation.

## Runtime / platform gates sau approval
| ID | Gate | Evidence pass cần có |
|---|---|---|
| A01 | Offline safety | OS network-deny proof trước child start + DNS/connect attempt-audit coverage riêng; zero attempted external egress/GUI; thiếu audit→INCONCLUSIVE; original hashes unchanged |
| A02 | Actual initialization | Pinned actual game runtime OFFLINE_READY, fresh observable lifecycle; fake pass tách riêng |
| A03 | Lifecycle |100 startup/stop cycles, bounded startup/stop, graceful vs forced mode rõ; zero orphan |
| A04 | Persistence | Config/desired/valid checkpoint restart roundtrip; RMS persistence riêng; corruption/restore drill |
| A05 | State correctness | Epoch/sequence/freshness/capability guards; unknown blocks side effect; coherent read thread proof |
| A06 | Task safety | Claims conflict/deadlines/cancel/pause/dependencies deterministic; lost ack→UNCERTAIN, no blind resend |
| A07 | Recovery | Error classification,5/15min proposed budget persisted, permanent denied no retry; crash/fencing tests |
| A08 | Daemon independence | Terminal/IDE/SSH/CLI exit không gửi stop; fake integration confirms daemon/worker survive client kill |
| A09 | Multi-worker | Unique state/RMS/log dirs; stale generation rejected; no shared JVM legacy state; resource limits calibrated |
| A10 | Production readiness | Linux no-display tests,168h workload-appropriate soak, backup/restore/rollback, monitoring/redaction and rights approval |

Các numeric defaults có thể điều chỉnh trước test dựa baseline và ghi rationale; không sửa sau test để hợp thức hóa fail. Chưa có gate A01–A10 nào được chứng nhận ở lượt nghiên cứu.

## Definition of Done cho implementation task
Code change scoped và reviewed; no original legacy edits trừ approval riêng; exact contract+evidence test pass; failure cleanup checked; docs/status updated; credentials absent; artifacts reproducible+hash pinned; rollback defined. Không đặt task Done chỉ vì framework build được hoặc process PID sống.

Liên quan: [PoC](proof-of-concept.md), [soak](../testing/soak-test-plan.md), [current status](../progress/current-status.md).
