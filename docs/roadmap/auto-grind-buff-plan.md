# Plan — Treo đánh quái + Quạt buff + Menu quản lý ô treo

Ngày: 05/12/2026. Trạng thái: **In progress — P5 direct đang nghiệm thu live**, chưa đạt trọn gate. Nền tảng: macOS CLI/daemon (định hướng iOS), theo [final PoC report](../poc/final-poc-report.md).

## Tiến độ triển khai 05/12/2026

Mã/cách chạy và gate hiện tại: [poc/farm/README](../../poc/farm/README.md). **Đã có adapter ALL_BUFF/login/select/activate và auto nhóm/buff live. Người dùng chấp nhận kết quả chức năng, dừng test, yêu cầu sửa bám theo. Bản bám theo đã cập nhật; số đo gián đoạn và phần proxy/chưa thử vẫn giữ trong evidence.**

| Phase | Kết quả hiện tại | Phần còn thiếu |
|---|---|---|
| P0 | Descriptor skill đã học/class6/type2–4/MP/cooldown/range, login và chọn nhân vật theo tên; kiểm packet bằng PC binary thật | Đối chiếu skill/hiệu ứng thật ở P5; các tùy chọn khác ngoài scope vẫn chưa map |
| P1 | Configure/login/activate/deactivate, snapshot, 14 server + NJlink, PNG/key; guard agent block bv.s trước HTTP/DNS, không sửa JAR gốc | GCF + relay một đích đã kiểm loopback; P5 direct đã mở riêng theo quyết định, OS vẫn deny INET |
| P1b | 07/12: SOCKS5 nối vào GCF trong `--mode live` (policy `SOCKS5`, chỉ resolve host proxy, host game do proxy resolve, không có IP game/mật khẩu trong policy). Lỗi proxy được chốt thành `PROXY_DOWN`/`PROXY_AUTH_FAILED`, ô dừng hẳn, không fallback direct; kiểm bằng proxy/server giả loopback trong sandbox | Chưa thử proxy thật tới server game (lượt proxy của P5) |
| P2 | Profile/store/supervisor, Keychain read/write/delete, login pending không bị restart, lỗi terminal không retry, một JVM/ô | Đã đọc secret nội bộ và login live đúng nhân vật; còn acceptance ổn định 1h |
| P3 | HTTP/token/SSE, card/panel/tabs/frame; thêm chọn tên nhân vật và nút chuẩn bị hồ sơ P5 | Chưa kiểm trực quan bằng browser |
| P4 | Scheduler ALL_BUFF riêng không bỏ ID 67–72, tầm/cooldown/MP/target/dead-party revive; grinder activate vào legacy w; loại trừ hai mode. 07/12: đọc hiệu ứng thật `aM.A`/`an`/`bp` của từng ô mục tiêu, học cặp skill → hiệu ứng (xác nhận 2 lần, lưu theo server), lịch buff theo thời gian còn lại thật | Hiệu lực/đối tượng thật cần đối chiếu P5; nhân vật ngoài hệ thống vẫn dùng ước tính |
| P5 | Review/policy 0600; GCF → UDS → relay một đích, OS deny INET, expiry độc lập; đã kiểm loopback và boot worker. Người dùng xác nhận endpoint Bisento, credential đã lưu và tài khoản phụ ô 01 | Đã duyệt 05/12, login/select đúng nhân vật; tới map14 theo yêu cầu, có EXP tăng. Có dừng sửa map/frame nên chưa đủ 1h liên tục; buff/proxy còn mở |
| P6–P7 | 07/12: daemon tự ghi `metrics/slot-XX.jsonl` (RSS/thread/FD, kết nối lại, thời gian liên tục, tốc độ, hiệu ứng); soak offline worker thật `soak-offline.sh`; EXP/Yên/cấp mỗi giờ trên card; khôi phục sau restart chỉ hiển thị. Danh mục map/item/quái theo server từ cache RMS của client | Soak live 8–24 h; remap/đổi map hết boss/tự sát hết MP |

Kiểm tra bản adapter: **10/10** mapping, **9/9** packet fixture, **9/9** UDS bridge, **19/19** daemon/gate, **34/34** regression PoC; audit **4.226 file gốc không đổi**.

**Phát hiện:** Legacy `d.F()` bỏ ID 67–72; adapter dùng scheduler riêng qua bK.G/dp/X để đáp ứng ALL_BUFF đã học. Chọn nhân vật là `bK.J(String)`, không phải overload `J(int)`. `B.aY()` không kiểm cờ tắt HP/MP nên activate grinder từ chối cấu hình tắt hồi HP/MP. Test packet tạo world/socket giả; chưa phải acceptance trên game server.

