# State machine runtime / worker — Proposed

## Phân biệt trạng thái
Desired state do operator ghi bền: RUNNING, PAUSED, STOPPED. Observed state do worker xác minh, có generation/sequence/heartbeat. Current CLI chỉ đợi có Display rồi coi “sẵn sàng” (`NsoCli.java:218-233`); đó chưa là synchronized game world. Không nâng trạng thái lên RUNNING chỉ vì PID sống hay Canvas tồn tại.

```mermaid
stateDiagram-v2
    [*] --> STOPPED
    STOPPED --> INITIALIZING
    INITIALIZING --> OFFLINE_READY
    OFFLINE_READY --> CONNECTING
    OFFLINE_READY --> PAUSED
    CONNECTING --> SYNCHRONIZING
    SYNCHRONIZING --> RUNNING
    RUNNING --> PAUSED
    PAUSED --> RUNNING
    PAUSED --> SYNCHRONIZING
    PAUSED --> CONNECTING
    RUNNING --> RECOVERING
    CONNECTING --> RECOVERING
    SYNCHRONIZING --> RECOVERING
    RECOVERING --> CONNECTING
    RECOVERING --> INITIALIZING
    INITIALIZING --> FAILED
    RECOVERING --> FAILED
    PAUSED --> STOPPING
    RUNNING --> STOPPING
    OFFLINE_READY --> STOPPING
    FAILED --> STOPPING
    STOPPING --> STOPPED
```
PAUSED giữ cờ connected/freshness; nếu được yêu cầu ngay từ STOPPED, khởi tạo offline rồi PAUSED, không ngầm login. Simulator có thể RUNNING qua baseline fake, không cần CONNECTING mạng. OFFLINE_READY phục vụ PoC/simulator; không cần server để chứng minh lifecycle cơ sở. Global rule: mọi non-STOPPED state nhận stop → STOPPING, kể cả INITIALIZING/CONNECTING/SYNCHRONIZING/RECOVERING; diagram rút gọn các cạnh này.

## Transition contract
Các timeout/budget dưới đây là giá trị khởi đầu đề xuất, phải đo lại. P=ghi observed/error/checkpoint vào transaction có generation; desired luôn ghi trước dispatch. C=stop/cancel ưu tiên, không cho retry sinh worker mới.

| Từ → đến | Trigger / guard | Side effect | Deadline / retry / lỗi | Persistence / cancellation |
|---|---|---|---|---|
| STOPPED→INITIALIZING | desired RUNNING/PAUSED; profile hợp lệ, exclusive lease | Spawn pinned JVM, handshake | 30s, startup1 lần trước classify; incompatible→FAILED | P allocation generation; C kill child sau grace |
| INITIALIZING→OFFLINE_READY | adapter+resources initialized; offline policy active | Snapshot availability; không connect | Trong startup30s; thiếu class/resource→FAILED | P capabilities; C→STOPPING |
| OFFLINE_READY→PAUSED | desired PAUSED sau bootstrap offline | Giữ runtime offline, không mở network; connected=false | Trong startup30s; lỗi init→FAILED | P pause; C→STOPPING |
| OFFLINE_READY→CONNECTING | explicit authorized endpoint + desired RUNNING | Open connection qua adapter | 15s; transient vào recovery | P attempt, không secret; C đóng |
| CONNECTING→SYNCHRONIZING | connected có proof adapter | Đợi world/identity baseline | 30s; không thấy baseline→RECOVERING | P state; C đóng |
| SYNCHRONIZING→RUNNING | snapshot fresh/coherent, claims rỗng, identity expected | Enable task scheduling | Không retry command side effect | P epoch/version; C ưu tiên stop |
| RUNNING→PAUSED | desired PAUSED, pending action được reconcile | Cancel input, stop new tasks; network policy giữ session nếu an toàn | 5s, không thể quiesce→STOPPING | P task pause checkpoint; C stop |
| PAUSED→RUNNING | desired RUNNING; snapshot fresh, connected, same epoch/identity | Resume từ safe boundary, revalidate | 5s; lỗi→RECOVERING | P resume; cancel không mất |
| PAUSED→SYNCHRONIZING | desired RUNNING, connected nhưng snapshot stale | Yêu cầu baseline mới, không side effect | 30s; lỗi→RECOVERING | P; C→STOPPING |
| PAUSED→CONNECTING | desired RUNNING, offline/disconnected, endpoint authorized | Mở kết nối sau pause offline | 15s; transient→RECOVERING | P; C→STOPPING |
| active→RECOVERING | transient disconnect/progress failure có recovery policy | Disable side effects; record uncertainty; close connection hoặc process | Grace10s; retry budget hữu hạn | P failure/attempt/nextRetryAt; C ngăn retry |
| RECOVERING→INITIALIZING | Worker process đã chết/được reap, budget còn, desired RUNNING | Fence generation cũ, spawn JVM mới | Theo startup30s + recovery budget; permanent→FAILED | P generation/budget; C ngăn spawn |
| RECOVERING→CONNECTING | Process/adapter còn initialized, budget còn, breaker closed/half-open, endpoint allowed | Reconnect có epoch mới | Backoff full jitter1–60s, tối đa5/15phút | P budget bền; C→STOPPING |
| INITIALIZING/RECOVERING→FAILED | permanent/incompatible/denied/budget hết | Alert dedup; không reconnect | Không auto retry với denied/credentials/CAPTCHA | P blocked reason; chỉ operator re-enable |
| any active→STOPPING | desired STOPPED, OS/service shutdown hoặc control lost policy | Cancel tasks, release keys, stop/close adapter; suspend reconciler admission | Grace10s→terminate→kill5s; values tunable | P desired STOPPED chỉ explicit stop; OS/service shutdown giữ desired và ghi drain intent; idempotent stop |
| FAILED→STOPPING | operator stop / cleanup | Reap resources | Như stop; không tự xóa failure audit | P; cancel stop không restart |
| STOPPING→STOPPED | process đã exit/reaped, pipes closed, lease released | Final metrics, checkpoint status UNCERTAIN nếu cần | Deadline hết giữ STOPPING/FAILED; không báo STOPPED sai | P exit/start token; no respawn nếu desired STOPPED |

## Crash và restart
Observed state cũ luôn STALE sau daemon boot. Reconcile process identity và handshake, không tin DB RUNNING. Task có effect chưa xác nhận → UNCERTAIN; đọc fresh state trước quyết định resume/abort, không gửi lại mù. Error classes xem [recovery](../reliability/recovery-strategy.md).

## Rủi ro và câu hỏi mở
Legacy destroy rỗng; process exit chỉ containment không chứng minh cleanup trong JVM. Offline startup có thể tự tạo connection: phải chặn egress trước test. Xem [PoC](../roadmap/proof-of-concept.md), [concurrency](concurrency-model.md).
