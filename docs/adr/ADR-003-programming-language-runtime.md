# ADR-003: Programming Language and Runtime

- Status: **Proposed** — chưa được người dùng phê duyệt.
- Ngày: 30/11/2026.

## Context
CLI hiện Java compile target8 trên JDK21; binary major52 không chứng minh full modern runtime compatibility.

## Decision đề xuất
Giữ Java; candidate Java21 cho code mới, worker JDK riêng nếu PoC buộc; chưa chọn dependency versions cuối.

## Alternatives
Đổi CLI sang Go/Python/Rust; ép tất cả vào Java8; rewrite source legacy.

## Evidence
[Căn cứ source/analysis](../architecture/technology-stack.md); [inventory](../evidence/inventory.json). Đây là lựa chọn thiết kế dựa trên khảo sát tĩnh, không kết quả runtime benchmark.

## Positive consequences
Tái dùng kỹ năng/code/toolchain thực tế; process boundary cho runtime khác.

## Negative consequences
JVM per worker và CLI startup overhead chưa đo.

## Risks
Modern JDK module/reflection/native constraints; toolchain matrix.

## Revisit conditions
PoC JDK incompatibility hoặc measured CLI/platform constraint có significance. Chỉ cập nhật Accepted khi có quyết định phê duyệt rõ; ghi evidence PoC và lịch sử thay đổi.

## Related
[Roadmap](../roadmap/implementation-roadmap.md), [PoC gate](../roadmap/proof-of-concept.md), [target architecture](../architecture/target-architecture.md).

## Evidence update — PoC Phase 2 (01/12/2026)
Java giữ nguyên: worker/launcher Java 17 bytecode chạy trên Temurin 21 và Corretto 17; không cần framework/build tool ngoài (javac + jar, test runner tự viết). iOS sẽ cần xem lại runtime (AOT) — UNKNOWN.
