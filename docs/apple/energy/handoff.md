# Bàn giao energy engineering

Ngày: 01/12/2026. Chỉ tạo/sửa trong `poc/apple/energy/` và `docs/apple/energy/`. Không sửa runtime launcher/adapter/tests, legacy, CLI, global power settings hoặc project iOS. Workspace không có Git repository root; phạm vi được kiểm tra theo file paths, không có git diff để chứng minh thay đổi toàn workspace.

## Các deliverable

- [Source audit](source-energy-audit.md): 16 findings, evidence/risk/optimization/verification, pin source bằng hash và trích đoạn.
- [Loop analysis](game-loop-energy-analysis.md), [strategy](optimization-strategy.md), [mode design](energy-mode-design.md), [thermal policy](thermal-protection-policy.md).
- [macOS guide](macos-profiling-guide.md), [iOS guide](ios-profiling-guide.md), [protocol](benchmark-protocol.md), [budget](energy-budget.md).
- [Synthetic report](synthetic-benchmark-report.md), [ADR Proposed](proposed-adr.md), cùng [toolkit và commands](../../../poc/apple/energy/README.md).

## Trả lời tám câu hỏi kết luận

1. **Nguồn tiêu hao tiềm năng lớn nhất:** raster liên tục dù NoUi, polling sender 10 ms và evaluation/exception loops; tiếp theo allocation/payload, thread/resource churn, synchronous RMS writes và logging. Đây là ưu tiên đo từ static evidence, chưa phải ranking energy đã profile.
2. **Có thể loại gì khi headless:** cửa sổ/presentation, UI refresh không có người xem, diagnostics/log dư; raster/audio chỉ bỏ khi owner chứng minh không có side effect/callback phụ thuộc. Giữ simulation, transport, protocol deadlines và durability. Headless hiện hữu vẫn render offscreen.
3. **Event-driven có cải thiện thực tế không:** synthetic idle-gap cho thấy ít poll rỗng/CPU hơn busy spin. NSO chưa có candidate replay/controlled comparison nên chưa kết luận; sender queue là ứng viên rõ nhất. Saturated workload có thể giảm ít lợi ích hơn.
4. **Tối ưu nào ảnh hưởng correctness:** giảm tick, bỏ paint/audio callback, batching send/RMS, cache eviction thiếu ownership, đổi scheduling/order/threading, suspend catch-up và backpressure drop critical event. Phải có fixture/replay/crash gate.
5. **Ưu tiên:** instrumentation/baseline → queue wait/error/resource cleanup → observer/log/UI coalescing → no-raster có gate → allocation/cache/I/O → event hóa logic và native comparison.
6. **So JVM/native:** cùng semantic kernel/input/checksum, device ARM64/OS, arrival schedule/latency, release flags; tách cold/warm/idle/recovery, tính mọi process/helper và native memory. Campaign iOS riêng trên thiết bị thật; không dùng Mac-vs-iPhone để suy overhead ngôn ngữ.
7. **Định lượng được gì:** có raw CPU/wall/latency/RSS/heap/GC/context-switch và package/interrupt counters của synthetic, 18 lượt v2 đúng cùng 48 jobs. Chưa định lượng giảm tài nguyên NSO; chưa có timer-wakeup hoặc Energy Impact/power/battery hợp lệ. Không công bố % tiết kiệm điện.
8. **Bảo vệ khi nóng:** đọc ProcessInfo notifications, fair hoãn optional, serious hạn chế optional và chuẩn bị quiesce, critical latch safe stop/checkpoint bounded; recovery cần hysteresis và revalidation. Missing sensor không được coi là nominal. iOS tôn trọng suspension, không dùng timer để giữ sống.

## Evidence và validation

18/18 smoke v2 PASS, cùng useful checksum; 5 tests PASS. Thermal probe build/run; reference iOS APIs typecheck bằng macOS SDK, chưa kiểm chứng iOS binary/device. Preflight ghi ps/sysctl hạn chế, xctrace unavailable ở active developer directory; không sudo/privileged sampling. Initial smoke được giữ cùng ghi chú sửa unit libproc trong report; dùng v2.

Generic collector self-test đọc được 4 mẫu process. Attach bằng jcmd vào child synthetic thất bại ở handshake, đã lưu lỗi và trả nonzero; không có JFR attach recording để phân tích. Startup JFR self-test riêng thành công, `jfr summary` exit 0; có config/raw invocation/recording/summary trong toolkit, không dùng diagnostic run này để so năng lượng. JFR config tắt environment values/system properties và process command lines không liên quan.

Chưa chạy game, network fixture, full NSO baseline, Instruments/JFR attach vào runtime owner, energy/thermal soak hoặc physical iPhone measurement. Những việc đó là follow-up measurement có điều kiện, không làm thay đổi trạng thái hoàn thành của bộ audit/toolkit độc lập.

## Hợp đồng cần owner macOS/iOS xác nhận trước tích hợp

| Owner | Nội dung cần kiểm chứng | Artifact/gate đề nghị |
|---|---|---|
| macOS headless | Phần paint có state mutation/callback/lazy load nào; sender enqueue/handshake và stop ownership | Offline replay/hash/bytecode pin, callback order, queue overflow/cancel fixture |
| macOS lifecycle | Quiesce/checkpoint durability và safe stop khi timeout; helper PID accounting | Acknowledged sequence/hash, recovery test và resource plateau |
| iOS portability | Background safe point, checkpoint/resume/resync, audio/render capabilities | Device test, OS lifecycle trace, signposts với useful count |
| Người đo | Quiet host, physical-device/charging/display/network/ambient manifest, tool permissions và baseline | Controlled raw campaign theo protocol; giữ missing fields explicit |

Không tự giao việc hay gửi message qua Slack/email/Jira. Tài liệu này là handoff để người dùng/owner review. Không chốt target số trước baseline.
