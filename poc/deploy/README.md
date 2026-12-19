# Treo farm trên VPS Linux (P3)

Daemon chạy bằng systemd, dưới user riêng `nso`. Dashboard chỉ nghe trên `127.0.0.1:8787`; người dùng vào qua Caddy, Tailscale Serve hoặc SSH tunnel (xem mục "Xem dashboard từ xa" trong [../farm/README.md](../farm/README.md)).

## Yêu cầu VPS

- Linux có systemd (Ubuntu 22.04/24.04, Debian 12…), kiến trúc x86_64 hoặc arm64.
- Java 21 trở lên. Chỉ cần JRE, không cần JDK: `sudo apt install openjdk-21-jre-headless`.
- `unshare` (gói util-linux, có sẵn trên hầu hết bản phân phối).
- RAM: daemon khoảng 200–400 MB, mỗi worker là một JVM riêng. Hãy đo bằng soak (bên dưới) trước khi chọn cỡ VPS.

## Cài lần đầu

Trên máy dev (Mac):

```sh
poc/deploy/deploy.sh user@vps            # build bundle, scp, sudo install.sh, sudo check-host.sh
```

Hoặc làm tay:

```sh
poc/deploy/bundle.sh                     # in ra đường dẫn nso-farm-<commit>.tar.gz
scp <bundle> user@vps:/tmp/
ssh user@vps
tar -xzf /tmp/nso-farm-*.tar.gz -C /tmp && sudo /tmp/nso-farm/poc/deploy/install.sh
sudo /opt/nso/poc/deploy/check-host.sh --soak 10 2   # kiểm tra host + soak offline 10 phút, 2 worker
```

`install.sh` làm các việc sau:
- kiểm tra `SHA256SUMS` của bundle và hash `game.jar` đã ghim, kiểm tra Java 21 và `unshare`;
- tạo user `nso`, cài vào `/opt/nso` (bản trước được giữ lại ở `/opt/nso.prev`);
- tạo `/etc/nso-farm/nso-farmd.env` (giữ nguyên nếu đã có);
- cài unit `nso-farmd` (**enable nhưng không start**);
- trên Ubuntu 24.04+, nạp profile AppArmor `nso-farm-unshare`, chỉ cho phép user namespace với `/opt/nso/bin/unshare`. Giới hạn của hệ thống không bị nới lỏng;
- nếu host có `systemd-creds`, tạo khoá bí mật dạng credential mã hoá. Nếu đã có `state/secret.key` thì khoá đó được chuyển sang credential, nên mật khẩu đã lưu vẫn đọc được.

## Cấu hình và chạy

Sửa `/etc/nso-farm/nso-farmd.env`:

```sh
NSO_FARM_MODE=live                       # mặc định offline (an toàn)
NSO_FARM_PORT=8787
NSO_FARM_ARGS=--public-origin https://farm.example.com --keep-token --viewer
NSO_FARM_JAVA_OPTS=-Xmx384m
```

```sh
sudo systemctl restart nso-farmd
journalctl -u nso-farmd -f               # log KHÔNG chứa token
sudo -u nso /opt/nso/poc/nso-farmd --state /var/lib/nso-farm/state --public-origin https://farm.example.com --print-links
```

Lệnh cuối in ra link đăng nhập toàn quyền (chỉ mình bạn dùng) và link **chỉ xem** (gửi cho người theo dõi).

## Thư mục

| Đường dẫn | Nội dung |
|---|---|
| `/opt/nso` | Chương trình, chỉ root ghi được (`bin/unshare`, `poc/`, `NSO-CLI/lib/`) |
| `/var/lib/nso-farm/state` | Profile, token, mật khẩu đã mã hoá, catalog, metrics |
| `/var/lib/nso-farm/runtime` | Socket và RMS của từng worker (cache game, cài đặt lưu trong app), giữ lại qua restart |
| `/etc/nso-farm/nso-farmd.env` | Tuỳ chọn khởi động |
| `/etc/credstore.encrypted/nso-farm.key` | Khoá mã hoá mật khẩu (systemd-creds), nếu có |

