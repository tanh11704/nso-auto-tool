# Class Mapping Registry

## Phạm vi và quy ước
Khóa registry = variant + binary/source + original name, không chỉ tên obfuscated. VERIFIED xác nhận responsibility hẹp từ lời gọi trực tiếp; HIGH semantic tổng hợp; UNKNOWN chưa đủ bằng chứng. Tên đề xuất chỉ dùng tài liệu. Chưa chứng minh tương đương Android/X1 nếu không có đối chiếu riêng.

| Variant / original | Semantic name đề xuất | Responsibility | Related | Evidence (PC root `legacy/NST_PC_V1/`) | Confidence |
|---|---|---|---|---|---|
| PC `nso.GameMidlet` | GameMidlet | MIDlet lifecycle | a,cj,bD,bH | game/nso/GameMidlet.java:9-44; javap game.jar | VERIFIED |
| PC `cj` | CanvasBridge | Canvas/input/paint delegation | bY | game/cj.java:4,72-77,96-164 | VERIFIED |
| PC `a` | GameLoopCoordinator | Runnable update + repaint | cq,cj | game/a.java:5,883-1008 | VERIFIED |
| PC `cq` | ScreenBase | UI screen rendering/commands | bZ,bP | game/cq.java:16-53 | HIGH |
| PC `bP` | GameScreenState | Large mutable game screen/state | cq,bH,aM | game/bP.case.java:7-50; game/bH.case.java:671-690 | HIGH |
| PC `bD` | ConnectionSession | Singleton socket/stream lifecycle | bw,bC,bH | game/bD.case.java:4-43,106-194 | VERIFIED |
| PC `bw` | ConnectionInitializer | Open Connector and streams | bD,bz,bx | game/bw.java:69-98 | VERIFIED |
| PC `bH` | BinaryMessageHandler | Decode and update models | by,bP | game/bH.case.java:632-690 | HIGH |
| PC `bG` | RmsStorage | RecordStore wrapper | RecordStore | game/bG.case.java:88-103,202-220 | VERIFIED |
| PC `B` | ModTaskCoordinator | Dispatch active task, manage thread | c,aM,bP | game/B.case.java:1684-1955,4525 | HIGH |
| PC `aM` | CharacterCandidate | Runtime entity singleton | B,cq | game/B.case.java:1699-1717; game/cq.java:52 | MEDIUM |
| PC microemu `J` | HeadlessContext | NoUi display/input/font providers | Headless | microemu/J.case.java:14-40 | VERIFIED |
| PC `org.microemu.app.Headless` | HeadlessBootstrap | Init device/MIDlet; memory RMS | Common | microemu/org/microemu/app/Headless.java:17-39; javap MICRO_NST.jar | VERIFIED |
| APK `nso.GameMidlet` | GameMidlet | Lifecycle constructor/start/pause/destroy | cj,bD,bH | legacy/NST_APK_V1/game/nso/GameMidlet.java:21-44 | VERIFIED responsibility |
| APK `cj` / X1 `ci` | CanvasBridge | MIDlet constructor creates Canvas subclass | GameMidlet | APK game/nso/GameMidlet.java:23; X1 game/ci.java:4, nso/GameMidlet.java:23 | VERIFIED Canvas; HIGH equivalent role |
| APK `bD,bH` / X1 `bC,bG` | Connection + handler pair | MIDlet registers handler with session | GameMidlet | Each game/nso/GameMidlet.java:24; X1 bC.case.java:4-12, bG.case.java:1-7 | HIGH equivalent role, not behavior parity |
| APK `bX` / X1 `bW` | InitialScreenCandidate | Assigned to a.a at constructor end | a | Each game/nso/GameMidlet.java:27-28 | VERIFIED assignment, HIGH screen role |
| Other APK/X1 matching names | Unassigned | Không kế thừa registry PC tự động | Unknown | Chỉ nhóm trên đã có đối chiếu giới hạn | UNKNOWN |

## Analysis / recommendations
Trước khi dùng reflection, pin binary SHA-256 và member descriptor (`name + argument types + return type`, field type). JVM có thể chứa field cùng tên khác descriptor; Java source không diễn đạt được trực tiếp. Không tự đổi tên hàng loạt. Mở rộng registry theo call sites, inheritance, handler effects và bytecode từng method; không gán semantics chỉ theo vị trí alphabet.