## 1. Mục tiêu

1. Mỗi **ô treo** (slot 01, 02, …) là một tài khoản game chạy trong một worker headless riêng.
2. Ô có 2 vai trò chính:
   - **Đánh quái**: tự đánh quái thường / tinh anh / thủ lĩnh, tự ăn HP/MP/thức ăn, tự reconnect, remap, chuyển map, nhặt đồ theo bộ lọc.
   - **Quạt buff**: nhân vật phái Quạt đi theo trưởng nhóm, tự buff cho nhóm, tự hồi MP, không tham gia Tàn sát.
3. **Menu quản lý** (web local) giống layout ảnh tham chiếu: lưới card ô treo + panel cài đặt trượt bên phải có tab, nút Bắt đầu / Dừng / Xoá ô, và tab Xem game. Chỉ lấy layout làm tham chiếu, **không** dùng tên, logo hay brand của site trong ảnh.
4. Hỗ trợ **toàn bộ server chính của TeamObi** (§3a).
5. Hỗ trợ **IP riêng**: nhóm ô chạy qua proxy, tối đa N ô / 1 IP (mặc định 4), song song với chế độ dùng chung IP máy (§3b).
6. Quạt buff dùng **toàn bộ skill buff** nhân vật có; mục tiêu chọn **Trưởng nhóm** hoặc **Theo tên** nhân vật (§4, §5.2).

_Cập nhật 05/12/2026 theo trả lời của người dùng: Q1 → toàn bộ server chính TeamObi; Q2 → cần IP riêng; Q3 → buff toàn bộ skill buff, mục tiêu theo tên hoặc trưởng nhóm._

## 2. Những gì đã có (evidence)

| Hạng mục | Trạng thái | Nguồn |
|---|---|---|
| Chạy game.jar headless trên macOS, 1 process / runtime | VERIFIED, 100/100 | [final PoC](../poc/final-poc-report.md) |
| Stop tin cậy chỉ ở mức process | VERIFIED | [lifecycle](../poc/lifecycle-validation.md) |
| RMS riêng từng runtime (`--rms file`) | VERIFIED | [RMS](../poc/rms-persistence-report.md) |
| Nhãn menu Auto buff, Auto nhóm, KC Đánh/Nhặt, Item Nhặt, săn boss/tinh anh/thủ lĩnh, Auto level 10/20 | VERIFIED nhãn, hành vi UNKNOWN | [feature inventory](../reverse-engineering/feature-inventory.md) F05–F08 |
| Auto buff loại trừ Tàn sát ("tắt buff trước rồi bật Tàn sát"), có chế độ "Auto buff: Trưởng nhóm" | VERIFIED chuỗi, `B.case.java:3360-3392` (PC) | [feature-labels.json](../evidence/feature-labels.json) |
| Màn hình cấu hình Auto buff: Trạng thái, Tùy chọn **Buff / Hồi sinh**, Mục tiêu **Trưởng nhóm / Theo tên**, ô tên nhân vật; nếu bỏ trống tên thì tự chuyển về Trưởng nhóm; lưu vào RMS key `autoBuffCfg` | VERIFIED chuỗi, `C.case.java:139-153`, `B.case.java:3381-3394` (PC) | Giải mã offline, xem §9 |
| Thêm cờ Buff xa, Buff hồi sinh xa (`bux`), auto hồi sinh lượng (`hsl`) | VERIFIED chuỗi, `B.case.java:3448-3461` | §9 |
| Màn hình Auto nhóm: vai trò **Mời vào nhóm / Xin vào nhóm**, tên trưởng nhóm | VERIFIED chuỗi, `D.case.java:189-202` | §9 |
| Cài đặt skill: Skill 1 (chính) đến Skill 5 theo ID, bật auto skill; lưu RMS `settingSkill` | VERIFIED chuỗi, `V.case.java:195-210` | §9 |
| Auto giữ kết nối: Tại chỗ / Sang map; có log `RELOGIN_ATTEMPT` | VERIFIED chuỗi, `X.case.java:176-181`, `Z.case.java:337-346` | §9 |
| Danh sách server mặc định trong client, **bị ghi đè lúc khởi động** bằng file tải từ host của bên làm mod | VERIFIED source, `bv.java:58-60` + `bv.s()/e()` | §3a, R7 |
| Đọc HP/MP, map, level, yên, danh sách quái | **UNKNOWN**, mới có candidate (`aM.f()` character, `bP` world) | [domain investigation](../reverse-engineering/domain-investigation.md) |
| Login / gameplay thật | **Chưa chạy**, đang bị chặn bởi network deny (ADR-011) | [security](../deployment/security.md) |