## Cập nhật

Chạy lại `deploy.sh user@vps`. Service đang chạy vẫn giữ bản cũ cho tới khi bạn tự `sudo systemctl restart nso-farmd`, vì restart sẽ dừng mọi ô đang chạy. `deploy.sh --restart` làm luôn bước restart. Muốn quay về bản trước: `sudo mv /opt/nso /opt/nso.bad && sudo mv /opt/nso.prev /opt/nso && sudo systemctl restart nso-farmd`.

## Bảo vệ của unit

- Worker luôn chạy trong network namespace riêng (`unshare -r -n`) và chỉ ra mạng qua relay của daemon. Nếu không có namespace thì worker không chạy.
- Unit bật: `NoNewPrivileges`, `ProtectSystem=strict`, `ProtectHome`, `PrivateTmp`, `PrivateDevices`, `RestrictNamespaces=user net`, `RestrictAddressFamilies=AF_UNIX AF_INET AF_INET6 AF_NETLINK`, `UMask=0077`.
- `MemoryDenyWriteExecute` không bật vì JIT của JVM cần.
- Dừng unit thì mọi worker dừng theo (`KillMode=control-group`).

## Kiểm thử

- `poc/scripts/test-deploy-docker.sh`: chạy trên Mac, dùng image có sẵn trên máy, `--network none`. Nó đóng gói, cài `--no-systemd`, chạy `check-host.sh` kèm soak bằng user `nso`, chạy daemon với đúng môi trường của unit, restart (`--keep-token`), cài đè, và kiểm tra hai trường hợp phải từ chối: file `unshare` mà người khác ghi được, và bundle bị sửa. Kết quả ở `poc/farm/results/deploy-docker-last-run.txt`.
- Soak 10 phút với 2 worker trên Linux (bundle đã cài, user `nso`): 1734 lệnh gọi, 0 lỗi, RSS mỗi worker khoảng 85–90 MB, thread 27 và FD 13 không đổi. Xem `poc/farm/results/linux-soak-last-run.txt`. Đây chỉ là worker offline; soak trong game qua mạng thuộc P6.
- Trạng thái:
  - VERIFIED trong container Alpine (busybox `unshare`, nhánh `su`).
  - Chưa thử trên VPS thật nên còn UNKNOWN: systemd (unit, `ImportCredential`, `systemd-analyze verify`), AppArmor trên Ubuntu 24.04, nhánh `runuser`/`useradd` của Debian/Ubuntu. `check-host.sh` kiểm tra những mục này ngay trên VPS.

Lịch NV ngày/Tà Thú dùng `NSO_FARM_TZ=Asia/Ho_Chi_Minh` trong file env mẫu. Có thể đổi sang ID IANA khác; cờ `--time-zone` ưu tiên hơn env. ID sai bị từ chối với `INVALID_TIME_ZONE`.

## Chọn tài nguyên ban đầu cho VPS

Mức dưới đây là **ước tính để thử tải**, có dự phòng cho hệ điều hành, daemon, bộ nhớ ngoài heap và hoạt động trong game. Các lượt đo mới chạy trên macOS 8 GiB, 8 CPU logic, sandbox chặn mạng, không đăng nhập. Hai nhóm 4 và 8 chạy đồng thời cùng một số kiểm thử khác. Không đo thêm 16 vì tải bộ nhớ của máy. Cần kiểm lại bằng metrics trên VPS với đúng số người xem trước khi tăng số ô.

| Ô | RAM khởi điểm | vCPU khởi điểm | Phạm vi suy tính |
|---|---:|---:|---|
| 1–2 | 2 GiB | 2 | Có số đo 2 worker offline trên cả hai nền tảng |
| 4 | 3 GiB | 2 | Theo dõi ở 2 FPS, không mở nhiều khung lớn |
| 8 | 4 GiB | 4 | Dự phòng khoảng 256 MiB mỗi ô và 2 GiB dịch vụ chung |
| 16 | 8 GiB | 6–8 | Ngoại suy, chưa nghiệm thu 16 ô |

