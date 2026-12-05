# Các phương án và Weighted Decision Matrix

## Phạm vi, bằng chứng
Đây là đánh giá Proposed trước PoC, không phải benchmark. [CLI audit](../discovery/nso-cli-audit.md) xác nhận launcher đã dùng MicroEmulator Headless; [game loop](../reverse-engineering/game-loop-analysis.md) chỉ ra update/repaint liên kết; `GameMidlet.destroyApp` rỗng (`legacy/NST_PC_V1/game/nso/GameMidlet.java:31`). Những dữ kiện này làm giảm giá trị của viết lại core ngay.

## Các phương án
| Phương án | Phạm vi | Công sức/rủi ro | Compatibility và nâng cấp | Prototype |
|---|---|---|---|---|
| A CLI-first | Giữ script runner làm runtime và control | Ít cho script; nhiều để đạt daemon/recovery | Hiện shutdown theo EOF/System.exit; coupling CLI | Có đường compile; chưa runtime test |
| B MicroEmulator | Chạy JAR PC bằng Headless, bọc lifecycle | Thấp hơn rebuild decompile; cleanup/RMS cần kiểm chứng | Binary giữ behavior; adapter phải pin hash | Sớm nhất để kiểm chứng startup offline |
| C Headless adapter mới | Giữ core, thay platform ports | Cao: obfuscation, update/render coupling | Phải duy trì MIDP/resource/input compatibility | Chậm hơn B |
| D Selective extraction | Chỉ tách logic độc lập | Cao nếu dùng làm runtime đầy đủ; hữu ích cho pure logic | Mất feature nếu chưa mapping đủ | Test pure function sớm; gameplay muộn |
| E Hybrid | B trong worker; tái dùng CLI parser; control plane nhỏ | Vừa; IPC/reconcile mới | Cô lập binary, thay adapter theo version | B trước, thêm management sau |

## Trọng số và điểm
Điểm 1–5: cao thuận lợi; “công sức” cao nghĩa ít công. Reliability và correctness quan trọng hơn feature. Resource chỉ là giả thuyết, chưa dùng cho sizing. E là đích sau B; không so thời gian triển khai E với một PoC B như sản phẩm tương đương.

| Tiêu chí | Trọng số | A | B | C | D | E |
|---|---:|---:|---:|---:|---:|---:|
| Correctness/compatibility | 20 | 3 | 4 | 2 | 2 | 4 |
| Stability/reliability dự kiến | 20 | 2 | 3 | 2 | 2 | 4 |
| Công sức triển khai | 12 | 4 | 4 | 1 | 1 | 3 |
| Resource efficiency chưa đo | 8 | 3 | 3 | 4 | 4 | 3 |
| Maintainability | 10 | 2 | 3 | 2 | 2 | 4 |
| Testability | 10 | 2 | 3 | 4 | 4 | 4 |
| Feature coverage | 8 | 3 | 4 | 3 | 1 | 4 |
| Nâng cấp adapter | 6 | 2 | 3 | 1 | 1 | 4 |
| Thời gian prototype | 6 | 4 | 5 | 1 | 1 | 3 |
| Tổng Σ(w×s)/100 | 100 | 2,72 | 3,52 | 2,20 | 2,04 | 3,74 |

Điểm là judgment có điều kiện, không là kết quả thực nghiệm. E chỉ đạt reliability4 nếu supervisor/fencing/soak gates được triển khai; hiện chưa có. Nếu bỏ tiêu chí resource chưa đo và chuẩn hóa 92 điểm còn lại: A2,70/B3,57/C2,04/D1,87/E3,80; thứ tự E→B không đổi. Nếu PoC B không khởi tạo được an toàn, reliability/compatibility của B và E phải chấm lại, không cố bảo vệ lựa chọn.

## Khuyến nghị
PoC dùng B; target E tối giản, process/session. Giữ C là fallback nếu NoUi vẫn bắt buộc display hoặc không quan sát được state. D chỉ áp dụng cho component chứng minh độc lập. Các phương án chưa được người dùng phê duyệt; xem [ADR002](../adr/ADR-002-headless-runtime-strategy.md), [PoC](../roadmap/proof-of-concept.md).
