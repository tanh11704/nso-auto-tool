# Deployment architecture — Proposed

## Mục tiêu và căn cứ
24/7 là yêu cầu, chưa là trạng thái đạt được. CLI launcher hiện exec cùng runtime (`NSO-CLI/nso-cli:7`); daemon phải tách khỏi terminal/IDE và do OS service quản. Headless PC có entry sẵn nhưng full Linux compatibility UNKNOWN.

| Môi trường | Vai trò / ưu điểm | Trade-off / gate |
|---|---|---|
| Local MacBook ARM64 | Dev/audit; toolchain đã compile CLI | Sleep/lid/network changes làm gián đoạn; không hứa24/7 |
| Linux VPS x86_64 | Candidate production một host, systemd | Chỉ sau offline Linux PoC/soak; capacity/rights chưa rõ |
| Linux ARM64 VPS | Candidate nếu JDK/native/fonts hợp | Platform contract/lifecycle suite riêng; chưa verified |
| Docker | Reproducible test/no-egress namespace/resource cap | Daemon process tree/PID1/volumes; không cần container hóa ngay |
| Mini PC / home server | Local control, always-on nếu power/network ổn | Reboot/power/storage/remote access cần vận hành |

```mermaid
flowchart TD
    OS[systemd hoặc launchd] --> D[Daemon process]
    D --> W[Worker JVM / process group]
    D --> STATE[Private state / DB / RMS per worker]
    D --> OBS[Rotated logs / local metrics]
    RELEASE[Immutable release + hash manifest] --> D
    OP[Operator via SSH / local CLI] --> D
```

## Chọn đơn giản nhất
Sau approval và gates: một Linux host, nonroot service user, systemd quản daemon; daemon quản worker. Không dùng nohup/tmux làm production lifecycle. CLI chỉ request local socket; closing terminal/SSH/client không gửi shutdown cho daemon. Không daemonize fork thủ công; service foreground dưới OS manager.

Release directory immutable, state/config tách; current-release pointer đổi sau offline validation. Upgrade drain/stop worker, consistent backup, migrate nếu cần, start canary1 worker, verify readiness rồi tăng. Rollback artifact/profile và restore DB/RMS chỉ khi schema compatibility cho phép; không replay task uncertain. Dashboard/remote HTTP chưa mở.

## Rủi ro và câu hỏi
Native optional reachability, AWT font/image dependencies và memory RMS là blocker cần PoC. Docker `--network none` thuận tiện offline nếu runtime/image có sẵn, không tự pull/cài trong nghiên cứu. Container resource caps cần explicit configuration ([Docker docs](https://docs.docker.com/engine/containers/resource_constraints/)). Xem [production](production-deployment.md), [local](local-development.md), [security](security.md).
