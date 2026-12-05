# Kiểm kê chức năng legacy

## Mục đích và giới hạn

Kiểm kê từ source và giải mã hằng chuỗi **offline**, không khởi tạo class hoặc kết nối game. VERIFIED dưới đây nghĩa là hành vi có trong source, không chứng nhận hoạt động trên server. Nhãn menu chỉ chứng minh có UI/command/config tương ứng; không chứng minh toàn bộ tính năng chạy đúng. Registry này là tập đã điều tra, không phải tuyên bố đã đọc mọi nhánh của hàng trăm nghìn dòng legacy.

## Bằng chứng tái lập

Chạy `python3 tooling/decode_feature_labels.py` tại workspace. [Kết quả](../evidence/feature-labels.json) chứa source path, line, tên field và nhãn. Script áp dụng đúng phép biến đổi byte trong `$d_*`, kiểm tra checksum 16 bit rồi chỉ xuất nhóm nhãn tính năng được chọn; không thực thi game. Ví dụ thuật toán nằm ở `legacy/NST_X1/game/p.java:33-65`; nhãn `$s_fKsBMi` tại line 28 giải mã thành **Auto nhận đồ**. Đây là bằng chứng nhãn VERIFIED; ý nghĩa từng packet vẫn UNKNOWN.

## Feature registry

| ID / chức năng | Entry / input → output | Dependency, precondition, UI | Hạn chế và tái sử dụng / kiểm thử |
|---|---|---|---|
| F01 Auto nhận đồ | Cả ba `game/p.java:11-15,84-130`; constructor chụp map/khu, X1 `G()` / PC-APK `F()` → gọi service rồi chờ world state | X1 `c`, `aL.f()`, `bO`, `bJ`, `cE`; PC/APK dịch sang `aM`,`bP`,`bK`,`cF`; cần world đang khớp map/khu | VERIFIED source + nhãn. Vòng chờ `while` có thể không giới hạn, polling sleep 100ms; ADAPT qua worker, chưa gọi trực tiếp từ core. Test fake state + timeout, không server |
| F02 Đổi chữ | X1 `i.java:52-121` xử lý chuỗi, `G()`; nhãn trong JSON | Kế thừa `c`, NPC/world/service; cần tài nguyên và NPC phù hợp | Nhãn VERIFIED; quy trình đầy đủ INFERRED, phần thưởng/protocol UNKNOWN. Cần đọc toàn bộ trước khi expose plugin |
| F03 Lặp thao tác item | X1 `S.case.java:11-12,56-81`: nhận `aS`, gọi `bJ.a().G(eQ)` tối đa `eR`, cách nhau `n.x` | Guard `a.a instanceof bO`, `B.k()>0`; singleton game, không độc lập | VERIFIED cơ chế; tên nghiệp vụ cụ thể UNKNOWN. Catch interrupt rỗng, busy check khi chưa tới hạn. ADAPT; fake clock/service và cancellation |
| F04 Lặp thao tác theo số lượng | X1 `l.java:10,80-99`: Z lần gọi `bO.e(...)`, `bJ.a().dE()` | `B.Q`, `B.aQ`, world/UI static | VERIFIED vòng lặp, ý nghĩa `dE` UNKNOWN. Không gán tên mua/bán khi chưa chứng minh. Cần budget và ack |
| F05 Khoảng cách đánh/nhặt, bộ lọc nhặt | `n.java`, nhãn `Item Nhặt`, `KC Nhặt`, `KC Đánh` trong JSON; X1 `y.java:49-76` serialize nhiều cờ `aL` | Menu và RMS/config, character singleton | VERIFIED cấu hình/nhãn; thuật toán chọn mục tiêu, loot completeness UNKNOWN. REUSE intent/config sau mapping, không chuyển bit mù |
| F06 Auto nhóm / Auto buff | `n.java` nhãn; X1 `B.case.java` có nhãn Auto buff, watchdog, `autoBuffCfg` | Mode chain `B.c`, static task state, đội/character/world; UI khởi động | Nhãn/config VERIFIED, behavior toàn bộ INVESTIGATE. Không coi watchdog chuỗi mode là process supervisor. Conflict buff/combat cần adapter guard |
| F07 Auto level 10/20, nhiệm vụ 49/53/55 | `n.java` các nhãn trong JSON | Menu/action dispatcher, character/map/quest chưa map đầy đủ | Chỉ VERIFIED menu; chưa chứng minh completion, vật phẩm và điều kiện server. INVESTIGATE; không đánh dấu feature implemented hoàn chỉnh |
| F08 Auto săn boss/tinh anh/thủ lĩnh | X1 `B.case.java` nhãn trong JSON | Mode/task/map/service; điều kiện cụ thể chưa kiểm tra | Chỉ VERIFIED nhãn, UNKNOWN coverage. Chưa đưa vào Must Have |
| F09 Chuỗi automation cơ bản | X1 `c.java:452` abstract `G()`, subclass `p/i`; `B.case.java:1777-1818` gọi nhóm handler và pacing | Character/session/static state, network callback, UI | HIGH là task abstraction có thể tham chiếu; REUSE thiết kế/adapter, không tái sử dụng nguyên class trong shared JVM |
| F10 Chạy tác vụ phụ bằng thread | X1 `B.case.java:2936,3344-3405`; `aa.java:64-82` gọi map operation; `Z.case.java:19-50` kiểm tra vị trí rồi service | World/map/character; UI/state update | VERIFIED dispatch thread; chưa có budget/pool/join. REFACTOR sau phê duyệt hoặc cô lập process |
| F11 Lưu cấu hình game | Ba `game/nso/GameMidlet.java:75-95`; X1 `y.java:40...` | RMS `bF` ở X1 / `bG` PC/APK, record `NJlink` | VERIFIED serialization; lỗi chỉ printStackTrace; schema/version/durability UNKNOWN. Giữ RMS riêng mỗi worker |

## Phù hợp phạm vi được cấp phép

Các tính năng trên chỉ là candidate trong simulator hoặc test server được cho phép. Không triển khai hay hướng dẫn vượt CAPTCHA/anti-cheat; không suy ra quyền sử dụng từ việc client có feature. Chưa chạy bất kỳ tác vụ game nào. Thứ tự đề nghị: lifecycle/state read → cấu hình → một thao tác đơn giản có ack → task phức hợp. Không expose các chức năng ảnh hưởng tài sản/giao dịch trước khi có precondition, timeout và reconciliation.

## Rủi ro, câu hỏi và liên kết

Tên class cùng chữ có thể khác vai trò giữa bản; integer tables/string obfuscation khiến đọc nhánh dễ sai. `p.G()` (X1), `p.F()` (PC/APK) chứa chờ trạng thái không deadline. Cần tiếp tục trace entry menu → command → task → service → inbound ack trước khi tuyên bố tính năng hoàn tất. Xem [so sánh](cross-version-comparison.md), [compatibility](compatibility-matrix.md), [class mapping](class-mapping.md), [buildability](../discovery/buildability-report.md).