Linux có thể đặt `NSO_WORKER_HEAP_MIB=128` để thử `-Xmx128m` riêng cho từng worker. Để trống thì dùng mặc định JVM. `NSO_FARM_JAVA_OPTS` áp dụng cho daemon. Heap chỉ là một phần của RSS. [Thử heap 128 MiB](../farm/results/soak-offline-2-10m-heap.txt) với 2 worker macOS trong 10 phút đạt 1.720 lệnh, 0 lỗi và RSS đỉnh 51,31 MiB sau khởi động. Chưa đủ để kết luận về bộ nhớ khi cày thật.

### Chi phí xem game

[Đo riêng một worker](../farm/results/frame-cost.txt) lần lượt 30 giây mỗi chế độ, sau 15 giây khởi động cho từng cỡ màn hình. Lấy snapshot mỗi giây. CPU là phần trăm một lõi của worker. RSS và CPU tức thời còn phụ thuộc khởi động, GC và áp lực bộ nhớ. Chi phí ở đây chưa tính truyền mạng hoặc trình duyệt.

| Màn hình | FPS | CPU trung bình | RSS trung bình / đỉnh (MiB) |
|---|---:|---:|---:|
| 176×220 | 0 | 5,15% | 74,96 / 112,47 |
| 176×220 | 2 | 2,64% | 48,32 / 77,22 |
| 176×220 | 10 | 7,77% | 51,19 / 58,20 |
| 800×480 | 0 | 4,11% | 93,40 / 138,08 |
| 800×480 | 2 | 4,66% | 91,15 / 110,31 |
| 800×480 | 10 | 21,79% | 59,44 / 87,84 |

Giữ 2 FPS khi chỉ theo dõi. Mức 0 FPS đo đầu tiên còn ảnh hưởng khởi động, không dùng chênh lệch nhỏ với 2 FPS để kết luận về tiết kiệm CPU. Khi không xem, daemon không gọi frame định kỳ. Vòng game vẫn vẽ theo cơ chế MicroEmulator.

Lệnh tái hiện từ gốc repo dùng build riêng và không đăng nhập.

```sh
bash poc/farm/soak-offline.sh 30 4
bash poc/farm/soak-offline.sh 30 8
bash poc/farm/soak-offline.sh frames
NSO_WORKER_HEAP_MIB=128 bash poc/farm/soak-offline.sh 10 2
```

### Đo 30 phút với worker thật trong sandbox

Sau 5 phút khởi động, trung bình RSS và CPU tính theo worker. Đỉnh RSS là mẫu cao nhất của một worker. Mỗi worker được hỏi snapshot khoảng một lần mỗi giây và ảnh khoảng hai giây một lần.

| Nhóm | Lệnh / lỗi | RSS trung bình / đỉnh (MiB) | CPU trung bình | Thread | FD |
|---|---|---|---|---|---|
| [4 ô](../farm/results/soak-offline-4-30m.txt) | 9980 / 0 | 29.17 / 47.42 | 1.71% | 31–32 | 12–13 |
| [8 ô](../farm/results/soak-offline-8-30m.txt) | 18816 / 0 | 28.47 / 49.06 | 1.74% | 31–33 | 12–14 |

Hai lần đo bắt đầu trước khi bổ sung cách đọc CPU trên macOS. Giá trị -1 ban đầu là thiếu dữ liệu và số FD ban đầu gồm cả file ánh xạ. Bảng dùng [mẫu ps và lsof](../farm/results/soak-cpu-macos.txt) mỗi 30 giây của đúng các PID được đo, chỉ tính mô tả file dạng số. Dòng bổ sung cuối mỗi báo cáo ghi chi tiết từng ô.
