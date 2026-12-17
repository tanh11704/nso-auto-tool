# 7. NSO-CLI: chạy game bằng kịch bản phím

NSO-CLI là công cụ riêng, không liên quan đến dashboard. Nó chạy bản game PC (MicroEmu) trong Terminal và bấm phím theo một file kịch bản. Thư mục `NSO-CLI/` được giữ nguyên, không sửa.

## Yêu cầu

Có lệnh `java` (đã thử với Java 21 trên macOS). Hai file JAR đã nằm sẵn trong `NSO-CLI/lib`.

## Chạy

```sh
cd NSO-CLI
./nso-cli example.nso
./nso-cli --help
```

Tool kiểm tra cú pháp trước khi mở game. Chế độ headless lưu dữ liệu RMS trong bộ nhớ nên **mất khi thoát**. Dừng bằng `Ctrl+C`.

## Cú pháp kịch bản

Mỗi dòng một lệnh. Dòng bắt đầu bằng `#` là ghi chú. Mọi thời gian tính bằng mili giây.

| Lệnh | Tác dụng |
|---|---|
| `press 5` | Bấm và nhả phím `5` (giữ mặc định 100 ms). |
| `press UP 200` | Giữ phím lên 200 ms rồi nhả. |
| `wait 1000` | Chờ 1 giây. |
| `quit` | Thoát ngay. Hết file cũng tự thoát. |

Phím hỗ trợ: `0`–`9`, `UP`, `DOWN`, `LEFT`, `RIGHT`, `SELECT` (hoặc `FIRE`), `SOFT1`, `SOFT2`, `STAR`, `POUND`.

## Ví dụ

```
# Mở menu rồi đi lên
wait 1000
press 5
wait 400
press UP 200
wait 400
quit
```
