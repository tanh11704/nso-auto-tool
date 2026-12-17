# 1. Bắt đầu nhanh

## NSO làm được gì?

- Tự **đánh quái, lên cấp, cộng điểm tiềm năng và kỹ năng** cho nhiều nhân vật cùng lúc.
- **Quạt buff**: một nhân vật Quạt tự buff, hồi sinh và đi theo phục vụ các ô khác.
- Tự ăn thức ăn, mua thức ăn/bình, nhặt đồ, làm **nhiệm vụ hằng ngày**, **Tà Thú**, **đập đồ**.
- Báo động qua Telegram/Discord, xem game trực tiếp, chạy 24/7 trên VPS.

Game chạy **không giao diện** (headless) trên máy bạn; bạn điều khiển qua trình duyệt web.

## Yêu cầu

- macOS (hoặc Linux VPS, xem [bài 5](05-truy-cap-tu-xa-va-vps.md)).
- **JDK 21** (có `java`, `javac`, `jar`). Không cần tải thêm thư viện nào.
- Tài khoản game Ninja School Online.

## Bước 1: Build

Từ thư mục gốc dự án:

```sh
poc/build.sh
```

> [!WARNING]
> Nếu daemon đang chạy, hãy dừng nó (Ctrl+C) trước khi build lại. Lệnh build xoá thư mục `poc/build/` mà các worker đang dùng.

## Bước 2: Chạy thử ở chế độ mô phỏng (an toàn)

```sh
poc/nso-farmd --mode fake --state /private/tmp/nso-farm-demo --port 8787 --open
```

- Chế độ `fake` không kết nối Internet, không cần mật khẩu thật. Màn hình ghi **MÔ PHỎNG OFFLINE**.
- `--open` tự mở trình duyệt. Nếu không, terminal sẽ in dòng `Mở dashboard (tự đăng nhập): http://127.0.0.1:8787/#token=…`. Hãy mở link đó.

Bạn nên chơi thử ở chế độ này để làm quen trước khi chạy thật.

## Bước 3: Chạy thật

```sh
poc/nso-farmd --mode live
```

| Chế độ | Ý nghĩa |
|---|---|
| `fake` | Mô phỏng hoàn toàn, không có game thật. Để học dùng. |
| `offline` | Chỉ quản lý cấu hình; nút Bắt đầu game thật bị từ chối (`NETWORK_GATE_P5`). |
| `live` | Kết nối server game thật. |
| `p5` | Chế độ cũ, cần file duyệt (policy). Người mới không cần dùng. |

Các tuỳ chọn hay dùng:

| Cờ | Tác dụng |
|---|---|
| `--state <thư mục>` | Nơi lưu cấu hình. Mặc định macOS: `~/Library/Application Support/NSO/farm`. |
| `--port 8787` | Cổng dashboard. |
| `--open` | Tự mở trình duyệt. |
| `--time-zone Asia/Ho_Chi_Minh` | Múi giờ cho các lịch tự chạy (hoặc đặt biến `NSO_FARM_TZ`). |

> [!NOTE]
> Daemon **không tự bắt đầu ô nào** khi mở. Bạn luôn phải bấm Bắt đầu.

## Bước 4: Đăng nhập dashboard

Dashboard chỉ nghe ở `127.0.0.1:8787` và cần **token** (chuỗi 64 ký tự 0–9/a–f).

- Cách dễ nhất: mở link có `#token=…` mà daemon in ra. Trình duyệt sẽ nhớ token.
- Hoặc mở `http://127.0.0.1:8787`, dán nội dung file `token` (trong thư mục state) vào ô rồi bấm **Kết nối**.
- Mỗi lần daemon khởi động lại, token mới được tạo, nên bạn phải mở link mới (trừ khi dùng `--keep-token`).

## Bước 5: Tạo ô đầu tiên (nhân vật đánh quái)

1. Bấm **+ Thêm ô**. Ô mới được nạp sẵn cấu hình “Cày chay” chuẩn.
2. Ở khung **Cấu hình nhanh theo phái**, chọn đúng phái của nhân vật.
3. Phần **Tài khoản & mạng**: chọn Server, nhập Tài khoản, Tên nhân vật (bắt buộc nếu tài khoản có nhiều nhân vật), Mật khẩu.
4. Bấm **Lưu**, rồi **Bắt đầu**.
5. Mở tab **Xem game** để thấy màn hình nhân vật; tab **Nhật ký** để xem tiến trình.

Mật khẩu được lưu riêng trong Keychain (macOS) hoặc file mã hoá AES (Linux), **không** nằm trong file cấu hình.

## Bước 6: Thêm Quạt buff (tuỳ chọn)

1. **+ Thêm ô**, đặt **Vai trò = Quạt buff**, nhập tài khoản nhân vật Quạt.
2. Vào tab **Nhóm / Buff**, tick các ô Đánh quái cùng server mà Quạt phải phục vụ.
3. Lưu và Bắt đầu. Chi tiết ở [bài 3](03-cai-dat-tung-tab.md#nhóm--buff).

## Tắt đúng cách

Bấm **Dừng tất cả** trên dashboard rồi nhấn `Ctrl+C` ở terminal. Các ô đang chạy lúc tắt sẽ có nút **Chạy lại N ô trước đó** ở lần mở sau.
