# Tài khoản game và ô nhân vật

[← Danh mục chức năng](../README.md) · Sử dụng website

Vào **Tài khoản game**, nhập tên gợi nhớ, server, tên đăng nhập, mật khẩu và lưu. Nếu tài khoản có nhiều nhân vật, nhập chính xác tên nhân vật. Khi để trống, client chỉ tự chọn nếu có đúng một nhân vật.

Dùng **Thêm ô**, chọn tài khoản đã lưu, chọn **Đánh quái** hoặc **Quạt buff** và đúng phái. Kiểm tra các mục tự mua, dọn túi và nâng cấp trước khi lưu. **Lưu** chỉ ghi cấu hình. Bấm **Bắt đầu** khi muốn chạy. Với ô đã có sẵn, mở ô đó để tránh tạo thêm một ô cùng tài khoản.

## 3. Tài khoản game dùng chung
- `admin` quản lý danh sách tài khoản game tại nút **Tài khoản game** (`<state>/accounts.json`, mật khẩu lưu trong `Secrets` với ref `account-acc-<id>`).
- Khi chọn tài khoản có sẵn trong cài đặt ô hoặc khi bấm **Chơi**, profile ô trỏ `account.accountRef` sang tài khoản đó và khoá sửa thủ công các trường `server`/`username`/`characterName`/`password`.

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
