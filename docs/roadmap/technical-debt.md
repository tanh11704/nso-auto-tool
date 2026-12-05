# Technical debt và kế hoạch xử lý

| Debt / evidence | Loại | Hướng xử lý | Task / priority |
|---|---|---|---|
| NsoCli main System.exit :47 | REFACTOR sau approval | Tách process entry khỏi lifecycle result; vẫn worker containment | B03/P1 |
| Headless.main startup không deadline :75 | ADAPT | Parent deadline bao toàn startup | B01/P0 |
| RMS forced memory Headless:20-21 | ADAPT / INVESTIGATE | Provider bền riêng per worker, roundtrip test | B04/P1 |
| Empty MIDlet destroy/pause :31-35 | INVESTIGATE | Cleanup thread/resource proof; process stop fallback | B03/P1 |
| CLI key trace :240 | REFACTOR | No sensitive key traces, redacted events | B07/P1 |
| Large scripts/unbounded long waits | REFACTOR | Size/duration bounds và cancellation contract | B08/P2 |
| Decompiled .Class, descriptor collisions | INVESTIGATE | Binary-first mapping, tránh rebuild toàn source | B02/P1 |
| Handler bH.p(by) body unavailable | INVESTIGATE | javap+tham-khao call graph, verified inbound ack mappings | B05/P1 |
| Static mutable game/global bridge | ADAPT | Process/session, isolate RMS/workdirs | B10/P1 |
| No daemon/desired state/store | NEW | Control plane đơn giản sau worker proof | B11–B14/P1 |
| No resource/perf baselines | NEW | Baseline + soak raw metrics, admission limits | B16/P1 |
| No license/provenance manifest toàn bộ | INVESTIGATE | SBOM + quyền distribution trước release | B17/P0 release |
| Không Git metadata tại workspace root | INVESTIGATE | Chốt repository/versioning với operator khi implementation | B20/P2 |

Không có component REMOVE/REPLACE bắt buộc được chứng minh cần xóa trong giai đoạn nghiên cứu. Giữ source original read-only. Candidate REPLACE: production entry `System.exit`-driven script ownership bằng worker/daemon contract; không thay runtime core khi chưa PoC. Xem [CLI component classification](../discovery/nso-cli-audit.md), [risk register](../discovery/risk-register.md).
