# Buildability report

## Phạm vi

Kiểm tra source và artifacts offline, không chạy client và không mở kết nối. Build thành công của một entry không đồng nghĩa runtime hoạt động. Tất cả kiểm tra dưới đây dùng JDK sẵn trên máy; không cài dependency, không sửa source gốc.

## Kết quả đã chạy

| Kiểm tra | Lệnh / môi trường | Kết quả thực tế | Giới hạn |
|---|---|---|---|
| Parse/compile entry APK game | `javac -proc:none -Xmaxerrs 3 -d <temporary-directory> legacy/NST_APK_V1/game/nso/GameMidlet.java` | **FAIL**, exit 1; 21 diagnostic tổng, chỉ in 3 | Fail syntax trước dependency resolution; không phải full build |
| Parse/compile entry PC game | Cùng lệnh thay project `NST_PC_V1` | **FAIL**, exit 1; 21 diagnostic | Như trên |
| Parse/compile entry X1 | Cùng lệnh thay project `NST_X1` | **FAIL**, exit 1; 21 diagnostic | Như trên |
| ZIP inspection APK/X1/CLI jars | Python `zipfile.ZipFile`, đọc directory/manifest/class headers | Đọc được artifacts; major52 trên 193 game classes mỗi game artifact | Không xác minh signature/trust; không load class |
| CLI standalone compilation | Xem [CLI audit](nso-cli-audit.md) | Do nhóm CLI ghi riêng | Không nhập kết quả game startup chưa chạy |
| Android full build | Không có Gradle project/SDK recipe trong export | **NOT RUN** | Không giả định JADX export thành Android build project |
| MicroEmulator source full rebuild | Chưa chạy | **NOT RUN** | Decompiled source cần inventory syntax/API trước |
| Cross-platform execution | Chưa chạy bất kỳ game entry | **NOT RUN** | Host compatibility UNKNOWN |

Mỗi `javac` được gọi qua Python `subprocess.run` với `TemporaryDirectory(prefix='nso-build-audit-')`; output directory được tự dọn. Không tạo `.class` trong source.

Diagnostic tiêu biểu cả ba bản:

```text
nso/GameMidlet.java:22: error: illegal start of expression
      .y.ao();     # X1 là .y.ap()
nso/GameMidlet.java:23: error: illegal start of expression
      .cj.a = new .cj();   # X1 là .ci
nso/GameMidlet.java:23: error: <identifier> expected
```

Đây là minh chứng source hiện trạng không compile nguyên bản. Ngoài syntax `.Class`, `GameMidlet.java:10-19` còn nhiều field trùng tên `a` khác kiểu; `:47,60` có hai `a(String)` chỉ khác return type, không hợp lệ Java source. Binary JVM có thể phân biệt descriptor mà Java language không cho khai báo tương đương. Không thể “sửa vài import” rồi đảm bảo build đúng.

## Source completeness và decompiler quality

- APK tổng 3,302 Java: 192 game + 3,110 Android wrapper; PC tổng 717: 192 game + 525 microemu; X1 191 game. Kiểm đếm không tính `.txt` là source compile.
- File `.case.java` thể hiện xử lý tên case-sensitive; ví dụ `B.case.java` khai báo public `B`. `javac` quy tắc tên file tạo thêm blocker nếu compile trực tiếp. Không rename trong giai đoạn nghiên cứu.
- Source `tham-khao/*.java.txt` có cảnh báo JADX tái dựng và tên/type có thể khác; `.javap.txt` dùng đối chiếu packet handlers. Không đưa `.txt` vào build tự động.
- Obfuscation tạo synthetic integer tables, encrypted strings, boolean/int artifacts và cùng tên field. Build từ decompile có nguy cơ đổi semantics kể cả sau sửa syntax.
- Binary 193 classes so với 191/192 `.java` không đủ để tính missing classes: inner class, API stubs, thư viện tách riêng phải map bằng tên binary đầy đủ.
- Source resource export chưa đầy đủ; binary resource vẫn có. Chưa chứng minh mọi resource được resolve đúng.
- Không thấy Maven/Gradle/Ant project build recipe trong legacy exports. Metadata APK “Created-By Android Gradle 8.5.1” chỉ phản ánh công cụ gốc, không cung cấp build project tái lập.

## Ma trận phiên bản Java

| Artifact | VERIFIED | Không được suy ra |
|---|---|---|
| Game jars | classfile major52: Java8 bytecode, manifest MIDP2/CLDC1.1 | Không suy ra tương thích JDK8/17/21 đầy đủ hoặc CLDC device |
| APK | DEX + assets/game.jar, native Android ABI | Không suy ra chạy JVM Java SE |
| PC bundle | Xem JRE metadata trong repository audit | Bundle runtime không phải source language target |
| CLI | Xem audit riêng | Không coi JDK compiler host là minimum runtime |

## Khuyến nghị và trade-off

Ưu tiên PoC trên **binary gốc đã pin hash** với adapter riêng; không lấy rebuild toàn bộ decompile làm prerequisite. Source hiện tại có giá trị reverse engineering và map semantics; bytecode dùng xác nhận signature/control flow. Trade-off: adapter phải version-bound, cần regression/contract tests khi đổi jar; chưa chứng minh provenance mọi export.

Các câu hỏi còn mở: full binary↔source symbol mapping, opcode compatibility emulator, native load paths, Java module/reflection restrictions, all resource resolution, compile recipe canonical nếu tồn tại ngoài workspace. Xem [dependencies](dependency-inventory.md), [cross-version](../reverse-engineering/cross-version-comparison.md), [PoC](../roadmap/proof-of-concept.md).

## Bổ sung: lexical class completeness check

Đã chạy `python3 tooling/check_class_completeness.py` và so output với [class-completeness.json](../evidence/class-completeness.json). Regex lấy top-level package/type declaration, so tên class trong ZIP game binary: PC/APK192 declarations khớp192 binary names, binary còn `B$1`; X1 191 declarations khớp191 names, binary còn `B$1`/`B$2`. Không có source-only name hoặc duplicate fully-qualified top-level declarations trong phép kiểm này.

Các `$` names phù hợp dạng inner/anonymous class, không coi là missing top-level source: PC `B.case.java:1074` có `new Runnable(){...}`. Đây không phải Java AST hay kiểm toàn dependency linkage; nested semantics và binary↔source behavior vẫn cần bytecode proof. Duplicate field/method names do obfuscation vẫn tồn tại dù không duplicate top-level declarations. Không dùng chênh lệch số file làm bằng chứng thiếu class.
