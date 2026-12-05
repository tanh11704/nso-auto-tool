# CLI checks — bằng chứng offline tái lập

Ngày: 2026-11-30. Chỉ compiler, disassembler và parser/help; không khởi tạo game, không chạy MicroEmulator Headless, không network. Script: [check_cli_offline.py](../../tooling/check_cli_offline.py).

## Lệnh đã chạy

```sh
python3 tooling/check_cli_offline.py
```

Script dùng `java`, `javac`, `javap` trên PATH. Mọi compilation và script fixture nằm trong `TemporaryDirectory`, tự dọn sau test. `javac -proc:none` vô hiệu hóa annotation processing. Không package lại hoặc ghi đè JAR/source gốc. Child process có timeout 30 giây. stdout chỉ JSON với versions, hashes và verdict; stderr/captured raw errors không được phát ra khi fail.

`game.jar` không nằm trên classpath của bất cứ Java child nào. Help truyền đường dẫn giả `not-opened-game.jar` vì branch help return trước đọc input/manifest. Parser harness chỉ reflection vào `parseMillis` và `readScript`; không gọi main runtime path hoặc key dispatch. Đây không phải sandbox cho arbitrary modified CLI artifacts; script được thiết kế cho source/artifact đã audit trong snapshot này.

## Kết quả thực tế

```json
{
  "schemaVersion": 1,
  "mode": "offline-no-game-startup",
  "checks": {
    "compile": "PASS",
    "mainClassDisassemblyParity": "PASS",
    "packagedHelp": "PASS",
    "packagedParser": "PASS",
    "rebuiltHelp": "PASS",
    "rebuiltParser": "PASS"
  },
  "java": "openjdk version \"21.0.13\" 2026-10-20 LTS",
  "javac": "javac 21.0.13",
  "compileWarnings": 3,
  "packagedClassMajor": 52,
  "packagedCliSha256": "790e0c15a4be6f987413315dadb2605b24a158e099d8660271b9b3ffc889522c",
  "verdict": "PASS"
}
```

Ba cảnh báo là source/target Java8 obsolete và hướng dẫn suppress từ compiler, không lỗi build. Toolchain command `java -version` trong lượt kiểm tra ban đầu xác định Temurin21.0.13; JSON dùng dòng version đầu, không dump environment hoặc system properties.

## Assertions và giới hạn

- `javac --release 8` compile source CLI thành công với emulator JAR làm compile classpath.
- `javap -p -c NsoCli` packaged/freshly compiled khớp chính xác. Chỉ main class disassembly, không bit-identical toàn JAR hay runtime behavior parity.
- Help packaged và rebuilt đều return0, output chứa command contract press/quit.
- Sáu parser assertions cho mỗi target: duration0, duration100, reject negative, reject overflow long, BOM/comment/quit truncation trả2 steps, lỗi duration trong script giữ line1 context.

Classloader probe đặt harness và CLI trong output folders khác nhau để test packaged không vô tình load rebuilt NsoCli. Không có kết quả nào trong file này chứng nhận headless startup, gameplay, Linux compatibility, graceful shutdown, CPU/RSS, thread/resource leaks hoặc persistence.

Xem [CLI audit](../discovery/nso-cli-audit.md), [buildability](../discovery/buildability-report.md), [PoC plan](../roadmap/proof-of-concept.md).
