# Risk register

## Phạm vi
Risk dựa trên evidence tĩnh hoặc khoảng trống runtime, không là xác suất định lượng. P0=gate trước PoC có side effect, P1=gate trước reliable worker, P2=gate trước vận hành/mở rộng. Owner hiện là developer; “đóng” chỉ khi có test/evidence, không vì đã viết thiết kế.

| ID | Mức / trạng thái | Rủi ro / evidence | Mitigation / gate | Câu hỏi còn mở |
|---|---|---|---|---|
| K01 | P0 **MITIGATED (macOS)** | Bootstrap có I/O mạng: runtime xác nhận HTTP fetch + DNS lúc khởi động (`bv.s`) | Sandbox deny + JVM audit + canary (ADR-011); attempt bị chặn, game tiếp tục offline | Đích/ý nghĩa payload cấu hình? |
| K02 | P0 OPEN | Quyền game/mod/binary UNKNOWN, packaged notices không cấp license game | Xác minh provenance/rights trước redistribute/deploy | Canonical upstream ở đâu? |
| K03 | P1 **CLOSED (macOS)** | Headless RMS memory :20-21 | `--rms file` ghi đè + `user.home` riêng; restart roundtrip PASS | Atomic write (xem K17) |
| K04 | P1 **VERIFIED runtime** | destroyApp/pauseApp rỗng; runtime: thread game sống sau destroyApp + 9 s | Process isolation + controlled termination; 100/100 cycles PASS | Không thể dừng trong JVM — chấp nhận |
| K05 | P1 **MITIGATED** | CLI timeout không bao Headless.main | Launcher deadline bao trọn bootstrap; hang test PASS | — |
| K06 | P1 **VERIFIED runtime** | Static MIDlet/Canvas/transport; reinit cùng JVM rò rỉ thread | One-process-per-runtime; overhead đo trong benchmark | iOS không spawn process |
| K07 | P1 VERIFIED artifact | Decompiled syntax invalid; bH method holes | Binary descriptors source of truth; no full rebuild first | Có original build source? |
| K08 | P1 **CLOSED (macOS)** | Headless vẫn raster; native Windows không được nạp ở headless | True headless PASS, 0 window, 0 lỗi native | AWT không có trên iOS (K19) |
| K09 | P1 OPEN | Game ready/state coherence chưa có port | Snapshot epoch/freshness contract; fail closed | Safe owner thread/ack? |
| K10 | P1 OPEN | Lost ack có thể tạo duplicate side effect | UNCERTAIN + authoritative reconciliation | Action nào idempotent? |
| K11 | P1 VERIFIED logging | CLI key trace :240-241 có thể lộ credential input | Disable sensitive traces trong implementation; canary tests | Các legacy print sinks khác? |
| K12 | P1 OPEN | Recovery orphan/duplicate worker sau daemon crash | Single lock+generation+start token; crash tests | Adopt hay stop policy? |
| K13 | P2 **PARTIAL** | CPU/RSS/FD/thread đã đo (100 cycles, soak 30 phút, 3 process) | Soak 24/72/168 h còn NOT RUN | Workload gameplay? |
| K14 | P2 OPEN | Event/log/DB growth và disk full | Bounded queues/quota/retention; fail storage safe | Disk budget host? |
| K15 | P2 OPEN | Adapter obfuscation đổi theo version | Hash-gated registry/contract fixtures | Version upgrade cadence? |
| K16 | P2 OPEN | Không Git history/build lock/test suite hiện có | Add version control/reproducible build sau approval | Repo upstream/private remote? |

| K17 | P1 OPEN | RMS legacy ghi truncate-then-write, không fsync/rename; đọc bằng read(); file hỏng → NPE | Preflight/quarantine/backup khi stopped; custom RecordStoreManager nếu cần | Tần suất ghi khi gameplay? |
| K18 | P1 OPEN | Game thử egress lúc khởi động ngoài GCF; audit không phủ NIO literal-IP | OS deny luôn bật; canary mỗi start | Khi có test server: allowlist |
| K19 | P0 OPEN (hướng iOS) | iOS: không JIT/AWT/subprocess; MicroEmulator instrument bytecode lúc runtime | Spike GraalVM Native Image trên macOS trước | Có khả thi AOT không? |
| K20 | P2 OPEN | `sandbox-exec` deprecated bởi Apple | Theo dõi; thay thế bằng App Sandbox khi đóng gói | Thời điểm Apple gỡ? |

Cập nhật 01/12/2026 theo [PoC Phase 2](../poc/final-poc-report.md).

## Giới hạn và liên quan
Không đo occurrence/MTBF hoặc runtime leak. [FMEA](../reliability/failure-mode-analysis.md) chi tiết detection/recovery; [open questions](../progress/open-questions.md) nhóm unknown theo gate; [technical debt](../roadmap/technical-debt.md) gắn task cụ thể.
