# PC bytecode checks — 2026-11-30

Các lệnh chỉ đọc binary bằng javap/unzip, không gọi Main, Headless, GameMidlet hoặc mở kết nối mạng.

## Toolchain discovery và đính chính

```text
$ command -v java
/Users/tanh11704/.local/share/mise/installs/java/temurin-21/bin/java
$ command -v javap
/Users/tanh11704/.local/share/mise/installs/java/temurin-21/bin/javap
$ java -version
openjdk version "21.0.13" 2026-10-20 LTS
OpenJDK Runtime Environment Temurin-21.0.13+9 (build 21.0.13+9-LTS)
OpenJDK 64-Bit Server VM Temurin-21.0.13+9 (build 21.0.13+9-LTS, mixed mode, sharing)
$ javap -version
21.0.13
$ /usr/libexec/java_home -V
Matching Java Virtual Machines (1):
17.0.20 (arm64) "Amazon.com Inc." - "Amazon Corretto 17"
/Users/tanh11704/Library/Java/JavaVirtualMachines/corretto-17.0.20/Contents/Home
```

Phát hiện ban đầu dùng output java_home để ghi môi trường audit JDK17 là diễn giải sai. java_home registry và PATH/mise khác nhau. Các lệnh `javap` không chỉ định absolute path thực tế dùng Temurin21.0.13. Chưa chạy game với Corretto17 hoặc Temurin21.

## Lệnh và kết quả

| Lệnh | Exit / kết quả đã quan sát |
|---|---|
| `unzip -p NSO-CLI/lib/MICRO_NST.jar META-INF/MANIFEST.MF` | 0; Main-Class org.microemu.app.Main |
| `unzip -p NSO-CLI/lib/game.jar META-INF/MANIFEST.MF` | 0; MIDlet nso.GameMidlet, CLDC-1.1/MIDP-2.0 |
| `javap -classpath NSO-CLI/lib/MICRO_NST.jar org.microemu.app.Headless org.microemu.app.Main` | 0; Headless constructor/main tồn tại; Main extends JFrame |
| `javap -classpath NSO-CLI/lib/game.jar -p nso.GameMidlet` | 0; overload fields/methods khác descriptor dù cùng tên |
| `javap -classpath NSO-CLI/lib/MICRO_NST.jar -c org.microemu.app.Headless` | 0; add --rms, memory, instantiate Common/context, initParams/initMIDlet |
| `javap -classpath NSO-CLI/lib/game.jar -c nso.GameMidlet` | 0; constructor gọi y.ao/cj/bD/bH/a.c/bX; start gọi cr.io/ip/B.aL/Display; destroy/pause chỉ return |

Các shell call có `head` để giới hạn output tool; xác nhận quan sát ở những method đã hiển thị. Không suy ra toàn bộ bytecode hợp lệ về runtime linkage hoặc mọi method tương ứng source.

## Chưa thực hiện
Game startup, dependency resolution runtime, network handshake, GUI/headless execution, lifecycle repetition, leak/soak/performance test đều chưa chạy. javap thành công chỉ chứng minh parse binary được với toolchain trên.
