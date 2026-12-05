# ADR-002: Headless Runtime Strategy

- Status: **Proposed** — chưa được người dùng phê duyệt.
- Ngày: 30/11/2026.

## Context
Headless entry có sẵn nhưng NoUi vẫn raster, RMS memory và native reachability chưa rõ.

## Decision đề xuất
B PoC trước; E hybrid làm target có điều kiện; chưa tắt render.

## Alternatives
A script runtime nguyên trạng; C platform adapter; D selective extraction.

## Evidence
[Căn cứ source/analysis](../architecture/headless-feasibility.md); [inventory](../evidence/inventory.json). Đây là lựa chọn thiết kế dựa trên khảo sát tĩnh, không kết quả runtime benchmark.

## Positive consequences
Giữ runtime behavior và giảm phạm vi thay đổi ban đầu.

## Negative consequences
Vẫn phụ thuộc java.desktop/images/fonts và lifecycle legacy.

## Risks
Actual startup/shutdown offline chưa thử.

## Revisit conditions
No-display/native/resource test fail, hoặc measurement cho thấy rendering là bottleneck. Chỉ cập nhật Accepted khi có quyết định phê duyệt rõ; ghi evidence PoC và lịch sử thay đổi.

## Related
[Roadmap](../roadmap/implementation-roadmap.md), [PoC gate](../roadmap/proof-of-concept.md), [target architecture](../architecture/target-architecture.md).

## Evidence update — PoC Phase 2 (01/12/2026)
True headless trên macOS **VERIFIED**: `Headless.main` + `NoUiDisplayComponent`, 0 cửa sổ AWT, game loop ~26 fps, không cần Xvfb/virtual display, không cần display adapter. Raster rendering vẫn chạy mỗi frame (chi phí CPU đo được). Phát hiện mới: game thử HTTP fetch lúc khởi động (`bv.s`, ngoài GCF) → network deny + audit là bắt buộc. Option C (display adapter) chỉ cần nếu chuyển sang nền tảng không có AWT (iOS). Khuyến nghị: **Accept B cho macOS** (chờ duyệt). Evidence: [headless](../poc/headless-experiment-report.md), [display](../poc/display-dependency-report.md).
