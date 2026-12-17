# 5. Truy cập từ xa và treo VPS

Daemon **luôn chỉ nghe ở `127.0.0.1`**. Muốn vào từ máy khác, dùng một lối vào an toàn (tunnel, VPN hoặc reverse proxy) và khai báo bằng `--public-origin`.

## Các cờ truy cập từ xa

| Cờ | Ý nghĩa |
|---|---|
| `--public-origin https://HOST` | Cho phép một địa chỉ vào (lặp tối đa 4 lần). `http` chỉ cho `127.0.0.1`/`localhost`. |
| `--keep-token` | Giữ token qua các lần khởi động lại. |
| `--viewer` | Tạo thêm token **chỉ xem** (`viewer-token`). |
| `--print-links` | In link đăng nhập (toàn quyền và chỉ xem) rồi thoát. |

Khi chạy không có terminal (systemd), daemon **không in token ra log**. Hãy dùng `--print-links`.

## Ba cách vào

**SSH tunnel** (chỉ mình bạn):
```sh
ssh -L 9000:127.0.0.1:8787 user@vps
```
Chạy daemon với `--public-origin http://localhost:9000`, rồi mở link tương ứng.

**Tailscale Serve** (điện thoại, vài người tin cậy):
```sh
tailscale serve --bg 8787
```
Chạy daemon với `--public-origin https://<máy>.<tailnet>.ts.net`. Cách này chưa được thử đầy đủ.

**Caddy + tên miền**:
```
farm.example.com {
    reverse_proxy 127.0.0.1:8787
}
```
Chạy daemon với `--public-origin https://farm.example.com --viewer --keep-token`. Nên thêm `basic_auth` của Caddy làm lớp bảo vệ thứ hai.

> [!WARNING]
> Link toàn quyền cho phép điều khiển và đọc cấu hình. Chỉ gửi link **chỉ xem** cho người khác.

## Treo 24/7 trên VPS Linux

**Yêu cầu**: Linux có systemd (Ubuntu 22.04/24.04, Debian 12…), Java 21 (`sudo apt install openjdk-21-jre-headless`), `unshare`. RAM: daemon 200–400 MB, mỗi ô thêm một JVM nữa.

**Cài đặt** (từ máy Mac):
```sh
poc/deploy/deploy.sh user@vps
```
Lệnh này build gói, copy lên VPS, cài vào `/opt/nso` và kiểm tra máy chủ. Service được **enable nhưng chưa start**.

**Cấu hình** `/etc/nso-farm/nso-farmd.env`:
```sh
NSO_FARM_MODE=live
NSO_FARM_PORT=8787
NSO_FARM_ARGS=--public-origin https://farm.example.com --keep-token --viewer
NSO_FARM_JAVA_OPTS=-Xmx384m
```

**Chạy và theo dõi**:
```sh
sudo systemctl restart nso-farmd
journalctl -u nso-farmd -f
sudo -u nso /opt/nso/poc/nso-farmd --state /var/lib/nso-farm/state --public-origin https://farm.example.com --print-links
```

Trên Linux, nếu máy không cho dùng user namespace thì ô **không chạy** (`LINUX_NETNS_UNAVAILABLE`); công cụ không bao giờ chạy mà thiếu lớp chặn mạng. Ubuntu 24.04+ được cấu hình bằng profile AppArmor riêng khi cài.

## Vận hành 24/7: mẹo

- Bật **Thông báo** để biết khi ô lỗi hay bảo trì.
- Bảo trì hoặc lỗi kết nối mơ hồ: bật *Tự kết nối lại*; công cụ thử lại mỗi 5 phút, tối đa 8 giờ.
- Đặt *Giới hạn chết* để tránh ô treo ở map quá sức.
- Sao lưu thư mục state theo [runbook backup](../runbooks/backup-restore.md).
