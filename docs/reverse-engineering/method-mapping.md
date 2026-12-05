# Method Mapping Registry

## Mục đích và scope
Những method quyết định lifecycle/headless/integration của bản PC. Descriptor là phần bắt buộc khi overload do obfuscation. Source path dưới `legacy/NST_PC_V1`.

| Original class / method | Semantic đề xuất | Input → output | Evidence | Confidence / hạn chế |
|---|---|---|---|---|
| nso.GameMidlet.<init>() | initializeGame | none → object + threads | game/nso/GameMidlet.java:21-29; javap game.jar | VERIFIED, side effects sâu chưa đầy đủ |
| nso.GameMidlet.startApp() | activateGame | none → void | game/nso/GameMidlet.java:37-44; javap | VERIFIED |
| nso.GameMidlet.destroyApp(boolean) | lifecycleDestroyNoop | boolean → void | game/nso/GameMidlet.java:31-32; javap | VERIFIED rỗng |
| a.c() | startLoopThread | none → void | game/a.java:1582-1587 | VERIFIED |
| a.run() | updateRenderLoop | none → void | game/a.java:883-1008 | VERIFIED |
| cj.paint(Graphics) | delegatePaint | Graphics → void | game/cj.java:72-77 | VERIFIED |
| bD.G(String) | prepareConnect | endpoint string → void | game/bD.case.java:106-117 | VERIFIED tạo thread; chưa kết luận start tại method này |
| bD.cV() private | cleanupConnection | none → void | game/bD.case.java:129-194 | VERIFIED close+interrupt, không join |
| bw.run() | openConnection | captured endpoint → void | game/bw.java:69-98 | VERIFIED mạng, không chạy |
| bG.a(String,byte[]) | writeRmsBytes | key+bytes → void | game/bG.case.java:88-103 | VERIFIED |
| bG.a(String):byte[] | readRmsBytes | key → bytes | game/bG.case.java:202-220 | VERIFIED |
| bH.p(by) | unassignedHandler | message → void | game/bH.case.java:662-664 | UNKNOWN body không decompile |
| Headless.main(String[]) | bootstrapNoUi | args → void | microemu/org/microemu/app/Headless.java:17-39; javap MICRO_NST.jar | VERIFIED memory RMS default |
| NoUiDisplayComponent.repaintRequest(int,int,int,int) | rasterPaintWithoutWindow | rectangle → void | microemu/org/microemu/app/ui/noui/NoUiDisplayComponent.java:34-55 | VERIFIED, vẫn render |

## Analysis / trade-offs / recommendations
Không gọi `bD.G` hoặc MIDlet startup để thử vô hại: constructor/callee có thể kích hoạt I/O. Adapter phải cung cấp API semantic ở ngoài, reflection tập trung một nơi và kiểm tra descriptor trước thao tác. Chưa xác nhận thread safety hoặc hành vi network timeout bằng thực nghiệm; test contract offline là gate tiếp theo. Signature source decompiled lỗi phải đối chiếu javap trước khi implement.



## Bổ sung từ PoC Phase 2 (runtime macOS, 01/12/2026)
| Original class / method | Semantic đề xuất | Input → output | Evidence | Confidence / hạn chế |
|---|---|---|---|---|
| nso.GameMidlet.pauseApp() | lifecyclePauseNoop | none → void | runtime: frame 39/39 trước/sau 1,5 s | VERIFIED runtime |
| nso.GameMidlet.destroyApp(boolean) | lifecycleDestroyNoop | boolean → void | runtime: thread game sống sau 9 s, kẹt `EventDispatcher.serviceRepaints` | VERIFIED runtime |
| bv.s() | fetchRemoteConfig | none → String/null | game/bv.java:236-300; audit `jdk-proxyselector http` + `dns` | VERIFIED attempt; URL mã hoá, không giải mã |
| bv.cK() | loadRemoteConfigAndApply | none → void | game/bv.java:163-174; gọi từ bT.case.java:73 | HIGH |
| org.microemu.app.Headless.main(String[]) | headlessBootstrap | args → void (trả về sau initMIDlet) | runtime: trả về 0,2–3 s sau khi gọi | VERIFIED runtime |
| org.microemu.app.Common.initParams(List,…) | parseEmulatorArgs | `--rms` sau ghi đè trước | Common.java:740-748; runtime FileRecordStoreManager | VERIFIED runtime |
| org.microemu.app.util.FileRecordStoreManager.a(FileRecordStoreManager,File,RecordStoreImpl) | writeStoreFile | truncate+write, no fsync | FileRecordStoreManager.java:237-253 | VERIFIED |
| org.microemu.util.RecordStoreImpl.<init>(RecordStoreManager,DataInputStream) | readStoreFile | `read()` không readFully | RecordStoreImpl.java:40-56 | VERIFIED |
| org.microemu.microedition.ImplFactory.registerGCF(String,Object) | registerConnector | scheme → delegate | javap; PoC NetAudit | VERIFIED runtime |

