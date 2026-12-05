# Domain investigation — bằng chứng và khoảng trống

## Mục đích / phạm vi
Theo dõi yêu cầu character/world/map/inventory/item/NPC/skill/quest/equipment mà không gán semantics cho field mã hóa thiếu bằng chứng. Đây là hàng đợi nghiên cứu, không phải schema game đã giải mã hoàn chỉnh. Evidence dưới `legacy/NST_PC_V1/game/` trừ khi chỉ rõ.

| Domain cần hiểu | Quan sát VERIFIED | Interpretation | Đọc tiếp / acceptance gate |
|---|---|---|---|
| Character | `aM.case.java:9574-9585` lazy singleton trả g; `cq.java:52` render hai field ck/cl từ f(); task `p.java:37` truyền f() | Character candidate MEDIUM; ck/cl chưa tự gọi HP/MP | Trace constructor, handler writes, UI labels/bytecode và test snapshot trước DTO |
| World | `bP.case.java:7-50` cq subclass nhiều static collections/images; `bH.case.java:671-725` populate arrays | GameScreen/world state aggregate HIGH; boundaries còn mixed UI | Map writer/reader từng collection, tách owned snapshot |
| Map | `p.java:11-15,40,73` lưu cF.W/Y, so sánh rồi gọi di chuyển | Pair identity/location HIGH, từng W/Y map/zone còn cần xác nhận | Trace cF declarations và packet writes; không đoán IDs |
| Item | `aT.case.java:6-40` chứa template aW, index eQ, Image, numeric metadata; `p.java:43-44` dùng aT[] | Item candidate MEDIUM dựa slot/type operations | Decode template metadata/aT methods; đối chiếu packet handler và UI names |
| Inventory | `aM.case.java:4,13,121,203,239` có aT arrays; `:4254-4273` di chuyển giữa b/d | Container b/d có slot exchange VERIFIED, bag/equipment naming còn INFERRED | Trace b/d initialization, swap event, capacity validation offline |
| Equipment | `aM.case.java:4263-4273` index d bằng var2.a.y rồi đổi về b | Equipment candidate MEDIUM, không xác nhận y enum | Trace aW.y type checks và UI slot labels; xây contract swap only sau xác nhận |
| NPC | Chưa có role mapping được xác nhận trong đoạn khảo sát | UNKNOWN, không chọn class chỉ theo tên | Ưu tiên map handler entity spawn/dialogue và renderer; require ID/name/position evidence |
| Skill | `bH.case.java:681-723` parse be→bt→bj→bk, có names và metadata; `be.java:1-4`, `bt.java:1-9` shape | Hierarchical model VERIFIED, gọi là skill tree hiện vẫn UNKNOWN | Trace bl.a call, combat/service consumer và decoded labels trước semantic name |
| Quest | Chưa có role mapping được xác nhận | UNKNOWN | Tìm task progress message + UI consumer; đối chiếu tham-khao bytecode; không coi automation c task là quest game |
| Configuration | `bG.case.java:88-103,202-220` RMS bytes; `GameMidlet.java:75-92` serialize server-like arrays tới NJlink | Storage/config serialization VERIFIED; semantic field arrays chưa đủ | Registry key names + retention + secrets review; không log values |

## Ưu tiên và rào chắn
P0 lifecycle/socket/snapshot minimal; P1 character/container/world identity; P2 skills/NPC/quest. Không cần giải mã mọi gameplay domain để chứng minh offline headless startup. Không được báo full reverse engineering hoàn tất khi các hàng UNKNOWN tồn tại. Handler `bH.p(by)` tại dòng 662-664 không decompile được: dùng bytecode có sẵn, chưa sửa source.

## Cross-version
APK/PC character reference `aM.f()` và X1 `aL.f()` là equivalent candidate từ [cross-version comparison](cross-version-comparison.md); chưa tự kế thừa fields hoặc numeric enum. Source aM extends aZ; X1 aL extends aY — tên khác cần descriptor-aware registry.

## Tài liệu liên quan
[Class registry](class-mapping.md), [Method registry](method-mapping.md), [Domain model đề xuất](../architecture/domain-model.md), [Open questions](../progress/open-questions.md).
