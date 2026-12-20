# Hồi phục và thức ăn

[← Danh mục chức năng](../README.md) · Farm và vật phẩm

Ngưỡng HP, MP, thức ăn, mua bổ sung và giới hạn chi phí.

## Thức ăn và hồi phục

- **Tự hồi HP/MP là tuỳ chọn** (trước đây bắt buộc với ô Đánh quái). Client tự kiểm tra: `A.w()`/`A.u()` chỉ dùng bình khi `aM.bq`/`aM.br` bật. Vòng auto `B.aY()` chỉ so ngưỡng `aM.dn`/`aM.do`, rồi gọi hai hàm đó.
- **Tự ăn thức ăn** → `aM.bs`, **Cấp thức ăn** → `aM.dp`. Khi `aM.bs` bật, nhân vật còn sống và không có hiệu ứng thức ăn, phần cập nhật nhân vật của client (`aM.bN()`, chạy cả khi không auto) dùng món thức ăn (item loại 18) đúng cấp `aM.dp` có trong hành trang (`bK.F(ô)`). Cấp hợp lệ là 9 lựa chọn trong menu của client: 1, 10, 20, 30, 40, 50, 60, 70, 90. Dữ liệu item của server Bisento khớp: Cơm nắm, Tempura, Katsudon, Sashimi, Gà quay, Đùi heo sữa, Gà Tây, Tôm hùm, Haggis.
- **Tự mua thức ăn** → `aM.bO`. Trong vòng auto (`B.aV()`), client chỉ mua khi đứng ở trường/làng, hành trang còn trên 1 ô trống, chưa có món cấp đó, và cấp ≤ 50. Ví dụ: lúc làm nhiệm vụ hằng ngày (nhân vật về trường). Client mua 2 phần, hoặc 1 phần nếu đang có hiệu ứng thức ăn. Bật tự mua với cấp > 50 bị từ chối (`FOOD_LEVEL_NOT_BUYABLE`). Cấp ngoài danh sách bị từ chối (`UNSUPPORTED_FOOD_LEVEL`), chỉ khi có bật ăn hoặc mua.
- Đã kiểm trên `game.jar` thật (offline): readback cờ, bình HP/MP không dùng khi tắt, và client ăn đúng món cấp 30 trong hành trang (bỏ qua món cấp 20) rồi không ăn khi tắt. Việc mua chưa quan sát trên server thật (UNKNOWN). Điều kiện `aM.cs > 3` trong `B.aV()` chưa rõ nghĩa.
- **Dùng skill hỗ trợ** → `aM.bt`, **chỉ cho ô Đánh quái**. Client dùng cờ này ở hai chỗ:
  - Khi không có task auto (`B.c` rỗng), `aM.bN()` cứ mỗi 500 ms tự dùng lên bản thân (`bK.dp`) một skill hỗ trợ đã học, đã hồi chiêu xong và chưa có hiệu ứng trên người.
  - Trong task auto (đánh quái, nhiệm vụ hằng ngày), `c.E()`/`c.a(...)` chọn skill hỗ trợ đã hồi chiêu xong để dùng.
  - Với Quạt buff, bộ lập lịch buff chạy khi không có task, nên client sẽ chen ngang. Vì vậy `apply()` luôn ghi `false` cho Quạt, còn kích hoạt Quạt có bật mục này thì bị từ chối (`SUPPORT_SKILL_GRINDER_ONLY`). Dashboard khoá mục này với Quạt (chỉ tắt được).
  - Đã kiểm trên `game.jar` thật: bật thì client tự dùng đúng 1 skill lên bản thân lúc rảnh; tắt, hoặc đang có task, thì không dùng. Sau khi gửi gói cast, client nạp khung hình animation (`aM.cd`). Fixture headless không có khung hình nên test chỉ chấp nhận đúng lỗi đó. Việc dùng skill trong task chưa quan sát trên server thật.
