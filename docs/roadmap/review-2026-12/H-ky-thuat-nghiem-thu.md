# Plan H — Kỹ thuật, tài nguyên và nghiệm thu

**Mục tiêu:** biết chính xác VPS cần bao nhiêu tài nguyên cho N ô, test tin cậy được, tài liệu không mâu thuẫn, và có danh sách nghiệm thu live rõ ràng cho người dùng.

**Phụ thuộc:** không. Làm song song với các plan khác.

**Đọc trước:** [quy tắc chung](README.md#quy-tắc-chung-mọi-plan-đều-phải-tuân-thủ), [SoakOffline.java](../../../poc/farm/tests/SoakOffline.java), `poc/farm/soak-offline.sh`, [PacketMappingTests.java](../../../poc/farm/tests/PacketMappingTests.java), [poc/deploy/README.md](../../../poc/deploy/README.md), `resources/farm/servers.json` + `.sha256`.

**Thứ tự:** H1 → H2 → H3 → H4 → H5.

---

## H1. Số đo tài nguyên cho VPS

1. Chạy `poc/farm/soak-offline.sh 30 4` và `30 8` (offline, sandbox deny-all, build riêng). Nếu máy chịu được thì thêm 16 worker. Ghi RSS trung bình/đỉnh mỗi worker, thread, FD, CPU (thêm đo CPU vào `SoakOffline` nếu chưa có: `ps -o %cpu`, `/proc/<pid>/stat` trên Linux).
2. Đo riêng chi phí xem game: một worker có/không có client gọi `frame` ở 2 FPS và 10 FPS, màn hình 176×220 so với 800×480.
3. Viết bảng "N ô → RAM/CPU khuyến nghị" vào `poc/deploy/README.md`, ghi rõ là số đo offline (chưa có mạng/game thật).
4. Nếu tham số JVM của worker chưa giới hạn heap thì đề xuất `-Xmx`/`-XX:MaxRAM` theo số đo, kiểm lại bằng soak. Không đổi mặc định macOS nếu tăng rủi ro; dùng biến môi trường riêng cho Linux.

## H2. Không vẽ frame khi không ai xem

**Khảo sát:** worker có tốn công vẽ/capture khi daemon không gọi `frame` không. Daemon có gọi `frame` định kỳ cho `SoakRecorder`/monitor không.

**Sửa (nếu có tốn):** chỉ capture khi có yêu cầu `frame`; không thay đổi vòng game của MicroEmulator. Đo lại bằng H1.

## H3. Sửa test chập chờn trong `PacketMappingTests`

**Hiện trạng:** README P1 ghi một lần FAIL `station failed to cast selected burst: DISABLED`, sau đó PASS 5/5.

1. Chạy lặp 30 lần (build riêng, deny-all) để tái hiện; ghi tỉ lệ lỗi.
2. Tìm phần phụ thuộc thời gian: chờ Display startup, keepalive của game thread, `aH` (lần dùng gần nhất) so với đồng hồ thật, cooldown.
3. Sửa test: chờ điều kiện thay vì `sleep`, hoặc tiêm đồng hồ. Chỉ sửa code chính nếu tìm ra lỗi thật, và ghi rõ.
4. Tiêu chí: 50/50 PASS liên tiếp trên macOS và trong `test-linux-docker.sh`.

## H4. Công cụ thêm/sửa server trong catalog

1. Script `tooling/update_servers.py`:
   - Nhận file JSON mới, kiểm schema giống loader (`LegacyBridge.configure`), cập nhật `servers.json` và `.sha256` cùng lúc.
   - In diff tên/host/port.
   - Không truy cập mạng, không resolve DNS.
2. Cờ `--check`: xác nhận `.sha256` khớp. Đưa vào danh sách kiểm tra trong CLAUDE.md và README.

## H5. Dọn tài liệu mâu thuẫn và lập checklist nghiệm thu live

1. README farm dòng 116 ("`B.aY()` … cấu hình muốn tắt hồi HP/MP bị từ chối") mâu thuẫn với mục "Thức ăn và hồi phục" (tự hồi HP/MP là tuỳ chọn). Sửa dòng 116 theo code hiện tại. Rà mục "Phạm vi đã có và giới hạn" cho khớp code.
2. Rà các plan [A](A-van-hanh-24-7.md)–[G](G-dashboard.md) đã làm, cập nhật `docs/roadmap/backlog.md` và `docs/progress/current-status.md`.
3. Tạo `docs/runbooks/live-acceptance-checklist.md`: mỗi dòng là một việc chỉ kiểm được trên server thật, gồm:
   - **Đã có từ trước:** 1 giờ liên tục; proxy thật; Quạt nhiều mục tiêu; đường đi bộ Remap; mua thức ăn; chạy trên VPS thật (AppArmor/unshare).
   - **Từ các plan:** bảo trì, `returnToVillage`, Quạt tự về, thông báo, đổi map khi lên cấp, cộng điểm, lọc nhặt, hang động, failover proxy.
   - Mỗi dòng có: cách quan sát, bằng chứng cần lưu (file metrics/events/frame), trạng thái (chưa làm / đạt / không đạt).
   - Ghi rõ mọi lượt live **do người dùng quyết định và bấm chạy**.
   - `docs/runbooks/` có kiểm tra riêng trong `check_docs.py`; đọc yêu cầu của nó trước khi tạo file.

---

## Tiêu chí xong

- Bảng tài nguyên có trong README deploy, kèm file kết quả soak trong `poc/farm/results/`.
- `PacketMappingTests` 50/50 PASS.
- `python3 tooling/check_docs.py --matrix` PASS. Checklist nghiệm thu tồn tại và được liên kết từ `docs/README.md`.
