# Open questions và blockers

## Câu hỏi mới sau PoC Phase 2 (01/12/2026)
| ID | Unknown | Cách resolve |
|---|---|---|
| Q-P2-1 | MicroEmulator (classloader instrument bytecode runtime) có chạy dưới AOT (GraalVM Native Image / iOS) không? | Spike B21 trên macOS |
| Q-P2-2 | Thay AWT/Java2D bằng gì trên iOS? | Sau B21; adapter `DisplayComponent`/`DeviceDisplay` |
| Q-P2-3 | Payload/đích của HTTP fetch khởi động (`bv.s`) và ảnh hưởng khi không có nó | Chỉ khi có quyền truy cập test endpoint |
| Q-P2-4 | Gameplay sau màn hình đầu có ghi RMS thường xuyên không (rủi ro non-atomic) | Khi có môi trường test được phép |
| Q-P2-5 | Trên iOS (một process), restart runtime thế nào khi in-JVM restart rò rỉ thread? | Thiết kế lifecycle iOS riêng |


Không cần trả lời tất cả trước khi review docs; chỉ gate có dependency thực sự mới chặn milestone. Không dùng Unknown để điền giả định thành sự thật.

| ID | Unknown / thông tin cần có | Gate / cách resolve | Hiện trạng |
|---|---|---|---|
| Q01 | Original buildable source/upstream/provenance/license của mod/JAR | B17 trước redistribution/release; operator cung cấp nguồn nếu có | UNKNOWN |
| Q02 | Actual game có init offline mà không attempt egress không? | B03 sau approval, OS deny + DNS/connect audit đủ coverage | NOT RUN |
| Q03 | Headless native Windows/JNA/Toolkit/fonts/audio reachability trên Mac/Linux | B03 platform probes trong sandbox | UNKNOWN |
| Q04 | Legacy threads/resources đóng sạch nếu không System.exit? | B03 cleanup observation trước exit,100cycles | UNKNOWN; destroy no-op verified |
| Q05 | Persistent RMS provider/bootstrap override nào đúng? | B04 bytecode/config + synthetic roundtrip | UNKNOWN; current memory verified |
| Q06 | Safe owner thread và coherent domain snapshot? | B05 mapping/adapter contract, epochs/freshness | UNKNOWN |
| Q07 | NPC/quest/skills/items/equipment authoritative fields/ack? | B05 theo feature cần thiết; không chặn minimal lifecycle PoC | Partial/UNKNOWN |
| Q08 | Endpoint/môi trường/test behaviors nào được cấp phép? | Chỉ trước authorized-server testing; offline fake không cần | Chưa cung cấp, không connect |
| Q09 | Needs Windows ngay giai đoạn đầu hay chỉ Mac/Linux? | Chốt transport packaging M6; UDS candidate, HTTP fallback | OPEN preference |
| Q10 | Cần giữ script press/wait compatibility tới mức nào? | B08 trước thay CLI behavior; giữ parser cases hiện có | OPEN |
| Q11 | Allowed auto-resume sau reboot/maintenance và task uncertainty? | Approve lifecycle/recovery policy trước M5/6 | Proposed; no auto live action hiện tại |
| Q12 | Workload/max workers/host budget thật? | B16 benchmark; không điền capacity trước đo | UNKNOWN |
| Q13 | Notification provider/channel và quyền gửi? | Optional M9, explicit configuration/authorization | Chưa cấu hình/không gửi |
| Q14 | Exact dependency versions/SBOM/dynamic resource completeness | B02/B17 inventory follow-up và runtime class/resource probes | Partial |

Câu hỏi quyết định hiện tại: review candidate B→E và scope B01/P1–P3; chưa cần credentials hoặc chọn VPS. Xem [next actions](next-actions.md), [PoC](../roadmap/proof-of-concept.md), [risk register](../discovery/risk-register.md).