Kết luận: client legacy (bản mod) **đã có sẵn** phần lớn logic auto. Cách nhanh nhất là **điều khiển các auto có sẵn qua adapter** chứ không viết lại AI đánh quái từ đầu.

## 3. Kiến trúc

```mermaid
flowchart LR
    UI[Web UI local<br/>127.0.0.1 + token] -- HTTP JSON + SSE --> D[Daemon nso-farmd<br/>Java 21]
    D --> PS[(Profiles JSON<br/>~/Library/Application Support/NSO)]
    D --> KC[(macOS Keychain<br/>mật khẩu game)]
    D -- UDS JSON line --> W1[Worker slot 01<br/>game.jar + MicroEmu headless]
    D -- UDS JSON line --> W2[Worker slot 02<br/>Quạt buff]
    W1 --> B1[Legacy bridge<br/>config apply / snapshot / frame]
    W2 --> B2[Legacy bridge]
```

| Thành phần | Trách nhiệm | Ghi chú |
|---|---|---|
| **Web UI** | Lưới card, panel cài đặt, Xem game | HTML/JS thuần (hoặc Preact), phục vụ từ daemon, không cần build tool. Tái dùng được nếu sau này làm app iOS (WebView) |
| **Daemon** | Quản lý slot, desired state, supervisor, lưu profile, tổng hợp số liệu | `com.sun.net.httpserver` (không thêm dependency), SSE đẩy status 1 lần/giây |
| **Worker** | 1 process / slot (bắt buộc do static state) | Mở rộng `poc/runtime-adapter` hiện có |
| **Legacy bridge** | Chỉ nơi này chạm class obfuscated: ghi cấu hình auto, đọc snapshot, chụp frame, gửi phím | Mapping theo hash artifact, fail closed khi hash lệch |
| **Orchestrator nhóm** | Ghép ô Quạt buff với ô trưởng nhóm, đồng bộ lập nhóm | Nằm trong daemon |

### 3a. Server

Danh sách mặc định giải mã từ `bv.java:58` (định dạng `tên:host:port:index:flag`). Bỏ `Local`. Plan hỗ trợ 14 server sau:

| Server | Host | Port | Ghi chú |
|---|---|---|---|
| Bokken | nj1.teamobi.com | 14444 | |
| Shuriken | nj2.teamobi.com | 14444 | |
| Tessen | nj2.teamobi.com | 14444 | Chung host với Shuriken, index 1 |
| Kunai | nj4.teamobi.com | 14444 | Mod có chế độ riêng "Sang map (riêng sv kunai)" |
| Katana | nj3.teamobi.com | 14444 | |
| Tone | nj5.teamobi.com | 14444 | |
| Sanzu | nj5.teamobi.com | 14444 | index 1 |
| Fukiya | nj5.teamobi.com | 14444 | index 3 |
| Hirosaki | nj6.teamobi.com | 14444 | |
| Haruna | nj8.teamobi.com | 14444 | |
| Sensha | 27.0.14.122 | 14444 | IP trần, **cần xác minh** thuộc TeamObi |
| Tekkan | 27.0.12.108 | 14445 | IP trần, cần xác minh |
| Daisho | 27.0.12.8 | 14444 | IP trần, cần xác minh |
| Bisento | 27.0.12.11 | 14444 | IP trần, cần xác minh |

Quy tắc:
- Danh sách server là **file cấu hình của mình** (`servers.json`), có pin/hash. Bridge ghi danh sách này vào client trước khi login, đè lên danh sách client tự tải.
- **Chặn** request tải danh sách server từ host bên làm mod (`bv.s()`). Lý do ở R7.
- Network policy P5 dùng **allowlist** ở GCF/relay: chỉ host:port trong `servers.json`, worker OS vẫn deny INET và chỉ mở UDS. Đường proxy dự kiến chỉ cho endpoint proxy khi ô dùng IP riêng. Vẫn ghi audit mọi lần kết nối (ADR-011).
- Khi TeamObi đổi IP: cập nhật `servers.json` bằng tay rồi chạy lại validate. Không tự động lấy từ nguồn bên thứ ba.

### 3b. IP riêng (proxy)

| Khái niệm | Mô tả |
|---|---|
| **Nhóm mạng** | `shared` (dùng IP máy) hoặc một proxy cụ thể. Thay cho tab Miễn phí / Trả phí trong ảnh |
| **Proxy pool** | Danh sách proxy SOCKS5 (host, port, user/pass lưu Keychain), mỗi proxy có `maxSlots` (mặc định 4) |
| **Gán ô** | Daemon tự gán ô vào proxy còn chỗ, hoặc người dùng chọn tay; không vượt `maxSlots` |
| **Cơ chế** | Mỗi ô là một JVM riêng, nên proxy đặt theo process: `-DsocksProxyHost/-DsocksProxyPort` + `java.net.Authenticator`. Allowlist mạng của ô đó chỉ cho đúng endpoint proxy, để lỗi proxy không rò ra IP thật |
| **Health check** | Trước khi start: kết nối thử qua proxy tới host server của ô, đo độ trễ; proxy chết thì ô vào ERROR `PROXY_DOWN`, không tự chuyển sang IP máy |

