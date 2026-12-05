# System overview

## Mục đích và hiện trạng
Hiện tại: terminal → shell launcher → `NsoCli.main` → `Headless.main` → MIDlet; kết thúc script dẫn tới `System.exit`. Bằng chứng `NSO-CLI/nso-cli:7`, `NSO-CLI/src/NsoCli.java:45-48,75-87`. Không có daemon độc lập đã implement.

## C4 Context — Proposed
```mermaid
flowchart LR
    U[Developer / Operator] --> P[NSO Automation Platform]
    P --> S[Test server được cấp phép]
    P --> N[Notification provider tùy chọn]
    P --> F[Local logs / backups]
```
Server chỉ được dùng sau khi xác nhận môi trường và quyền; nghiên cứu hiện tại offline.

## C4 Container — Proposed
```mermaid
flowchart TD
    CLI[Management CLI] -->|local control request| D[Daemon]
    DASH[Dashboard tương lai] -.-> D
    D --> DB[(SQLite local)]
    D -->|spawn / IPC| W1[Worker JVM / session 1]
    D -->|spawn / IPC| W2[Worker JVM / session 2]
    W1 --> A1[Adapter + MicroEmulator + game JAR]
    W2 --> A2[Adapter + MicroEmulator + game JAR]
    W1 --> LOG[Bounded logs / metrics]
    W2 --> LOG
```
Một host, một daemon; không message broker, không distributed worker trước benchmark. Không đưa legacy class vào control plane. Scope tối thiểu một worker trước nhiều session.

## Phân tích và trade-off
Process/session giải quyết blast radius của static singleton và `System.exit`, đổi lấy RAM JVM/IPC. Không đồng nhất daemon liveness với game readiness. `java.awt.headless=true` không đồng nghĩa tắt raster hoặc bỏ java.desktop. Xem [target](target-architecture.md), [headless](headless-feasibility.md), [concurrency](concurrency-model.md).

## Rủi ro và câu hỏi mở
Startup offline có network side effect? Native optional path? State snapshot có thực sự coherent? Cần PoC trước khi khẳng định Linux VPS hỗ trợ.
