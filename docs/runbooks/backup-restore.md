# Runbook backup / restore — Proposed

## Scope
Chưa có DB/platform production để thực thi. Storage design ở [persistence](../architecture/persistence-design.md); memory RMS hiện tại không thể backup như disk RMS.

## Backup
- Chốt release/profile/hash/config revision và allowed environment.
- Dùng SQLite consistent backup API hoặc dừng writer đúng cách; không copy `.db` riêng khi WAL đang hoạt động.
- Stop worker sạch trước snapshot RMS disk nếu provider đã kiểm chứng; backup config/checkpoint provenance cùng DB.
- Secrets riêng, encrypted/protected; checksum manifest không chứa nội dung secret; retain7daily/4weekly đề xuất.
- Restore thử vào temp offline path; integrity/schema/hash verified mới đánh dấu backup usable.

## Restore
Stop/fence workers → chọn backup+release tương thích → verify checksums và schema → restore vào private temp path → integrity test → desired STOPPED → start daemon offline → reconciliation không replay side effect → operator xác minh endpoint/identity rồi enable từng worker.

Failure: corrupt backup, thiếu RMS hoặc secret, profile hash mismatch, checkpoint schema unsupported → dừng và chọn backup hợp lệ/điều tra, không sửa JSON/DB thủ công để ép RUNNING. Giữ forensic artifact có quota và permissions. RPO/RTO chưa đo, không công bố SLA. Xem [soak restore gate](../testing/soak-test-plan.md).