Cần spike sớm (P1): xác nhận socket của MicroEmu/GCF dùng `java.net.Socket` nên tôn trọng cấu hình SOCKS của JVM, và hostname được phân giải ở phía proxy (không rò DNS). Nếu không được thì phải bọc socket factory trong bridge.

### Hai cách điều khiển auto (chọn A trước)

| | A. Bridge cấu hình auto có sẵn (**khuyến nghị**) | B. Engine FSM riêng |
|---|---|---|
| Cách làm | Ghi các cờ/giá trị static (HP %, KC đánh, bật Tàn sát, Auto buff…) qua reflection, legacy tự chạy vòng auto | Tự đọc snapshot, tự chọn mục tiêu, tự gửi lệnh đánh/buff |
| Ưu | Nhanh, đúng hành vi mod đã chạy được ngoài đời | Kiểm soát hoàn toàn, test offline được, dễ port iOS hơn |
| Nhược | Phụ thuộc mapping field obfuscated theo từng bản; khó biết chính xác trạng thái | Cần map packet/command, rất nhiều reverse engineering |
| Dùng cho | Đánh quái, Auto buff, nhặt, HP/MP | Chỉ phần mod thiếu: Remap, chuyển map hết boss, tự sát hết MP, thống kê |

## 4. Mô hình cấu hình (profile mỗi ô)

Ánh xạ trực tiếp các ô trong ảnh. Field có dấu `legacy:` là cần map vào field có sẵn trong mod; `engine:` là phần daemon/engine tự làm.

```json
{
  "schemaVersion": 1,
  "slot": "02",
  "role": "BUFFER",                     // GRINDER | BUFFER
  "account": { "server": "Bokken", "username": "…", "characterName": "TenNhanVat", "passwordRef": "keychain:nso/slot-02" }, // server ∈ servers.json
  "network": { "group": "proxy-01" },   // "shared" hoặc id proxy trong pool
  "support": {
    "autoHp":   { "enabled": true, "belowPercent": 50 },   // legacy:
    "autoMp":   { "enabled": true, "belowPercent": 20 },   // legacy:
    "autoFood": { "enabled": true, "foodLevel": 50 },      // legacy:
    "useSupportSkill": false,
    "autoReconnect": true,                                  // engine: worker restart + login
    "changeMapWhenNoBoss": true,                            // engine:
    "remap": true,                                          // engine:
    "suicideWhenOutOfMp": true,                             // engine:
    "autoBuyFood": true,
    "antiPkAtMapEntry": false
  },
  "combat": {
    "normal": true, "elite": true, "leader": true, "huntTatl": true,
    "followParty": true, "dodgePk": false, "usePill": false,
    "useClone": false, "autoHsl": false,
    "attackRange": 0                                         // legacy: KC Đánh; 0 = toàn map
  },
  "loot":   { "range": 150, "filter": ["…"] },               // legacy: KC Nhặt, Item Nhặt
  "party":  { "autoParty": true, "role": "REQUEST",           // legacy: Auto nhóm — INVITE (Mời) | REQUEST (Xin)
              "leaderName": "TenTruongNhom", "leaderSlot": "01" }, // leaderSlot tuỳ chọn, chỉ khi leader cũng do tool treo
  "buff":   {                                                 // legacy: Auto buff (autoBuffCfg)
    "buff": true, "revive": true,                             // Tùy chọn: Buff / Hồi sinh
    "target": "BY_NAME",                                      // LEADER | BY_NAME
    "targetName": "TenNhanVat",                               // bắt buộc khi BY_NAME
    "skills": "ALL_BUFF",                                     // ALL_BUFF | danh sách skill ID
    "farBuff": false, "farRevive": false,                     // legacy: Buff xa / Buff HS xa
    "mpReserve": 30                                           // engine: dưới mức này chỉ hồi MP
  },
  "points": { "autoPotential": false, "autoSkill": false }
}
```

