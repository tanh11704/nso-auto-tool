# Bộ hình ảnh & Prompt cho Dashboard NSO (`poc/farm/resources/farm/assets/`)

Tất cả hình ảnh được lưu dưới `poc/farm/resources/farm/assets/` và được `FarmDaemon` phục vụ qua `/assets/<tên-file>` (cùng `/favicon.ico`), tuân thủ nguyên vẹn `Content-Security-Policy` (`img-src 'self' blob:`).

Nếu muốn thay hoặc tự tạo lại ảnh khác (Midjourney, Flux, Gemini / Imagen, SDXL…), hãy giữ **đúng tên file** bên dưới rồi chạy lại `poc/build.sh` để đóng gói vào `nso-poc.jar`.

| Tên file | Vị trí trên website | Kích thước khuyến nghị | Ghi chú màu sắc |
| --- | --- | --- | --- |
| `brand-logo.png` | Logo thanh tiêu đề & favicon | `128×128` (1:1) | Nền trắng tinh, xanh ngọc `#0f766e` + vàng đồng |
| `hero-login.png` | Banner đầu khung đăng nhập `#auth` | `960×540` (16:9) | Làng Ninja buổi sáng nắng nhẹ, hoa anh đào |
| `workspace-banner.png` | Banner đầu màn hình `#workspace` | `1100×460` (21:9) | Để thoáng bên trái cho lớp phủ chữ trắng mờ |
| `empty-slots.png` | Khi danh sách ô treo trống | `640×360` (16:9) | Cuộn nhiệm vụ + băng trán xanh ngọc, nền sáng |
| `forge-banner.png` | Đầu mục Auto đập đồ (tab `Đập đồ`) | `960×400` (21:9) | Lò rèn sáng sủa, đe đá + đá nâng cấp xanh/vàng |
| `class-1-kiem.png` | Avatar phái `1 · Kiếm` (Hirosaki) | `256×256` (1:1) | Ngoại công · kiếm katana + hào quang xanh dương |
| `class-2-tieu.png` | Avatar phái `2 · Tiêu` (Hirosaki) | `256×256` (1:1) | Nội công · phi tiêu 4 cánh phát sáng xanh cyan |
| `class-3-kunai.png` | Avatar phái `3 · Kunai` (Ookaza) | `256×256` (1:1) | Ngoại công · song dao kunai + xoáy gió ngọc |
| `class-4-cung.png` | Avatar phái `4 · Cung` (Ookaza) | `256×256` (1:1) | Nội công · cung năng lượng chakra xanh lam |
| `class-5-dao.png` | Avatar phái `5 · Đao` (Haruna) | `256×256` (1:1) | Ngoại công · đại đao bản rộng + hào quang vàng ấm |
| `class-6-quat.png` | Avatar phái `6 · Quạt Chiến` (Haruna) | `256×256` (1:1) | Nội công solo · quạt xếp xanh ngọc + lốc gió |
| `class-6-quat-buff.png` | Avatar `Quạt Buff · Hỗ trợ` | `256×256` (1:1) | Quạt tím-trắng `#6d28d9` + cánh hoa hồi máu |

---

## Prompt chi tiết để gen / thay thế từng ảnh

### 1. `brand-logo.png` (128×128, tỷ lệ 1:1)
- **Tiếng Việt:** Biểu tượng shuriken ninja kết hợp cuộn bí kíp màu xanh ngọc (`#0f766e`) và viền vàng ấm trên nền trắng tinh, phong cách icon game anime 2D sắc nét, không chữ.
- **Prompt:**
  `Stylized emerald-teal (#0f766e) and warm gold Japanese ninja shuriken combined with a rolled parchment scroll emblem, centered on a pure white (#ffffff) background, crisp vector-like 2D anime game UI icon style, bright daylight aesthetic, no text, no letters, no watermark.`

### 2. `hero-login.png` (960px ngang, tỷ lệ 16:9)
- **Tiếng Việt:** Làng trường học Ninja Nhật Bản buổi sáng nắng đẹp, hoa anh đào nở bên mái gỗ truyền thống, hai ninja chibi chuẩn bị xuất phát, tông sáng pastel hợp giao diện nền trắng.
- **Prompt:**
  `Bright sunlit morning Japanese Ninja School village, cherry blossom trees blooming beside traditional wooden dojo rooftops, misty sky-blue mountains in background, two cheerful chibi ninja apprentices ready for adventure on a stone path, soft mint, sky blue and warm sunlight pastel palette, clean 2D anime RPG illustration, no text, no UI overlays, no watermark.`

