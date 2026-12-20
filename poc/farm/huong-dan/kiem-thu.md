# Kiểm thử và chẩn đoán

[← Danh mục chức năng](../README.md) · Vận hành và kiểm thử

Kiểm tra offline, đo tải và nghiệm thu.

## Kiểm tra offline

```sh
poc/farm/test-mapping.sh         # scheduler / login state machine / error codes
poc/farm/test-packets.sh         # game.jar thật, world/socket/packet queue giả, OS deny-all
poc/farm/test-bridge.sh          # worker UDS thật, guard, config/readback/PNG, credential canary
poc/farm/test.sh                 # profile / daemon / JVM / UDS / HTTP / gate P5
poc/farm/test-p5-network.sh      # relay + sandbox + GCF + expiry + SOCKS5, chỉ TCP loopback giả
poc/farm/soak-offline.sh 5 2     # soak worker thật offline (phút, số worker); build riêng
python3 tooling/check_legacy_descriptors.py   # mọi member legacy khớp descriptor game.jar ghim
node poc/farm/tests/UICatalogTests.js
node poc/farm/tests/UIDailyTests.js
node poc/farm/tests/UITaThuTests.js
node poc/farm/tests/UILoginTests.js
node poc/farm/tests/UIGameViewTests.js
poc/scripts/run-tests.sh all     # regression lifecycle/RMS/network PoC
node --check poc/farm/resources/farm/app.js
python3 tooling/audit_snapshot.py --check
python3 tooling/check_docs.py --matrix
python3 tooling/update_servers.py --check
```

Kết quả farm/bridge/mapping/packet được lưu tại `results/`. Test packet không chứa server game giả nghe TCP: packet được kiểm trong outgoing queue và socket bộ nhớ, bên ngoài vẫn deny-all. Original game SHA-256: `aaf40eba6793fd1ad23c0acf81e73cd7b2fc5eca98ecc85b1a3677c06057d3de`.

## Kiểm thử và nghiệm thu

Chạy `poc/farm/test-progression.sh`: build riêng vào runtime root, không đổi jar daemon đang dùng; ProgressionTests, FarmTests, PacketMappingTests (game.jar thật trong sandbox deny-all), toàn bộ UI*Tests.js. Các gate khác: `python3 tooling/check_legacy_descriptors.py`, `python3 tooling/audit_snapshot.py --check`, `python3 tooling/check_docs.py --matrix`. Kết quả offline ở `results/plan-b-last-run.txt`.

**UNKNOWN live:** đường map/khu khi lên cấp và sau chết; quest lên cấp rồi về đúng band; thời gian khoá map qua reconnect; cộng tiềm năng và nâng skill được server xác nhận; thanh skill được dùng trong đánh thật; task `as20` theo dữ liệu server. Không start/login/restart ô thật trong phiên triển khai này. Phần Ghi nhận/mua/học/mặc mới chỉ được compile, kiểm schema/store/controller thuần/Node và bytecode tĩnh; test packet/runtime mới đang chờ quyền mở sandbox. Không dùng báo cáo Plan B cũ làm evidence cho phần mới.

## Plan H · Kiểm tra và vận hành

- `python3 tooling/update_servers.py --check` kiểm schema và SHA-256. Dùng `python3 tooling/update_servers.py /đường/dẫn/mới.json` để in thay đổi và cập nhật hai file. Kiểm thủ công chủ sở hữu trước khi đổi cờ verified. Công cụ không tra DNS. Build lại để đóng gói danh mục mới.
- `bash poc/farm/repeat-packets.sh 30` đạt 30/30 trước khi sửa. Sau lượt đầu 50/50, suite tổng hợp phát hiện một lần FOLLOW_INVALID_POSITION. **VERIFIED** vòng cập nhật `a.run()` đọc `a.k:Z` và thoát tại offset 577. Test đợi màn hình đăng nhập, cho vòng đó kết thúc trong JVM test rồi mới đặt tọa độ giả, tách đồng hồ cooldown và bắt gói dưới khóa hàng đợi. Không sửa vòng game thật. Lặp lại bằng `bash poc/farm/repeat-packets.sh 50`. Xem [kết quả macOS](../results/packet-repeat-50.txt). Linux cần Docker đang chạy và image đã có sẵn với `NSO_PACKET_REPEAT=50 bash poc/scripts/test-linux-docker.sh`.
- **VERIFIED** vòng MicroEmulator vẫn vẽ. Listener đếm lần vẽ, chỉ sao chép điểm ảnh và mã hóa PNG khi có yêu cầu. Daemon không định kỳ chụp khung hình cho SoakRecorder. Bài đo tải chủ động lấy một ảnh mỗi 2 giây. Xem [đo tài nguyên](../../deploy/README.md) và [checklist live](../../../docs/runbooks/live-acceptance-checklist.md).