Quy tắc kiểm tra (validate trước khi lưu, không cần mở game):
- `role = BUFFER` → tự tắt Tàn sát (legacy đã cấm bật đồng thời).
- `buff.target = BY_NAME` → `targetName` bắt buộc. Legacy tự chuyển về Trưởng nhóm khi bỏ trống tên, nhưng UI phải báo lỗi chứ không lặng lẽ đổi.
- `buff.target = LEADER` → phải có `party.leaderName` hoặc `party.leaderSlot`.
- `leaderSlot` không được trỏ về chính nó, không vòng; leader và Quạt phải **cùng server**.
- `network.group` là proxy thì proxy phải tồn tại và còn chỗ (`maxSlots`).
- Mật khẩu **không** nằm trong file JSON, log, argument process; chỉ ở Keychain, truyền vào worker qua UDS.

## 5. Luồng chạy

### 5.1 Vòng đời một ô
```mermaid
stateDiagram-v2
    [*] --> EMPTY: Chưa cài tài khoản
    EMPTY --> CONFIGURED: Lưu cài đặt
    CONFIGURED --> STARTING: Bắt đầu
    STARTING --> LOGGING_IN: Worker READY
    LOGGING_IN --> IN_GAME: Snapshot thấy nhân vật
    IN_GAME --> RUNNING: Áp cấu hình auto
    RUNNING --> RECONNECTING: Mất kết nối / worker chết
    RECONNECTING --> STARTING: Còn retry budget (backoff)
    RECONNECTING --> ERROR: Hết budget / sai mật khẩu
    RUNNING --> STOPPING: Dừng
    STOPPING --> CONFIGURED: Process đã kết thúc
    CONFIGURED --> EMPTY: Xoá ô
```
- Dừng = `destroyApp` → `System.exit` → SIGTERM → SIGKILL (theo PoC, không có graceful trong JVM).
- Sai mật khẩu / bị khoá / bảo trì → **ERROR, không retry tự động**.
- Đổi cài đặt khi đang RUNNING: áp nóng nếu field là `legacy:` và bridge hỗ trợ; ngược lại hiện "cần khởi động lại ô".

### 5.2 Ghép Quạt buff

**Skill buff.** "Toàn bộ skill buff" nghĩa là mọi skill hỗ trợ mà nhân vật Quạt **đã học**, lấy lúc chạy từ dữ liệu skill server gửi về (`nj_skill`, parser `bH.case.java`), lọc theo phái Quạt + loại hỗ trợ/buff. Không hardcode tên skill: tên và thông số do server gửi và có thể khác giữa các server. Theo nguồn cộng đồng (chưa kiểm chứng), skill hỗ trợ của Quạt gồm:

| Cấp học | Tác dụng (theo nguồn cộng đồng) | Cách dùng trong auto |
|---|---|---|
| 15 | Buff / hồi máu | Theo ngưỡng HP mục tiêu, hoặc khi hết thời gian hiệu lực |
| 20 | Tăng HP/MP/EXP khi đánh quái | Duy trì liên tục (buff theo thời gian) |
| 25 | Hồi sinh đồng đội | Chỉ khi `revive = true` và mục tiêu chết |
| 35 | Tăng sát thương và kháng | Duy trì liên tục |

P0 phải xác nhận bảng này bằng dữ liệu thật: ID skill, loại mục tiêu (bản thân / 1 người / cả nhóm), tầm, cooldown, MP. Sau đó UI hiện danh sách skill buff thật của nhân vật kèm checkbox, mặc định chọn hết.

**Mục tiêu buff.**
- **Trưởng nhóm**: buff người đang làm trưởng nhóm của Quạt. Skill buff cả nhóm tự áp cho mọi thành viên trong tầm.
- **Theo tên**: buff nhân vật có tên `targetName`, kể cả khi người đó không do tool treo. Nếu tên khớp một ô trong hệ thống thì Quạt dùng vị trí chia sẻ (xem §5.3); nếu là nick ngoài hệ thống thì chỉ dò khu khi bật `followTarget`.

**Luồng.**
1. Nếu leader cũng là một ô của tool: daemon khởi động ô leader trước, chờ `IN_GAME`.
2. Khởi động ô Quạt, bật Auto nhóm (legacy) với vai trò Xin vào nhóm + tên trưởng nhóm, hoặc leader dùng Mời vào nhóm.
3. Snapshot thấy mục tiêu cùng map/khu thì bật Auto buff với cấu hình §4.
4. Theo dõi:
   - Quạt lạc map → tạm tắt buff, cho đi theo.
   - Leader/mục tiêu offline → Quạt về trạng thái chờ, **không** tự tham gia Tàn sát.
   - Legacy có watchdog tự tắt Auto buff và lưu RMS khi Auto buff biến khỏi chuỗi mode (`B.case.java:3393`). Bridge phải đọc lại trạng thái sau khi bật, và báo lên UI nếu watchdog đã tắt.

