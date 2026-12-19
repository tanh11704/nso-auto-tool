# Auto farm / Quạt buff — adapter offline và gate P5

Triển khai theo [plan](../../docs/roadmap/auto-grind-buff-plan.md). Mapping ALL_BUFF, login/select/activate và kiểm thử packet PC đã có. **P5 direct đã được người dùng duyệt và bắt đầu ngày 05/12/2026; login thật thành công. Chưa nghiệm thu trọn gate 1 giờ/buff/proxy. Mặc định vẫn offline.** Không sửa binary/source trong `legacy/` hay `NSO-CLI/`.

## Đối chiếu website và dữ liệu tra cứu

- Mở **Đối chiếu chức năng** để tra menu client và tab web gần nhất. Cấu hình chia theo Farm, Vật phẩm, Hoạt động và Khác. Mục chỉ có trong app cần client đang chạy.
- Trong **Nhặt / Lọc**, nhặt đá có công tắc riêng và mặc định tắt. Danh sách ID có ưu tiên cao hơn các nhóm nhặt. Đập đồ mặc định tắt, chỉ dùng yên. Để tự chọn trong túi, đặt cả ID lẫn số ô là -1 và bỏ chọn tháo đồ đang mặc. Bỏ giới hạn chỉ dùng yên có thể tiêu xu. Cẩn thận có thể tiêu lượng.
- **Hành trang** chỉ đọc khi nhân vật trong game. Người có quyền điều khiển ô xem được số ô, ID và thuộc tính, đối chiếu với trang bị cùng loại. Viewer không được đọc.
- **Tra cứu** dùng dữ liệu theo server. Menu NPC lấy từ danh mục client, có thể khác menu động. Vị trí và cấp quái chỉ được ghi nhận sau khi nhân vật ở ổn định trong map và khu. Dữ liệu số lưu trong `atlas/<server>.json` theo phiên bản bản đồ. Giá quan sát có thể đã đổi. Danh sách kỹ năng giới hạn ở kỹ năng hỗ trợ có trong snapshot.
- [Bảng đối chiếu](../../docs/roadmap/review-2026-12/I-doi-chieu-website.md) có thể kiểm tra offline bằng `python3 tooling/audit_web_mapping.py --check` từ thư mục gốc. Khi sửa giao diện, xem lại thay đổi trước khi cập nhật bằng `--write`. Kiểm thử giao diện dựng cả hai vai trò với dữ liệu giả và kiểm tra thêm chế độ ưu tiên HP/MP.

## Website L–P

- **L · Cài đặt client** nhóm mười mục trong Chiến đấu, Giao tiếp và Tiện ích. Chọn ô rồi bật Điều khiển app để dùng biểu mẫu HTML. Danh sách dài có tìm không dấu. Mục menu động vẫn cần khung hình client khi không có biểu mẫu. Chọn Trở lại farm / buff để trả quyền. Dữ liệu đã lưu trong app và profile web có vòng đời riêng.
- **M · Nhặt / Lọc → Luyện đá** dành cho ô Đánh quái. Mặc định tắt, cấp đích 4, chọn từ 4 đến 7. Cờ `aM.bS` và mức `aM.eE` của PC tách khỏi nhặt đá `aM.bQ`. Client quyết định khi nào rời bãi và luyện theo điều kiện túi, vị trí và nguyên liệu. Chức năng có thể dùng yên và đá đang giữ, không tuân theo ngân sách của Đập đồ. Không bật nếu cần giữ nguyên vật liệu. Lộ trình chọn một vũ khí và tính chi phí riêng của StoneRoute vẫn thuộc desktop.
- **N · Lên cấp → Tìm bãi theo quái, NPC hoặc tên map**. Bấm Tải vị trí đã thấy, chọn cấp và khu, thêm khung. Danh sách ưu tiên cấp quái đã quan sát gần cấp bắt đầu. Không suy ra quái luôn có ở mọi khu trên map. Chỉ sau khi bật Tự chuyển map khi lên cấp và lưu thì bộ điều hướng theo khung mới dùng bảng này. Thao tác thêm khung không bật tự động. Không có dữ liệu liên kết cổng để tính đường ngắn nhất.
- **O · Dữ liệu từng server** hiển thị số mẫu trong danh mục và số map đã quan sát cùng phiên bản. Không sao chép vị trí từ server khác. Danh mục phiên bản 1 thiếu menu NPC sẽ được nhập lại khi một ô của server đó vào game qua bản mới. Không tự đăng nhập để thu thập.
- **P · Kiểm thử** bằng `bash poc/farm/test-visit.sh`, `bash poc/farm/test-mods.sh`, `bash poc/farm/test-app-mapping.sh` trong môi trường offline cô lập. Kiểm thử đọc lại cờ client và cấu hình không xác nhận kết quả luyện đá trên server thật.

## Chạy dashboard

JDK 21, macOS; không tải dependency. Dừng daemon/worker đang dùng build cũ bằng Ctrl+C trước khi rebuild.

```sh
poc/build.sh
poc/nso-farmd --mode fake --state /private/tmp/nso-farm-demo --port 8787
```

Daemon in ra dòng `Mở dashboard (tự đăng nhập): http://127.0.0.1:8787/#token=…`; mở link đó (hoặc chạy daemon thêm `--open` để tự mở) là vào thẳng. Token nằm sau `#` nên trình duyệt không gửi lên daemon và không vào log HTTP; trang xoá nó khỏi thanh địa chỉ ngay rồi nhớ trong `localStorage` của `127.0.0.1:8787` để tải lại trang không phải nhập. Daemon tạo token mới mỗi lần khởi động, nên token đã nhớ hết hiệu lực: lần gọi API đầu tiên nhận 401, trang quên token và hiện lại ô nhập. Vẫn có thể dán tay nội dung file `token`. State mặc định khi không có `--state`: `~/Library/Application Support/NSO/farm`.

- Ô 01: Đánh quái, tên tài khoản giả; Lưu → Bắt đầu.
- Ô 02: Quạt buff; Nhóm / Buff → Trưởng nhóm → ô 01; Lưu → Bắt đầu.
- Màn hình ghi **MÔ PHỎNG OFFLINE**; frame/EXP/yên/skill demo đều giả. Không cần mật khẩu thật.
- IP riêng cho phép cấu hình/chọn/tự gán proxy còn chỗ. Worker giả không kết nối Internet qua proxy.
- `account.characterName` là tên nhân vật cần chọn. Bản profile cũ thiếu field này được bổ sung giá trị rỗng khi đọc. Nếu tài khoản chỉ có một nhân vật, adapter tự chọn; nhiều nhân vật phải chỉ định tên, không chọn bừa.

### Chạy thật (`--mode live`)

```sh
poc/nso-farmd --mode live
```

