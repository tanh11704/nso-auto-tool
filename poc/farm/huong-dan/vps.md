# Linux, VPS và truy cập từ xa

[← Danh mục chức năng](../README.md) · Vận hành và kiểm thử

Nếu trình duyệt báo lỗi TLS, kiểm tra dịch vụ dashboard và lớp HTTPS riêng. Khi SSH đã cấu hình alias nso, mở terminal trên máy cá nhân và giữ lệnh sau chạy.

```sh
ssh -N -o ExitOnForwardFailure=yes -L 127.0.0.1:8787:127.0.0.1:8787 nso
```

Mở [dashboard nội bộ](http://127.0.0.1:8787/) trên cùng máy. Dừng tunnel bằng Ctrl+C. Cổng 8787 trên máy cá nhân phải còn trống. Với Caddy trong Docker, địa chỉ loopback của container thuộc về container. Kiểm tra tên miền, chứng chỉ và đường kết nối tới daemon trước khi công bố website.

## Chạy trên Linux (P1: nền tảng, 09/12/2026)

Mở lại phạm vi Linux để treo farm trên VPS. P1 chỉ lo phần lõi chạy được và an toàn. Truy cập UI từ xa là P2, systemd và deploy là P3.

- **Cách ly mạng worker:** macOS dùng `sandbox-exec`. Linux chạy mỗi worker trong một network namespace mới (`unshare -r -n`), trong đó chỉ có `lo` và `lo` đang tắt. Socket điều khiển và relay là UDS dạng đường dẫn nên vẫn dùng được. Lệnh exec tại chỗ nên PID của worker giữ nguyên. Nếu host không cho dùng user namespace (sysctl, AppArmor trên Ubuntu 24.04+, seccomp của Docker) thì worker **không chạy** (`LINUX_NETNS_UNAVAILABLE` / `OS_NETWORK_DENY_REQUIRED`), không bao giờ chạy mà không có lớp chặn mạng.
- **Lớp thứ hai trong worker:** trên Linux, `WorkerMain` tự kiểm tra lúc khởi động. Nếu còn interface nào khác loopback đang bật thì thoát (exit 4).
- **Thư mục runtime:** macOS cố định là `/private/tmp/nso-poc`. Linux mặc định là `/tmp/nso-poc`, đổi được bằng `NSO_POC_ROOT` (đường dẫn tuyệt đối, đã chuẩn hoá, tối đa 48 ký tự vì giới hạn độ dài UDS).
- **State của farm:** Linux mặc định là `$XDG_STATE_HOME/nso-farm`, nếu không có thì `~/.local/state/nso-farm` (macOS giữ `~/Library/Application Support/NSO/farm`).
- **Mật khẩu:** Linux không có Keychain. Mật khẩu được lưu thành file `<state>/secrets/<ref>.sec` (quyền 0600), mã hoá AES-256-GCM, gắn với tên ref. Khoá 32 byte lấy từ credential systemd `$CREDENTIALS_DIRECTORY/nso-farm.key` nếu có, nếu không thì dùng `<state>/secret.key`, được tạo với quyền 0600 ở lần dùng đầu. Khoá hoặc thư mục mà nhóm/người khác đọc được sẽ bị từ chối. Lưu ý: khoá nằm cạnh dữ liệu thì chỉ ngang mức file 0600. Muốn chặt hơn thì dùng credential systemd (P3).
- **Script test:** `poc/scripts/platform.sh` cung cấp `deny_network` (sandbox-exec hoặc `unshare -rn`), `NSO_POC_ROOT` và `sha256_of`. Các suite `test-packets/follow/visit/app-mapping/soak-offline` dùng chung file này.

- **Kiểm thử Linux trên Mac:** `poc/scripts/test-linux-docker.sh` dùng image Docker **có sẵn trên máy** (`--pull never`, mặc định `apache/kafka:4.1.2` = Alpine + JRE 21 + `unshare` của busybox). Code được build vào `$NSO_POC_ROOT/build-linux-*`, jar đang dùng không bị đụng tới. Mỗi lần chạy có hai lượt, đều `--network none`, chạy bằng user thường:
  1. Có `seccomp=unconfined` (để `unshare -rn` hoạt động): chạy mọi suite offline, worker thật nằm trong netns riêng, và kiểm tra worker tự thoát khi netns có interface `d0`.
  2. Seccomp mặc định của Docker (user namespace bị chặn): farm phải từ chối chạy worker thật.

  Kết quả ghi vào `poc/farm/results/linux-docker-last-run.txt`.
- **Khác biệt đã gặp trên Linux:** trong netns mới, `NetworkInterface.getNetworkInterfaces()` của JDK ném lỗi vì không có interface nào có địa chỉ. Vì vậy lớp tự kiểm tra đọc `/proc/self/net/dev`. Ngoài ra, khi relay đóng một UDS còn dữ liệu chưa đọc, Linux trả `ECONNRESET` thay vì EOF; test chấp nhận cả hai. Số đo soak trên Linux lấy từ `/proc/<pid>/status` và `/proc/<pid>/fd`.

Trạng thái (09/12/2026):
- macOS: VERIFIED, mọi suite đều PASS.
- Linux: VERIFIED **trong container** (OrbStack arm64, Alpine, busybox `unshare`). PocTests 34, Mapping 10, Follow 14, Visit 19, Farm 43, P5Network 23, Packet 30, cùng NativeControl, NativeApp và Bridge đều PASS. Cả hai kiểm tra fail closed đều PASS.
- PacketMappingTests từng FAIL một lần (`station failed to cast selected burst: DISABLED`), sau đó PASS 5/5 lần chạy lại. Nghi là test phụ thuộc thời gian; test này không bị sửa trong P1.
- Chưa chạy trên VPS thật: Ubuntu 24.04+ chặn user namespace không đặc quyền qua AppArmor, nên khả năng phải thêm profile AppArmor hoặc đặt sysctl. UNKNOWN cho tới khi thử trên VPS.

## Xem dashboard từ xa (P2, 09/12/2026)

Daemon **vẫn chỉ bind `127.0.0.1`**. Trình duyệt ở xa đi qua một lối vào an toàn (SSH tunnel, Tailscale Serve hoặc reverse proxy có TLS). Mỗi lối vào được khai báo bằng `--public-origin`: Host và Origin của nó được thêm vào danh sách cho phép, còn các kiểm tra Host (chống DNS rebinding) và Origin (chống CSRF) vẫn giữ nguyên.

| Cờ | Ý nghĩa |
|---|---|
| `--public-origin https://HOST[:PORT]` | Lặp được, tối đa 4. Chỉ nhận `https`. `http` chỉ được dùng với `127.0.0.1`/`localhost` (SSH tunnel sang một cổng khác). Không nhận path, query, user hay IPv6 |
| `--keep-token` | Giữ `<state>/token` (và `viewer-token`) qua các lần restart, để người dùng không bị đăng xuất khi service khởi động lại. Nếu file token để quyền rộng hơn 0600 thì daemon từ chối chạy (`TOKEN_FILE_PERMISSIONS`). Muốn thu hồi thì xoá file rồi restart |
| `--viewer` | Tạo thêm token **chỉ xem** (`<state>/viewer-token`). Người có token này chỉ GET được thẻ ô, SSE, màn hình game, skill, danh mục, cùng profile và proxy **đã che** (không có tên đăng nhập, ref mật khẩu, host hay user proxy). Mọi thao tác khác trả `403 VIEWER_READ_ONLY`. UI ẩn nút Thêm ô, Proxy, Cài đặt, Chức năng app và Lưu/Bắt đầu/Dừng/Xoá. Khi tắt cờ này, file `viewer-token` cũ bị xoá |
| `--print-links` | In link đăng nhập (toàn quyền và chỉ xem) cho mọi origin từ file token, rồi thoát |

Khi không chạy trong terminal (systemd, nohup), daemon **không in link có token ra log**, chỉ hướng dẫn dùng `--print-links`. Mỗi loại token có giới hạn SSE riêng (admin 4, viewer 6), nên người xem không chiếm hết kết nối của admin.

Ba cách vào:
- **SSH tunnel** (chỉ mình bạn): `ssh -L 9000:127.0.0.1:8787 user@vps`, chạy daemon với `--public-origin http://localhost:9000`, rồi mở link có `http://localhost:9000`. Nếu dùng đúng cổng 8787 ở máy mình thì không cần cờ.
- **Tailscale Serve** (điện thoại, vài người tin cậy): `tailscale serve --bg 8787`, rồi chạy daemon với `--public-origin https://<máy>.<tailnet>.ts.net`. VPS không phải mở cổng public nào.
- **Caddy + domain** (người không cài VPN được):
  ```
  farm.example.com {
      reverse_proxy 127.0.0.1:8787
  }
  ```
  và chạy daemon với `--public-origin https://farm.example.com --viewer --keep-token`. Nên thêm `basic_auth` của Caddy làm lớp xác thực thứ hai. Caddy mặc định chuyển nguyên Host, nên daemon nhận đúng `farm.example.com`.

Ví dụ trên VPS: `poc/nso-farmd --mode live --state ~/.local/state/nso-farm --public-origin https://farm.example.com --viewer --keep-token`, rồi `poc/nso-farmd --state ~/.local/state/nso-farm --public-origin https://farm.example.com --print-links`.

Kiểm thử:
- `FarmTests` "remote access": kiểm tra origin, Host/Origin, token giữ qua restart và quyền file, quyền viewer, dữ liệu bị che, giới hạn SSE.
- `UIViewerTests.js`: chế độ chỉ xem trên UI.
- `poc/scripts/test-remote-caddy.sh`: chạy end-to-end daemon Linux sau Caddy (TLS nội bộ) với image có sẵn trên máy, `--network none`. Kết quả ở `poc/farm/results/remote-caddy-last-run.txt` (13/13 PASS, log không chứa token).

Trạng thái: VERIFIED trên macOS và trong container Linux sau Caddy. Tailscale Serve chưa được thử, nên chưa rõ nó có giữ Host gốc hay không: UNKNOWN. Nếu Tailscale đổi Host thành `127.0.0.1:8787` thì vẫn được chấp nhận, vì Origin vẫn khớp `--public-origin`.

## Treo trên VPS bằng systemd (P3, 09/12/2026)

Hướng dẫn đầy đủ nằm ở [../deploy/README.md](../../deploy/README.md): `bundle.sh` → `deploy.sh user@vps` → sửa `/etc/nso-farm/nso-farmd.env` → `systemctl restart nso-farmd`. Unit chạy bằng user `nso` và có hardening. Runtime và state nằm trong `/var/lib/nso-farm`, được giữ lại qua restart. Trên Ubuntu 24.04+, `NSO_POC_UNSHARE=/opt/nso/bin/unshare` cùng profile AppArmor riêng thay cho việc nới lỏng giới hạn user namespace của cả hệ thống. Nếu file này không thuộc root, hoặc nhóm/người khác ghi được, thì worker không chạy.
