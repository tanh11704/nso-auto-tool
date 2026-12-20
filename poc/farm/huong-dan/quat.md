# Quạt buff và tổ đội

[← Danh mục chức năng](../README.md) · Farm và vật phẩm

Tạo ô chính trước, chọn mời vào nhóm và thêm tên Quạt. Ở ô Quạt, chọn **Quạt buff → Nhóm / Buff**, xin vào nhóm của ô chính, đánh dấu ô mục tiêu cùng server rồi bật buff và hồi sinh. Bắt đầu ô chính trước. Kiểm tra tên mục tiêu, map, khu và lần dùng chiêu gần nhất. Nhiệm vụ ngày được đặt trên ô Đánh quái.

## Khi mục tiêu ở cao hơn

Sau ba lần thử tiếp cận mà tọa độ dọc không đổi, Quạt thử đi ngang 96 đơn vị rồi chờ 4,5 giây trước khi thử lại. Đây là cách thử điểm tiếp cận khác, không đảm bảo vượt được mọi địa hình. Theo dõi trạng thái **Quạt đang tìm điểm tiếp cận khác** và vị trí thực tế trên màn hình.

## Kiểm tra tiêu hao MP trên server

1. Bắt đầu với một mục tiêu cùng server. Kiểm tra MP dự trữ, kỹ năng đã học và hiệu ứng hiện tại ở mục tiêu.
2. Đối chiếu thời điểm gửi kỹ năng với thời điểm hiệu ứng xuất hiện hoặc được làm mới. Lệnh đã gửi chưa chứng minh hiệu ứng đã được áp dụng.
3. Sau khi học được cặp kỹ năng và hiệu ứng, kiểm tra Quạt bỏ qua lần buff khi hiệu ứng còn hơn 10 giây và dữ liệu còn mới. Thử lại sau khi khởi động lại để kiểm tra dữ liệu lưu theo server.
4. Chỉ so sánh MP tiêu hao giữa các lần đo có cùng thời lượng, nhóm mục tiêu, trang bị và điều kiện hồi MP. Tăng từng mục tiêu sau khi kiểm tra xong.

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

## Hiệu ứng buff thật trên mục tiêu

- Mỗi worker đọc hiệu ứng của **chính nhân vật mình**: `aM.A` gồm các `an` (template `bp.a`, loại `bp.n`, bắt đầu `an.bR`, độ dài `an.a:I` giây, tham số `an.b`). Thời gian còn lại tính giống client: `độ dài − (now/1000 − bắt đầu)`. Snapshot có `effects`.
- Daemon chuyển `effects` của ô mục tiêu vào hint phối hợp của Quạt (`effectsObservedAt`, coi là tươi nếu không quá 5 s).
- Client không cho biết skill nào tạo hiệu ứng nào, nên cặp ghép được học: các lần gửi còn mở tới một mục tiêu (trong 8 s) được ghép với các hiệu ứng mới hoặc vừa được làm mới, theo thứ tự áp dụng. Số lượng phải khớp, thừa thì bỏ. Một cặp phải thấy giống nhau 2 lần mới được dùng. Daemon lưu cặp ghép theo server tại `catalog/<server>-buff-effects.json` và gửi lại mỗi lần phối hợp, nên Quạt khởi động lại không phải học lại.
- Khi đã có cặp ghép và danh sách tươi: chỉ buff khi mục tiêu thiếu hiệu ứng hoặc còn không quá 10 s. Ngược lại vẫn dùng ước tính cũ. Card Quạt ghi "Lịch buff: theo hiệu ứng server" hoặc "ước tính".
- Đã kiểm trên model `an`/`bp` thật của `game.jar` (offline) và bằng logic thuần. Chưa quan sát trên server thật; giả định `an.bR` là epoch giây (client cũng tính như vậy) là INFERRED. Nhân vật ngoài hệ thống không có danh sách hiệu ứng, nên vẫn dùng ước tính.

## Rút về khi mất máu

Trong **Nhóm / Buff**, bật đi buff rồi quay về, chọn cột khu và map điểm chờ. Đặt ngưỡng rút về 50 để quạt ngừng chuyến đi khi HP dưới 50% và chờ hồi đủ trước khi đi tiếp. Giá trị 0 tắt ngưỡng. Cột khu là mốc di chuyển, quạt vẫn có thể bị đánh ở đó.

Nhật ký FAN_HP_LOSS ghi HP trước và sau, map, khu và dấu hiệu quái đang nhắm vào quạt (MOB_TARGETING), thách đấu PK (PK_TARGETING), cả hai (BOTH_TARGETING) hoặc chưa rõ (UNKNOWN). Các dấu hiệu này không xác định chắc chắn nguồn đòn đánh.