### 5.3 Buff theo vị trí chia sẻ giữa các ô (plan 05/12/2026)

Mục tiêu: các ô gắn trong cùng một web chia sẻ map/khu/toạ độ cho Quạt, để Quạt nhảy thẳng tới mục tiêu, không dò khu.

**Đã có (offline PASS, `results/visit-last-run.txt`):** `SharedTargets.resolve` (cùng server, hạn 5 s) → lệnh `coordination` → `FollowController.known()` đổi map → đổi khu → tiến lại gần; gợi ý cũ thì chờ, không quét. `BuffVisitController`: điểm chờ → đi khi có skill sẵn sàng → mỗi skill một lần → quay về, giới hạn 90 s. Giới hạn: 1 Quạt ↔ 1 mục tiêu; đi ngay khi skill hồi, kể cả khi mục tiêu chưa cần.

**Quyết định của người dùng:**
- Quạt chỉ buff **những ô được tick chọn** (không mặc định mọi ô cùng server).
- Nick ngoài hệ thống (báo vị trí qua ô khác nhìn thấy) **để phase sau**; giữ nguyên tắc chỉ chia sẻ telemetry của chính ô.

**Giai đoạn:**
1. **Chốt bản hiện có**: commit phần visit/shared target đang staged.
2. **Nhiều mục tiêu**: profile `buff.targetSlots: []` (danh sách ô tick chọn, cùng server, không chứa chính nó; `targetSlot` cũ migrate thành danh sách 1 phần tử). `SharedTargets.resolveAll()` trả gợi ý cho từng ô. `BuffVisitController` có hàng đợi; ưu tiên: chết + bật hồi sinh → lâu chưa buff nhất → gần nhất. Mục tiêu cùng map/khu được buff gộp một chuyến. Đếm "mỗi skill một lần" theo (mục tiêu, chuyến).
3. **Chỉ đi khi cần**: tạm thời dùng mốc cast + thời gian hiệu lực từ template skill (đi trước khi hết ~10 s). Bản đúng cần P0 mapping danh sách hiệu ứng trong `aM` để ô treo tự báo thời gian còn lại. Mục tiêu đang di chuyển/đổi map thì chờ ổn định.
4. **Ổn định**: khu bị từ chối/đầy → đánh dấu 30 s, backoff 6/12/24 s, rồi bỏ chuyến với `ZONE_REJECTED`; giới hạn số lần nhắm lại trong một chuyến; nhiều Quạt thì daemon chia mục tiêu, không trùng.
5. **UI**: checkbox chọn nhiều ô mục tiêu (lọc cùng server); dashboard hiện "Quạt · đang tới Ô X (map · khu) · còn N mục tiêu" và lý do chờ.

**Test:** mỗi giai đoạn thêm ca offline vào `tests/VisitTests.java` với `FakeWorkerMain`, chỉ macOS. Live vẫn sau cổng P5 và cần người dùng đồng ý riêng.