## Giới hạn và câu hỏi mở
Đây là khảo sát tĩnh, không khởi tạo game, không kết nối server. VERIFIED nghĩa là hành vi nhìn thấy trong source hoặc bytecode; không đồng nghĩa đã chạy thành công. Các class obfuscated phải định danh kèm phiên bản; source `.case.java` không thể dùng như Java source chuẩn trực tiếp. Chưa kiểm chứng toàn bộ đường đi, race condition hoặc semantics của mọi field.


## Bổ sung từ PoC Phase 2 (runtime macOS, 01/12/2026)
| Variant / original | Semantic name đề xuất | Responsibility | Related | Evidence | Confidence |
|---|---|---|---|---|---|
| PC `bv` | RemoteConfigFetcher | HTTP fetch cấu hình lúc khởi động (`HttpURLConnection`, timeout ngắn), lỗi → null, parse `e(String)` | bT, a | game/bv.java:163-174,236-300; runtime audit caller `bv.s` trên `MIDletThread-0` | VERIFIED (hành vi attempt), payload UNKNOWN |
| PC `bG`, `J`, `K`, `L`, `M` | RmsSettingsStores | Đọc/ghi RecordStore (`vj<n>`, store cố định) | RecordStore | game/bG.case.java:95-241; J/K/L/M.case.java; runtime `rms-list` 6 store `vj*` | HIGH |
| MicroEmu `org.microemu.app.util.MIDletThread` | MidletThread | Thread do game tạo (rewrite `new Thread`); terminator chờ 5 s rồi `interrupt()` | Common | microemu/org/microemu/app/util/MIDletThread.java; runtime `MIDletThread-0@a.run` | VERIFIED |
| MicroEmu `bj` (default package, MICRO_NST.jar) | MidletThreadsTerminator | Thread dọn MIDlet threads sau contextDestroyed | MIDletThread | microemu/bj.java; runtime thread name | VERIFIED |
| MicroEmu `org.microemu.app.util.FileRecordStoreManager` | FileRms | RMS file `${user.home}/.microemulator/suite-<suite>/*.rs` | RecordStoreImpl, Config | source + runtime `rms-selftest` | VERIFIED |
| MicroEmu `org.microemu.app.ui.Message` | UiMessageBus | Lỗi nội bộ (vd. `Error starting MIDlet`) — không hiển thị ở headless trừ khi có listener | Common | javap; PoC `microemu.message` events | VERIFIED |

Cảnh báo: MICRO_NST.jar có class default-package trùng tên với game.jar (vd. `a`); không định danh class chỉ bằng tên ngắn — dùng classloader/jar.

## Tài liệu liên quan
[Headless feasibility](../architecture/headless-feasibility.md), [Class mapping](class-mapping.md), [Method mapping](method-mapping.md), [Game architecture](game-architecture.md).

Đối chiếu bổ sung: [cross-version](cross-version-comparison.md), [domain investigation](domain-investigation.md). Mọi đường APK/X1 viết tắt trong bảng nằm dưới `legacy/NST_APK_V1/` hoặc `legacy/NST_X1/`.

## Bổ sung auto farm / buff (05/12/2026, PC)

Chỉ áp dụng game.jar SHA-256 `aaf40eba6793fd1ad23c0acf81e73cd7b2fc5eca98ecc85b1a3677c06057d3de`; MicroEmu SHA-256 `400a19ae08919bba072ea8b0afb6dbbd7a32416c2f41d396adae44fa331867fd`. Adapter: [LegacyBridge](../../poc/farm/src/nso/farm/LegacyBridge.java), kiểm tra [BridgeTests](../../poc/farm/tests/BridgeTests.java).

