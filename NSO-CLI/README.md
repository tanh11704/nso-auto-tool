# NSO CLI trên Mac

Chạy hai file JAR của bản Windows bằng MicroEmu trong Terminal. Thư mục `lib` có sẵn cả hai file JAR. Cần có lệnh `java` trong Terminal. Tool đã được kiểm tra với Java 21 trên macOS.

## Chạy kịch bản

Chạy lệnh sau từ Terminal trong thư mục này.

```sh
./nso-cli example.nso
```

Sửa `example.nso` hoặc truyền đường dẫn của một file kịch bản khác. Dùng `./nso-cli --help` để xem cú pháp.

| Lệnh | Tác dụng |
|---|---|
| `press 5` | Bấm và nhả phím `5`, giữ mặc định 100 ms. |
| `press UP 200` | Giữ phím lên 200 ms rồi nhả. |
| `wait 1000` | Chờ 1 giây. |
| `quit` | Thoát ngay tại dòng đó. Hết file cũng sẽ thoát. |

Các phím có sẵn gồm `0`–`9`, `UP`, `DOWN`, `LEFT`, `RIGHT`, `SELECT` (cũng có thể viết `FIRE`), `SOFT1`, `SOFT2`, `STAR` và `POUND`. Dùng `#` để ghi chú và `POUND` để bấm phím thăng. Có thể dừng kịch bản đang chạy bằng `Ctrl+C`.

Tool kiểm tra cú pháp trước khi mở game. Chế độ headless dùng bộ nhớ cho dữ liệu RMS của game, nên phần dữ liệu đó mất khi thoát.

## Sửa mã chương trình

Mã Java nằm trong `src/NsoCli.java`. Dùng JDK 21 để biên dịch lại từ thư mục này sau khi sửa.

```sh
mkdir -p build
javac -encoding UTF-8 --release 8 -cp lib/MICRO_NST.jar -d build src/NsoCli.java
jar cf lib/nso-cli.jar -C build .
```
