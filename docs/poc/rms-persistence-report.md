# RMS persistence report

## Kết luận
**Blocker "RMS memory-only" đã được giải quyết mà không sửa source:** `Headless.main` chèn `--rms memory` *trước* đối số người dùng; `Common.initParams` duyệt tuần tự và **đối số sau ghi đè đối số trước** (`Common.java:740-748`). Truyền `--rms file` → MicroEmulator dùng `FileRecordStoreManager` có sẵn. Thư mục lưu = `${user.home}/.microemulator/suite-<suiteName>/` (`Config.java:39`, `FileRecordStoreManager.java:48`), nên `-Duser.home=<state>/home` cho mỗi runtime một namespace riêng.

Khuyến nghị: **dùng implementation hiện có (file-backed) + adapter preflight/quarantine/backup**. Không cần SQLite-backed RecordStore cho mục tiêu hiện tại.

## Implementation thực tế (verified)
| Khía cạnh | Hành vi | Evidence |
|---|---|---|
| Format file | `UTF name, int version, long lastModified, int nextRecordId`, lặp `{int id, int len, byte[len]}` tới EOF | `RecordStoreImpl.java:40-70` |
| Tên file | escape ký tự đặc biệt + `.rs` | `FileRecordStoreManager.java:52-66` |
| Ghi | mỗi add/set/delete → ghi lại **toàn bộ** file: `new FileOutputStream` (truncate) → write → close; **không fsync, không rename** | `FileRecordStoreManager.java:237-253` |
| Đọc | `read(buf,0,len)` thay vì `readFully`; `byte[len]` lấy từ dữ liệu file | `RecordStoreImpl.java:47-55` |
| Lỗi đọc | `IOException` → log, trả `null` → `openRecordStore` NPE | runtime: `NullPointerException ... RecordStoreImpl.setOpen(boolean) because "<local4>" is null` |
| Đồng thời | method `RecordStoreImpl` dùng `synchronized(this)`; không khoá file giữa các process | source |
| Game dùng RMS | store `vjfilterMode`, `vjfilterModeSchema`, `vjindLanguage`, `vjNJlink`, `vjindServer`, `vjrandom` được tạo ngay khi khởi động offline | runtime `rms-list` |

## Contract tests (qua API `javax.microedition.rms.RecordStore` thật trong emulator)
| Test | Kết quả | Test id |
|---|---|---|
| Create record | PASS | `it.rms.contract-in-process` |
| Read record | PASS | 〃 |
| Update (`setRecord`) | PASS | 〃 |
| Delete record → `InvalidRecordIDException` | PASS | 〃 |
| Invalid record id 99999 | PASS (`InvalidRecordIDException`) | 〃 |
| Dùng store sau close | PASS (`RecordStoreNotOpenException`) | 〃 |
| Close và reopen, nextRecordID đơn điệu | PASS | 〃 |
| Open store không tồn tại, `create=false` | PASS (`RecordStoreNotFoundException`) | 〃 |
| Process restart (JVM mới) — byte roundtrip | **PASS** | `it.rms.survives-process-restart` |
| Memory mode (baseline) mất dữ liệu sau restart | Xác nhận | `it.rms.memory-mode-loses-data` |
| Data isolation giữa 2 process, cùng tên store | PASS — mỗi bên id=1, dữ liệu riêng | `it.rms.isolation-between-processes` |
| Corrupted storage — legacy | Legacy **NPE** khi mở | `it.rms.corrupted-store-raw-legacy-open` |
| Corrupted storage — adapter | Preflight phát hiện; strict mode từ chối start; quarantine mode di chuyển file (không xoá) rồi start | `it.rms.corrupted-store-legacy-behaviour-and-preflight` |
| Parser strict: truncated, length quá lớn, id ngoài range, duplicate, header rác | PASS (unit) | `unit.rms.*` |

Dữ liệu test là synthetic, không dùng dữ liệu tài khoản. Store test dùng prefix `poc-` để không đụng store của game.

## Persistence adapter PoC
`poc/persistence-adapter/src/nso/poc/rms/RmsStoreInspector.java`:
- `parse` strict (readFully, giới hạn 1 MiB/record theo `getSizeAvailable()` của legacy, kiểm id/duplicate).
- `preflight(home, quarantine)` chạy **trước khi khởi động** worker (`nso-poc runtime start`).
- `backup(home, dest)` sao chép store hợp lệ — chỉ an toàn khi runtime đã dừng (legacy ghi không atomic).

## Rủi ro còn lại
| Rủi ro | Mức | Đề xuất |
|---|---|---|
| Crash/kill trong lúc ghi → file truncated | P1 OPEN (chưa tái hiện chủ động) | Backup khi stopped; preflight; nếu cần atomic → custom `RecordStoreManager` (temp+fsync+rename), cần thí nghiệm riêng |
| Hai process dùng chung `user.home` | P1 | Launcher luôn gán home riêng theo state dir |
| Ghi toàn bộ file mỗi thao tác | P2 | Store game nhỏ; đo lại nếu gameplay ghi nhiều |
| iOS: đường dẫn `user.home` / app sandbox | UNKNOWN | Cần xác định container path khi có runtime iOS |

## So sánh phương án
| Phương án | Kết luận |
|---|---|
| Existing implementation (`--rms file`) | **Chọn** — tương thích hoàn toàn format/semantics hiện có, không thêm code vào đường dữ liệu |
| File-backed custom | Chỉ khi cần atomic write |
| SQLite-backed | Không cần; thêm dependency/native, không tăng tương thích |
| Platform adapter (iOS) | Tương lai: giữ format `.rs`, chỉ đổi thư mục |
