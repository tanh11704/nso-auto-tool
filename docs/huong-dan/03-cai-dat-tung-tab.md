# 3. Cài đặt từng tab

Mở một ô, vào tab **Cài đặt**. Từ trên xuống có: khung **Cấu hình nhanh theo phái**, khung **Tài khoản & mạng**, hàng tab tính năng, rồi các trường của tab đó. Sửa xong luôn bấm **Lưu**.

## Cấu hình nhanh theo phái (preset)

Chọn phái rồi bấm **Áp cấu hình tối ưu cho phái này** để nạp bộ cài sẵn (hồi HP/MP, tỉ lệ cộng điểm, thứ tự skill, tầm nhặt, ngưỡng bình thấp, lịch NV ngày 06:15 và Tà Thú 07:00).

| Phái | Hệ | Tỉ lệ cộng mặc định | Ghi chú |
|---|---|---|---|
| 1 · Kiếm | Ngoại | 65 SM · 20 TP · 15 TL | Đánh đơn nhanh, hợp săn Tà Thú |
| 2 · Tiêu | Nội | 70 CK · 15 TP · 15 TL | Dọn quái cụm, nên nhặt rộng |
| 3 · Kunai | Ngoại | 70 SM · 10 TP · 20 TL | Khuyên dùng cày chay |
| 4 · Cung | Nội | 70 CK · 15 TP · 15 TL | Đứng xa tỉa quái |
| 5 · Đao | Ngoại | 65 SM · 10 TP · 25 TL | Máu dày, treo 24/7 ít tốn bình |
| 6 · Quạt | Nội | Buff / 70 CK solo | Quạt buff nuôi team |

SM = Sức mạnh, TP = Thân pháp, TL = Thể lực, CK = Chakra.

## Tài khoản & mạng

| Trường | Ý nghĩa |
|---|---|
| **Vai trò** | *Đánh quái* hoặc *Quạt buff*. |
| **Server** | Chọn server. Server ghi “chưa xác minh” nên thận trọng. |
| **Tài khoản** | Tên đăng nhập, hoặc SĐT/Email của tài khoản game. |
| **Tên nhân vật** | Bắt buộc nếu tài khoản có nhiều nhân vật. Chỉ có một nhân vật thì tự chọn. |
| **Mật khẩu** | Để trống nếu muốn giữ mật khẩu cũ. |
| **Nhóm mạng** | *Chung IP* (IP máy), *Tự gán proxy còn chỗ*, hoặc chọn một proxy cụ thể. |

## Tính năng

**Hồi phục**
- *Tự hồi HP / MP* kèm **ngưỡng %**: dưới ngưỡng thì tự hồi.
- *Tự ăn thức ăn* và **Cấp thức ăn** (1, 10, 20, 30, 40, 50, 60, 70, 90). Chọn cấp nhân vật ăn được.

**Tự động**
- *Tự kết nối lại*; *Tự mua thức ăn* (chỉ cấp ≤ 50, và chỉ khi nhân vật đang ở trường/làng).
- *Chết thì về làng rồi quay lại (Remap)*.
- Một số mục (Dùng skill hỗ trợ, Tránh PK ở cửa map, Đổi map khi hết boss, Tự sát hết MP…) nằm trong khối **Tính năng chưa hỗ trợ khi chạy thật**. Không nên bật; nếu bật, lúc Bắt đầu sẽ báo lỗi dạng `UNSUPPORTED_*`.

**Chờ hồi sinh** (ô Đánh quái, cần bật Remap): thời gian chờ 10–600 giây trước khi tự về làng.

**Giới hạn chết**: *Số lần chết mỗi giờ* (0 = tắt) và hành động khi đạt: *Thông báo / tiếp tục*, *Dừng đánh quái*, hoặc *Lùi map theo bảng lên cấp* (cần bật Lên cấp). Nên đặt khoảng 10 lần/giờ kèm *Dừng đánh quái*.

**Hành trang**: *Khi hành trang đầy* (thông báo / dừng đánh / tiếp tục) và *Ngưỡng ô trống* (0–10). Công cụ chỉ báo, không tự bán/cất/vứt đồ.

**Chiến đấu**: *Khoảng cách đánh* tính từ chỗ bắt đầu up. `0` là đánh toàn map.

## Lên cấp

Chỉ dành cho ô Đánh quái.

**Bảng cấp → map/khu**: bật *Tự chuyển map khi lên cấp*. Thêm các **khung** gồm *Từ cấp, Tới cấp, Map, Khu* (`-1` để client tự chọn) và *Map lùi riêng* (tuỳ chọn). Cấp phải ổn định 60 giây mới đổi map, và hai lần đổi cách nhau ≥ 10 phút. Không có bảng mặc định; bạn tự lập. Các nút hỗ trợ: *Thêm khung cấp*, *Xoá khung*, *Lưu mẫu cho server*, *Nạp mẫu của server*, *Chép bảng từ ô khác*, *Cập nhật số liệu map* và *Đề xuất bảng từ số liệu*. Số liệu EXP/giờ, chết/giờ chỉ để tham khảo.

**Lùi map khi chết nhiều**: đạt giới hạn chết thì lùi sang map thấp hơn, khoá map cũ 2 giờ.

**Cộng điểm**
- *Tự cộng tiềm năng* theo tỉ lệ Sức mạnh/Thân pháp/Thể lực/Chakra (0–100 mỗi chỉ số). Mỗi lượt tối đa 10 điểm, chờ server xác nhận.
- *Tự nâng cấp skill đầu tiên của thanh skill*, và *Ưu tiên AUTO* (cấp yêu cầu cao trước, hoặc diện rộng trước).