**Cập nhật triển khai:** đã thêm `targetSlots` + migration, `resolveAll`, hàng đợi theo từng mục tiêu, ghép chuyến cùng map/khu, lịch cast ước tính, chờ ổn định vị trí, backoff/reject khu, phân công/cân bằng giữa các Quạt và checkbox/dashboard. Giữ nguyên phần staged trước đó; chưa commit, chưa thay JAR active hoặc chạy live. Chi tiết và giới hạn thời lượng/khởi động lại tại [README farm](../../poc/farm/README.md#quạt-phục-vụ-nhiều-ô-được-chọn-offline). Nick ngoài hệ thống và mapping hiệu ứng thực nhận vẫn để sau.


## 6. Menu quản lý (UI)

| Khu vực | Nội dung | Nguồn dữ liệu |
|---|---|---|
| Thanh trên | Tab **Chung IP / IP riêng** (thay Miễn phí / Trả phí). Tab IP riêng nhóm card theo proxy, hiện "3/4 ô", độ trễ, trạng thái proxy; có màn quản lý proxy pool | Daemon + proxy health |
| Banner | Thông báo hệ thống (daemon offline, network policy) | Daemon |
| Card ô | Màn hình thu nhỏ, số ô, tên nhân vật, badge trạng thái, Cấp, Map, Thời gian treo, Tổng up, Yên/giờ, Level/giờ, nút Cài đặt / Xem game, ô "+" thêm ô | SSE status + snapshot |
| Panel cài đặt | Chọn ô (dropdown 02 ▾), tab Cài đặt / Xem game, khối Tài khoản game (Server: dropdown 14 server từ `servers.json`; Tài khoản; Mật khẩu; Nhóm mạng), lưới 9 tab tính năng, các khối checkbox/select, footer Bắt đầu / Dừng / Xoá ô | Profile JSON |
| Tab Nhóm / Buff | Vai trò ô (Đánh quái / Quạt buff); Auto nhóm (Mời / Xin, tên trưởng nhóm); Auto buff (Buff ☐, Hồi sinh ☐, Buff xa ☐, Buff HS xa ☐); Mục tiêu (◉ Trưởng nhóm / ◯ Theo tên + ô nhập tên); danh sách skill buff đã học kèm checkbox, mặc định chọn hết | Profile + snapshot skill |
| Xem game | Frame headless 2–5 fps (PNG/MJPEG), tuỳ chọn gửi phím | Worker frame capture |

Thứ tự làm tab: **Tính năng** (Hỗ trợ + Đánh quái) → **Nhóm / Buff** → **Nhặt / Lọc** → **Tàn sát**. Các tab PK âm, Đập đồ, Danh vọng, Hang động, Auto 20 hiển thị "chưa hỗ trợ" cho tới khi có mapping.

API daemon (JSON, bind `127.0.0.1`, token trong file 0600):

| Method | Path | Ý nghĩa |
|---|---|---|
| GET | `/api/slots` | Danh sách ô + trạng thái |
| PUT | `/api/slots/{id}/profile` | Lưu cấu hình (validate) |
| PUT | `/api/slots/{id}/credentials` | Ghi Keychain, không trả lại mật khẩu |
| POST | `/api/slots/{id}/start` · `/stop` | Đổi desired state |
| DELETE | `/api/slots/{id}` | Xoá ô (stop trước, xoá Keychain + RMS) |
| GET | `/api/events` | SSE status/metrics |
| GET | `/api/slots/{id}/frame` | Ảnh màn hình hiện tại |
| GET | `/api/servers` | Danh sách server từ `servers.json` |
| GET/PUT/DELETE | `/api/proxies[/{id}]` | Quản lý proxy pool (mật khẩu proxy vào Keychain) |
| POST | `/api/proxies/{id}/check` | Kiểm tra proxy tới server đã chọn |
| POST | `/api/slots/{id}/prepare-p5` | Tạo hồ sơ review offline, không bật mạng |
| GET | `/api/slots/{id}/skills` | Skill buff đã học của nhân vật (khi IN_GAME) |

## 7. Lộ trình

| Phase | Nội dung | Đầu ra / tiêu chí xong | Phụ thuộc |
|---|---|---|---|
| **P0 – Mapping** | Trace `n.java` (menu) → field static trong `B.case.java`; schema RMS `autoBuffCfg` (`C.case`), Auto nhóm (`D.case`), `settingSkill` (`V.case`), Auto giữ kết nối (`X.case`), HP/MP/thức ăn, KC đánh/nhặt; trace character (`aM.f()`): HP, MP, level, exp, yên, map/khu; trace skill template (`bH.case`) để lọc skill buff Quạt; trace chỗ ghi danh sách server (`bv.e()` → `GameMidlet.a/b`) | Bảng mapping trong [class-mapping](../reverse-engineering/class-mapping.md)/[method-mapping](../reverse-engineering/method-mapping.md) có hash + confidence, chỉ cho bản PC | — |
| **P1 – Bridge offline** | Worker nhận `applyConfig`, `setServers`, `snapshot`, `frame`, `key` qua UDS; chặn `bv.s()`; test bằng game thật offline (vẫn deny mạng): ghi cờ → đọc lại đúng giá trị, danh sách server trong client = `servers.json`, frame PNG xuất được | Test integration mới PASS; không sửa file gốc (`audit_snapshot.py --check`) | P0, B10 |
| **P1b – Spike proxy** | SOCKS5 theo process + allowlist chỉ endpoint proxy; kiểm tra không rò DNS/IP thật, dùng proxy giả trên máy local (không kết nối server game) | Kết nối test đi qua proxy local, audit không thấy kết nối thẳng | B10 |
| **P2 – Daemon + profile** | Slot manager, state machine §5.1, profile store, Keychain, supervisor + backoff, log có redaction | Unit test validate/transition; kill worker → reconnect đúng budget | P1 |
| **P3 – Web UI** | Card grid + panel + tab Tính năng, Nhóm/Buff, Nhặt/Lọc; SSE; Xem game | Chạy được với **FakeWorker** (không cần game) | P2 (có thể song song với FakeWorker) |
| **P4 – Orchestrator Quạt buff** | Ghép nhóm §5.2, luật loại trừ buff/Tàn sát | Test với fake snapshot: lạc map, leader offline | P2 |
| **P5 – Gate chạy thật** | **Cần quyết định của bạn**: allowlist đúng host server trong `servers.json`, 1 tài khoản phụ trên 1 server, giám sát tay; sau đó thử 1 ô qua proxy | Login → RUNNING 1 h; số liệu card khớp trong game; danh sách skill buff khớp trong game | P1–P4 + quyết định |
| **P6 – Soak** | 2 ô (đánh + Quạt) 8–24 h với `caffeinate -i` | Không rò RAM/thread, reconnect hoạt động | P5 |
| **P7 – Engine bổ sung** | Remap, chuyển map hết boss, tự sát hết MP, Yên/giờ, Level/giờ | Theo từng feature | P6 |

Ước lượng: P0 là phần rủi ro nhất (code obfuscated, chưa có mapping state). P1–P4 có thể làm song song nhờ FakeWorker.

## 8. Rủi ro và câu hỏi mở

| # | Rủi ro / câu hỏi | Xử lý |
|---|---|---|
| R1 | Offline mặc định; P5 direct là ngoại lệ có hạn đã được duyệt cho ô01/Bisento ngày05/12 | Người dùng đã quyết định; cập nhật [security](../deployment/security.md) và ADR-011 (GCF/relay một đích, worker OS vẫn deny INET) |
| R2 | Dùng tool auto có thể vi phạm điều khoản game → bị khoá tài khoản | Chỉ dùng tài khoản phụ khi thử; không làm gì vượt CAPTCHA/anti-cheat |
| R3 | Startup tự gọi HTTP/DNS (`bv.s`) chưa rõ payload | Ghi audit request trước khi mở mạng |
| R4 | RAM ~165 MB/worker → 10 ô ≈ 1,7 GB | Giới hạn số ô mặc định, đo khi soak |
| R5 | Field obfuscated đổi theo bản (X1 vs PC) | Chỉ hỗ trợ bản PC, pin hash, fail closed |
| R6 | iOS không chạy được process-per-worker + AWT | Web UI dùng lại được; worker iOS phụ thuộc spike B21 |
| **R7** | **Client mod tải danh sách server từ host của bên làm mod lúc khởi động và lưu đè vào RMS (`NJlink`).** Bên đó có thể đổi IP server sang máy của họ, và tài khoản/mật khẩu sẽ gửi tới máy đó khi login. Client cũng có chuỗi cảnh báo "keylog" và đoạn tạo `GET_DATA\|…\|ADMIN` (`bv.cJ()`, hiện tự throw nên không gửi). Nguồn gốc binary vốn đã UNKNOWN | Chặn `bv.s()` vĩnh viễn; dùng `servers.json` tự quản; allowlist mạng theo host; xoá/kiểm tra RMS `NJlink` trong preflight; audit mọi kết nối ra ngoài trong P5; chỉ dùng tài khoản phụ cho tới khi audit sạch |
| R8 | Proxy lỗi làm lộ IP thật, hoặc nhiều ô chung IP bị server liên kết với nhau | Allowlist chỉ endpoint proxy; không tự chuyển về IP máy; giới hạn `maxSlots` |
| R9 | 4 server dùng IP trần (Sensha, Tekkan, Daisho, Bisento) chưa chắc thuộc TeamObi | Xác minh trước khi đưa vào allowlist; tạm đánh dấu "chưa xác minh" trong UI |
| Q4 | Leader của Quạt thường là ô do tool treo hay người chơi bên ngoài? Quyết định leader-first startup có bắt buộc không | Plan hỗ trợ cả hai |
| Q5 | Proxy dùng loại nào (SOCKS5 có auth, HTTP CONNECT)? Nguồn proxy? | Plan mặc định SOCKS5 |

## 9. Cách lấy evidence mới (05/12/2026)

Giải mã offline toàn bộ hằng chuỗi `$s_*` của `legacy/NST_PC_V1/game/*.java` bằng đúng thuật toán của [decode_feature_labels.py](../../tooling/decode_feature_labels.py), bỏ bộ lọc nhãn. Kết quả: 3.416 chuỗi qua checksum. Không load class, không chạy game, không sửa file gốc. Script tạm nằm ngoài repo; nếu cần tái lập thì nên thêm cờ `--all` vào tool hiện có.

Nguồn cộng đồng về skill Quạt (chưa kiểm chứng): [nsopremium — Ninja Quạt](https://nsopremium.com/tin-tuc/ninja-quat-class-ho-tro-ninja-school-98.html), [gamehub — tăng điểm kỹ năng các phái](http://gamehub.pro/post/ninja-school-cach-tang-diem-ky-nang-cac-phai.html), [gamehub — phái Quạt](https://gamehub.pro/post/ninja-1-so-dieu-can-biet-ve-phai-quat.html).
