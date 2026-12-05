# Testing strategy

## Trạng thái và căn cứ
Đã chạy: CLI javac/help/parser offline; binary inspection/disassembly; syntax probes ba GameMidlet (FAIL có chủ đích). Chi tiết [buildability](../discovery/buildability-report.md), [CLI audit](../discovery/nso-cli-audit.md). Chưa chạy game runtime, integration platform, benchmark hoặc soak. Không gộp NOT RUN thành PASS.

| Layer | Target / fixture | Assertions | Phase |
|---|---|---|---|
| Unit | Parser, config validators, pure guards/backoff/fake clock | Invalid duration, BOM/comment, cycle, deadline/epoch | M2–4 |
| Contract | GameRuntime, IPC, plugin checkpoint | Unknown/stale behavior, version/capability mismatch, framing bounds | M2–4 |
| Adapter | Pinned JAR descriptors + offline harness | Field/method descriptors đúng version, resources load, no GUI/egress | M2–3 |
| Integration | Daemon + fake child + SQLite temp | Desired commit before action, lease fencing, stdout drain | M5–6 |
| Lifecycle | Child JVM bootstrap/stop cycles | Shutdown mode đúng, process reaped, FD/thread stability | M2–3 |
| Regression | Versioned snapshot/task scenarios | Same behavior or explicit version difference | M3+ |
| Performance | Controlled workloads / baseline | Queue/latency/CPU/RSS thresholds after calibration | M5+ |
| Fault injection | Fake endpoint/child/DB/clock faults | No duplicate action/worker, bounded retry, safe uncertainty | M5–7 |
| Soak | Offline/fake then authorized test profile | Tiers 1→168h, invariant and trend gates | M5–8 |

## Test environments và dữ liệu
Test source không sửa game original. JAR copy pinned/hash-checked, temp workdir/RMS/config, credentials rỗng; deny egress enforced trước launch. Zero-attempt egress cần audit DNS/connect toàn process tree với coverage chứng minh; policy deny đơn thuần không đủ, thiếu audit thì INCONCLUSIVE. Unit/FakeRuntime không khởi tạo MIDlet. Real worker chỉ sau approval PoC; authorization test server riêng với endpoint và allowed behaviors rõ. Không tạo protocol simulator từ giả định packet.

## Acceptance invariant
- Không server side effect từ state UNKNOWN/STALE hoặc generation cũ.
- STOPPED là observed process đã exit/reap, không chỉ gửi signal.
- Startup timeout bao toàn Headless.main, không chỉ awaitDisplay.
- Desired state committed có thể restore; task uncertain không retry mù.
- Diagnostic/JSON/log không chứa canary secret, script key input hoặc raw payload.

## CI và reproducibility
Sau approval implementation, CI build/test modern code và fake integration offline; artifact hashes/version matrix commit theo release nếu được phép lưu binary. Không upload copyrighted game JAR/secrets lên CI công khai; fixtures redacted. Linux x86_64 trước, ARM64/macOS thêm theo runtime support gate. Không tải dependencies trong nghiên cứu này.

## Rủi ro và khoảng trống
FakeRuntime chứng minh control contracts, không server compatibility hay decompile correctness. Coverage percentage không thay state/fault matrix. Packet handler holes và mapping quest/inventory còn Unknown; chỉ mở feature khi có evidence/fixture. Xem [simulator](simulator-design.md), [fault](fault-injection.md), [soak](soak-test-plan.md).