## Giới hạn và câu hỏi mở
Đây là khảo sát tĩnh, không khởi tạo game, không kết nối server. VERIFIED nghĩa là hành vi nhìn thấy trong source hoặc bytecode; không đồng nghĩa đã chạy thành công. Các class obfuscated phải định danh kèm phiên bản; source `.case.java` không thể dùng như Java source chuẩn trực tiếp. Chưa kiểm chứng toàn bộ đường đi, race condition hoặc semantics của mọi field.

## Tài liệu liên quan
[Headless feasibility](../architecture/headless-feasibility.md), [Class mapping](class-mapping.md), [Method mapping](method-mapping.md), [Game architecture](game-architecture.md).

## Mapping xuyên phiên bản có giới hạn

| Role | APK | PC | X1 | Evidence / confidence |
|---|---|---|---|---|
| MIDlet startup | GameMidlet.startApp | như APK | GameMidlet.startApp | Mỗi `game/nso/GameMidlet.java:37-44`; VERIFIED calls, không toàn behavior |
| Canvas activation | Display.setCurrent(cj.a) | như APK | Display.setCurrent(ci.a) | Mỗi GameMidlet.java:44; VERIFIED |
| Start Runnable | a.c() | a.c() | a.c() | MIDlet.java:26; X1 a.java:279; PC a.java:1582; HIGH role equivalence |
| Startup hooks | cr.io(),cr.ip(),B.aL() | như APK | cq.in(),cq.io(),B.aN() | MIDlet.java:38-43; VERIFIED call targets, semantic chưa đầy đủ |
| Session-handler registration | bD.a().a(bH.a()) | như APK | bC.a().a(bG.a()) | MIDlet.java:24; VERIFIED registration call, HIGH session role |
| Destroy/pause no-op | empty | empty + bytecode confirmed | empty | MIDlet.java:31-35; VERIFIED source, PC binary |

Không suy ra mọi overload cùng tên tương đương. Full variant root: `legacy/NST_APK_V1`, `legacy/NST_PC_V1`, `legacy/NST_X1`. Binary APK/X1 chưa được kiểm tra bằng javap trong nhóm audit này.

## Bổ sung bridge offline 05/12/2026

Cùng PC pin hash trong [class mapping](class-mapping.md). Worker dispatch JSON qua MIDP event queue; có timeout, không kích hoạt auto hay login.

| Method PC | Hợp đồng | Evidence / confidence |
|---|---|---|
| `B.aQ()V` | Ghi RMS `autoBuffCfg`: boolean enabled, byte target, UTF name, boolean buff, boolean revive | `B.case.java` DataOutputStream; VERIFIED offline apply/readback, chỉ enabled=false |
| `aM.f()LaM;` | Lấy character singleton để snapshot | VERIFIED gọi offline; dữ liệu live chưa kiểm tra |
| `B.K()Z` | Đọc tình trạng buff mode | HIGH source; chưa quan sát watchdog live |
| `nso.GameMidlet.a()V` | Ghi 5 mảng server vào NJlink | VERIFIED offline sau thay danh sách 14 server |
| `bD.a()LbD;` | Session singleton, đọc socket `a:SocketConnection` và stream `c:DataInputStream` | VERIFIED source; snapshot offline yêu cầu socket+stream trước khi coi inGame |
| `d.F()V` | Auto buff consumer, type2 trừ ID 67–72; revive type4 | HIGH static; legacy giữ nguyên blacklist, adapter scheduler mới dùng bK bên ngoài d.F |

Worker thêm `applyConfig`, `setServers`, `snapshot`, `frame`, `key` dạng JSON line. `applyConfig` trả `configurationOnly=true, activated=false`, không đồng nghĩa automation chạy được. Test [bridge](../../poc/farm/tests/BridgeTests.java) giữ deny-all và dùng canary chứng minh network vẫn chặn. Chi tiết [README triển khai](../../poc/farm/README.md).

## ALL_BUFF + login/activate — kiểm tra packet offline (05/12/2026)

[PacketMappingTests](../../poc/farm/tests/PacketMappingTests.java) load **binary PC đã pin**, tạo world/learned skill/socket bộ nhớ giả trong OS deny-all. VERIFIED dưới đây xác nhận descriptor + packet được enqueue hoặc mode chuyển trong fixture; **không phải login/hiệu ứng server thật**.

