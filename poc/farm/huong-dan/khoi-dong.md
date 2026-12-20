# Khởi động dashboard

[← Danh mục chức năng](../README.md) · Vận hành và kiểm thử

Phân biệt mô phỏng, offline, live và điều kiện chạy.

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

Không cần file duyệt, cửa sổ thời gian, hash profile hay evidence P5; ô nào có mật khẩu trong Keychain và dùng **Chung IP** đều Start được, mỗi ô theo server của nó (mọi server trong `servers.json`). Mỗi lần (re)start, daemon resolve host của server trong catalog thành một IPv4 và ghi `live-policy/slot-XX.json` (0600). Lớp bảo vệ giữ nguyên: worker vẫn bị `sandbox-exec` chặn mọi INET và không tự DNS, chỉ ra mạng qua relay UDS tới đúng IP:port đã ghim; guard agent, pin hash `game.jar`, mật khẩu từ Keychain. Ô dùng **IP riêng** (một proxy trong pool, hoặc "Tự gán proxy") đi qua proxy SOCKS5 của nó, xem [IP riêng qua proxy](mang.md). Daemon vẫn không tự Start ô khi mở. Các ô đang chạy lúc daemon tắt được hiện nút **Chạy lại N ô trước đó**, và chỉ chạy khi người dùng bấm.

`--mode offline` chỉ quản lý cấu hình và chuẩn bị gate. Start game thật vẫn trả `NETWORK_GATE_P5`. Chế độ `p5` yêu cầu policy đã được duyệt, còn hạn và khớp chính xác profile; không tự khởi động ô khi mở daemon.

## Phạm vi đã có và giới hạn

- Profile/schema strict, chống vòng leader/cùng server, BUFFER loại trừ Tàn sát, tối đa 16 ô, giới hạn/tự gán proxy, atomic 0600/0700 store.
- Supervisor thử nhanh tối đa 5 lần, sau đó chờ lâu hơn với lỗi kết nối tạm thời theo Plan A. Lệnh dừng kiểm tra tiến trình đã thoát; delete dọn state/ref. Desired RUNNING không tự phục hồi khi mở daemon (chỉ hiện `resumable`, chạy lại bằng `POST /api/resume` khi người dùng bấm).
- HTTP loopback + token/Host/Origin/CSP; SSE mỗi giây, tối đa 4 stream; card/panel/tab, PNG (tab Xem game: chọn 1/2/5/10/15 FPS, mặc định 2, trình duyệt nhớ lựa chọn; khung cao hết panel, giữ đúng tỉ lệ; nút **Phóng to** hoặc bấm đúp để xem toàn màn hình, Esc để thoát) và pool proxy.
- Snapshot/readback, năm mảng server trùng tên khác descriptor, frame PNG và key input.
- Plan C đã mở lọc nhặt, chọn quái, đan và phân thân cho GRINDER. Xem mục Plan C bên dưới. Mua thức ăn, dùng sách và mặc đồ đã có đường dựa trên dữ liệu ghi nhận (mặc định tắt; nghiệm thu runtime của phần bổ sung còn chờ), xem Plan B bên dưới. Buff xa cần chế độ tới buff rồi quay về.
- Hồi HP/MP là tuỳ chọn: các hook `A.w()/A.u()` kiểm cờ `aM.bq/br`; ngưỡng theo profile. Kiểm thử packet xác nhận tắt cờ thì không dùng bình.
- Proxy SOCKS5 đã nối vào GCF game trong `--mode live` và được kiểm bằng proxy/server giả trên loopback trong sandbox. Chưa chạy qua proxy thật tới server game (lượt proxy của gate P5 vẫn còn mở).
- Đã kiểm tra JS, tài nguyên, API, SSE, PNG và ảnh Chrome headless với dữ liệu giả ở 360×640 và 414×896. Chưa thử cảm ứng trên máy thật.
