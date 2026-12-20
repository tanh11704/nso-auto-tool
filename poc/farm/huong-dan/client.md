# Cài đặt client

[← Danh mục chức năng](../README.md) · Sử dụng website

Vào **Cài đặt client**, chọn ô đang chạy, rồi chọn **Điều khiển app** để tạm dừng auto của web. Thay đổi và lưu trong biểu mẫu client. Chọn **Trở lại farm / buff** sau khi xong.

| Nhóm | Mục có thể mở |
|---|---|
| Chiến đấu | PK âm, PK người, danh sách PK, danh sách không PK |
| Giao tiếp | Chặn tin nhắn, chặn lời mời, danh sách ưu tiên |
| Tiện ích | Cài đặt app, kích yên, menu auto |

Một số màn hình động cần thao tác trong khung game. Profile web có thể ghi lại các cờ do nó quản lý khi trả quyền. Xem [đối chiếu từng mục](../../../docs/roadmap/review-2026-12/I-doi-chieu-website.md).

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

Nguồn: [UI/handler PC](../../../legacy/NST_PC_V1/game/bP.case.java), [API packet PC](../../../legacy/NST_PC_V1/game/bK.case.java), [parser bảng server](../../../legacy/NST_PC_V1/game/bH.case.java), [model vật phẩm](../../../legacy/NST_PC_V1/game/aT.case.java), [test tái lập](../tests/EquipmentFormTests.java). Chạy lại `poc/farm/test-app-mapping.sh`; build/daemon hiện hành vẫn được giữ nguyên.
