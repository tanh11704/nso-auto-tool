# Thiết kế CLI quản trị — Proposed

## Mục đích, phạm vi và căn cứ

Đề xuất tiến hóa NSO-CLI thành management interface. Chưa implement, chưa thay đổi CLI hiện tại. **VERIFIED:** `NSO-CLI/src/NsoCli.java:27,136-159` chỉ có press/wait/quit; launcher `NSO-CLI/nso-cli:7` exec runtime và CLI chung một process. **INFERRED:** CLI quản trị cần giao tiếp daemon độc lập để terminal/SSH/CLI kết thúc không điều khiển tuổi thọ game. Xem [audit](../discovery/nso-cli-audit.md).

## Command contract đề xuất

| Nhóm | Commands | Semantics |
|---|---|---|
| Daemon | `daemon start/stop/status` | start yêu cầu service manager đã cài; stop thực hiện drain theo deadline |
| Workers | `worker start/stop/restart/pause/resume/list/inspect <id>` | start/stop cập nhật desired state; restart tạo generation mới; pause chỉ dừng task admission, không hứa đóng network |
| Tasks | `task list/inspect/cancel <id>` | cancel cooperative; trả trạng thái yêu cầu và observed state |
| Health | `status`, `stats`, `health`, `doctor` | doctor chỉ đọc mặc định, nêu artifact/config/runtime incompatibilities |
| Logs | `logs [--worker <id>] --follow` | đọc stream có backpressure; ngắt client không dừng daemon |
| Config | `config validate [path]` | validate offline, không khởi tạo game hoặc mở kết nối |
| Script compatibility | `script validate <path>`, tương lai `script run --worker <id> <path>` | run chỉ trong runtime được cho phép; press/wait không thành domain automation mặc định |

Global flags: `--json`, `--timeout <duration>`, `--socket <path>`, `--no-color`, `--help`, `--version`. ID bắt buộc cho lệnh thay đổi một worker; không có implicit all. `--all` nếu sau này thêm phải được explicit. Không ghi secrets trong arguments. Completion/TUI/JLine là Could Have, chưa cần cho single developer.

## Kết quả và mã thoát đề xuất

JSON versioned: `{ "schemaVersion": 1, "requestId": "...", "accepted": true, "workerId": "w1", "generation": 3, "desiredState": "RUNNING", "observedState": "INITIALIZING" }`. `accepted` chỉ xác nhận lưu yêu cầu, không phải runtime sẵn sàng; `--wait` có deadline riêng và trả observed terminal state. Người dùng đọc bảng có cột ID, desired, observed, readiness, last progress, error code; không dùng màu làm thông tin duy nhất.

| Code | Nghĩa |
|---|---|
| 0 | Đã đạt thành công theo contract command |
| 1 | Lỗi nội bộ/runtime không phân loại được |
| 2 | Syntax/config sai; giữ tương thích với CLI hiện tại :55-69 |
| 3 | Không thấy resource/worker |
| 4 | Daemon không truy cập được |
| 5 | Transition conflict hoặc generation stale |
| 6 | Deadline hết; trạng thái cuối có thể chưa biết |
| 7 | Lỗi quyền truy cập local |
| 130 | Client bị ngắt; giữ convention hiện tại :86-89 |

Error envelope: stable `code`, safe `message`, `retryable`, `requestId`, optional current generation/state. Không in raw exception chứa config hoặc secret. `--json` dành stdout cho response; diagnostics vào stderr. Không tự retry mutation không có requestId/idempotency contract.

## Ranh giới và dependency direction

```mermaid
flowchart LR
    CLI[Management CLI] --> Client[Control client port]
    Client --> IPC[Local versioned IPC]
    IPC --> Daemon[Daemon application service]
    Daemon --> Store[Desired state store]
    Daemon --> Supervisor[Worker supervisor]
    Supervisor --> Worker[Isolated worker process]
```

Đề xuất UDS trên macOS/Linux nếu Java/runtime compatibility cho phép; loopback HTTP là fallback cho Windows với token file và quyền truy cập local. Chốt transport trong ADR sau PoC, không mặc định cài HTTP framework. CLI không import obfuscated classes; legacy bridge chỉ có trong worker adapter. Parser script và manifest reader có thể tách thành testable helper, nhưng không refactor trong lần audit.

## Lifecycle, lỗi và kiểm thử

CLI request có deadline, kết thúc sau response; daemon do systemd/launchd quản lý. Khi Ctrl+C trong `--wait`/`logs --follow`, chỉ cancel request client; muốn dừng worker dùng command riêng. `daemon stop` explicit theo CLI mặc định lưu desired STOPPED cho workers rồi drain; OS service shutdown/reboot hoặc upgrade drain giữ desired trước đó và ghi restart intent. Host reboot reconciliation theo profile đã được cấp phép và retry budget, không biến permanent failure thành auto-login.

Kiểm thử dự kiến: fake transport cho malformed requests, state conflict, timeout sau accepted, duplicate request ID, JSON schema, stdout purity, cancellation, reconnect logs và permission errors. Integration test: kill CLI rồi xác minh daemon/fake worker còn sống; không dùng server thật. Các kiểm thử này **chưa chạy**.

## Trade-off, rủi ro và câu hỏi mở

Java giữ lại toolchain đã build thành công, nhưng khởi động CLI có JVM overhead chưa benchmark. Picocli chỉ thêm khi command tree đủ lớn để bù dependency; parser đơn giản hiện tại không đủ cho command tree mới. Chưa biết Windows cần hỗ trợ ở giai đoạn nào; không hứa POSIX shell launcher chạy native Windows. Credential/config redaction cần test vì key trace hiện tại có thể lộ nội dung nhập.

Cần phê duyệt: command semantics, migration script workflow, transport và persistent desired-state policy. Xem [target architecture](target-architecture.md), [runtime lifecycle](runtime-lifecycle.md), [persistence](persistence-design.md).
