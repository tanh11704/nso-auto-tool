# Next actions

## Cập nhật 01/12/2026 (sau PoC Phase 2)
1. Người dùng review và quyết định ADR-001/002/004/006/007/011 (đều có evidence runtime, vẫn Proposed).
2. Milestone đề xuất: **Single Worker Runtime trên macOS** (B05 snapshot ACL, B07 logs, B10 worker host) — xem [final PoC report](../poc/final-poc-report.md).
3. Song song: **B21 spike GraalVM Native Image trên macOS** để đánh giá đường iOS trước khi đầu tư sâu vào process-per-runtime.
4. Soak dài trên macOS (`caffeinate -i`), 8–24 h.

Các mục dưới là kế hoạch 30/11/2026; P1–P4, P6–P8 đã thực hiện trên macOS.


## Điểm dừng hiện tại
Chỉ nghiên cứu/thiết kế đã được phép. Không tự triển khai PoC, sửa client, login hay production. Bộ docs đủ để review lựa chọn baseline/architecture; còn runtime gates rõ ràng, không giả hoàn tất mọi reverse engineering.

## Sau review của người dùng
1. Chốt hoặc sửa10 ADR Proposed, đặc biệt binary PC baseline, process/session, lifecycle desired/reboot, persistence và IPC.
2. Nếu phê duyệt scope PoC P1–P3: thực hiện B01 fake lifecycle harness + B02 hash/descriptor check, không load actual game.
3. Chứng minh network-deny và attempt-audit coverage trước xin/chốt gate actual binary B03. Không dùng `./nso-cli example.nso` để thử ad hoc.
4. Nếu B03 qua: B04 RMS roundtrip và B05 minimal read-only snapshots; nếu fail: ghi blocker/fallback, không tự rewrite client.
5. Tiếp tục milestone theo dependency graph; chỉ mở gameplay/server test khi explicit authorization/profile có đủ.

## Khi tiếp tục session mới
Đọc [current status](current-status.md) → [review](independent-review.md) → [open questions](open-questions.md) → [PoC](../roadmap/proof-of-concept.md), verify hashes và kiểm scope approval mới nhất. Không redo toàn audit nếu artifacts chưa đổi; khi hash đổi invalidate mappings/contract tương ứng và ghi delta. Không chuyển Proposed thành Accepted theo suy đoán.
