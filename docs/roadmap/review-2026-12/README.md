# Plan sửa theo review 09/12/2026

Bộ plan này chia review hệ thống auto NSO (09/12/2026) thành 8 nhóm. Mỗi file là **một plan độc lập** để giao cho một phiên LLM/agent sửa. Các đề xuất gốc được giữ lại để đối chiếu. Xem [hướng dẫn vận hành](../../../poc/farm/README.md) để biết phạm vi đã triển khai.

## Website I–K

- [I — Bảng đối chiếu](I-doi-chieu-website.md) kiểm tra menu, công tắc và cấu hình mặc định.
- J bổ sung dữ liệu quan sát theo server, menu NPC và hành trang chỉ đọc.
- K gom nhóm giao diện, thêm tra cứu và điều hướng theo nhân vật.

Kiểm thử offline chưa xác nhận độ phủ dữ liệu trên server thật hoặc toàn bộ tính năng desktop.

## Website L–P

[Hướng dẫn và giới hạn kiểm chứng](../../../poc/farm/huong-dan/tra-cuu.md) bao gồm nhóm cài đặt client, luyện đá PC, chọn bãi theo quan sát, độ phủ dữ liệu từng server và kiểm thử. Dữ liệu thực tế phụ thuộc từng server và nhân vật đã vào game.

## Các đề xuất ban đầu

| Plan | Nội dung | Phụ thuộc | Ưu tiên |
|---|---|---|---|
| [A — Vận hành 24/7](A-van-hanh-24-7.md) | Retry, bảo trì, múi giờ, thông báo, đầy hành trang, chết liên tục, chờ hồi sinh, Quạt chết | — | 1 |
| [C — Đánh quái](C-danh-quai.md) | Lọc nhặt, bán/cất/vứt đồ, lọc quái, đan, phân thân, PK | A (sự kiện, `bagFree`) | 2 |
| [B — Đa cấp độ](B-da-cap-do.md) | Bảng level → map, cộng điểm, học skill, mặc đồ, mua bình | A, C | 3 |
| [E — Nhiệm vụ & hoạt động ngày](E-nhiem-vu-ngay.md) | Hang động, NV ngày không đánh quái, Tà Thú bị tranh, lịch trong ngày | A | 4 |
| [D — Quạt buff](D-quat-buff.md) | Ưu tiên skill, tự buff, Quạt lên cấp, bình MP, buff xa | A (A8) | 5 |
| [F — An toàn tài khoản & mạng](F-an-toan-mang.md) | Proxy dự phòng, giờ nghỉ, cảnh báo chung IP, đổi version | A | 6 |
| [G — Dashboard & UX](G-dashboard.md) | Bảng tổng quan, biểu đồ, nhật ký, thao tác hàng loạt, áp nóng | A (sự kiện) | song song |
| [H — Kỹ thuật & nghiệm thu](H-ky-thuat-nghiem-thu.md) | Tài nguyên VPS, test chập chờn, thêm server, dọn tài liệu | — | song song |

## Quy tắc chung: mọi plan đều phải tuân thủ

Agent nhận plan phải đọc [CLAUDE.md](../../../CLAUDE.md) và [poc/farm/README.md](../../../poc/farm/README.md) trước. Tóm tắt các luật bắt buộc:

1. **Không sửa** `legacy/`, `NSO-CLI/` hay jar ghim. Can thiệp hành vi game chỉ qua reflection (`LegacyAccess`, ghim **tên + descriptor**) hoặc `LegacyGuardAgent` trong bộ nhớ. Mapping lệch thì **fail closed**: từ chối hoặc kết thúc worker.
2. **Hook game mới phải khảo sát trước.** Dùng `javap -p -c` trên `NSO-CLI/lib/MICRO_NST.jar` / `game.jar` ghim, đối chiếu với `legacy/NST_PC_V1/game/*.case.java`. Ghi kết luận vào README farm với nhãn VERIFIED / INFERRED / UNKNOWN. **Không tự chế packet.** Chỉ gọi lại API/handler/task mà client đã có. Không tìm thấy engine trong client thì **dừng mục đó và báo lại**, không đoán.
3. Thêm member legacy mới thì cập nhật `tooling/check_legacy_descriptors.py` cho tới khi PASS.
4. **Không có dependency ngoài**, không Maven/Gradle/JUnit. Test là `main()` tự viết in `PASS/FAIL`. UI test là Node không cần DOM.
5. **Mạng mặc định bị chặn.** Không start/login/restart ô thật, không duyệt P5, không gia hạn policy để "thử". Kiểm thử bằng fake worker, world/socket giả, `sandbox-exec` deny-all. Những gì chỉ kiểm được trên server thật thì ghi **UNKNOWN — cần nghiệm thu live do người dùng quyết định**.
6. **Không ghi mật khẩu/token** vào args, log, profile JSON hay RMS. Bí mật mới (ví dụ token bot thông báo) đi qua `Secrets`.
7. **Mục chưa hỗ trợ phải bị từ chối** khi activate (`UNSUPPORTED_*`), không âm thầm bỏ qua. Mở một mục thì gỡ khỏi danh sách unsupported **và** thêm test chứng minh nó được áp vào client.
8. **Schema profile strict.** Field mới phải có trong `Profiles.defaults`, được bổ sung bằng `putIfAbsent` cho profile cũ, có kiểm tra miền giá trị, và có test migration.
9. **Hành vi macOS giữ nguyên.** Thay đổi mặc định chỉ được làm qua cờ/biến môi trường mới.
10. Tài liệu và chuỗi UI viết **tiếng Việt**.
11. Khi daemon có thể đang chạy, dùng `poc/farm/test-follow.sh`, `test-visit.sh`, `test-app-mapping.sh` (build riêng). Chỉ chạy `poc/build.sh` / `test.sh` khi chắc chắn không có daemon dùng `poc/build/`.

## Định nghĩa "xong" cho mỗi mục

- Code + test offline PASS: suite liên quan, `node --check poc/farm/resources/farm/app.js`, `python3 tooling/check_legacy_descriptors.py`, `python3 tooling/audit_snapshot.py --check`, `python3 tooling/check_docs.py --matrix`.
- Mã lỗi mới có thông báo tiếng Việt trong `errorMessages` của `app.js`.
- README farm có mục mới hoặc cập nhật, ghi rõ phần nào VERIFIED offline, phần nào UNKNOWN trên server thật.
- Không chạy live. Cuối phiên, liệt kê việc cần người dùng nghiệm thu live.