| Method PC / descriptor | Hợp đồng và evidence mới | Confidence |
|---|---|---|
| `bK.b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V` | Gọi cZ (client info), enqueue login gồm UTF username/password/version 2.5.1; `bK.case.java:363-388` | VERIFIED packet fixture; không lưu bW.o/RMS pass |
| `bK.J(Ljava/lang/String;)V` | Chọn nhân vật bằng tên, khác hoàn toàn J(int); `bK.case.java:2970-2988`, `bV.case.java:214-215` | VERIFIED payload fixture |
| `bB.t(I)I`, `bB.cQ()V`, `bB.cR()V` | Watermark char-list (t(0)) / map (t(1)); cQ/cR tăng signal | VERIFIED descriptor/source; state machine fixture chờ signal mới |
| `bD.G(Ljava/lang/String;)V` | Khởi tạo thread bw; bF.cW gọi d.start; connect không cần polling blocking trên MIDP queue | VERIFIED source; delivery vẫn deny-all |
| `bK.G(I)V`, `bK.dp()V` | Select command 41 (ID short) + buff command 74; `bK.case.java:2928,2422` | VERIFIED packet pairs ID 10,67,72 |
| `bK.X(I)V` | Gửi command hồi sinh với character ID; `bK.case.java:963` | VERIFIED target ID trong packet khi target chết + thuộc party |
| `B.e(II)Z` + `B.J()V` (instance) | Chọn Tàn sát all tại map hiện tại, start task executor B; mode `w` | VERIFIED activate/deactivate fixture |
| `B.aW()V` | Auto party INVITE/REQUEST qua B.i/g, interval 5 s; chỉ gọi khi đã IN_GAME | HIGH source; chưa xác nhận ghép party trên server |
| `bv.s()Ljava/lang/String;` | Guard agent pin hash, thay Code trong bộ nhớ thành aconst_null/areturn | VERIFIED real class load; gọi s không phát sinh HTTP/DNS attempt |

Adapter mới [LoginController](../../poc/farm/src/nso/farm/LoginController.java), [LegacyGamePort](../../poc/farm/src/nso/farm/LegacyGamePort.java), [SkillScheduler](../../poc/farm/src/nso/farm/SkillScheduler.java) thực thi riêng ALL_BUFF, không gọi d.F nên không kế thừa blacklist 67–72. Worker chỉ cho login/activate khi có capability nội bộ và fetch guard; daemon offline vẫn chặn trước start tại gate P5; mode P5 yêu cầu policy đã duyệt còn hạn, khớp slot/catalog (profile hash chỉ audit với policy bỏ duyệt lặp) và chỉ shared/direct. Đường relay/sandbox đã kiểm loopback; sau quyết định P5 đã login/select đúng nhân vật Bisento, activate grinder và tới map14 theo yêu cầu. Hiệu ứng scheduler buff vẫn chưa nghiệm thu live. Kết quả: [mapping](../../poc/farm/results/mapping-last-run.txt), [packet](../../poc/farm/results/packets-last-run.txt), [UDS bridge](../../poc/farm/results/bridge-last-run.txt).

### Bổ sung P5 live / frame (05/12/2026)

`B.e(-1,targetMap)` giữ map đích trong `c.F:I` của task `w`; fixture xác nhận map14 và live đã tới map14. `targetMap` trong policy được truyền khi tạo worker, giữ qua reconnect, không gia hạn cửa sổ. Ảnh capture dùng `FramePixels.copy`→`MutableImage.getRGB` mới mỗi lần; không dùng `J2SEMutableImage.getData` vì PixelGrabber tái dùng giữ pixel đầu. Regression repaint hai màu xác minh frame mới và capture độc lập. Không sửa binary MicroEmulator.

### Chuẩn bị bám theo trong map/khu (05/12/2026)

`ab(I)`→`cF.r(I)Z` dùng chuyển map bình thường; `aa(I)`→`bK.m(II)V` đổi khu qua NPC/vật phẩm theo logic client; `aM.h(II)Z` chuẩn hóa điểm đến rồi gọi g, phát các packet di chuyển từng đoạn. Binding descriptor/same-destination được kiểm; chưa nghiệm thu toàn bộ điều hướng live. B.e(String) nhánh “bux” gọi d tại map/khu hiện tại; d.F tiếp cận target rồi G/dp và trở lại. Không có bằng chứng từ nhãn này về buff xuyên khu.

FollowController chỉ chuẩn bị ở build riêng, target phải hiện diện và đúng map/khu; không dùng bg.i stale làm bằng chứng vị trí ở khu khác. `followZoneRequests` là số yêu cầu, `followMoves` là số lần client nhận di chuyển, không phải ack server. SkillScheduler giữ kiểm range/cooldown/MP sau di chuyển.