### 3. `workspace-banner.png` (1100px ngang, tỷ lệ 21:9)
- **Tiếng Việt:** Toàn cảnh thung lũng Ninja ban ngày thoáng đãng, cây anh đào và mái trường bên phải, chừa vùng trời/mây sáng trống bên trái để chữ tiêu đề nổi rõ.
- **Prompt:**
  `Wide panoramic bright airy daylight Japanese ninja mountain valley, soft white clouds, pale mint-teal sky, cherry blossom branches and distant wooden dojo rooftops framed on the right half, leaving clean bright open pastel sky and mist on the left half for UI text legibility, crisp 2D anime RPG scenic background, no text, no watermark.`

### 4. `empty-slots.png` (640px ngang, tỷ lệ 16:9)
- **Tiếng Việt:** Cuộn nhiệm vụ ninja buộc dây xanh ngọc, băng trán ninja và cọc gỗ tập luyện trên hiên dojo ngập nắng.
- **Prompt:**
  `Friendly bright-daylight still life on a sunlit wooden dojo veranda: a rolled parchment ninja mission scroll tied with emerald-teal ribbon, a crisp teal ninja headband, and a mini wooden training post beside floating cherry blossom petals, soft pastel sky-blue and white clean background, 2D anime game illustration, no text, no watermark.`

### 5. `forge-banner.png` (960px ngang, tỷ lệ 21:9)
- **Tiếng Việt:** Lò rèn ninja ban ngày tươi sáng, đe đá, các viên đá cường hóa phát sáng xanh cyan và vàng đồng kèm tia lấp lánh.
- **Prompt:**
  `Bright stylized 2D anime Japanese ninja blacksmith workshop on a sunny day, clean stone anvil on the right, glowing cyan, emerald and warm gold crystal upgrade stones floating softly with sparkling hammer-forge stars, airy light-amber and mint daylight lighting, crisp anime RPG art style, no text, no watermark.`

### 6. `class-1-kiem.png` (256×256, tỷ lệ 1:1)
- **Prompt:**
  `Cute chibi anime ninja swordsman (Kiếm class) holding a gleaming katana sword with crisp sky-blue slash energy aura, neat indigo and teal shinobi outfit, cheerful confident expression, centered on a soft pastel sky-blue and white background, 2D game portrait icon, no text, no watermark.`

### 7. `class-2-tieu.png` (256×256, tỷ lệ 1:1)
- **Prompt:**
  `Cute chibi anime ninja assassin (Tiêu class) throwing glowing cyan and golden four-point shuriken stars with nimble speed trails, sleek teal-navy shinobi outfit, centered on a soft pastel mint-blue and white background, 2D game portrait icon, no text, no watermark.`

### 8. `class-3-kunai.png` (256×256, tỷ lệ 1:1)
- **Prompt:**
  `Cute chibi anime ninja (Kunai class) wielding twin sharp silver kunai blades surrounded by emerald wind swirls, emerald-teal and charcoal shinobi vest, agile pose, centered on a soft pastel emerald-mint and white background, 2D game portrait icon, no text, no watermark.`

### 9. `class-4-cung.png` (256×256, tỷ lệ 1:1)
- **Prompt:**
  `Cute chibi anime ninja archer (Cung class) drawing a glowing azure chakra energy bow and spirit arrow with crisp sparkles, teal-blue shinobi archer gear, focused bright expression, centered on a soft pastel ice-blue and white background, 2D game portrait icon, no text, no watermark.`

### 10. `class-5-dao.png` (256×256, tỷ lệ 1:1)
- **Prompt:**
  `Cute chibi anime ninja warrior (Đao class) holding a sturdy broad curved odachi blade with warm amber-gold aura, emerald and amber shinobi shoulder guards, dependable stance, centered on a soft pastel warm-cream and jade background, 2D game portrait icon, no text, no watermark.`

### 11. `class-6-quat.png` (256×256, tỷ lệ 1:1)
- **Prompt:**
  `Cute chibi anime ninja wind mage (Quạt Chiến class) waving an ornate emerald-teal and white folding war fan with swirling wind magic rings, scholar-ninja robe, centered on a soft pastel mint-sky and white background, 2D game portrait icon, no text, no watermark.`

### 12. `class-6-quat-buff.png` (256×256, tỷ lệ 1:1)
- **Prompt:**
  `Cute chibi anime ninja healer (Quạt Buff support class) holding a glowing violet (#6d28d9) and white ornate folding fan surrounded by soft lavender healing lotus petals and golden sparkles, gentle smile, centered on a soft pastel lavender and white background, 2D game portrait icon, no text, no watermark.`
