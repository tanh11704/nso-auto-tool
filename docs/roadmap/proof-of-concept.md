# Proof of Concept plan — chưa triển khai, cần phê duyệt

## Mục tiêu và lựa chọn
Kiểm chứng B: binary PC+MicroEmulator hiện có, sau đó đánh giá target E. Không sửa source game, không login, không live automation. Cơ sở: CLI compile được, JAR trùng EXE, Headless entry đã xác nhận bytecode; shutdown/RMS/render/native chưa verified. [Headless analysis](../architecture/headless-feasibility.md), [options](../architecture/architecture-options.md).

## Scope và required dependencies
JDK21 có sẵn; game/emulator JAR pinned SHA256 từ inventory; harness mới trong thư mục riêng chỉ sau approval. JDK17/8 worker riêng chỉ khi failure chứng minh cần và có host distribution phù hợp. Fake MIDlet/FakeRuntime dùng kiểm lifecycle/engine không cần game. No extra framework bắt buộc. Metrics thu bằng ProcessHandle/OS/JVM tools phù hợp môi trường. Linux VM/container không egress nếu có sẵn; không tự cài/pull hoặc sửa host firewall trong audit này.

## Thứ tự implementation và test environment
| Bước | Nội dung / output | Expected / failure |
|---|---|---|
| P1 | Tạo parent lifecycle harness + fake child/MIDlet, temp dirs, capture bounded output, overall startup/stop deadline | Fake init/stop/control lost/failure deterministic; chưa load game |
| P2 | Xác minh isolation environment deny outbound trước launch; test canary chỉ local sink/namespace policy. Đồng thời chuẩn bị audit DNS/connect/socket syscalls toàn bộ child process tree (ví dụ Linux trace phù hợp) hoặc fake transport hook có coverage đã chứng minh. | Deny policy proof và attempt-audit coverage proof là hai gate riêng; thiếu audit coverage thì zero-attempt verdict INCONCLUSIVE; không gửi thử tới external/game host |
| P3 | Validate artifact hash/resources/member descriptors bằng javap | Mismatch/missing→fail trước init |
| P4 | Launch actual pinned game child trong sandbox deny-egress, no credentials, `java.awt.headless=true`, Linux không DISPLAY | Init tới OFFLINE_READY được định nghĩa; attempted egress là FAIL, không retry external |
| P5 | Read lifecycle snapshot tối thiểu (MIDlet/display presence, owner-thread responsiveness, thread counts), không đồng nhất với gameplay ready | Snapshot có epoch/freshness; Unknown game fields giữ Unknown |
| P6 | Request shutdown, inspect before forced process exit; drain/reap/measure | Graceful chứng minh riêng; forced kill chỉ containment và blocker |
| P7 | 100 repeated cycles và1h offline idle, collect CPU/RSS/heap/GC/threads/FD/startup/stop | Baseline/trend và no orphan; chưa chứng minh24/7 |
| P8 | RMS isolated provider experiment nếu bootstrap cho phép qua adapter không sửa game | Write/read synthetic RMS qua restart1→2; memory-default không pass persistence |
| P9 | Chạy Linux x86_64 trước, ARM64/macOS theo availability | Mỗi OS/JDK có verdict riêng; không extrapolate |

Không dùng SecurityManager như guarantee sandbox. Network denial đặt ngoài JVM; child được coi mã legacy có thể mở socket bất kỳ. `--network none`/không thấy packet chỉ chứng minh delivery bị chặn, không chứng minh zero attempted egress; phải audit DNS/connect attempts và subprocess. Không có attempt observability đủ coverage thì ghi INCONCLUSIVE, không PASS zero-attempt gate. Harness không lách server protections. Nếu init tự connect dù policy chặn, ghi exact stage và fail safe; cần thiết kế init seam/fake transport sau review, không dùng server thật làm fallback.

## Acceptance criteria và failure criteria
- Hash/profile đúng; parent deadline bao cả Headless.main (khởi đầu30s đề xuất); zero GUI Window, zero external network attempts, no real secrets.
- Actual runtime initialized tới documented offline stage; state snapshot observable. Fake-only pass không chứng minh actual game pass.
- Graceful stop≤10s đề xuất, no live non-daemon legacy threads/FD growth after quiescence khi kiểm trong child trước exit; no parent/child orphan sau100 cycles. Nếu chỉ System.exit/kill mới dừng: containment PASS riêng, graceful FAIL.
- CPU/RSS đo và ghi raw data, không đặt capacity claim. Thread/FD baseline±2 và memory trend xem [soak](../testing/soak-test-plan.md).
- Restart roundtrip config/RMS đã ghi được verify hoặc persistence gate FAIL rõ.
- Missing resource/native/class, HeadlessException, blocked startup, attempted egress, unreadable state, leak trend, crash hoặc no cleanup evidence → FAIL/INCONCLUSIVE có lý do; không “pass một phần” thay cho gates bắt buộc.

## Blockers, fallback và rollback
Unknown startup side effects, native reachability, safe snapshot thread, shutdown, RMS override, source↔binary provenance. Nếu actual game không init offline: giữ fake suite cho control plane; điều tra seam bằng bytecode, trình adapter/fake transport thay đổi scope để review. Nếu NoUi cần GUI: C adapter chỉ cho service dependency được chứng minh, không bật Xvfb rồi gọi render-free. Không rewrite toàn core trước kết quả. Rollback PoC: stop/reap child, xóa temp test dirs được harness tạo, original hashes unchanged; không sửa bundled JAR.

## Báo cáo PoC và approval boundary
Deliverable: harness source, exact commands/env/hashes, pass/fail matrix, metric raw files redacted, cleanup proof, blockers và ADR update. Hiện tại chỉ có kế hoạch; toàn bộ P1–P9 NOT RUN. Đề nghị phê duyệt riêng P1–P3 trước, rồi P4–P9 sau khi network isolation gate được chứng minh. Xem [backlog](backlog.md), [acceptance](acceptance-criteria.md).
