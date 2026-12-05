# Local development

## Hiện trạng đã xác minh
Host audit Darwin ARM64, shell zsh. Toolchain PATH thực tế Temurin21.0.13 cho java/javac/javap; registered JDK17 có trên host nhưng không phải toolchain đã dùng. Chi tiết [evidence](../evidence/pc-bytecode-checks.md). README CLI mô tả javac --release8. Không cần IDE/GUI cho compile/source inspection.

## Các thao tác offline an toàn
Tại workspace, dùng output temp thay vì overwrite lib/nso-cli.jar:

```sh
javac -encoding UTF-8 --release 8 -cp NSO-CLI/lib/MICRO_NST.jar -d /tmp/nso-cli-audit-build NSO-CLI/src/NsoCli.java
java -Djava.awt.headless=true -cp NSO-CLI/lib/nso-cli.jar:NSO-CLI/lib/MICRO_NST.jar NsoCli NSO-CLI/lib/game.jar --help
python3 tooling/audit_snapshot.py --check
python3 tooling/check_docs.py
```
Dùng temp dir mới/riêng mỗi lần cho compile; lệnh trên minh họa không package lại JAR. `--help` branch không khởi tạo Headless runtime. Không chạy `./nso-cli example.nso` trong giai đoạn audit vì có thể init game và gây network side effect.

## Phân tách môi trường
| Environment | Config/state | Networking / purpose |
|---|---|---|
| discovery | Original read-only + docs/tooling, hashes | No game execution |
| dev/fake | Temp SQLite/RMS, fake secrets | Deny external egress, deterministic simulator |
| PoC/offline | Pinned binary copy, explicit harness | OS/container enforce deny-all before launch |
| authorized test | Dedicated profile/credentials/test endpoint | Chỉ allowlist endpoint được cấp phép |
| production | Private state/backup/release manifest | Chỉ sau review + approval riêng |

## Risks và mở
Không export credentials vào global environment hoặc logs; không scan/in source secret content. Java8 target không proof modern JVM full runtime compatibility. Không cần cài Gradle/Maven/Android SDK trước PoC nếu binary đủ. Xem [PoC](../roadmap/proof-of-concept.md), [security](security.md).