Không cần file duyệt, cửa sổ thời gian, hash profile hay evidence P5; ô nào có mật khẩu trong Keychain và dùng **Chung IP** đều Start được, mỗi ô theo server của nó (mọi server trong `servers.json`). Mỗi lần (re)start, daemon resolve host của server trong catalog thành một IPv4 và ghi `live-policy/slot-XX.json` (0600). Lớp bảo vệ giữ nguyên: worker vẫn bị `sandbox-exec` chặn mọi INET và không tự DNS, chỉ ra mạng qua relay UDS tới đúng IP:port đã ghim; guard agent, pin hash `game.jar`, mật khẩu từ Keychain. Ô dùng **IP riêng** (một proxy trong pool, hoặc "Tự gán proxy") đi qua proxy SOCKS5 của nó, xem [IP riêng qua proxy](#ip-riêng-qua-proxy-socks5-chạy-thật). Daemon vẫn không tự Start ô khi mở. Các ô đang chạy lúc daemon tắt được hiện nút **Chạy lại N ô trước đó**, và chỉ chạy khi người dùng bấm.

`--mode offline` chỉ quản lý cấu hình và chuẩn bị gate. Start game thật vẫn trả `NETWORK_GATE_P5`. Chế độ `p5` yêu cầu policy đã được duyệt, còn hạn và khớp chính xác profile; không tự khởi động ô khi mở daemon.

## Plan D — Quạt buff

Trong **Nhóm / Buff**, bỏ chọn **Tất cả skill đã học** rồi kéo thả hoặc dùng ↑ ↓. Chọn **Ưu tiên từ trên xuống** để dùng skill khả dụng đầu tiên. Mặc định vẫn luân phiên. Mỗi ô được chọn có thể dùng danh sách riêng. Bỏ chọn ô sẽ xóa danh sách riêng của ô đó.

Tự buff mặc định tắt. Khi bật, Quạt ưu tiên đồng đội, dùng skill loại 2 qua `bK.dp()` và chia sẻ khoảng cách gửi tối thiểu một giây. Với hiệu ứng đã nhận diện, chỉ buff lại khi thiếu hoặc còn tối đa 10 giây. Client tự dùng bình MP qua `aM.br` và `aM.do` khi đứng chờ. Không bật hỗ trợ tự động của client cho Quạt.

Buff xa và hồi sinh xa tự bật đi rồi về. Với mục tiêu ngoài hệ thống, chuyến đi cần thấy nhân vật cùng khu. Chế độ bám theo tên giới hạn mặc định 20 lần dò trong 60 phút gần nhất của tiến trình. Đặt 0 để tắt dò. Hết lượt, Quạt quay về điểm chờ và ghi `FOLLOW_GAVE_UP`. Với ô được quản lý, daemon gửi vị trí cho Quạt phụ trách sau 1,5 giây ổn định kể từ lúc quan sát thay đổi.

## ALL_BUFF

`LegacyGamePort` đọc **skill đã học** từ `aM.y:Lcu;`, template `bj.a:Lbt;`, thuộc nhân vật class `aM.a:Lbe;` với `be.E=6`. Dữ liệu lấy từ model do parser `bH` cập nhật:

| Field | Ý nghĩa |
|---|---|
| `bt.B:B`, `bj.O:S` | ID skill template và ID skill đã học |
| `bt.n:Ljava/lang/String;`, `bt.ao:I` | Tên do server gửi và loại skill |
| `bj.fk:I`, `bj.fi:I` | MP và cooldown (ms) |
| `bj.dr:I`, `bj.ds:I`, `bj.aH:J` | Tầm ngang/dọc và lần dùng gần nhất |

Scheduler chọn type **2** (hỗ trợ/buff) và **4** (hồi sinh); không bỏ ID 67–72 như `d.F()` legacy. Chỉ chọn từ danh sách đã học của nhân vật, không hardcode tên/cấp học. Có selection theo ID; ID chưa học bị từ chối. Duyệt luân phiên để không bỏ đói các skill phía sau.

- Buff người còn sống; hồi sinh chỉ người đã chết và thuộc nhóm, khi tùy chọn tương ứng bật.
- LEADER lấy trưởng nhóm thật từ `bP.L`; BY_NAME tìm người đang hiện diện trong `bP.R`. Không dùng party reference cũ để coi người khác map là đang ở cạnh.
- Kiểm tra cooldown, tầm, HP bản thân, MP trước/sau trừ chi phí; giữ `mpReserve`. Giữa hai lần gửi tối thiểu một giây.
- Gửi bằng API packet PC sẵn có: `bK.G(int)` (select skill, command 41), `bK.dp()` (buff, command 74), `bK.X(int)` (hồi sinh đồng đội). Cập nhật timestamp/cờ cooldown trong learned instance sau khi enqueue.
- BUFFER xoá legacy task `B.c` và không chạy Tàn sát. Khi xuất hiện task legacy ngoài dự kiến, scheduler tắt và báo watchdog.
- Tên, MP, cooldown, range và packet đã kiểm bằng **world/skill/socket giả trong game.jar thật**, không đồng nghĩa hiệu lực/đối tượng buff đã được server thật xác nhận. P5 phải đối chiếu loại mục tiêu và hiệu ứng thật.
- Chưa di chuyển đuổi theo người ngoài tầm; chờ `WAITING_SKILL_RANGE`. Far buff/revive chưa được bật vì chưa xác minh semantics.

## Login / activate

`LoginController` là state machine không blocking; supervisor là nơi duy nhất retry/backoff:

`CONNECTING → WAITING_CHARACTERS → WAITING_MAP → IN_GAME` hoặc `ERROR`.

1. Bridge preflight descriptor, pin danh sách server, ghi đè NJlink, chọn host/port/sub-index và `indServer`. Kiểm tra lại pin ngay trước connect/login.
2. Guard agent thay **trong bộ nhớ** body `bv.s()Ljava/lang/String;` thành trả null trước HTTP/DNS. JAR gốc giữ nguyên; hash lệch/mapping lệch thì từ chối hoặc kết thúc worker.
3. Tắt reconnect loop legacy. Đọc mật khẩu từ Keychain, gửi một lần qua UDS; gọi trực tiếp `bK.b(String,String,String)` với version `2.5.1`. Không đi qua UI login có thao tác lưu `bW.o`/RMS `pass`; dọn store `vjpass` cũ trong worker.
4. Chờ watermark char-list `bB.t(0)` thay đổi. Chọn bằng **`bK.J(String)`** với đúng tên nhân vật; overload `J(int)` không phải chọn nhân vật.
5. Chờ watermark map `bB.t(1)` mới, socket/stream sống, current screen là `bP` và tên nhân vật khớp. Daemon giữ LOGGING_IN trong các bước này; không restart chỉ vì chưa vào game.
6. Activate sau IN_GAME: grinder dùng `B.e(-1,map)` và `B.J()` vào mode `w`; buffer dùng scheduler riêng. Deactivate xoá task/mode. Lỗi terminal không retry.

Deadline connect 15 s, char-list 25 s, map 15 s. Tài khoản bị khoá, sai mật khẩu và xác minh thủ công dừng ô; không giải CAPTCHA. Bảo trì (hoặc lỗi kết nối không rõ sau 5 lần thử nhanh) chờ thử lại mỗi 5 phút, tối đa 8 giờ khi bật autoReconnect; từ chối login thử lại sau ít nhất 30 giây. Unknown/no response timeout được supervisor xử lý theo retry budget.

Worker farm tắt stdout/stderr thô của binary và giữ logger lifecycle/audit riêng; không ghi password vào args/log/profile JSON. Keychain backend có read/write/delete; test dùng kho Memory. Đã kiểm metadata credential của ô thử tồn tại trong Keychain thật; Sau quyết định P5, credential đã được đọc nội bộ để login đúng Bisento thành công; không xuất secret. Worker farm theo dõi PID + start instant của daemon để tự kết thúc khi chủ sở hữu thoát. Mỗi worker là một JVM, UDS private, RMS riêng.

## Gate P5: bước hiện tại

Trong panel cài đặt chọn **Chuẩn bị gate P5 (offline)** sau khi lưu profile. Hoặc:

```sh
poc/nso-farmd --state /private/tmp/nso-farm-demo --prepare-p5 01
```

Endpoint: `POST /api/slots/01/prepare-p5` (cần bearer token). Tạo file 0600 `p5-review/slot-01.json` dưới state, gồm:

- Slot, vai trò, server/host/port/index chính xác, nhóm mạng.
- Tài khoản/tên nhân vật và boolean đã lưu credential, **không có mật khẩu**.
- Hash profile và game, các blocker, kế hoạch một ô/60 phút có người giám sát.
- `networkEnabled=false`, `networkPolicy=deny-all`, `AWAITING_P5_DECISION`.
- Policy dự thảo `p5-allowlist/slot-01.json` có `approved=false` và sandbox `.sb`; chuẩn bị không cấp quyền chạy.
- Xác nhận endpoint/tài khoản phụ nằm riêng trong `p5-evidence/operator.json`; không thay đổi provenance của catalog và không đồng nghĩa duyệt mở mạng.

Chuẩn bị hồ sơ **không** spawn worker, kiểm tra mạng, resolve host hay login. Ngày 05/12/2026 người dùng xác nhận endpoint Bisento `27.0.12.11:14444`, credential đã lưu, tài khoản phụ ở ô 01; nhân vật trong profile là `phanhbuff`. Sau đó người dùng đã đồng ý mở lượt P5 ô 01 tới đúng endpoint trong tối đa 60 phút có giám sát. Policy được duyệt lúc 15:51:03, hết hạn 16:51:03 ngày 05/12/2026 (Asia/Ho_Chi_Minh); không gia hạn khi đổi map/rebuild.

Đường mạng P5 đã triển khai và kiểm cục bộ:

`game GCF socket đúng URI → UDS riêng → relay trong daemon → một IP:port cố định`

- Worker vẫn bị OS chặn **toàn bộ INET**, kể cả TCP trực tiếp tới đích được duyệt; chỉ UDS được phép. Seatbelt trên máy thử từ chối filter TCP theo IP literal, nên không nới thành mọi host cùng port.
- GCF chỉ nhận đúng `socket://IP:port`, không alias/path/HTTP/datagram. DNS vẫn deny. Relay dùng numeric address, `Proxy.NO_PROXY`, không nhận đích từ payload, tối đa hai kết nối; không ghi payload hay secret.
- Policy gắn slot/game hash/server catalog/cửa sổ; chỉ shared/direct, một ô, không leaderSlot. Theo yêu cầu bỏ duyệt lặp, policy mới có `profileApprovalRequired=false`: đổi account/role/tùy chọn trong cùng ô/server dùng lại cửa sổ; profile hash giữ làm audit. Cấu hình vẫn qua schema và kiểm tính năng hỗ trợ. Relay, socket wrapper và worker có hạn độc lập; hết hạn đóng kết nối/process, supervisor ngừng retry.
- Test dùng hai TCP server loopback (được phép/bị cấm), raw NIO bypass, DNS, expiry và worker thật không login. Kết quả: [P5 local network](results/p5-network-last-run.txt). Không coi đây là P5 live đạt.

**Chỉ sau khi người dùng duyệt lượt cụ thể**, dừng daemon offline, cấp cửa sổ và mở daemon P5:

```sh
poc/nso-farmd --state /private/tmp/nso-farm-demo --approve-p5 01
poc/nso-farmd --mode p5 --state /private/tmp/nso-farm-demo --port 8787 --policy /private/tmp/nso-farm-demo/p5-allowlist/slot-01.json
```

Lệnh duyệt kiểm lại preflight và tính hạn tối đa 3600 giây từ lúc duyệt; chưa connect. Daemon P5 vẫn chờ Bắt đầu ô 01. Dừng bằng nút Dừng hoặc Ctrl+C; daemon thoát sẽ dừng worker/relay. Sau khi khởi động lại, đọc token mới từ file. Đã chạy với profile thật sau quyết định P5; đây là các lệnh cho một lượt mới, không chạy lại để gia hạn lượt đang có. Proxy GCF/proxy-only OS policy chưa hoàn tất; lượt đầu shared/direct, lượt proxy trong plan vẫn còn mở.

Danh sách 14 server/pin nằm tại `resources/farm/servers.json` và `.sha256`. Đây là catalog theo client/plan, chưa xác minh hiện trạng qua Internet. Bốn server IP trần giữ cờ catalog chưa xác minh. Prepare chỉ bỏ blocker tương ứng khi có xác nhận endpoint chính xác của người dùng trong evidence riêng.

## Phạm vi đã có và giới hạn

- Profile/schema strict, chống vòng leader/cùng server, BUFFER loại trừ Tàn sát, tối đa 16 ô, giới hạn/tự gán proxy, atomic 0600/0700 store.
- Supervisor thử nhanh tối đa 5 lần, sau đó chờ lâu hơn với lỗi kết nối tạm thời theo Plan A. Lệnh dừng kiểm tra tiến trình đã thoát; delete dọn state/ref. Desired RUNNING không tự phục hồi khi mở daemon (chỉ hiện `resumable`, chạy lại bằng `POST /api/resume` khi người dùng bấm).
- HTTP loopback + token/Host/Origin/CSP; SSE mỗi giây, tối đa 4 stream; card/panel/tab, PNG (tab Xem game: chọn 1/2/5/10/15 FPS, mặc định 2, trình duyệt nhớ lựa chọn; khung cao hết panel, giữ đúng tỉ lệ; nút **Phóng to** hoặc bấm đúp để xem toàn màn hình, Esc để thoát) và pool proxy.
- Snapshot/readback, năm mảng server trùng tên khác descriptor, frame PNG và key input.
- Plan C đã mở lọc nhặt, chọn quái, đan và phân thân cho GRINDER. Xem mục Plan C bên dưới. Mua thức ăn, dùng sách và mặc đồ đã có đường dựa trên dữ liệu ghi nhận (mặc định tắt; nghiệm thu runtime của phần bổ sung còn chờ), xem Plan B bên dưới. Buff xa cần chế độ tới buff rồi quay về.
- Hồi HP/MP là tuỳ chọn: các hook `A.w()/A.u()` kiểm cờ `aM.bq/br`; ngưỡng theo profile. Kiểm thử packet xác nhận tắt cờ thì không dùng bình.
- Proxy SOCKS5 đã nối vào GCF game trong `--mode live` và được kiểm bằng proxy/server giả trên loopback trong sandbox. Chưa chạy qua proxy thật tới server game (lượt proxy của gate P5 vẫn còn mở).
- Đã kiểm tra JS, tài nguyên, API, SSE, PNG và ảnh Chrome headless với dữ liệu giả ở 360×640 và 414×896. Chưa thử cảm ứng trên máy thật.

## Kiểm tra offline

```sh
poc/farm/test-mapping.sh         # scheduler / login state machine / error codes
poc/farm/test-packets.sh         # game.jar thật, world/socket/packet queue giả, OS deny-all
poc/farm/test-bridge.sh          # worker UDS thật, guard, config/readback/PNG, credential canary
poc/farm/test.sh                 # profile / daemon / JVM / UDS / HTTP / gate P5
poc/farm/test-p5-network.sh      # relay + sandbox + GCF + expiry + SOCKS5, chỉ TCP loopback giả
poc/farm/soak-offline.sh 5 2     # soak worker thật offline (phút, số worker); build riêng
python3 tooling/check_legacy_descriptors.py   # mọi member legacy khớp descriptor game.jar ghim
node poc/farm/tests/UICatalogTests.js
node poc/farm/tests/UIDailyTests.js
node poc/farm/tests/UITaThuTests.js
node poc/farm/tests/UILoginTests.js
node poc/farm/tests/UIGameViewTests.js
poc/scripts/run-tests.sh all     # regression lifecycle/RMS/network PoC
node --check poc/farm/resources/farm/app.js
python3 tooling/audit_snapshot.py --check
python3 tooling/check_docs.py --matrix
python3 tooling/update_servers.py --check
```

Kết quả farm/bridge/mapping/packet được lưu tại `results/`. Test packet không chứa server game giả nghe TCP: packet được kiểm trong outgoing queue và socket bộ nhớ, bên ngoài vẫn deny-all. Original game SHA-256: `aaf40eba6793fd1ad23c0acf81e73cd7b2fc5eca98ecc85b1a3677c06057d3de`.

## Quan sát P5 live 05/12/2026 — đang nghiệm thu

- Ô 01/GRINDER đăng nhập Bisento, chọn đúng `phanhbuff` level 39; retry đầu do chờ char-list hết hạn, lượt sau vào game. Snapshot có learned support Suishou (ID47/type2/MP30/cooldown12s/range110), Kusenmono (ID49/type4/MP200/cooldown100s/range80). Chưa thử cast bằng scheduler BUFFER với mục tiêu thật.
- Người dùng yêu cầu map14/khu tự chọn. `targetMap=14` lưu trong policy của lượt; ProcessWorker truyền vào task `B.e(-1,map)` và giữ đích khi reconnect, không đổi hash profile/host/port/expiry. Đã kiểm task F=14 bằng packet fixture thật và quan sát game tới map14. Không khai báo hỗ trợ engine remap P7 từ việc này.
- Đã thấy EXP tăng 169; có HP về 0 rồi phục hồi, yên giảm 10.000. Chưa suy ra rate/hiệu quả farm từ mẫu ngắn.
- Tìm được lỗi ảnh đứng: `J2SEMutableImage.getData()` tái dùng PixelGrabber đã hoàn tất. Adapter đổi sang getRGB mới qua FramePixels cho PNG/CRC; test repaint hai màu kiểm ảnh cập nhật và buffer capture độc lập. Không sửa MicroEmulator/JAR gốc.
- Có dừng/rebuild để thêm map đích và sửa frame; chưa đạt một giờ liên tục. Hiệu ứng buff và lượt proxy còn mở.

Quan sát phần thời gian còn lại (chỉ đọc; không tự start/login/approve/gia hạn):

```sh
python3 poc/farm/monitor-p5.py --state /private/tmp/nso-farm-demo --port 8787
```

Ghi file private `p5-evidence/monitor-observations.jsonl`, `monitor-summary.json`, `frame-latest.png`; lấy snapshot mỗi 5 giây, metrics/network audit/frame mỗi phút. Summary tự cập nhật và ghi trạng thái kết thúc khi hết policy/dừng/lỗi; không tự cấp verdict P5 PASS. Các ảnh trước khi sửa frame chỉ phản ánh lần capture đầu của worker, không dùng làm bằng chứng biến động chỉ số.

## Bỏ duyệt lặp theo profile (05/12/2026)

Theo yêu cầu trực tiếp của người dùng, lượt đang mở đã chuyển `profileApprovalRequired=false`. Chỉ cần Lưu → Bắt đầu sau khi chọn tài khoản/vai trò/tùy chọn hợp lệ. Khi đổi account/role/network/party của ô đang chạy vẫn cần Dừng trước, rồi Lưu/Bắt đầu; đây là giới hạn reconfigure của worker, không phải duyệt lại.

UI ẩn nút chuẩn bị/hồ sơ kỹ thuật trong chế độ P5 dùng lại cửa sổ. Preflight API vẫn có để chẩn đoán: không ghi đè policy đã duyệt và không gia hạn; trả P5_READY khi cấu hình hợp lệ. Tùy chọn chưa hỗ trợ (như farBuff/farRevive) chỉ báo lỗi cấu hình, không thu hồi quyền mạng hoặc yêu cầu xác nhận lại tài khoản phụ. Trong mode offline, kể cả có policy được duyệt, preflight không bật mạng. Policy cũ thiếu field vẫn giữ khóa profile cho tương thích; lượt này đã được chuyển rõ ràng theo yêu cầu người dùng.

Hồ sơ dự thảo do UI ghi đè được khôi phục về cửa sổ đã duyệt ban đầu, giữ nguyên 16:51:03, Bisento, slot01 và map14. Không tự đăng nhập profile Quạt buff mới khi nâng cấp daemon. Cấu hình người dùng bật Buff xa/Hồi sinh xa được giữ nguyên để tự điều chỉnh; adapter hiện từ chối hai tùy chọn đó và UI giải thích bằng tiếng Việt. Test hồi quy profile edit/preflight/expiry tại FarmTests và P5NetworkTests.

## Bài thử 1 giờ auto nhóm + buff (05/12/2026)

Người dùng yêu cầu bài thử mới một giờ liên tục, chỉ định phanh117/map15 và đồng ý tạm tắt farBuff/farRevive. Profile gốc được sao lưu private trước khi tắt đúng hai mục xa. Cửa sổ mới cho phép tối đa300s chuẩn bị +3600s đo (`maxSeconds=3900`, bắt buộc `setupGraceSeconds<=300` và `testDurationSeconds<=3600`, tổng khớp); đây là quyết định mới, không gia hạn ngầm lượt cũ.

Adapter thêm telemetry `partyMembers`, `partyCycles`, `buffCastsSent`, `reviveCastsSent`, `lastCastAt/SkillId`, vị trí và HP mục tiêu. Counters xác nhận packet được enqueue, không tự gán hiệu ứng server cho từng packet. Travel BUFFER dùng Runnable `ab(map)`/`aa(zone)` sẵn có của client, không kích hoạt task Tàn sát; descriptor và same-destination/no-grind đã kiểm offline. Script thử chỉ chuyển map/khu bình thường đến mục tiêu nhìn thấy, tuân thủ tầm thật.

Đã quan sát nhóm có phanh117, tới map15/khu5 và gửi buff. Đo bắt đầu 16:35:40 (Asia/Ho_Chi_Minh), dự kiến đủ giờ 17:35:40. Kết quả hiện tại chưa phải verdict hoàn tất. Tệp `p5-evidence/buff-hour-current.txt` trong state trỏ tới thư mục run riêng có `summary.json`, `samples.jsonl`, `frame-latest.png`; script tạm `/private/tmp/nso-buff-hour-runner.py` tự dừng sau đủ giờ/thiếu điều kiện/lỗi và ghi kết quả. Hạn cứng của cửa sổ là17:39:34. Theo dõi chỉ số continuity tách khỏi thời gian chuẩn bị; nếu mất kết nối sẽ ghi và đo lại đoạn liên tục trong giới hạn còn lại, không tự gia hạn.

## Bám theo mục tiêu — đã cập nhật sau khi dừng bài thử theo yêu cầu

Theo quyết định của người dùng, chuẩn bị phần bám theo trong khi bài thử gốc tiếp tục. `buff.followTarget` mặc định false, `followZoneCount` mặc định30 (1–128), `followMap=-1` giữ map hiện tại hoặc chọn map0–255; profile cũ được bổ sung giá trị mặc định, GRINDER tự bỏ follow. UI bản chuẩn bị có mục “Bám mục tiêu: tự tìm khu và đi vào tầm buff”. Sau khi người dùng yêu cầu dừng bài thử và sửa auto buff, bản này được cập nhật vào build chạy; cấu hình ô01 bật followTarget, followMap15, targetName phanh117. Ô vẫn dừng, không tự chạy lại bài thử.

`FollowController` chỉ dùng target hiện diện đúng tên/map/khu. Mất mục tiêu chờ3s rồi tìm khu vừa thấy gần đây rồi quét vòng xáo trộn, mỗi khu một lần trong lượt quét để tránh cùng nhịp với mục tiêu; mỗi request cách tối thiểu6s, chờ ack tối đa12s; chưa xác định được khu từ party reference cũ. Đổi map/khu dùng API client hiện có. Tiếp cận dùng `aM.h(II)Z`, mỗi bước tối đa300px và cách ít nhất1.5s, không di chuyển khi chết/đang chuyển khu/thiếu skill hợp lệ. Sau tiếp cận, SkillScheduler vẫn kiểm tầm thật, MP, cooldown, loại skill và party hồi sinh. Không gửi buff xuyên khu hoặc dựng tầm vô hạn.

Lệnh legacy `bux` tại B.e(String) gọi task `d` với map/khu hiện tại; d.F di chuyển tới target rồi cast và quay lại. Nhãn “Buff Xa” không chứng minh buff xuyên khu. Với người chơi liên tục nhảy khu, tìm lần lượt có thể bỏ lỡ mục tiêu; cần nghiệm thu live và không cam kết bắt kịp mọi lần chuyển.

Kiểm thử an toàn khi có daemon đang chạy:

```sh
poc/farm/test-follow.sh
```

Script luôn build riêng dưới `/private/tmp/nso-poc/build-follow-*` qua `NSO_POC_BUILD_OUT`, kiểm hash JAR active trước/sau, không rebuild `poc/build`. Follow14 + mapping10 + farm21 + packet13 + bridge9 PASS trong build riêng (67 kiểm tra). Packet fixture chờ Display startup và capture transaction dưới lock queue để không lẫn keepalive từ game thread. Kết quả tại `results/follow-last-run.txt`; phần tìm khu/tới map dùng API đã quan sát live; bám theo tự động và tiếp cận mới vẫn cần quan sát vận hành thực tế, chưa chạy lại test live sau lệnh dừng.

Người dùng dừng bài thử tại33 lần gửi buff và chấp nhận kết quả chức năng, nhận định server lag gây văng. Evidence giữ `operatorAcceptance.accepted=true` cùng nhận định do người dùng cung cấp; số đo thực tế dài nhất33m30s, có4 lần retry, không sửa thành số liệu một giờ liên tục. Bộ quan sát/hẹn giờ cũ đã thoát, không thể dừng nhầm lần chạy tiếp.

Bản bám theo giữ tầm/MP/cooldown thật, đợi300ms sau lần di chuyển client nhận trước khi cast, không bật task Tàn sát. Dashboard hiển thị nhóm, số lần gửi buff/hồi sinh và các trạng thái tìm khu/tiếp cận/trong tầm bằng tiếng Việt. Không có thông tin khu trực tiếp của người chơi ngoài tool thì phải dò; không cam kết bắt kịp mọi lần đổi khu.


## Quạt phục vụ nhiều ô được chọn (offline)

`buff.targetSlots` là danh sách ô được tick, cùng server và không chứa chính ô Quạt. Khi thiếu trường mới, `targetSlot` cũ chuyển thành danh sách một phần tử; danh sách mới rỗng được giữ rỗng, không tự chọn mọi ô cùng server. Sau chuẩn hoá, trường cũ được xoá giá trị. Các ô đang được chọn không thể bị xoá hoặc chuyển khác server cho tới khi bỏ tick. Tên mục tiêu cũ không giới hạn danh sách mới; mỗi ô được định danh bằng slot, tên và ID nhân vật đang đăng nhập.

Daemon chia quyền phục vụ giữa các Quạt đang bật, cân bằng khi thêm Quạt và thu hồi gợi ý ở worker cũ trước khi bàn giao. Đổi danh sách mục tiêu được áp nóng vào worker trước khi gửi gợi ý mới. Mỗi gợi ý chỉ chứa vị trí/HP của chính ô, hết hạn sau 5 s; đổi map/khu phải ổn định ít nhất 1,5 s và không còn báo đang chuyển map. Không dùng nhân vật ngoài hệ thống làm nguồn vị trí.

Danh sách từ hai mục tiêu dùng chế độ chuyến đi và điểm chờ. Một mục tiêu giữ cờ `returnAfterBuff` để profile cũ bám liên tục vẫn chạy như trước; thao tác tick ô mới trên UI bật chế độ chuyến đi. Hàng đợi ưu tiên người chết có thể hồi sinh trong nhóm, ô lâu chưa gửi buff nhất, rồi ô gần nhất. Trong một chuyến tối đa 90 s, chỉ ghép các ô cùng map/khu với đích đầu tiên; đếm mỗi skill theo từng mục tiêu. Quạt có thể chờ cooldown thật cho ô tiếp theo trong chuyến; hết MP dự trữ hoặc mất mục tiêu thì quay về. Việc gửi packet vẫn cần nhân vật thật hiện diện đúng tên/ID/map/khu, trong tầm skill; không dùng toạ độ chia sẻ để buff xuyên khu.

Lịch cần buff là **ước tính từ packet đã gửi**, chưa xác nhận hiệu ứng server. Adapter đọc `bj.a:[Lbk;` → `bk.a:Lbs;` và `bk.E:I`; chỉ nhận nhãn thời gian tác dụng/hiệu lực/duy trì có đơn vị `# giây` hoặc `# s`, làm mới sớm khoảng 10 s. Không đọc được thời lượng thì dùng cooldown thật để thử lại, không gán cooldown thành thời lượng hiệu ứng. Ước tính lưu trong bộ nhớ worker; khởi động lại hoặc đổi cấu hình chuyến đi có thể gửi buff lại sớm. Mapping danh sách hiệu ứng nhân vật và xác nhận buff thực nhận vẫn còn mở.

Đổi khu chờ ack tối đa 12 s mỗi lần, giãn 6/12/24 s sau thất bại; sau ba request không thành công thì báo `ZONE_REJECTED`, bỏ đích trong 30 s. Chỉ điều hướng tới khu được chia sẻ, không quét khu khác. Các giới hạn tầm, MP, cooldown và watchdog Tàn sát vẫn giữ nguyên.

Tab Nhóm / Buff có checkbox chọn ô cùng server. Card Quạt hiển thị ô đang phục vụ, map/khu và số mục tiêu còn cần xử lý. Kiểm thử `poc/farm/test-visit.sh` bao gồm queue/migration, bốn JVM giả, packet/option descriptors từ JAR thật, bridge deny-all, P5 với loopback giả và hành vi checkbox/dashboard qua DOM giả. Script build riêng và đối chiếu hash JAR active trước/sau. Chưa chạy live bản nhiều mục tiêu hoặc thay build daemon đang chạy.

## Mapping app → website (06/12/2026)

Panel mỗi ô có tab **Chức năng app**. Sau khi nhân vật vào game, chọn **Điều khiển app** để tạm nhường phiên cho client gốc; không đăng nhập thêm tài khoản. Farm/buff của website dừng điều khiển cho tới khi chọn **Trở lại farm / buff**. Khi trở lại, adapter khôi phục các cài đặt runtime trước lúc nhường quyền và supervisor áp dụng lại profile website. Nếu reconnect trong chế độ app, worker mới vẫn giữ chế độ app, không tự bật lại farm/buff. Nút Dừng vẫn dừng toàn bộ worker.

Mapping sử dụng binary PC đã ghim hash và descriptor có kiểu. Không sửa JAR/source legacy. `NativeApp` đọc menu `ci`/`bZ`, các form MIDP, lựa chọn đơn/nhiều, trường nhập, hộp nhập `ch`/`cg` và command listener thật. Website gửi ID của mục đang hiển thị, không gửi tên reflection hay mã lệnh tuỳ ý. Revision của màn hình chặn thao tác từ form/menu đã thay đổi. Worker đợi MIDP xử lý `setCurrent` rồi mới trả biểu mẫu mới.

| Mục trên web | Nguồn app PC / hành vi |
|---|---|
| Menu auto | `n.R()`; giữ 16 mục gốc, tên, receiver và payload của từng `bZ` |
| Tự động: hỗ trợ / nhặt / đánh quái | Trang canvas `bP.aw(40)`: 29 cờ từ hồi HP/MP/thức ăn tới lọc nhặt, remap, săn TATL, các loại quái, né PK, phân thân và cộng điểm. Đọc/ghi đúng field `aM`, cùng giới hạn như thao tác chạm gốc; `y.ap()` lưu RMS |
| Ngưỡng / cấp | Ngưỡng HP/MP 10–90 theo handler gốc; cấp thức ăn, HP/MP nhặt, đá nhặt/luyện và trang bị dùng đúng các lựa chọn của client |
| Cài đặt app | `n.S()`: các menu thiết lập, nền đen, tinh luyện, tối ưu, ON/OFF |
| PK âm / PK người / Kích yên | Các form `ac`, `W`, `I`; giữ đủ trường và command gốc |
| Danh sách PK / không PK | `M.bu()`, `L.bt()`; thêm/xóa qua các bước form thật |
| Chặn lời mời / danh sách ưu tiên | `J.bq()`, `K.bs()` |
| Cài skill | `V.a()`; giữ giá trị ID `-1` của app |
| Auto nhóm / buff | Form `D.bj()`, `C.bj()`; thay vai trò nhóm cập nhật trường nhập theo `ItemStateListener` gốc |
| Hang động | Form `N`; giờ/phút, đan, hang động và lệnh bài |
| Auto 10 / 20 | `n.V()`; giữ đủ 8 lựa chọn, gồm 6 phái |
| Lọc đồ / chặn tin nhắn | `n.U()`, `n.T()` |
| Hẹn giờ / giữ kết nối | Form `E.a()`, `X` |
| Đập đồ / nâng cấp | Form HTML riêng: chọn trang bị, đá/bảo hiểm, thường/cẩn thận; phí/tỉ lệ theo bảng server; thao tác qua `fW`, `gS`, `ga`, `fb`, `fc` và packet 21 gốc |
| Danh vọng | Form HTML riêng: 10 chỉ số theo món, hoạt động/nhiệm vụ ngày/Tà Thú/hang động; chỉ đọc, yêu cầu thông tin chính nhân vật bằng packet 93 gốc |
| Các trang đồ đạc / nhân vật / bản đồ khác | Màn hình app gốc: click theo toạ độ ảnh hoặc bàn phím / phím mềm trên web |

Các tab PK âm, Hang động, Auto 20 dẫn tới đúng mục tương ứng. Đập đồ/Danh vọng mở form HTML riêng trong Chức năng app; không còn dẫn tới ảnh game để thực hiện hai chức năng này. Phần cấu hình farm/buff cũ giữ schema/giới hạn của adapter; các mục bị khoá ở đó dùng được qua chế độ app nếu client gốc hỗ trợ. Cài đặt bằng nút Lưu của app dùng kho RMS riêng của worker, không ghi vào profile JSON website. Các trường mật khẩu không được đọc trả về HTML.

Chế độ `fake` không có client thật: API trả `APP_UNAVAILABLE_IN_SIMULATION`, không giả lập kết quả mapping. Mapping/handler/readback đã kiểm offline với binary thật, world/socket/RMS bộ nhớ và OS deny-all; chưa nghiệm thu tác dụng của toàn bộ tính năng trên server thật. Không tự start/login/restart các ô để kiểm tra thay đổi này.

Kiểm thử tái lập:

```sh
poc/farm/test-app-mapping.sh
```

Script build riêng dưới `/private/tmp/nso-poc/build-app-*`, chạy kiểm thử native UI, chuyển quyền/reconnect/khôi phục profile, farm/mapping/packet/bridge và 4 nhóm kiểm thử JavaScript; đối chiếu hash JAR đang dùng để bảo đảm không ghi đè build hiện hành. Sau khi dừng daemon/worker cũ, dùng `poc/build.sh` rồi khởi động lại daemon theo chế độ đang sử dụng để nạp API và assets mới.


### Xác minh Đập đồ / Danh vọng trong client PC

- **Nâng cấp đã có sẵn trong game:** `bP.aw(10)` mở trang thường, `aw(31)` mở chế độ cẩn thận. `fW()` chọn đúng trang bị/đá/bảo hiểm, `gS()` và `ga()` trả món về đúng ô hành trang. `fb()` kiểm tra tiền và dư đá; `fc()` giữ xác nhận khóa đồ. `bK.a(aT,aT[],boolean)` gửi **packet 21**, gồm phương pháp, ô trang bị và các ô vật liệu. Web gọi lại các handler này, không tự phát minh gói nâng cấp.
- **Bảng phí/tỉ lệ là dữ liệu server:** `bH.d(DataInputStream)` nạp `W`, `X/Y/Z`, `ab/ac/ad`, `ae`, `af` vào `bP`; web không hardcode giá hoặc tỉ lệ. Form tính theo cách client vẽ: chặn trần `ae` rồi nhân 1,5 cho cẩn thận, cộng phí lượng `af`. Nếu chưa có bảng hợp lệ thì không gửi nâng cấp. Tỉ lệ hiển thị là của client, không phải bảo đảm kết quả server.
- **Danh vọng đã có phần xem trong game:** canvas thông tin nhân vật dùng `bM.am[1..10]` và các field `aM.cJ,cL,cN,cP,cR,cI,cK,cM,cO,cQ` lần lượt cho vũ khí, dây chuyền, nhẫn, ngọc bội, bùa, nón, áo, găng tay, quần, giày. Tiến độ ngày dùng `cH,cS,cT,cY`. Bytecode inbound packet 93 ghi vào đúng các field này; phần decompile handler lớn chưa đầy đủ nên đối chiếu bằng `javap -p -c bH`.
- **Cập nhật danh vọng:** nút Yêu cầu cập nhật từ server gọi `bK.d(String,int)` với tên chính nhân vật và `0` (packet 93). Chờ phản hồi rồi Làm mới số liệu để đọc model mới; không tự báo dữ liệu đã mới ngay khi enqueue request. Form không có ô sửa điểm hay nút auto nhận/trả nhiệm vụ vì chưa tìm thấy engine auto danh vọng riêng trong client PC đã ghim.
- **Bằng chứng runtime offline:** `EquipmentFormTests` dùng game.jar thật, world/hành trang/socket bộ nhớ và bảng server giả. Đã kiểm chọn/trả vật phẩm, giới hạn số ô/bảo hiểm, thiếu tiền/bảng giá, đồ tối đa, thay đổi hành trang, packet 21 chính xác, xác nhận khóa đồ/dư đá, ngăn gửi lặp khi client đang chờ và packet 93 chỉ đọc đúng nhân vật. Không dùng tài khoản/vật phẩm thật, chưa chứng nhận kết quả nâng cấp hay nhiệm vụ trên server thật.

Nguồn: [UI/handler PC](../../legacy/NST_PC_V1/game/bP.case.java), [API packet PC](../../legacy/NST_PC_V1/game/bK.case.java), [parser bảng server](../../legacy/NST_PC_V1/game/bH.case.java), [model vật phẩm](../../legacy/NST_PC_V1/game/aT.case.java), [test tái lập](tests/EquipmentFormTests.java). Chạy lại `poc/farm/test-app-mapping.sh`; build/daemon hiện hành vẫn được giữ nguyên.

## IP riêng qua proxy SOCKS5 (chạy thật)

Trong `--mode live`, ô có `network.group` là một proxy (`proxy-…`) được ghim policy `transport: SOCKS5` thay vì direct:

- Daemon chỉ resolve **host của proxy** thành IPv4. Host server game giữ nguyên dạng tên trong catalog và được gửi cho proxy (SOCKS5 ATYP DOMAIN), để proxy tự resolve. Policy không có IP server game và không chứa mật khẩu. Relay đọc mật khẩu proxy từ Keychain mỗi lần mở kết nối.
- Không có đường direct để fallback. Relay chốt lỗi và đóng. Mặc định ô dừng. Chỉ khi chọn dự phòng và relay báo `PROXY_DOWN`, supervisor mới thử một proxy khác theo Plan F. Sai hoặc thiếu thông tin xác thực luôn dừng.
- Worker vẫn bị `sandbox-exec` chặn mọi INET và DNS, kể cả tới chính proxy. Chỉ relay trong daemon mở socket.
- Kiểm offline (`test-p5-network.sh`): GCF trong sandbox → UDS → relay → proxy SOCKS5 giả có xác thực → server giả. Server giả chỉ nhận kết nối do proxy tunnel; proxy chỉ nhận tên host. Khi giết proxy, relay chốt `PROXY_DOWN` và server không nhận thêm kết nối nào. Sai mật khẩu proxy thì không có kết nối game.
- Chưa thử với proxy thật. Đây là lượt "qua proxy" của gate P5 và cần người dùng quyết định.

## Danh mục map / item / quái (Tra cứu ID)

Không tải danh sách từ Internet. Tên lấy từ chính dữ liệu server gửi cho client, mà client cache trong RMS sau khi đăng nhập (`vjmap`, `vjitem`). Mỗi server có thể khác nhau.

- Định dạng bám đúng loader của client: `bH.c(DataInputStream)` gồm tên map (`cF.bm`), NPC (`cD.a`) và quái (`cC.a`); `bH.a(DataInputStream)` gồm nhãn option (`bP.a`) và mẫu item (`aX`). ID là chỉ số mảng như client gán. `check_legacy_descriptors.py` ghim thứ tự đọc của hai hàm này trong `game.jar`.
- Sau khi một ô vào game, daemon tự đọc cache RMS của worker đó và ghi `catalog/<server>.json` (0600). API: `GET /api/catalog/<server>`. Nhập từ cache có sẵn, không cần mạng: `poc/nso-farmd --import-catalog <thư mục suite-nsotien> --server <tên>`.
- UI: card hiện tên map; "Map điểm chờ" chọn theo tên; "Chỉ nhặt ID" chọn theo tên hoặc ID; nút **Tra cứu ID** tìm map/item/quái/NPC theo tên (bỏ dấu) hoặc theo ID. Server chưa có dữ liệu thì UI giữ ô nhập số như cũ.
- Bisento (cache từ lượt live 05/12): 183 map, 1159 item, 283 quái, 38 NPC; map 14 là "Rừng Aokigahara".

## Hiệu ứng buff thật trên mục tiêu

- Mỗi worker đọc hiệu ứng của **chính nhân vật mình**: `aM.A` gồm các `an` (template `bp.a`, loại `bp.n`, bắt đầu `an.bR`, độ dài `an.a:I` giây, tham số `an.b`). Thời gian còn lại tính giống client: `độ dài − (now/1000 − bắt đầu)`. Snapshot có `effects`.
- Daemon chuyển `effects` của ô mục tiêu vào hint phối hợp của Quạt (`effectsObservedAt`, coi là tươi nếu không quá 5 s).
- Client không cho biết skill nào tạo hiệu ứng nào, nên cặp ghép được học: các lần gửi còn mở tới một mục tiêu (trong 8 s) được ghép với các hiệu ứng mới hoặc vừa được làm mới, theo thứ tự áp dụng. Số lượng phải khớp, thừa thì bỏ. Một cặp phải thấy giống nhau 2 lần mới được dùng. Daemon lưu cặp ghép theo server tại `catalog/<server>-buff-effects.json` và gửi lại mỗi lần phối hợp, nên Quạt khởi động lại không phải học lại.
- Khi đã có cặp ghép và danh sách tươi: chỉ buff khi mục tiêu thiếu hiệu ứng hoặc còn không quá 10 s. Ngược lại vẫn dùng ước tính cũ. Card Quạt ghi "Lịch buff: theo hiệu ứng server" hoặc "ước tính".
- Đã kiểm trên model `an`/`bp` thật của `game.jar` (offline) và bằng logic thuần. Chưa quan sát trên server thật; giả định `an.bR` là epoch giây (client cũng tính như vậy) là INFERRED. Nhân vật ngoài hệ thống không có danh sách hiệu ứng, nên vẫn dùng ước tính.

## Tốc độ farm và số đo soak

- Card hiện EXP/giờ và Yên/giờ trong cửa sổ trượt 60 phút. Cần đo ít nhất 2 phút mới hiện số. EXP chỉ cộng phần tăng trong cùng cấp; khoảng có lên cấp thì bỏ qua (chưa xác minh EXP có về 0 khi lên cấp hay không). Yên là thay đổi ròng. Khoảng mất dữ liệu quá 30 s không được nối. Card cũng hiện thời gian kết nối liên tục và số lần kết nối lại.
- Daemon ghi `metrics/slot-XX.jsonl` (0600, xoay vòng ở 5 MB) mỗi 60 s cho mỗi ô đang chạy: trạng thái, thời gian chạy và kết nối liên tục, số lần kết nối lại, level/EXP/yên/map, tốc độ, hiệu ứng, cùng RSS/thread/FD của worker (`ps`/`lsof`, lấy ngoài lock supervisor). Không ghi tên tài khoản, mật khẩu, token hay địa chỉ mạng. Đây là nguồn số liệu cho bài 1 giờ P5 và soak P6, thay cho script tạm.
- `poc/farm/soak-offline.sh PHÚT SỐ_WORKER` chạy worker game thật (không đăng nhập, sandbox deny-all), gọi snapshot/frame như daemon và đánh giá độ dốc RSS (chỉ xét khi chạy từ 30 phút trở lên) cùng độ trôi thread/FD sau warm-up. Script không kiểm logic trong game hay mạng; phần đó thuộc soak P6.


## Plan E — Lịch ngày và nhiệm vụ Ameji

Trên ô đánh quái, đặt giờ trong từng tab hoặc mở **Lịch ngày** để sắp xếp bằng kéo thả và nút ↑ ↓. Khi chỉnh danh sách, lịch này thay thế giờ riêng trong các tab. **Dùng giờ trong từng tab** khôi phục chế độ cũ. Lịch cũ được chuyển thành các mục theo thứ tự NV ngày, Tà Thú, Hang động và Danh vọng nếu đã bật.

- `schedule.items` nhận `kind` gồm `DAILY`, `TA_THU`, `CAVE`, `REPUTATION`, `REST`, giờ `at` theo HH:MM và `durationMinutes` từ 1 đến 1440. Các mục đã đến giờ chạy tuần tự theo vị trí trong danh sách. Có thể đặt nhiều giờ cho cùng hoạt động. Mỗi cặp loại và giờ chỉ xuất hiện một lần.
- Mốc tính ngày theo múi giờ daemon. Kết quả trong `daily.json` dùng ngày bắt đầu, loại và giờ, giữ tối đa 256 mục mỗi ô. Thời lượng nhiệm vụ tính từ lúc chạy. Khoảng nghỉ tính từ giờ đặt, kể cả qua nửa đêm. Trong lúc nghỉ, nhân vật dừng đánh và về làng map 22, sau đó về bãi cũ. Khoảng nghỉ đã hết sẽ bị bỏ qua.
- Hai nút trên thẻ ô gọi `POST /api/slots/<id>/cave` và `POST /api/slots/<id>/reputation` với `{"action":"start"}` hoặc `{"action":"stop"}`. Sau khi kết thúc, nhân vật trở về bãi theo cấu hình.

### Hang động

**VERIFIED offline** — `w.F()` kiểm tra giờ/phút `N.bp/bo` và cờ hang `N.aR`. Lệnh bài dùng `N.aS`, giờ/phút `N.br/bq`, ID 280. Form N dùng `B.aw` cho đan. Lịch web chạy riêng, không sửa các giờ trong form. `j.h()` chọn map 91, 94, 105, 114, 125 hoặc 157 theo cấp. Auto gọi `j.J()` rồi `B.a(c)` trên ngăn xếp rỗng. `j.F()` gọi `bK.dr()` khi nhóm có hơn một người, cũng là lệnh client dùng để rời nhóm. Auto chặn khởi chạy trong trường hợp này với `CAVE_SOLO_ONLY`. Không có bằng chứng cần phối hợp nhóm trong task này.

**UNKNOWN live** — `aM.cY` khớp nhãn lượt vào hang còn lại của `bM.am[16]`. Chưa xác minh số lượt cấp mỗi ngày, thời điểm server cập nhật, điều kiện vào từng hang hay kết thúc mọi map. `aM.dr` dùng theo dõi tiến độ. Hết lượt thì dừng trừ khi chủ động bật dùng lệnh bài. Mỗi lần bắt đầu chỉ yêu cầu một lệnh bài, chờ lượt tăng rồi mới khởi chạy. Nếu chưa xác nhận, kiểm tra hành trang trước khi chạy lại.

### NV ngày và Tà Thú

`bn.E` phân biệt nhóm nhiệm vụ. `bn.cc` là mã quái. Chưa có model thì báo UNKNOWN. Với mã ngoài 0–254, nhiệm vụ chưa hoàn thành dừng bằng `UNSUPPORTED_QUEST_KIND`. Chưa xác minh menu hủy, vì vậy không tự hủy. Quy ước 255 cần kiểm tra với server.

`v.F()` tự quay về khu lưu trong `c.G`. Khi đã tới map mà không thấy quái sống đúng mã trong `bP.U` và tiến độ đứng yên 3 phút, auto cập nhật khu đích ngay trên task v. Tối đa 5 lần, chỉnh bằng `taThu.waitMinutes` và `taThu.maxZoneTries` (0 để tắt). Chưa xác minh khu server cho phép vào khi tranh Tà Thú.

### Danh vọng Ameji

Chọn trường có Ameji trong tab **Danh vọng** (mặc định map 1). Auto chạy chuỗi nhiệm vụ, tìm mục tiêu theo `aM.D` và `bn`, gọi `B.e(mob,map)`, theo dõi tiến độ rồi về trường trả. Nếu đang giữ nhiệm vụ nhận diện được thì tiếp tục. Chỉ gửi khi tìm thấy tên NPC và đủ hai lựa chọn nhận, trả trong cùng menu. Mỗi thao tác gửi một lần qua `bP.e`. Chờ nhiệm vụ biến mất hoặc đổi sau khi trả hay hủy, rồi nhận nhiệm vụ tiếp theo sau một giây. Không nhận được nhiệm vụ mới sau 15 giây thì kết thúc bằng `NO_QUEST`. Không tự gửi lại yêu cầu chưa được xác nhận.

- Chọn loại muốn bỏ trong **Danh vọng → Bỏ nhiệm vụ**. Mặc định bỏ boss, PK và vật phẩm đắt. Các mục quái thường, quái tại bãi ban đầu, tinh anh, thủ lĩnh, thu thập, vật phẩm hiếm và mua vật phẩm có tùy chọn riêng. Server quyết định thứ tự giao, auto phân loại từ lời nhiệm vụ. Tạm bật nhặt nhiệm vụ khi thu thập và khôi phục cờ đánh, nhặt sau đó.
- Cần một lựa chọn hủy rõ ràng trong menu Ameji. Nếu thiếu hoặc hết hạn mức hủy (mặc định 5 lần mỗi chuỗi), auto dừng. Giữ boss hoặc PK sẽ chờ người chơi xử lý bằng tay.
- Mua vật phẩm Danh vọng mặc định tắt. Cần bật `buyItems`, đặt `maxSpendYen` dương và không đánh dấu bỏ yêu cầu mua. `noBuyFromLevel` chặn từ cấp đã chọn trở lên, mặc định 50. Chỉ mua khi còn thiếu đúng một món với ID rõ ràng, cửa hàng mới mở tại trường, đủ chỗ và đủ Yên. Có thể dùng đường mở shop đã ghi nhận cùng server hoặc mở shop khi báo `WAITING_SHOP`. Không dùng Xu hay Lượng. Nếu không xác nhận được thay đổi Yên và vật phẩm thì dừng. Bộ đếm ngân sách và lượt hủy tính theo lần chạy trong tiến trình, không lưu qua khởi động lại.

**UNKNOWN live** — kiểm thử dùng client thật với menu và nhiệm vụ giả lập. Chưa xác minh từng server có cung cấp đúng menu tĩnh `bf.a`, tên nhiệm vụ chứa “Danh vọng” hoặc “Ameji”, mã quái và map trong model này. Menu động, giao nhiều món, vật phẩm không có ID rõ ràng và lựa chọn phần thưởng chưa được tự động hóa.

### Khảo sát E5

| Hoạt động | Bằng chứng client PC | Đề xuất |
|---|---|---|
| Lôi đài | VERIFIED lời mời `bM.eL`. UNKNOWN engine đấu theo lịch | Chưa bật tự nhận lời |
| Chiến trường | VERIFIED nhãn điểm `bM.w`. UNKNOWN luồng đăng ký và tham chiến | Cần khảo sát thời gian và phe |
| Nhiệm vụ và điểm danh gia tộc | VERIFIED `bM.eU`, `bM.gI` cho trạng thái và lời mời. UNKNOWN thao tác điểm danh | Chờ menu xác nhận |
| Quà online và quà cấp | UNKNOWN handler nhận thưởng riêng trong các task đăng ký ở `B` | Chờ dữ liệu menu và xác nhận nhận quà |
| Sự kiện | VERIFIED `z.toString()` là Auto vpsk, có `z.F()`. UNKNOWN khả năng áp dụng cho từng sự kiện | Khảo sát từng sự kiện |
| Danh vọng | VERIFIED `NativeApp.reputation` đọc chỉ số. Auto Ameji được bổ sung theo yêu cầu riêng | Đối chiếu menu trên server trước khi treo dài |

## Nhiệm vụ hằng ngày (tự chạy theo giờ, xong về map up)

Dùng chính auto nhiệm vụ có sẵn trong client PC, tức task `o` mà lệnh chat `anv` bật (`o.ab(); B.a(o)`). Task này tự đi tới trường/làng, nhận nhiệm vụ của hiệu trưởng (`bP.e(25,1,…)`), đánh quái theo nhiệm vụ (`bn`: map `bS`, quái `cc`, tiến độ `bR`/`a`), trả nhiệm vụ, tối đa 20 lượt mỗi ngày. Bộ đếm `o.g` đồng bộ từ lời hiệu trưởng ("Đây là lần nhận nhiệm vụ thứ N…"). Khi server báo "Hôm nay con đã làm hết nhiệm vụ…", bộ đếm thành 21 và task tự rời ngăn xếp `B.c` (`B.az()`).

- **Chỉ dành cho ô Đánh quái.** Profile có thêm mục `daily`: `{"schedule":false,"time":"HH:MM","returnMap":-1}`. Bật lịch mà thiếu giờ, giờ sai dạng, hoặc bật lịch cho Quạt đều bị từ chối (`DAILY_TIME_REQUIRED`, `INVALID_DAILY_TIME`, `DAILY_GRINDER_ONLY`). Profile cũ được tự bổ sung mục này khi đọc.
- **Chạy:** bấm **Làm NV ngày** trên thẻ ô đang chạy (`POST /api/slots/<id>/daily {"action":"start"|"stop"}`), hoặc tự chạy mỗi ngày từ giờ đã chọn (múi giờ daemon) cho tới nửa đêm. Ô vào game muộn thì vẫn chạy bù trong ngày. Mỗi ngày chạy một lần; kết quả lưu ở `daily.json`, nên daemon khởi động lại không chạy lặp.
- **Luồng (daemon, `DailyQuestController`):** ghi nhớ map/khu đang up (hoặc `returnMap`) → tắt đánh quái, đặt task `o` lên ngăn xếp rỗng → chờ task tự kết thúc → đi về map rồi khu cũ (lệnh `daily travel/zone` của worker, chỉ khi không đánh quái) → bật lại đánh quái bằng đường activate thường.
- **Dừng an toàn:** 5 phút không tiến triển với mục tiêu đánh quái hoặc 10 phút khi chưa rõ loại → `STALLED`; quá 3 giờ → `TIMEOUT`. Cả hai đều gỡ task rồi vẫn về map up. Kết nối lại giữa chừng thì task được đặt lại, bộ đếm đồng bộ lại từ lời hiệu trưởng. Dừng ô hoặc chuyển sang điều khiển từ app sẽ huỷ lượt đang chạy.
- **Đã kiểm offline:** logic thuần (`FarmTests`); luồng đủ với fake worker: tới 06:00 thì chạy, về map up, bật lại đánh quái, không chạy lần 2, giữ qua khởi động lại daemon, ngày sau chạy tiếp. Trên `game.jar` thật (`PacketMappingTests`): task `o` nằm một mình trên ngăn xếp; bộ phân tích lời hiệu trưởng của client (`o.j`, được `bH` gọi khi nhận lời thoại từ server) đặt bộ đếm 7 từ câu thật, và vòng auto thật (`B.run`) tự gỡ task sau câu "đã làm hết". Có thêm UI test `UIDailyTests.js`.
- **Chưa kiểm trên server thật (UNKNOWN):** những loại nhiệm vụ mà auto của client làm được (auto chỉ đánh quái `cc`; loại không có mã quái hợp lệ dừng sớm), đường đi khi nhân vật chưa vào trường, và việc `aM.cS` có đúng là "Hoàn thành NV mỗi ngày: N/20" hay không (INFERRED từ nhãn hiển thị; chỉ để xem, không dùng để điều khiển).
- Hang động và Danh vọng dùng bộ điều phối riêng của Plan E bên trên.

## Truy bắt Tà Thú (tự chạy theo giờ, hết lượt thì về map up)

Dùng chính auto Tà Thú có sẵn trong client PC, tức task `v` ("Auto Tà Thú") mà lệnh chat `att` bật (`v.al(); B.a(v)`). Đọc từ bytecode của `game.jar` đã ghim (VERIFIED bằng `javap` và giải mã chuỗi/hằng số của chính class, không sửa jar):

- Không giữ nhiệm vụ Tà Thú (`aM.a(1)` trả null): nếu đang ở trường (`cF.p(cF.W)`) thì chọn menu hiệu trưởng `bP.e(25,2,0)`, chờ 2 giây rồi đọc lại nhiệm vụ; nếu không thì đi về map 1 trước.
- Có nhiệm vụ (`bn`: quái `cc`, map `bS`, tiến độ `bR`/`a`): tới map nhiệm vụ, đánh quái `cc`, tự dùng bình HP/MP như auto thường. Khi `bR>=a` thì báo "Xong Tà Thú" và tự rời ngăn xếp (`B.az()`). Task này **không** có bước trả nhiệm vụ riêng (khác task `o` của NV hằng ngày gọi `bP.e(25,1,3)`).
- Nếu hiệu trưởng không giao nhiệm vụ, task sẽ gặp lỗi null ở lượt kế tiếp; `B.run` bắt mọi `Exception` nên task cứ thế hỏi lại hiệu trưởng mãi. Vì vậy daemon tự phát hiện trường hợp này (xem dưới).
- Lượt còn lại: `aM.cT`, khớp nhãn "Truy bắt Tà Thú còn: " trong bảng Danh vọng của client (`bM.am[12]`; INFERRED từ thứ tự nhãn, server điền giá trị qua packet thông tin nhân vật).

Cách nối vào hệ thống:

- **Chỉ dành cho ô Đánh quái.** Profile có thêm mục `taThu`: `{"schedule":false,"time":"HH:MM","returnMap":-1}`, kiểm tra giống `daily` (`TA_THU_TIME_REQUIRED`, `INVALID_TA_THU_TIME`, `TA_THU_GRINDER_ONLY`). Profile cũ được tự bổ sung mục này khi đọc.
- **Chạy:** tab cài đặt **Tà Thú**, nút **Làm Tà Thú** / **Dừng Tà Thú** trên thẻ ô (`POST /api/slots/<id>/ta-thu {"action":"start"|"stop"}`), hoặc tự chạy mỗi ngày từ giờ đã chọn. Kết quả lưu chung file `daily.json` (`taThuDate`, `taThuResult`), nên mỗi ngày chạy một lần kể cả khi daemon khởi động lại.
- **Không chạy song song với NV hằng ngày:** đang làm cái này thì bắt đầu cái kia bị từ chối (`QUEST_ALREADY_RUNNING`). Hai lịch cùng tới giờ: NV hằng ngày trước, xong và bật lại đánh quái rồi mới tới Tà Thú.
- **Luồng (daemon, `DailyQuestController` với `Spec.TA_THU`):** ghi nhớ map/khu đang up (hoặc `returnMap`) → worker kiểm tra còn lượt (`aM.cT>0`) hoặc đang giữ nhiệm vụ, nếu không thì từ chối `TA_THU_NO_TURNS` → tắt đánh quái, đặt task `v` lên ngăn xếp rỗng → mỗi lần task tự rời ngăn xếp là xong một lượt; nếu vẫn còn lượt **và** lượt vừa rồi thực sự trừ đi một lượt thì đặt task lại (tối đa 20 vòng); nếu không thì về map rồi khu cũ và bật lại đánh quái.
- **Dừng an toàn:** task chạy mà không có nhiệm vụ quá 90 giây (hiệu trưởng không giao: hết lượt, chưa đủ cấp…) → `NO_QUEST`; 10 phút không tiến triển → `STALLED`; quá 3 giờ → `TIMEOUT`. Tất cả đều gỡ task rồi về map up. Vòng không trừ lượt (ví dụ nhiệm vụ cũ đã xong sẵn) không được lặp lại, nên không có vòng lặp vô hạn.
- **Đã kiểm offline:** logic thuần và luồng đủ với fake worker (`FarmTests`: NV ngày trước rồi Tà Thú, làm hết 2 lượt, về map up, không chạy lần 2 trong ngày, giữ qua khởi động lại daemon, từ chối khi hết lượt, `NO_QUEST` khi không được giao). Trên `game.jar` thật dưới sandbox chặn mạng (`PacketMappingTests`): task `v` thật nằm một mình trên ngăn xếp, đọc được bộ đếm lượt, bị từ chối khi `aM.cT=0` hoặc với Quạt, dừng sạch. UI test `UITaThuTests.js`.
- **Chưa kiểm trên server thật (UNKNOWN):** menu `bP.e(25,2,0)` có đúng nhận Tà Thú trên mọi server TeamObi không; phần thưởng có được trao ngay khi giết Tà Thú hay còn phải trả nhiệm vụ với hiệu trưởng (engine của client không trả, hệ thống làm đúng như engine); Tà Thú ở map đông người / bị người khác giết trước (sẽ rơi vào `STALLED` sau 10 phút).

## Chết thì về làng rồi quay lại (Remap)

Đọc từ bytecode của `game.jar` đã ghim (VERIFIED bằng `javap`; nhãn từ menu Tự động gốc: `aM.bW` = "Remap", `aM.bL` = "Đánh theo nhóm"):

- Task đánh quái `w.F()`: nếu nhân vật chết (`c.a(aM)`: `cz<=0` hoặc trạng thái 14/5) thì **chỉ khi `aM.bW` bật** mới gọi `c.a(true)`; tắt thì `return` luôn, nhân vật nằm chết mãi. Trước đây website khoá Remap ở "chưa hỗ trợ", nên ô Đánh quái chết là đứng yên (đã gặp trên server thật: HP 0 nhiều phút ở map 16 khu 5).
- `c.a(true)`: nếu "Đánh theo nhóm" bật và trong nhóm có Quạt (phái 6) còn sống thì báo "Chờ hồi sinh" và đợi; nếu không thì về làng (`bK.di()`, gói lệnh -9). Sau khi hồi sinh, task `w` tự đi lại map `c.F` và khu `c.G`, là map và khu lúc bắt đầu up (`B.e(-1,map)` → `w.a(-1,map,cF.Y)`).
- Website: mục **"Chết thì về làng rồi quay lại map/khu up (Remap)"** trong Tính năng, chỉ cho ô Đánh quái. Quạt không chạy task của client nên bật cho Quạt bị từ chối (`REMAP_GRINDER_ONLY`).
- Task Tà Thú `v` cũng chỉ xử lý chết khi `aM.bW` bật. Task NV hằng ngày `o` luôn về làng (`c.a(false)`).
- Đã kiểm trên `game.jar` thật dưới sandbox chặn mạng (`PacketMappingTests`): `w.F()` thật với nhân vật HP 0 không gửi gì khi tắt, gửi đúng một lệnh về làng khi bật, task giữ map/khu. **Chưa kiểm trên server thật:** đường đi bộ từ làng về map up.
- **Quạt hồi sinh:** game chỉ cho hồi sinh **đồng đội**, nên Quạt chỉ đi hồi sinh ô Đánh quái khi hai nhân vật cùng nhóm. Nếu không cùng nhóm, ô Đánh quái chết thì Quạt không có skill hợp lệ để dùng và đứng ở điểm chờ. Lập nhóm bằng Nhóm / Buff (tự lập nhóm: ô Đánh quái mời, Quạt xin vào), hoặc bật Remap để ô Đánh quái tự về.

## Thức ăn và hồi phục

- **Tự hồi HP/MP là tuỳ chọn** (trước đây bắt buộc với ô Đánh quái). Client tự kiểm tra: `A.w()`/`A.u()` chỉ dùng bình khi `aM.bq`/`aM.br` bật. Vòng auto `B.aY()` chỉ so ngưỡng `aM.dn`/`aM.do`, rồi gọi hai hàm đó.
- **Tự ăn thức ăn** → `aM.bs`, **Cấp thức ăn** → `aM.dp`. Khi `aM.bs` bật, nhân vật còn sống và không có hiệu ứng thức ăn, phần cập nhật nhân vật của client (`aM.bN()`, chạy cả khi không auto) dùng món thức ăn (item loại 18) đúng cấp `aM.dp` có trong hành trang (`bK.F(ô)`). Cấp hợp lệ là 9 lựa chọn trong menu của client: 1, 10, 20, 30, 40, 50, 60, 70, 90. Dữ liệu item của server Bisento khớp: Cơm nắm, Tempura, Katsudon, Sashimi, Gà quay, Đùi heo sữa, Gà Tây, Tôm hùm, Haggis.
- **Tự mua thức ăn** → `aM.bO`. Trong vòng auto (`B.aV()`), client chỉ mua khi đứng ở trường/làng, hành trang còn trên 1 ô trống, chưa có món cấp đó, và cấp ≤ 50. Ví dụ: lúc làm nhiệm vụ hằng ngày (nhân vật về trường). Client mua 2 phần, hoặc 1 phần nếu đang có hiệu ứng thức ăn. Bật tự mua với cấp > 50 bị từ chối (`FOOD_LEVEL_NOT_BUYABLE`). Cấp ngoài danh sách bị từ chối (`UNSUPPORTED_FOOD_LEVEL`), chỉ khi có bật ăn hoặc mua.
- Đã kiểm trên `game.jar` thật (offline): readback cờ, bình HP/MP không dùng khi tắt, và client ăn đúng món cấp 30 trong hành trang (bỏ qua món cấp 20) rồi không ăn khi tắt. Việc mua chưa quan sát trên server thật (UNKNOWN). Điều kiện `aM.cs > 3` trong `B.aV()` chưa rõ nghĩa.
- **Dùng skill hỗ trợ** → `aM.bt`, **chỉ cho ô Đánh quái**. Client dùng cờ này ở hai chỗ:
  - Khi không có task auto (`B.c` rỗng), `aM.bN()` cứ mỗi 500 ms tự dùng lên bản thân (`bK.dp`) một skill hỗ trợ đã học, đã hồi chiêu xong và chưa có hiệu ứng trên người.
  - Trong task auto (đánh quái, nhiệm vụ hằng ngày), `c.E()`/`c.a(...)` chọn skill hỗ trợ đã hồi chiêu xong để dùng.
  - Với Quạt buff, bộ lập lịch buff chạy khi không có task, nên client sẽ chen ngang. Vì vậy `apply()` luôn ghi `false` cho Quạt, còn kích hoạt Quạt có bật mục này thì bị từ chối (`SUPPORT_SKILL_GRINDER_ONLY`). Dashboard khoá mục này với Quạt (chỉ tắt được).
  - Đã kiểm trên `game.jar` thật: bật thì client tự dùng đúng 1 skill lên bản thân lúc rảnh; tắt, hoặc đang có task, thì không dùng. Sau khi gửi gói cast, client nạp khung hình animation (`aM.cd`). Fixture headless không có khung hình nên test chỉ chấp nhận đúng lỗi đó. Việc dùng skill trong task chưa quan sát trên server thật.

## Màn hình game: kích thước và ẩn thông tin phụ (08/12/2026)

- **Cài đặt → Màn hình** của từng ô: kích thước màn hình game (176×220 gốc, 240×320, 360×640, 480×640, 480×800, 640×360, 800×480, 1280×720) và “Ẩn thông tin phụ”. Áp dụng khi worker khởi động (bắt đầu/chạy lại ô); kích thước khác danh sách bị từ chối (`INVALID_SCREEN_SIZE`).
- Kích thước: worker chạy MicroEmulator với `--resizableDevice W H`; client tự dàn giao diện theo kích thước canvas (`cj.T()/S()` = `getWidth/getHeight`, hệ số zoom 1), nên màn hình lớn hơn thấy nhiều map hơn. Không sửa jar.
- Ẩn thông tin phụ: `LegacyGuardAgent` thay thân `bP.x(LaL;)V` (cột chữ bên trái: biểu tượng hiệu ứng, trạng thái auto, Quái/TA/TL, gợi ý nhiệm vụ, thông báo) bằng `return`, chỉ trong bộ nhớ, ghim theo tên + descriptor + non-static; không khớp thì worker dừng (exit 78). Snapshot báo `hudHidden`; ô bật tuỳ chọn mà game không có bản vá thì dừng với `HUD_PATCH_FAILED`.
- Frame lớn: chỉ lệnh `frame` được nhận phản hồi tới 8 MiB (các lệnh khác vẫn giới hạn JSON 64 KiB).
- **Đã kiểm:** `PacketMappingTests` vá `bP` thật và JVM xác minh được class; offline (sandbox chặn mạng) worker có agent chạy 800×480 và báo `hudHidden=true`. **Live 08/12/2026:** ô 01 chạy 800×480 + ẩn thông tin phụ, vào game, làm xong NV hằng ngày, về Núi Ontake khu 0 và đánh quái; frame 800×480 khoảng 90 KB.

## Chạy trên Linux (P1: nền tảng, 09/12/2026)

Mở lại phạm vi Linux để treo farm trên VPS. P1 chỉ lo phần lõi chạy được và an toàn. Truy cập UI từ xa là P2, systemd và deploy là P3.

- **Cách ly mạng worker:** macOS dùng `sandbox-exec`. Linux chạy mỗi worker trong một network namespace mới (`unshare -r -n`), trong đó chỉ có `lo` và `lo` đang tắt. Socket điều khiển và relay là UDS dạng đường dẫn nên vẫn dùng được. Lệnh exec tại chỗ nên PID của worker giữ nguyên. Nếu host không cho dùng user namespace (sysctl, AppArmor trên Ubuntu 24.04+, seccomp của Docker) thì worker **không chạy** (`LINUX_NETNS_UNAVAILABLE` / `OS_NETWORK_DENY_REQUIRED`), không bao giờ chạy mà không có lớp chặn mạng.
- **Lớp thứ hai trong worker:** trên Linux, `WorkerMain` tự kiểm tra lúc khởi động. Nếu còn interface nào khác loopback đang bật thì thoát (exit 4).
- **Thư mục runtime:** macOS cố định là `/private/tmp/nso-poc`. Linux mặc định là `/tmp/nso-poc`, đổi được bằng `NSO_POC_ROOT` (đường dẫn tuyệt đối, đã chuẩn hoá, tối đa 48 ký tự vì giới hạn độ dài UDS).
- **State của farm:** Linux mặc định là `$XDG_STATE_HOME/nso-farm`, nếu không có thì `~/.local/state/nso-farm` (macOS giữ `~/Library/Application Support/NSO/farm`).
- **Mật khẩu:** Linux không có Keychain. Mật khẩu được lưu thành file `<state>/secrets/<ref>.sec` (quyền 0600), mã hoá AES-256-GCM, gắn với tên ref. Khoá 32 byte lấy từ credential systemd `$CREDENTIALS_DIRECTORY/nso-farm.key` nếu có, nếu không thì dùng `<state>/secret.key`, được tạo với quyền 0600 ở lần dùng đầu. Khoá hoặc thư mục mà nhóm/người khác đọc được sẽ bị từ chối. Lưu ý: khoá nằm cạnh dữ liệu thì chỉ ngang mức file 0600. Muốn chặt hơn thì dùng credential systemd (P3).
- **Script test:** `poc/scripts/platform.sh` cung cấp `deny_network` (sandbox-exec hoặc `unshare -rn`), `NSO_POC_ROOT` và `sha256_of`. Các suite `test-packets/follow/visit/app-mapping/soak-offline` dùng chung file này.

- **Kiểm thử Linux trên Mac:** `poc/scripts/test-linux-docker.sh` dùng image Docker **có sẵn trên máy** (`--pull never`, mặc định `apache/kafka:4.1.2` = Alpine + JRE 21 + `unshare` của busybox). Code được build vào `$NSO_POC_ROOT/build-linux-*`, jar đang dùng không bị đụng tới. Mỗi lần chạy có hai lượt, đều `--network none`, chạy bằng user thường:
  1. Có `seccomp=unconfined` (để `unshare -rn` hoạt động): chạy mọi suite offline, worker thật nằm trong netns riêng, và kiểm tra worker tự thoát khi netns có interface `d0`.
  2. Seccomp mặc định của Docker (user namespace bị chặn): farm phải từ chối chạy worker thật.

  Kết quả ghi vào `poc/farm/results/linux-docker-last-run.txt`.
- **Khác biệt đã gặp trên Linux:** trong netns mới, `NetworkInterface.getNetworkInterfaces()` của JDK ném lỗi vì không có interface nào có địa chỉ. Vì vậy lớp tự kiểm tra đọc `/proc/self/net/dev`. Ngoài ra, khi relay đóng một UDS còn dữ liệu chưa đọc, Linux trả `ECONNRESET` thay vì EOF; test chấp nhận cả hai. Số đo soak trên Linux lấy từ `/proc/<pid>/status` và `/proc/<pid>/fd`.

Trạng thái (09/12/2026):
- macOS: VERIFIED, mọi suite đều PASS.
- Linux: VERIFIED **trong container** (OrbStack arm64, Alpine, busybox `unshare`). PocTests 34, Mapping 10, Follow 14, Visit 19, Farm 43, P5Network 23, Packet 30, cùng NativeControl, NativeApp và Bridge đều PASS. Cả hai kiểm tra fail closed đều PASS.
- PacketMappingTests từng FAIL một lần (`station failed to cast selected burst: DISABLED`), sau đó PASS 5/5 lần chạy lại. Nghi là test phụ thuộc thời gian; test này không bị sửa trong P1.
- Chưa chạy trên VPS thật: Ubuntu 24.04+ chặn user namespace không đặc quyền qua AppArmor, nên khả năng phải thêm profile AppArmor hoặc đặt sysctl. UNKNOWN cho tới khi thử trên VPS.

## Xem dashboard từ xa (P2, 09/12/2026)

Daemon **vẫn chỉ bind `127.0.0.1`**. Trình duyệt ở xa đi qua một lối vào an toàn (SSH tunnel, Tailscale Serve hoặc reverse proxy có TLS). Mỗi lối vào được khai báo bằng `--public-origin`: Host và Origin của nó được thêm vào danh sách cho phép, còn các kiểm tra Host (chống DNS rebinding) và Origin (chống CSRF) vẫn giữ nguyên.

| Cờ | Ý nghĩa |
|---|---|
| `--public-origin https://HOST[:PORT]` | Lặp được, tối đa 4. Chỉ nhận `https`. `http` chỉ được dùng với `127.0.0.1`/`localhost` (SSH tunnel sang một cổng khác). Không nhận path, query, user hay IPv6 |
| `--keep-token` | Giữ `<state>/token` (và `viewer-token`) qua các lần restart, để người dùng không bị đăng xuất khi service khởi động lại. Nếu file token để quyền rộng hơn 0600 thì daemon từ chối chạy (`TOKEN_FILE_PERMISSIONS`). Muốn thu hồi thì xoá file rồi restart |
| `--viewer` | Tạo thêm token **chỉ xem** (`<state>/viewer-token`). Người có token này chỉ GET được thẻ ô, SSE, màn hình game, skill, danh mục, cùng profile và proxy **đã che** (không có tên đăng nhập, ref mật khẩu, host hay user proxy). Mọi thao tác khác trả `403 VIEWER_READ_ONLY`. UI ẩn nút Thêm ô, Proxy, Cài đặt, Chức năng app và Lưu/Bắt đầu/Dừng/Xoá. Khi tắt cờ này, file `viewer-token` cũ bị xoá |
| `--print-links` | In link đăng nhập (toàn quyền và chỉ xem) cho mọi origin từ file token, rồi thoát |

Khi không chạy trong terminal (systemd, nohup), daemon **không in link có token ra log**, chỉ hướng dẫn dùng `--print-links`. Mỗi loại token có giới hạn SSE riêng (admin 4, viewer 6), nên người xem không chiếm hết kết nối của admin.

Ba cách vào:
- **SSH tunnel** (chỉ mình bạn): `ssh -L 9000:127.0.0.1:8787 user@vps`, chạy daemon với `--public-origin http://localhost:9000`, rồi mở link có `http://localhost:9000`. Nếu dùng đúng cổng 8787 ở máy mình thì không cần cờ.
- **Tailscale Serve** (điện thoại, vài người tin cậy): `tailscale serve --bg 8787`, rồi chạy daemon với `--public-origin https://<máy>.<tailnet>.ts.net`. VPS không phải mở cổng public nào.
- **Caddy + domain** (người không cài VPN được):
  ```
  farm.example.com {
      reverse_proxy 127.0.0.1:8787
  }
  ```
  và chạy daemon với `--public-origin https://farm.example.com --viewer --keep-token`. Nên thêm `basic_auth` của Caddy làm lớp xác thực thứ hai. Caddy mặc định chuyển nguyên Host, nên daemon nhận đúng `farm.example.com`.

Ví dụ trên VPS: `poc/nso-farmd --mode live --state ~/.local/state/nso-farm --public-origin https://farm.example.com --viewer --keep-token`, rồi `poc/nso-farmd --state ~/.local/state/nso-farm --public-origin https://farm.example.com --print-links`.

Kiểm thử:
- `FarmTests` "remote access": kiểm tra origin, Host/Origin, token giữ qua restart và quyền file, quyền viewer, dữ liệu bị che, giới hạn SSE.
- `UIViewerTests.js`: chế độ chỉ xem trên UI.
- `poc/scripts/test-remote-caddy.sh`: chạy end-to-end daemon Linux sau Caddy (TLS nội bộ) với image có sẵn trên máy, `--network none`. Kết quả ở `poc/farm/results/remote-caddy-last-run.txt` (13/13 PASS, log không chứa token).

Trạng thái: VERIFIED trên macOS và trong container Linux sau Caddy. Tailscale Serve chưa được thử, nên chưa rõ nó có giữ Host gốc hay không: UNKNOWN. Nếu Tailscale đổi Host thành `127.0.0.1:8787` thì vẫn được chấp nhận, vì Origin vẫn khớp `--public-origin`.

## Treo trên VPS bằng systemd (P3, 09/12/2026)

Hướng dẫn đầy đủ nằm ở [../deploy/README.md](../deploy/README.md): `bundle.sh` → `deploy.sh user@vps` → sửa `/etc/nso-farm/nso-farmd.env` → `systemctl restart nso-farmd`. Unit chạy bằng user `nso` và có hardening. Runtime và state nằm trong `/var/lib/nso-farm`, được giữ lại qua restart. Trên Ubuntu 24.04+, `NSO_POC_UNSHARE=/opt/nso/bin/unshare` cùng profile AppArmor riêng thay cho việc nới lỏng giới hạn user namespace của cả hệ thống. Nếu file này không thuộc root, hoặc nhóm/người khác ghi được, thì worker không chạy.

## Vận hành 24/7 (Plan A)

- A1 — VERIFIED offline: sau 5 phút liên tục trong game, xoá bộ đếm lỗi liên tiếp; tổng reconnect vẫn giữ cho dashboard. Lỗi liên tiếp giữ backoff 2–32 giây và budget cũ, LOGIN_REJECTED chờ ít nhất 30 giây, lỗi terminal vẫn dừng ngay.

- A2 — Bảo trì chờ 5 phút mỗi lần, không trừ retry; quá 8 giờ báo `MAINTENANCE_TOO_LONG`. Tắt autoReconnect vẫn dừng ngay. VERIFIED offline; bảo trì thật UNKNOWN.
  - **Server không báo "bảo trì":** lúc bảo trì server có thể chỉ từ chối kết nối hoặc im lặng. Các lỗi kết nối client không giải thích được (`CONNECT_FAILED`, `LOGIN_TIMEOUT`, `DISCONNECTED`, `LOGIN_REJECTED`) vẫn thử nhanh 5 lần như cũ (2→32 s). Hết 5 lần thì chuyển sang chờ chậm `WAITING_SERVER`: 5 phút mỗi lần, không dừng ô, quá 8 giờ thì báo `SERVER_UNREACHABLE_TOO_LONG`. Đang chờ bảo trì mà gặp lỗi kết nối thì vẫn chờ tiếp trong cùng cửa sổ 8 giờ; ngược lại, thấy chữ "bảo trì" thì đổi nhãn sang bảo trì và giữ mốc bắt đầu. Sự kiện `SERVER_UNREACHABLE_STARTED` / `SERVER_REACHABLE`. Lỗi của chính worker (`WORKER_EXITED`…) và lỗi terminal không đi đường này.
  - **Game yêu cầu chờ:** nếu lời game báo lúc đăng nhập có dạng "chờ/đợi/sau N giây|phút|s" thì lượt thử kế tiếp đợi đúng N + 2 giây (tối đa 30 phút), thay vì vào sớm rồi bị từ chối lại.
  - **Đếm ngược:** daemon gửi `retryInMs` (thời gian còn lại, không lệch đồng hồ giữa trình duyệt và VPS); thẻ ô hiện "Thử lại sau m:ss (lúc HH:MM:SS)", cập nhật theo mỗi nhịp SSE 1 giây.
  - **Log chẩn đoán kết nối:** mỗi lỗi kết nối không giải thích được ghi một dòng JSON vào `<state>/diagnostics/connect-slot-XX.log` (0600, xoay 256 KiB, giữ một bản `.1`, xoá khi xoá ô): giờ theo múi giờ lịch, mã lỗi, pha login, số lần thử, và lời game báo (tối đa 200 ký tự; tên đăng nhập và tên nhân vật bị thay bằng `***`, ký tự điều khiển bị bỏ). File này không qua HTTP, không vào sự kiện hay thông báo. Sau một lần bảo trì thật, đọc file này để biết server báo gì và bổ sung mẫu cho `classifyError`.

- A3 — `--time-zone <IANA>` thắng `NSO_FARM_TZ`; không cấu hình thì giữ múi giờ máy. `/api/info` có `timeZone`, `utcOffset`, `serverTime`; UI hiển thị múi giờ và giờ daemon. ID sai: `INVALID_TIME_ZONE`. VERIFIED offline lịch 06:00 Việt Nam tại 23:00 UTC hôm trước.

- A9 — Nhật ký 200 sự kiện/ô trong RAM, `GET /api/slots/<id>/events?since=<ms>` lọc `at > since` (viewer được xem). Lưu `events/slot-XX.jsonl` 0600, xoay 1 MiB và giữ một bản cũ; lịch sử API tính từ lần daemon chạy, file giữ qua restart. Chi tiết chỉ có số/mã, không có tài khoản/địa chỉ/secret. Vào game, văng, ERROR, bảo trì, chết/sống lại, lên cấp, bắt đầu/kết thúc quest và proxy lỗi đã nối. VERIFIED offline.

- A5 — `support.onBagFull`: `NOTIFY` (mặc định), `STOP_GRIND`, `CONTINUE`; `bagFullBelow`: 0–10 (mặc định 1). Snapshot dùng `aM.b:[LaT;` như ForgeModel: độ dài là tổng ô, null là ô trống (VERIFIED javap/source và packet fixture). Một `BAG_FULL` mỗi đợt đầy, cả ba chế độ đều kết thúc quest sớm với kết quả này; STOP_GRIND dừng đánh tới khi có chỗ trống. UI hiện số ô trống. Không tự bán/cất/vứt. UNKNOWN ảnh hưởng server thật.

- A6 — `deathsLastHour` đếm chuyển HP >0 → ≤0 trong cửa sổ trượt 60 phút, không đếm lại các tick HP 0. `deathLimitPerHour`: 0 (mặc định tắt), 1–60; đạt ngưỡng ghi `DEATH_LIMIT`. `onDeathLimit`: NOTIFY (mặc định) / STOP_GRIND; STOP_GRIND giữ dừng kể cả cửa sổ đã hết, chỉ xoá khi bấm **Bắt đầu lại** trên thẻ (Dừng rồi Bắt đầu) hoặc lưu NOTIFY (Thông báo / tiếp tục). Quest bị ngắt có kết quả DEATH_LIMIT. VERIFIED offline.

- A7 — `support.reviveWaitSeconds` 10–600, mặc định 60. Chỉ grinder Remap ngoài quest, HP ≤0 liên tục quá hạn gửi `returnToVillage` một lần, ghi REVIVE_TIMEOUT; sau 60 giây vẫn chết ghi REVIVE_FAILED một lần. VERIFIED javap `c.a(Z)V`: nhánh nhóm có Quạt sống chờ không hạn; `bK.di()V` dùng chính packet -9. Worker gọi API này, từ chối NOT_DEAD / TRAVEL_IN_PROGRESS (route thread hoặc `a.e:Z` đang bận; `ab.run` hạ cờ này khi xong). Không gọi `cF.iI()` vì hàm đó block. Packet fixture kiểm đúng một -9 lúc chết, không packet lúc sống/đang bận. UNKNOWN: hồi sinh và task w đi lại map/khu trên server thật.

- A8 — Quạt có `buff.reviveSelf=false` (opt-in) và `reviveSelfWaitSeconds=30` (10–600). Khi chết, chặn cast/movement với SELF_DEAD; quá hạn gửi API về làng một lần, sau sống lại dùng FollowController + travel `ab/aa` để về homeAnchor rồi nhả lịch buff. Anchor lấy từ chế độ đang chọn (cột chuyển khu hoặc vị trí bắt đầu); chưa có cột thì chờ WAITING_ZONE_POLE. Giữ buffEnabled để watchdog không hiểu nhầm, không bật task w. `support.remap` cho Quạt vẫn bị từ chối. VERIFIED offline logic, fake worker và packet fixture; UNKNOWN tự về làng/đường về điểm chờ trên server thật.

- A4 — Thông báo mặc định tắt. Admin mở **Thông báo**, chọn kênh, Chat ID Telegram, lưu token bot/URL webhook vào `Secrets` ref `notify`; `notify.json` 0600 chỉ có enabled/kind/chatId/events/includeCharacterName. Chỉ HTTPS `api.telegram.org` hoặc `discord.com`/`discordapp.com`, Proxy.NO_PROXY, không redirect. Luồng riêng, hàng đợi 128, gộp sự kiện cùng ô/mã trong 5 phút (đếm coalesced), tối đa 20 lượt gửi/giờ kể cả lỗi; không retry mạng tự động. Nội dung mặc định số ô, mã/nhãn tiếng Việt, giờ; tên chỉ khi opt-in. Quest DONE không báo; BAG_FULL + CONTINUE chỉ ghi nhật ký. API `/api/notify` GET/PUT, `/credentials` PUT secret, `/test` POST (202 xếp hàng); viewer đều 403. Đổi kênh với secret mới: UI lưu tắt trước rồi lưu secret và cấu hình cuối. VERIFIED với transport/server loopback giả; chưa gửi Telegram/Discord thật: UNKNOWN.

Nghiệm thu live còn UNKNOWN (chỉ người dùng quyết định chạy): một lần bảo trì thật; lệnh về làng khi chết và task w về map/khu up; Quạt tự về làng rồi về điểm chờ; một tin Telegram/Discord thật. Không tự bật thông báo, không start/login/restart ô thật để kiểm.

Rà soát giao nhau: đổi chính sách chết sang STOP_GRIND áp dụng ngay khi số chết đã đạt ngưỡng; không tự nhả dừng vì snapshot tạm thiếu bagFree; lỗi terminal sau bảo trì xoá lý do chờ cũ; quest bị dừng ô/ERROR cũng có sự kiện kết thúc.

Quạt reconnect khôi phục homeAnchor trước snapshot đầu tiên. Nếu bắt đầu khi đã chết mà chưa từng có điểm chờ, sau hồi sinh báo `SELF_HOME_UNKNOWN` và dừng ô để người dùng chọn lại; không tự coi vị trí trong làng là điểm chờ cũ.


## Lên cấp qua nhiều map (Plan B, 09/12/2026)

Mặc định mọi tính năng mới đều tắt; profile cũ được bổ sung field trước khi kiểm schema. Không có bảng map mặc định hay mẫu cộng điểm theo phái. Chỉ bật cho ô Đánh quái; không điều khiển game trong chế độ app.

### B1 / B7 — Bảng cấp và lùi map: VERIFIED offline

Tab **Lên cấp** có bảng tối đa 30 khung không chồng lấn, cấp 1–150, map 0–255, khu −1 hoặc 0–29. `progression={enabled:false,bands:[],checkEverySeconds:60}`; mỗi dòng có `minLevel`, `maxLevel`, `map`, `zone`, và có thể thêm `fallbackMap`. `checkEverySeconds` 1–3600. Khi cấp ổn định ít nhất 60 giây, ngoài quest và app, daemon dừng task đánh quái → API `daily travel/zone` đã có (route `ab/aa`) → activate `B.e(-1,targetMap)` ở đích. Có ít nhất 10 phút giữa hai lần đổi map thành công. Chưa tới đúng map/khu sau 10 phút thì **không dừng ô** (sự kiện `PROGRESSION_FAILED`, có trong thông báo): khoá khung cấp đó 2 giờ (giữ qua restart) và đi về map vừa rời; đường về cũng kẹt 10 phút thì đánh quái tại chỗ. Lùi map (`MAP_LOWERED`) mà không tới được thì không có đích an toàn: dừng đánh quái như khi không còn khung thấp hơn (`DEATH_LIMIT`), ô vẫn chạy. Chuyến tới map do khoá chuyển hướng (không có trong bảng) thất bại thì đánh tại chỗ, thử lại sau 10 phút. Không bật task đánh quái khi còn đang đi.

`daily.returnMap` / `taThu.returnMap = -1` dùng band theo cấp mới nhất, kể cả lên cấp trong quest. Giá trị map cố định vẫn thắng. Ngoài khung đã cấu hình thì giữ map cũ. **Lưu mẫu cho server** ghi `<state>/catalog/<server>-progression.json`; **Nạp mẫu** thay bảng/check interval, giữ cờ bật/tắt của ô. Không tự ghi đè cấu hình của ô khác. API admin GET/PUT `/api/progression/<server>`; viewer chỉ GET.

`support.onDeathLimit=LOWER_MAP` chỉ hợp lệ với progression bật. Đạt giới hạn chết sẽ ngắt quest nếu có, chọn `fallbackMap` hoặc band thấp hơn còn mở; khi còn chết thì chờ theo `reviveWaitSeconds`, dùng API về làng gốc một lần, sau sống lại đi đến đích. Không còn map thấp hơn: giữ dừng đánh quái như STOP_GRIND. Band vừa rời bị khoá 2 giờ; chọn đích qua các khoá liên tiếp, không tự quay lên khi mới reconnect. Khoá, thời gian đổi map và trạng thái nhiệm vụ đầu game lưu riêng trong `<state>/progression-state.json` (0600), gắn với server và hash định danh nhân vật của profile. File không hợp lệ làm daemon từ chối đọc thay vì bỏ khoá. Đổi nhân vật/server xoá trạng thái tương ứng trong RAM; daemon restart không tự chạy ô. Các sự kiện `MAP_PROGRESSED` / `MAP_LOWERED {from,to,level}` chỉ ghi sau khi tới đúng đích và activate được client.

### B2 — Cộng điểm: VERIFIED mapping và packet offline

Khảo sát bằng `javap -p -c` trên game.jar ghim, đối chiếu `B.case.java`, `bP.case.java` và fixture model gốc:

- Hai cờ cuối menu `bP.aw(40)` là `aM.bZ:Z` (tiềm năng) / `aM.ca:Z` (kỹ năng). Vòng `B.run()` chỉ dùng chúng khi `B.c instanceof r` (Auto 20); task `w` đánh quái không dùng. Vì vậy managed worker luôn tắt hai cờ này, tránh RMS cũ tự cộng thêm.
- Màn hình nhân vật dùng `bK.q(II)V` với chỉ số 0–3. Nhãn thật `bM.ap:[Ljava/lang/String;` đọc được là **Sức mạnh, Thân pháp, Thể lực, Chakra**. Điểm dư `aM.cF:I`, giá trị chỉ số `aM.Q:[I`. Profile `points.potentialPlan={str:0,agi:0,vit:0,chakra:0}` là trọng số 0–100 mỗi chỉ số, phải có tổng >0 khi `autoPotential=true`. Không áp preset phái. Mỗi lượt tối đa 10 điểm, giữ phần làm tròn giữa các lượt để tiến dần về tỉ lệ đã nhập.
- Kỹ năng dùng `bK.r(II)V`, tham số template ID và số điểm. `aM.cG:I` là điểm dư, `bj.fg:I` cấp skill, `bj.fh:I` cấp nhân vật cần, `bt.fl:I` cấp skill tối đa và `bt.a:[Lbj;` bảng cấp. `points.autoSkill` đi lần lượt theo thứ tự trên thanh skill đã chọn: skill đầu tiên còn nâng được ở cấp hiện tại nhận điểm (skill đã tối đa hoặc chưa đủ cấp thì chuyển sang skill kế), một điểm mỗi lượt, khi đã học và đủ cấp; không học template mới.
- Worker chờ các chỉ số tăng đủ số đã gửi / cấp skill tăng trước lượt kế. Không có thay đổi được xác nhận sau 30 giây: **tạm dừng riêng loại điểm đó** cho worker hiện tại (`POTENTIAL_ACK_TIMEOUT` / `SKILL_ACK_TIMEOUT` trong `snapshot.pointsPaused`, sự kiện và thông báo `POINTS_PAUSED`, thẻ ô ghi rõ), không gửi lại; ô vẫn đánh quái. Lần kết nối/worker mới thử lại đúng một lượt. `POINTS_SPENT` chỉ tính sau xác nhận model, không coi enqueue là thành công.

Chỉ chạy dưới quyền managed grinder hoặc task nhiệm vụ đầu game; không chen vào NV ngày / Tà Thú. Điểm/kỹ năng vẫn phụ thuộc model server; cần nghiệm thu live trước khi coi việc cộng thành công trên server là VERIFIED.

### B6 / B3 / B4 — Bổ sung Ghi nhận (10/12/2026)

**Trạng thái:** đã viết code, build và test thuần/Node PASS; khảo sát descriptor/bytecode VERIFIED. Các ca mới trên game.jar thật đã viết trong PacketMappingTests nhưng **chưa chạy**: `sandbox-exec` không hoạt động trong sandbox hiện tại; bộ duyệt quyền mở fixture đã timeout hai lần. Không coi auto mua/học/mặc là VERIFIED runtime trước khi chạy `test-observed.sh` và nghiệm thu live. Không sửa jar hay đăng nhập ô thật trong phiên này.

**Ghi nhận:** Chức năng app → Điều khiển app → **Ghi nhận**. Worker theo dõi đúng lời gọi gốc `bK.F(I)V` (dùng item), `bK.b(III)V` (mua) và `bK.a(BIII)V` (menu NPC). Agent đổi tên thân hàm gốc trong RAM, thêm wrapper báo intent bằng số rồi gọi nguyên thân hàm; không sửa packet. Chỉ ghi khi người dùng bật, app đang giữ quyền và không có task auto. Ghi nhận tự tắt khi trả quyền hoặc thay worker; không có username/password/token/payload packet đi vào dữ liệu quan sát.

Một lần chỉ dùng/mặc một món; đợi phản hồi. Chỉ ghép sách → skill khi đúng một cuốn giảm một đơn vị, đúng một skill mới, không mất skill cũ hay đổi item khác; dùng chồng nhau, đổi map/phái/giới tính hoặc quá 30 giây thì không học. Mặc đồ chỉ ghi khi slot trang bị đổi sang đúng template. Thông tin gắn với server, phái, giới tính và SHA-256 metadata template (ID/loại/cấp/giới tính/mô tả). Quan sát không chứng minh cấp tối thiểu: sách tự học từ quan sát mặc định yêu cầu ít nhất cấp của nhân vật lúc dùng thành công; danh sách trắng có cấp do người dùng chọn.

Daemon nhận evidence từ worker, gộp vào `catalog/<server>-observed.json` **0600** (tối đa 2.000 dòng mỗi nhóm). Không có API HTTP để nạp evidence tuỳ ý. Các nhóm `shops`, `books`, `equipment`, `blocked` có schema riêng, không nhận key lạ. Xung đột sách → skill đưa item vào blacklist. Blacklist tồn tại qua restart; **Bỏ khoá các item đã lỗi** là hành động người dùng, không tự retry qua reconnect. Đọc GET `/api/observed/<server>`; xoá blacklist POST `/api/observed/<server>/clear-blocks` chỉ admin. Worker chỉ nhận hint có giới hạn kích thước để không vượt frame điều khiển.

**Cửa hàng — khảo sát xác minh:** `bH` nhận danh sách vào các mảng `bP.v/w/x/y/z/A/D/r…q/E/C/B/J:[LaT;`, cùng `aT.eZ` (shop) và `eQ` (index). Chi tiết từ `bK.o(II)V` được parser đặt vào item và bật `aT.ci`. `aT.eU` là giá xu (một loại shop là xu gia tộc), **`eV` là giá yên**, `eW` là giá lượng. Nhãn Việt thật trong `bM.cO/cP/cQ/cR` lần lượt là “Giá mua: # xu / xu gia tộc / yên / lượng”. `aT.eY` là giá bán, không dùng làm giá mua. Khi mở NPC trong Ghi nhận, worker chỉ đọc mảng mới sau intent mở, yêu cầu chi tiết từng item chưa có (throttle 500 ms) rồi ghi giá. Mở trước lúc bật Ghi nhận thì cần mở lại. Không coi giá 0 hay item chưa tải chi tiết là hàng miễn phí.

**Bình HP/MP:** có thể dùng bình sẵn trong hành trang và bật theo dõi số bình qua `support.potion`. Cấu hình mua bình cũ bị bỏ qua.

**Mua thức ăn:** bật `support.autoBuyFood` để nhân vật tự ăn đúng cấp đã chọn khi hết hiệu ứng. Client gốc mua cấp 1–50 khi có dịp qua làng/trường. Khi chưa có thức ăn trong hành trang, client mua một phần dự phòng nếu hiệu ứng còn, hoặc hai phần nếu cần ăn ngay. Với cửa hàng đã ghi nhận (`support.foodPurchase`), bot mua từng phần đúng cấp bằng yên, kiểm tra trần giá và yên dự trữ. Chỉ mua lúc nhân vật có dịp qua làng/trường, hành trang còn chỗ và đủ yên. Không tự thêm chuyến đi mua.

**Sách:** `combat.books=[{item:ID,minLevel:1,school:6,gender:2}]`, chọn item theo tên catalog từng server của ô; `gender` 2 = cả hai. Chỉ dùng khi `autoLearn=true`, có rule trắng phù hợp hoặc cặp đã ghi nhận, đủ cấp và giới tính gốc. Không tự suy phái từ tên/mô tả. Dữ liệu catalog nay giữ mô tả item để UI hiển thị như gợi ý, không chuyển mô tả thành rule. Cặp đã biết mà skill đã học thì không dùng thêm. Kết quả phải có đúng một skill mới và đúng một cuốn giảm; nếu không, khoá sách và báo. `SKILL_LEARNED` chỉ phát sau xác nhận. Không đọc/ghi packet tự chế.

**Trang bị:** đường nút Sử dụng thật là **`bP.ha()`**, không phải `fM()` (hàm `fM` xử lý nhóm). `ha` kiểm giới tính `aW.z` với `aM.cr`, cấp `aW.A` với `aM.cw`; trang bị chưa khoá đi qua hộp thoại khoá với command gốc dẫn đến `gA()` → `bK.F`. Adapter gọi đúng nhánh này và chỉ xác nhận đúng command khoá mới do `ha()` tạo, không bấm một hộp Yes bất kỳ. Trước khi dùng, tạm dừng task đánh quái; daemon chờ ACK rồi activate lại, tránh đổi chọn túi đồ đồng thời với task.

`equip.autoEquip=false`, `rule=LEVEL_HIGHER`, `allowUpgradeLoss=false`. Chỉ chọn cùng loại, cấp yêu cầu cao hơn và đủ điều kiện client; không đổi món đang mặc đã khoá/có hạn giờ/đang chọn Đập đồ, không dùng candidate đã khoá/có hạn giờ/đang reserved. Phải nhận đủ metadata trang bị trước khi chọn. Nếu món mới có cấp nâng thấp hơn thì bỏ qua trừ khi người dùng bật allowUpgradeLoss. Vũ khí (loại 1) chỉ dùng **đúng template** đã quan sát phái/giới tính hiện tại mặc thành công — chặt hơn suy “cùng loại vũ khí”. Client từ chối hoặc không thấy slot đổi sau 30 giây: blacklist món đó; chỉ phát `EQUIPPED` sau model xác nhận. Không tháo riêng, bán hay vứt đồ cũ. Mặc có thể khoá món mới theo hành vi client.

**Thanh skill:** mặc định giữ cấu hình app; `AUTO` xếp tối đa 5 skill đã học bằng form `V`, ô trống −1. `combat.autoSkillOrder=LEVEL|AREA`; AREA chỉ ưu tiên skill có `bj.fj>1` khi đánh quái thường. `fj` là giới hạn số mục tiêu theo parser `bH` và vòng chọn mục tiêu `c`, không suy AoE từ tầm đánh. Chưa có dữ liệu sát thương được quy đúng cho từng skill nên **DPS vẫn UNKNOWN**, không dùng cooldown hay MP để giả làm DPS.

### B5 — Số liệu gợi ý map: VERIFIED offline

`MapStats` dùng FarmRates theo từng đoạn cùng server/map/khung **1–5, 6–10, …, 146–150**, chỉ khi managed grinder đang chạy và progression bật; ngắt đoạn ở quest, app, mất mạng hoặc đổi map/khung cấp. Mỗi lượt đủ ít nhất 2 phút sẽ lưu một mẫu rồi bắt đầu lượt mới, không lưu lặp các cửa sổ trượt. EXP theo giới hạn của FarmRates: không đoán EXP qua lần lên cấp hay giảm EXP. Chết tính từ chuyển HP >0 → ≤0 quan sát được trong đoạn. Không suy ra lần chết bị thiếu snapshot.

`catalog/<server>-map-stats.json` lưu tối đa 120 mẫu/map/khung và 20.000 mẫu/server. UI **Cập nhật số liệu map** hiển thị EXP/giờ trung vị, chết/giờ theo tổng thời gian và số phút đo cho các khung 5 cấp giao với band đang sửa. API GET `/api/map-stats/<server>`, viewer được xem. Mỗi đoạn đo có dấu cấu hình gồm nhặt, combat/thanh skill thực tế, hỗ trợ, trang bị và có Quạt hay không. Đổi dấu sẽ ngắt đoạn. Summary tách từng dấu; mẫu cũ không có dấu giữ nhóm riêng và không được dùng đề xuất. Nút **Đề xuất bảng từ số liệu** chọn map EXP/giờ cao nhất dưới ngưỡng chết/giờ và đủ phút đo, trong cùng dấu, cho từng khung 5 cấp; không nội suy khung thiếu số liệu. UI hiện bản xem trước, phải bấm Dùng bảng đề xuất rồi Lưu mới áp dụng. **Chép bảng từ ô khác** chỉ cho cùng server và giữ cờ bật/tắt của ô hiện tại. Số liệu fake là mô phỏng.

### B8 — Nhiệm vụ đầu game: VERIFIED task offline

Đã tìm thấy engine: chat thực tế đi qua **`B.f(String)`**, không phải `B.e(String)` (hàm `e(String)` là kiểm tên trong nhóm). `as10` tạo `q`, `as20` tạo `r extends q`; các lệnh theo phái tạo `r(int)`. `q.F()` tự nhận/trả/đi map theo model nhiệm vụ; `r.d(aM)` kết thúc khi chỉ số nhiệm vụ `aM.cs ≥17`, có các nhánh nhiệm vụ cấp 15/20, học/dùng đồ và nâng cấp đồ. Đây là engine nhiệm vụ đầu game, không phải auto toàn bộ chính tuyến cấp cao.

`newCharacter={enabled:false,untilLevel:20,school:0}`: chỉ bật khi progression bật cho grinder; cấp dừng 2–20, ID phái 0–6. 0 giữ quyết định của task gốc. Khi `aM.cs=9`, phái `be.E=0` và nhân vật còn sống, daemon dừng ở `WAITING_SCHOOL_SELECTION`, phát `SCHOOL_SELECTION_REQUIRED` một lần, không coi quest đã xong. Thẻ ô có chọn ID phái 1–6; POST `/api/slots/<id>/school` chỉ hợp lệ khi ô đang chờ, cập nhật profile rồi chạy tiếp constructor `r(int)` gốc. Thông báo qua Notifier vẫn opt-in; ID 1–6 được truyền đúng constructor, không tự gán phái theo suy đoán. Controller dùng Spec `MAIN_QUEST`, chờ task tự rời stack hoặc đạt cấp đặt trước, dừng task, về band hiện tại rồi activate đánh quái. Có giới hạn không tiến triển 10 phút / toàn lượt 3 giờ như quest ngày; kết quả và sự kiện `MAIN_QUEST_STARTED/FINISHED`, trạng thái hoàn tất giữ qua restart. Khi muốn chạy lại, đổi cấu hình nhiệm vụ đầu game và lưu. Task gốc có hành động dùng/mua/nâng đồ nhiệm vụ; người dùng cần xem lựa chọn này trước khi bật.

### Kiểm thử và nghiệm thu

Chạy `poc/farm/test-progression.sh`: build riêng vào runtime root, không đổi jar daemon đang dùng; ProgressionTests, FarmTests, PacketMappingTests (game.jar thật trong sandbox deny-all), toàn bộ UI*Tests.js. Các gate khác: `python3 tooling/check_legacy_descriptors.py`, `python3 tooling/audit_snapshot.py --check`, `python3 tooling/check_docs.py --matrix`. Kết quả offline ở `results/plan-b-last-run.txt`.

**UNKNOWN live:** đường map/khu khi lên cấp và sau chết; quest lên cấp rồi về đúng band; thời gian khoá map qua reconnect; cộng tiềm năng và nâng skill được server xác nhận; thanh skill được dùng trong đánh thật; task `as20` theo dữ liệu server. Không start/login/restart ô thật trong phiên triển khai này. Phần Ghi nhận/mua/học/mặc mới chỉ được compile, kiểm schema/store/controller thuần/Node và bytecode tĩnh; test packet/runtime mới đang chờ quyền mở sandbox. Không dùng báo cáo Plan B cũ làm evidence cho phần mới.


### Kiểm thử phần Ghi nhận

`poc/farm/test-observed.sh` build riêng, kiểm hash jar daemon giữ nguyên, chạy ObservedTests/NativeControl/Mapping/Farm/Progression, PacketMappingTests + NativeApp/EquipmentForm dưới sandbox deny-all, Bridge và toàn bộ test UI. Bộ fixture mới kiểm wrapper không đổi packet, cửa hàng mới/yên/trần/dự trữ, sách unique/ambiguous/no-ack và bảo vệ trang bị. `ObservedTests` thuần và UIObservedTests đã PASS; chạy game.jar thật vẫn **NOT RUN** trong lượt này vì bộ duyệt quyền timeout. [Báo cáo kiểm thử riêng](results/observed-last-run.txt) phân biệt rõ phần PASS với phần chưa chạy; jar và source gốc phải qua audit như cũ.

Mẫu tiềm năng do người dùng lưu theo server/phái: GET/PUT `/api/point-templates/<server>/<0..6>`, file `catalog/<server>-potential-templates.json`, 0600. Không có preset cộng điểm “chuẩn” theo trí nhớ trong backend Java. Các tuỳ chọn mua/học/mặc mới đều mặc định tắt ở schema; bật mua/học/mặc chỉ dành cho grinder, dữ liệu thiếu/khác server hay item lạ không được dùng để tự quyết.

## Giao diện sáng & Preset Cày chay theo phái (12/2026)

- **Giao diện sáng (`style.css`):** Chuyển toàn bộ dashboard sang nền sáng (`color-scheme: light`) độ tương phản cao, chữ rõ ràng để chỉnh cài đặt nhanh; giữ vùng xem game tối để nổi bật khung hình pixel. Chế độ viewer (`body.viewer`) tiếp tục ẩn toàn bộ nút ghi/chỉnh sửa.
- **Trải nghiệm tổng quan & người mới (`index.html`, `app.js`):**
  - Thanh KPI tổng quan trên đầu trang (đang chạy, ô cần chú ý — bấm để lọc, tổng EXP/giờ, tổng Yên/giờ), chuyển đổi **Thẻ / Bảng**, tìm kiếm nhanh theo ô/nhân vật/server/phái, nút **Bắt đầu / Dừng** trực tiếp trên thẻ và hàng loạt (**Bắt đầu danh sách / Dừng tất cả**), **Nhân bản ô**, tab **Nhật ký** đọc `/api/slots/<id>/events`, khối gập cho các mục chưa hỗ trợ, và hộp thoại **Hướng dẫn** 3 bước.
- **Preset Cày chay theo 6 phái (`CLASS_PRESETS` trong `app.js`):**
  - Khi tạo ô mới trong dashboard, giao diện tự nạp preset Cày chay cho **Kunai (ID 3 · Ngoại công/SM)**; người dùng chọn một trong 7 preset (**Kiếm 1, Tiêu 2, Kunai 3, Cung 4, Đao 5, Quạt Chiến 6, Quạt Buff 6**) theo đúng bảng `aM.V()` (`1, 3, 5` Ngoại công · Sức mạnh; `2, 4, 6` Nội công · Chakra) để áp nhanh thông số hồi HP/MP, thức ăn mua bằng yên (tự chọn cấp ≤ 50 theo cấp nhân vật hoặc mặc định 30), Remap, giới hạn chết 10/giờ, tự cộng tiềm năng/skill (`AUTO` AREA/LEVEL), nhặt đồ và lịch NV ngày / Tà Thú.
- **Thay trang bị theo chỉ số thực (`LegacyInventory.Option` + `EquipmentScore`):**
  - Đọc trực tiếp các dòng chỉ số từ `aT.F` (`aU` → `bq.E/a/n`) với đúng điều kiện kích hoạt theo cấp nâng (`+4/+8/+12/+14/+16` và dòng ẩn `type=2, n=1`) như `bP.case.java`.
  - Hỗ trợ `equip.rule = SUSTAIN_MP_HP` (mặc định trong preset, giữ nguyên `LEVEL_HIGHER` cho profile cũ): ưu tiên MP > HP > Công đúng hệ phái > Thủ, và bật `keepHpMp` để không bao giờ lấy đồ cấp cao hơn bị thiếu HP hoặc MP (ví dụ 4x chỉ có MP) thay đè lên đồ 3x có đủ cả HP + MP.
- **Auto đập đồ theo cài đặt (`AutoUpgradePlanner` + `AutoUpgradeController` + `POST /api/slots/<id>/forge`):**
  - Client gốc chỉ có giao diện đập tay (`bP.aw(10)` / `fb()` / `fc()` / packet 21, trừ bước nhiệm vụ `Auto 20` trong `r.java`). Bộ tự động mới chọn trang bị dưới `targetLevel`, chọn tổ hợp đá ≤ `maxStoneLevel` ít lãng phí nhất để đạt trần tỉ lệ của từng cấp theo bảng server (`W`, `X/Y/Z`, `ab/ac/ad`, `ae`, `af`), hỗ trợ Cẩn thận/Bảo hiểm, dự trữ yên/lượng, chặn khoá đồ chưa khoá/dư đá trừ khi bật cờ cho phép, và dừng khi đạt `maxAttempts` hoặc `stopOnFailStreak`.
  - **Kiểm thử:** `EquipForgeTests.java` (pure logic, `Profiles`, `FarmDaemon` API + chạy với `game.jar` thật trong sandbox deny-all) và toàn bộ 15 suite `UI*.js` (gồm `UIPresetsTests.js`, `UIEquipForgeTests.js`) đã VERIFIED offline. Thao tác đập đồ và thay đồ trên server thật vẫn cần người dùng nghiệm thu live.

## Chơi trực tiếp trên web, mod và tài khoản

Tính năng bổ sung cho phép chơi game trực tiếp trên trình duyệt ở một tab riêng (`/play.html#slot=XX`) mà không cần tải JAR về điện thoại, vẫn giữ được đầy đủ auto của ô đó chạy song song.

### 1. Người dùng web và phân quyền
- Tạo hoặc cập nhật tài khoản web bằng CLI (mật khẩu đọc từ terminal/stdin, lưu băm PBKDF2-HMAC-SHA256 210.000 vòng trong `<state>/users.json`, không bao giờ truyền qua tham số dòng lệnh):
  ```sh
  poc/nso-farmd --state /private/tmp/nso-farm-demo --add-user admin1 --role admin
  ```
- Có 3 vai trò:
  - `admin`: toàn quyền (tải/xoá mod, quản lý tài khoản game, quản lý người dùng web, proxy, thông báo, mọi ô). Token admin bootstrap trong `<state>/token` giữ nguyên.
  - `player`: được đăng nhập web, xem danh sách mod và danh sách tài khoản rút gọn (chỉ tên gợi nhớ + server, ẩn username/mật khẩu), bấm **Chơi** để mở ô mới thuộc sở hữu của mình, và điều khiển/cài đặt auto trên các ô do mình tạo; bị chặn truy cập các ô của người khác và mọi API quản trị.
  - `viewer`: chỉ xem (allowlist GET hiện có), dùng `viewer-token` hoặc tài khoản vai trò `viewer`.
- Phiên đăng nhập lưu trong bộ nhớ (hết hạn sau 12 giờ, tự thu hồi khi đổi mật khẩu/vai trò hoặc xoá user) và có giới hạn thử sai (tối đa 5 lần/user/60 giây, 30 lần toàn cục/60 giây → `LOGIN_RATE_LIMIT`).

### 2. Tải mod qua web và quy tắc tương thích (fail closed)
- Chỉ `admin` được tải mod `.jar` qua mục **Mod & Chơi trực tiếp trên web** (`POST /api/mods`, `Content-Type: application/java-archive`, giới hạn 16 MiB) hoặc xoá mod chưa gán cho ô nào (`DELETE /api/mods/<sha>`).
- Trước khi lưu vào `<state>/mods/`, `ModCompat` mở JAR trực tiếp (không nạp class) để kiểm:
  - `META-INF/MANIFEST.MF` có `MIDlet-1` (class tồn tại trong JAR) và `MIDlet-Name` (tên suite RMS là `suite-<MIDlet-Name>`, **INFERRED** từ `FileRecordStoreManager.getSuiteFolder()` của MicroEmulator).
  - Toàn bộ member descriptor trong `poc/farm/resources/farm/legacy-members.json` (khớp bởi `tooling/check_legacy_descriptors.py --check-manifest`).
  - Các đích patch trong RAM của `LegacyGuardAgent` (`bv.s`, `bP.x`) và `ObservedPatch` (`bK.F`, `bK.b`, `bK.a`).
- Mod không khớp bị từ chối fail closed với mã `409 MOD_INCOMPATIBLE` kèm danh sách member thiếu; bản copy nguyên vẹn của `game.jar` bị từ chối với `MOD_IS_BUILTIN` (dùng luôn mục `game.jar (gốc)` có sẵn).
- Lưu ý: kiểm tra trên mới xác minh cấu trúc bytecode/descriptor offline (**VERIFIED** offline). Hành vi thực tế của mod tuỳ chỉnh trên server thật vẫn là **UNKNOWN / INFERRED** cho tới khi người dùng nghiệm thu live. Chạy mod tuỳ chỉnh thật yêu cầu daemon ở chế độ `--mode live` (không dùng `--mode offline`/`p5`).

### 3. Tài khoản game dùng chung
- `admin` quản lý danh sách tài khoản game tại nút **Tài khoản game** (`<state>/accounts.json`, mật khẩu lưu trong `Secrets` với ref `account-acc-<id>`).
- Khi chọn tài khoản có sẵn trong cài đặt ô hoặc khi bấm **Chơi**, profile ô trỏ `account.accountRef` sang tài khoản đó và khoá sửa thủ công các trường `server`/`username`/`characterName`/`password`.

### 4. Chơi trực tiếp trên web (`/play.html#slot=XX`)
- Nút **Chơi** trên mỗi dòng mod gọi `POST /api/play` tạo một ô trống mới (`01`..`16`) gán mod + tài khoản đã chọn, khởi động ô và mở link `/play.html#slot=XX` ở tab mới; các ô auto khác chạy độc lập, thao tác tay không tạm dừng auto của ô.
- Luồng hình liên tục `GET /api/slots/<id>/stream?fps=5|10|15|20` (mặc định 15 FPS, nhớ theo trình duyệt, bản ghi 4-byte độ dài big-endian + PNG chỉ gửi khi đổi frame, keepalive 0-byte mỗi 2 giây) vẽ lên `<canvas>`.
- Điều khiển thật (`play-key`, `play-pointer`, `play-release`, giới hạn 40 lệnh/giây mỗi ô, worker tự nhả phím giữ quá 15 giây):
  - Bàn phím: mũi tên (`UP/DOWN/LEFT/RIGHT`), `Enter`/`Space` (`FIRE`), `0`–`9` và numpad, `*` (`STAR`), `#` (`POUND`), `F1`/`Q` (`SOFT1`), `F2`/`E` (`SOFT2`); nhả toàn bộ khi mất focus/chuyển tab (`blur`/`visibilitychange`).
  - Chuột/chạm: `pointerdown` / `pointermove` / `pointerup` trên `<canvas>`, cộng thêm bàn phím ảo cho điện thoại.
- **Kiểm thử offline (`poc/farm/test-mods.sh`):** chạy `ModPlayTests`, `FarmTests`, `MappingTests`, `node --check` và toàn bộ 18 suite `UI*Tests.js` (bao gồm `UIPlayTests.js`, `UIModsTests.js`) ở chế độ fake/offline với build cô lập; log lưu tại `poc/farm/results/mods-last-run.txt`.


## Plan C · Đánh quái và hành trang

- **Nhặt / Lọc** có các nhóm Yên, bình, đồ, đá, nhiệm vụ và SVC. `B.b(aW)` đọc `aM.bR/bP/bT/bQ/bU/bV`, ngưỡng `eC/eD/eF`. `loot.filter` khác rỗng thay toàn bộ nhóm. Do `c.h` có nhánh nhặt đặc biệt, wrapper trong bộ nhớ kiểm tra thêm `bK.Q(I)` theo mã vật rơi trong `bP.S`. Không sửa JAR gốc.
- **Tính năng → Khi hành trang đầy → Tự dọn** sử dụng `inventory.whenFreeBelow` (dưới 3 ô theo mặc định). Cần chọn một hành động trong **Nhặt / Lọc** và danh sách tương ứng. `NONE` là mặc định. `keep` luôn ưu tiên. Không xử lý đồ khóa, có hạn, đã nâng cấp, đang mặc hoặc đang dùng trong giao dịch. Bán và vứt cả chồng, không thể hoàn tác.
- `FarmTrip` dừng đánh trước khi đi. Bán tại làng qua `bK.s(II)`, cất qua `bK.E(I)`, vứt tại bãi qua `bK.R(I)`. Xác minh ô, đối tượng và thông tin món trước mỗi lần gửi. Chỉ tiếp tục khi ô trống và số ô trống tăng một. Không xác nhận trong 15 giây thì tạm dừng. Không tự gửi lại lệnh. `INVENTORY_CLEANED` đếm số ô đã xác nhận theo sold/stored/dropped. Không sắp xếp túi trong lúc dọn.
- **Tàn sát** cần bật ít nhất một loại quái. `w.F` lấy mặt nạ từ `aM.bG/bH/bI`. `c` đọc `bM` (TATL), `bK` (đổi khu, không đổi map luyện), `bY` (phân thân), `bJ` (né gần) và `bL` (nhóm). Chỉ đi theo trưởng nhóm nhìn thấy cùng bãi. Plan B vẫn chọn map luyện.
- `B.aw` gọi `c.D()` theo thứ tự bốn mẫu đan gốc. `B.aU` đọc `aM.bN` khi không đủ MP. `B.aq` cho phép `c.a(true)` hồi sinh bằng Lượng khi còn Lượng, bật cả Remap cho worker. Tất cả mặc định tắt. Không bật cho Quạt.
- **Xử lý PK** dùng tín hiệu đối phương có `dh` trỏ tới ID nhân vật (thông báo 68). Né tại cửa map xét người có thể tấn công trong phạm vi 120 mỗi trục trong 5 giây đầu bãi/khu. `combat.onPk` có NONE, CHANGE_ZONE và RETURN_VILLAGE (về làng rồi tạm dừng). Giãn cách 120 giây. Không suy luận PK từ tụt HP.

Kiểm thử offline qua `poc/desktop/test.sh`, FarmTests, UISettingsTests và kiểm tra descriptor. Chưa nghiệm thu live. Các điểm cần kiểm tra nằm trong [bàn giao Plan C](../../docs/roadmap/review-2026-12/C-danh-quai-con-do.md).

## Plan F · Tài khoản và mạng

- **Tài khoản & mạng** mặc định dừng khi proxy hỏng. Chọn proxy hoặc Tự gán rồi chọn **Đổi proxy còn chỗ** để bật `network.failover=NEXT_PROXY`. Chỉ lỗi `PROXY_DOWN` do relay chốt mới được chuyển. Worker cũ phải đóng trước khi ghi chính sách SOCKS5 mới cho đúng một đích. Không chuyển sang mạng chung. Tối đa 3 lượt trong 24 giờ mỗi ô, tránh proxy nghi lỗi trong 30 phút. Dừng rồi bắt đầu lại dùng proxy gốc. Xem số ô đang dùng và thời điểm hết nghi lỗi trong **Quản lý proxy**.
- **Giờ nghỉ tài khoản** dùng múi giờ daemon. Tối đa 24 khoảng qua đêm hoặc trong ngày. Số giờ tối đa mỗi ngày bằng 0 là không giới hạn. Độ lệch 0–30 phút dịch cả hai đầu cùng một lượng mỗi ngày. Mặc định không có khoảng nghỉ, không dịch giờ. Hạn mức cộng thời gian worker hoạt động của các ô dùng cùng server và tài khoản, kể cả lúc đăng nhập. Lưu vào `limits.json` mỗi 30 giây và khi dừng. Nếu mất điện có thể mất phần thời gian chưa ghi. Khi nghỉ, ô đóng worker, giữ yêu cầu chạy và không tăng retry. Khởi động lại daemon vẫn cần người dùng bấm chạy. **Lịch ngày → Nghỉ** giữ nhân vật ở làng. Nút **Chuyển sang nghỉ thoát game** chuyển mục đó thành khoảng nghỉ ngoại tuyến, cần bấm Lưu.
- Cảnh báo IP tính theo số ô đã cấu hình dùng mạng chung trên từng server. Mặc định cảnh báo từ ô thứ tư. Đặt thuộc tính JVM của daemon `-Dnso.farm.sharedWarningThreshold=3` để chọn ngưỡng. Cảnh báo không chặn chạy.
- **VERIFIED offline** qua FarmTests, MappingTests và P5NetworkTests với máy chủ và hai proxy loopback. Đã thử hết hạn mức, khởi động lại, lỗi xác thực và giữ đường hầm. **INFERRED** nhận diện lời thoại yêu cầu nâng cấp có dấu hoặc không dấu. Khi gặp `CLIENT_VERSION_REJECTED` ô dừng, ghi sự kiện lỗi, không tự đổi version. **UNKNOWN** câu trả lời thật của server và trường hợp chỉ đóng kết nối, không suy ra đổi phiên bản từ mất kết nối.

## Plan G · Dashboard

Chọn **Tất cả → Bảng** để xem chung các ô, bấm tiêu đề để sắp xếp. Trình duyệt nhớ chế độ Thẻ hoặc Bảng. Quản trị viên đánh dấu các ô cần điều khiển rồi chọn Bắt đầu, Dừng, NV ngày hoặc Tà Thú. Bắt đầu theo lô cách nhau 3 giây. Lỗi hiển thị theo từng ô. **Dừng tất cả** yêu cầu xác nhận và gồm cả các ô bị ẩn bởi bộ lọc.

**Nhật ký** nhận tín hiệu cập nhật từ SSE, cho lọc theo nhóm và dùng múi giờ daemon. Biểu đồ lấy mẫu 24 giờ theo 5 phút hoặc 7 ngày theo giờ. API `GET /api/slots/01/metrics?hours=24` chỉ trả số, đọc file hiện tại và một file xoay vòng, mỗi file tối đa 5 MiB. Dữ liệu có thể ngắn hơn 7 ngày. Online ước theo số mẫu trong game mỗi phút. Số lần chết tính theo thay đổi bộ đếm giữa các mẫu. Không nối đường biểu đồ qua khoảng trống. Viewer chỉ đọc, player chỉ xem lịch sử ô mình sở hữu. Thông báo trình duyệt mặc định tắt, cần cấp quyền và giữ tab mở. Chỉ báo lúc chuyển sang lỗi, đầy túi hoặc vượt giới hạn chết.

**VERIFIED** qua bytecode game.jar và đối chiếu lớp bP của PC. `bP.a(JZ)V` trừ lần lượt bảng `bP.c:[J` khỏi EXP tổng rồi lưu cấp vào `aM.cw:I` và phần đã đạt vào `aM.at:J`. Ẩn % khi không có dữ liệu hợp lệ. ETA chỉ hiện khi có ít nhất 600 giây đo và EXP/giờ dương. **UNKNOWN** sai số trên server thật.

**Nhân bản** xóa tên đăng nhập, nhân vật, liên kết tài khoản và không sao chép mật khẩu. Trong **Mẫu cấu hình và tệp JSON**, quản trị viên lưu mẫu từ bản đã ghi của ô. Mẫu ở `templates/*.json` với quyền 0600. Tệp xuất và mẫu loại bỏ tài khoản, vai trò, mạng, nhóm, các đích buff và mật khẩu. Chỉ áp những nhóm đã chọn. Nhập tệp tối đa 64 KiB, kiểm tra qua Profiles.validate, xem lại rồi bấm Lưu. Có thể áp nóng hỗ trợ, combat, loot, buff, lịch, giới hạn, lên cấp, nhân vật mới và nhiệm vụ. Các mục còn lại như màn hình, mạng, vai trò, tài khoản, đập đồ và điểm cần dừng ô trước khi lưu. Đổi cấu hình an toàn sẽ được gửi khi worker có thể nhận applyConfig.

## Plan H · Kiểm tra và vận hành

- `python3 tooling/update_servers.py --check` kiểm schema và SHA-256. Dùng `python3 tooling/update_servers.py /đường/dẫn/mới.json` để in thay đổi và cập nhật hai file. Kiểm thủ công chủ sở hữu trước khi đổi cờ verified. Công cụ không tra DNS. Build lại để đóng gói danh mục mới.
- `bash poc/farm/repeat-packets.sh 30` đạt 30/30 trước khi sửa. Sau lượt đầu 50/50, suite tổng hợp phát hiện một lần FOLLOW_INVALID_POSITION. **VERIFIED** vòng cập nhật `a.run()` đọc `a.k:Z` và thoát tại offset 577. Test đợi màn hình đăng nhập, cho vòng đó kết thúc trong JVM test rồi mới đặt tọa độ giả, tách đồng hồ cooldown và bắt gói dưới khóa hàng đợi. Không sửa vòng game thật. Lặp lại bằng `bash poc/farm/repeat-packets.sh 50`. Xem [kết quả macOS](results/packet-repeat-50.txt). Linux cần Docker đang chạy và image đã có sẵn với `NSO_PACKET_REPEAT=50 bash poc/scripts/test-linux-docker.sh`.
- **VERIFIED** vòng MicroEmulator vẫn vẽ. Listener đếm lần vẽ, chỉ sao chép điểm ảnh và mã hóa PNG khi có yêu cầu. Daemon không định kỳ chụp khung hình cho SoakRecorder. Bài đo tải chủ động lấy một ảnh mỗi 2 giây. Xem [đo tài nguyên](../deploy/README.md) và [checklist live](../../docs/runbooks/live-acceptance-checklist.md).