**Skill tấn công**: *Giữ cài đặt trong app*, *Tự chọn (AUTO)* (tối đa 5 skill), hoặc *Danh sách ID*.

**Bình HP / MP**: theo dõi số bình, ngưỡng cảnh báo, hành động khi ít bình (thông báo / dừng), tự mua bình (chọn bình HP/MP, giới hạn giá và yên dự trữ).

**Mua thức ăn từ dữ liệu đã ghi nhận**: dùng cho thức ăn cấp trên 50.

**Thay trang bị**: *Tự mặc trang bị tốt hơn*, tiêu chí đánh giá (*Ưu tiên chỉ số cày chay* khuyên dùng, hoặc *Theo cấp yêu cầu*), có cho giảm cấp nâng khi thay hay không.

**Nhân vật mới**: *Tự chạy nhiệm vụ đầu game* (Auto 20) đến một cấp (2–20), có thể chọn phái. Yêu cầu bật Lên cấp.

## Nhóm / Buff

**Auto nhóm**: *Tự lập / xin nhóm*, *Vai trò nhóm* (Xin vào / Mời vào), *Ô trưởng nhóm*, *Tên trưởng nhóm*, *Tên thành viên mời* (cách nhau dấu phẩy).

**Auto buff** (chỉ có hiệu lực với Quạt): bật *Buff*, *Hồi sinh*, *Tới buff xa*, *Tới hồi sinh xa*. *Mục tiêu* là theo tên hoặc trưởng nhóm. Dưới đó có danh sách ô để **tick các ô Đánh quái cần phục vụ**.

**Buff xa & điểm chờ**: Quạt phục vụ ô được tick theo thứ tự ưu tiên hồi sinh → ô lâu chưa buff → ô gần nhất. Tuỳ chọn: *tới buff rồi quay về điểm chờ*, *Điểm chờ* (Cột khu / Vị trí lúc bắt đầu), *Map điểm chờ*, *MP dự trữ (%)*.

**Quạt tự hồi sinh**: nếu Quạt chết, chờ người khác hồi sinh, quá hạn thì về làng rồi quay lại điểm chờ.

**Skill buff**: tick *Toàn bộ skill buff đã học* hoặc từng skill (danh sách hiện khi nhân vật đã vào game).

## Nhặt / Lọc

*Khoảng cách nhặt* và danh sách **Item lọc** (chọn item muốn nhặt).

## Tàn sát

Các tuỳ chọn đánh quái: quái thường, tinh anh, thủ lĩnh, săn TA/TL, theo nhóm… Phần lớn hiện nằm trong khối “chưa hỗ trợ”. Dùng khi tương lai được xác minh.

## NV hằng ngày

Tự làm nhiệm vụ hằng ngày của hiệu trưởng (tối đa 20 lượt/ngày), xong thì về map up. Bật *Tự chạy mỗi ngày*, đặt **giờ chạy** và **Map quay lại up** (“map hiện tại” hoặc map cụ thể). Quá 10 phút không tiến triển (ví dụ đầy hành trang) thì dừng. Chỉ dành cho ô Đánh quái.

## Tà Thú

Tương tự NV ngày nhưng cho nhiệm vụ Tà Thú: nhận nhiệm vụ, tới map, đánh tới khi báo xong. Còn lượt thì nhận tiếp, hết lượt thì về map up. Trùng giờ với NV ngày thì NV ngày làm trước.

## Màn hình

Chọn **kích thước màn hình game** (từ 176×220 gốc đến 1280×720). Lớn hơn thì thấy nhiều map hơn nhưng tốn CPU hơn. *Ẩn thông tin phụ* giấu cột chữ bên trái màn hình game; dashboard vẫn hiện đủ thông tin. Chỉ áp dụng ở lần Bắt đầu kế tiếp.

## PK âm, Danh vọng, Hang động, Auto 20

Các tab này mở **chức năng gốc của game** (xem [Chức năng app](04-cong-cu-phu.md#chức-năng-app)). Bấm nút “Mở … trong app”.

## Đập đồ

**Auto đập đồ theo cài đặt**: nâng cấp trang bị trong hành trang, chỉ chạy khi nhân vật ở làng/trường.

| Trường | Ý nghĩa |
|---|---|
| Bật Auto đập đồ / Tự chạy mỗi lần về làng | Bật tính năng, và tự chạy mỗi lần về làng. |
| Dùng Cẩn thận | Tăng tỉ lệ 1,5× nhưng tốn lượng. |
| Dùng Bảo hiểm (từ cấp …) | Chỉ dùng khi đạt mốc cấp. |
| Cho phép tự khoá đồ / vượt 250% đá | Mở các điều kiện an toàn mặc định. |
| Nâng tới cấp mục tiêu (1–16) | Dừng khi tới cấp. |
| Tỉ lệ thành công tối thiểu | Không đập nếu tỉ lệ thấp hơn. |
| Dùng đá tối đa cấp (1–12) | Giới hạn loại đá. |
| Yên / Lượng dự trữ | Không dùng quá số này. |
| Số lượt tối đa mỗi phiên / Dừng khi trượt liên tiếp | Giới hạn rủi ro. |
| Loại trang bị | Nón, vũ khí, áo, dây chuyền, găng tay, nhẫn, quần, ngọc bội, giày, bùa. |

> [!CAUTION]
> Đập đồ có thể làm mất hoặc giảm cấp đồ. Hãy đặt tỉ lệ tối thiểu cao, giới hạn lượt thấp và dự trữ yên, lượng hợp lý.

## Chuẩn bị gate P5 (offline)

Nút cuối bảng Cài đặt, thuộc chế độ kiểm thử `p5`. Người dùng thông thường (`--mode live`) có thể bỏ qua.
