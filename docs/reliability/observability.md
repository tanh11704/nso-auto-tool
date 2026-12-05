# Logs, metrics và notification — Proposed

## Hiện trạng và mục tiêu
CLI dùng stdout/stderr và key trace (`NsoCli.java:240-241`); mod dùng prints/printStackTrace, emulator Logger. Chưa có correlation, rotation, alerting hay measured service SLO. Không đưa raw key/script/network payload vào operational logs.

## Event/log contract
JSON lines hoặc structured records: timestampUTC, level, component, workerId, generation, runtimeEpoch, taskId/requestId tùy event, eventCode, safeMessage, duration. Log transition/failed guard/retry decision, không log mọi tick. Diagnostics và protocol phải tách kênh; redact trước sink, không chỉ khi render CLI. Rotation theo size/time, retention/quota; mỗi stream có dropped counter. Worker errors không nhét exception/config nguyên bản vào IPC.

| Metric | Nguồn / ý nghĩa | Guardrail |
|---|---|---|
| process_cpu_seconds / RSS | OS per PID + start token | Không dùng PID reused lẫn series |
| heap/nonheap/GC pauses/count | JMX/JFR phù hợp worker JDK | Không remote JMX public |
| threads/FD | JVM + OS | So baseline, không threshold universal |
| network_rx/tx | Process adapter/OS available | Không lưu destination secret/payload |
| event_queue_depth/drops | Bounded queue | Snapshot invalid khi drop critical |
| task_latency/outcomes | Engine monotonic durations | Label plugin/type; taskId không metric label cardinality cao |
| startup/recovery_seconds | Supervisor handshake/baseline | Tách accepted, ready, synchronized |
| heartbeat_age/progress_age | Local receive monotonic clock | Idle-specific semantics |
| disk_free/WAL/log_bytes | Filesystem/storage | Disk floor gate trước mutation |
| restart_count/budget_remaining | Persisted recovery history | Alert budget exhaustion |
| state freshness/memory slope | Snapshot epoch + benchmark aggregation | Không từ snapshot UNKNOWN thành0 |

## Tooling theo giai đoạn
M2: structured logs, OS/JVM snapshots và CSV/JSON metrics. M5: SLF4J + backend/rotation phù hợp, alert dedup qua sink stub. M9: Micrometer/Prometheus/Grafana khi cần scrape/history/dashboard; không bắt runtime phụ thuộc metrics server sống. Unix/local metric endpoint nếu có phải access-restricted.

Notification mặc định chỉ local event; provider email/chat phải được operator cấu hình và cho phép riêng. Không gửi thông báo trong nghiên cứu. Dedup key(worker,error,generation), cooldown15phút đề xuất, gửi recovery-summary sau healthy window; không storm. Payload không credentials/character sensitive state.

## SLO đề xuất, chưa được chứng nhận
Không mất desired config đã commit; zero duplicate active generation trong fault suite; no side effect từ stale/unknown snapshot. Readiness/recovery latency SLO chỉ chốt sau baseline; liveness không chứng minh task success. Xem [performance](performance-benchmark.md), [FMEA](failure-mode-analysis.md), [security](../deployment/security.md).
