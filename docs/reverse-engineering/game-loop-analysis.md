# Game loop và rendering loop

## Mục đích / phạm vi
Xác định coupling update/render trước khi đề xuất loại bỏ GUI; tập trung bản PC.

## Findings có bằng chứng
| Component | Source | Hành vi VERIFIED |
|---|---|---|
| Loop chính | `legacy/NST_PC_V1/game/a.java:883-1008` | sleep khởi đầu, `while(k)`, counters/time flags, update state, repaint rồi sleep |
| Update | `a.java:950-963` | Gọi `bN`, `id`, `ic`, `dH`, `dI` trên các field trùng tên do obfuscation |
| UI | `a.java:986-987` | `cj.a.repaint(); cj.a.serviceRepaints()` trong cùng vòng update |
| Frame pacing | `a.java:988-997` | Sleep dựa thời gian xử lý và `B.aJ`; không có scheduler độc lập |
| Error loop | `a.java:999-1006` | catch Exception, sleep 1 giây, printStackTrace; có thể lặp lỗi vô hạn |
| Paint | `cj.java:72-77` | Delegate `this.a.a(Graphics)` |
| Input | `cj.java:96-164` | Pointer/key delegate về `bY` |
| Automation loop | `B.case.java:1684-1955` | `while(ac)`, dispatch task `c`, thao tác trạng thái global, pacing khoảng 100 ms ở dòng 1948 |
| Workers phụ | `B.case.java:2237,2435,2677-2738` | Spawn nhiều thread tùy nhánh lệnh |

```mermaid
flowchart LR
  A[a.run] --> U[Update global state / screen]
  U --> R[cj.repaint]
  R --> S[serviceRepaints]
  S --> P[cj.paint -> bY.a Graphics]
  S --> W[Sleep remaining frame time]
  W --> A
  B[B.run automation] --> G[Shared game state]
  U --> G
```

## Analysis
VERIFIED: update không nằm hoàn toàn trong paint; có điểm chia rõ ở dòng 986. INFERRED: có thể giảm repaint mà giữ phần update. UNKNOWN: mọi side effect của từng paint callee, dependency resource lazy load và ordering giữa repaint với update. Vì vậy chưa đủ bằng chứng để thay paint bằng no-op an toàn.

`microemu/org/microemu/app/ui/noui/NoUiDisplayComponent.java:34-55` vẫn tạo image, lấy AWT Graphics và gọi paintDisplayable. Chạy headless hiện hữu giảm cửa sổ, chưa loại bỏ chi phí raster rendering. Pacing phụ thuộc wall clock dễ lệch khi đồng hồ đổi; hệ thống mới dùng monotonic deadlines ở bên ngoài legacy.

## Khuyến nghị / trade-off
PoC so sánh no-UI hiện hữu với giảm tần suất render sau khi có approval, bằng snapshot và callback counts. Giữ loop nguyên bản cho baseline; engine mới dùng scheduler/event queue có bounded capacity. Không thay cơ chế sleep legacy trong giai đoạn nghiên cứu. Unknown: CPU/RSS/frame rate thực tế, tuyệt đối chưa có capacity claim.


## Giới hạn và câu hỏi mở
Đây là khảo sát tĩnh, không khởi tạo game, không kết nối server. VERIFIED nghĩa là hành vi nhìn thấy trong source hoặc bytecode; không đồng nghĩa đã chạy thành công. Các class obfuscated phải định danh kèm phiên bản; source `.case.java` không thể dùng như Java source chuẩn trực tiếp. Chưa kiểm chứng toàn bộ đường đi, race condition hoặc semantics của mọi field.

## Tài liệu liên quan
[Headless feasibility](../architecture/headless-feasibility.md), [Class mapping](class-mapping.md), [Method mapping](method-mapping.md), [Game architecture](game-architecture.md).