| Member PC (descriptor) | Ý nghĩa / evidence | Confidence |
|---|---|---|
| `B.as:Z`, `B.at:Z`, `B.au:Z`, `B.aL:I`, `B.l:Ljava/lang/String;` | Bật cấu hình buff, chọn Buff/Hồi sinh, LEADER=0/BY_NAME=1, tên; `C.case.java:160-193` | VERIFIED source + offline write/readback (chỉ buff disabled) |
| `B.ae:Z`, `B.at:I`, `B.i:Ljava/lang/String;` | Auto nhóm, INVITE=0/REQUEST=1, tên leader; `D.case.java:139-177` | VERIFIED source + offline write/readback; chưa ghép nhóm live |
| `B.aF:I`, `B.aI:I` | KC đánh/nhặt; `n.java` menu và xử lý nhập, `c.java:945-950` | VERIFIED source + offline write/readback |
| `aM.bq:Z`, `aM.br:Z`, `aM.dn:I`, `aM.do:I` | Idle auto HP/MP + ngưỡng; `aM.case.java:1578,1648`, `B.case.java:2030-2035` | VERIFIED write/readback; **B.aY không kiểm bq/br**, chưa xác nhận checkbox tắt trong auto mode |
| `aM.s:Ljava/lang/String;`, `cz:I`, `cB:I`, `cx:I`, `cy:I`, `cw:I`, `de:I`, `ar:J` | Tên, HP/maxHP, MP/maxMP, level, yên, exp; UI `bP.case.java:13565-13588`, `B.case.java` xử lý `cy/clv` | HIGH static; chưa đối chiếu dữ liệu live |
| `cF.W:S`, `cF.Y:B` | Map/khu; không phải int dù source tự promote khi tính toán | VERIFIED descriptor + offline snapshot |
| `aM.y:Lcu;`, `bj.a:Lbt;`, `bt.B:B`, `bt.ao:I`, `bt.n:Ljava/lang/String;`, `bj.fi:I`, `bj.fk:I` | Skill đã học, template, ID/type/name, cooldown/MP; parser `bH.case.java:687-715`, consumer `d.java:165-215` | HIGH static; bảng skill thực chưa có (offline list rỗng) |
| `nso.GameMidlet.a:[Ljava/lang/String;`, `b:[Ljava/lang/String;`, `a:[S`, `a:[B`, `a:[I` | Tên/host/port/server index/thứ tự; `bv.java:179-217`, `GameMidlet.java:70-93` | VERIFIED offline replace/readback + RMS NJlink write |

`B.at` tồn tại đồng thời kiểu **boolean và int**. Tên field đơn lẻ không đủ; adapter duyệt member theo cả tên và kiểu. Không sửa tên trong binary.

`d.F()` lọc skill hỗ trợ type=2 và bỏ ID 67–72; hồi sinh dùng type=4. Vì vậy chưa đạt hợp đồng ALL_BUFF trong plan bằng cách bật legacy auto đơn thuần. Chưa xác minh semantics buff bản thân/đơn mục tiêu/toàn nhóm. Xem [giới hạn triển khai](../../poc/farm/README.md).

### Cập nhật ALL_BUFF / login adapter cùng ngày

- `aM.a:Lbe;` và `be.E:I` là class/job hiện tại; lọc class6 theo consumer d.F, không nhầm với các field `a` kiểu az/bd/cD khác. `bj.O:S` phân biệt learned instance; scheduler đọc aH/cm để giữ cooldown.
- `bP.R:Lcu;` là danh sách nhân vật hiện diện; `bP.L:Lcu;` là party, `bg.E:I` là ID thành viên. Target LEADER phải đối chiếu ID với nhân vật hiện diện; BY_NAME tìm exact name trong R.
- `bV.bh:[Ljava/lang/String;` danh sách tên nhân vật; `bV.hz:Ljava/lang/String;` tên đã chọn. Không chọn bằng ID/index phỏng đoán khi account có nhiều nhân vật.
- `bD.G:Lcu;` là outgoing packet queue (private), dùng **chỉ trong test** để kiểm byte payload. Production adapter gọi API bK, không tự ghi queue hay hardcode packet bytes.

Binary gốc vẫn giữ d.F với blacklist cũ; adapter mới dùng scheduler riêng cho toàn bộ learned type2/type4, gồm 67–72. [Packet test](../../poc/farm/tests/PacketMappingTests.java) xác minh mapping/packet và mode thực với model giả. Loại mục tiêu tự thân/nhóm và hiệu ứng thực vẫn cần nghiệm thu ở P5; không suy ra từ việc enqueue packet.
