# Technology stack evaluation — Proposed

## Cơ sở và nguyên tắc
NSO-CLI thực tế dùng Java, compile target8 trên Temurin21.0.13 thành công; không có lý do evidence-based để đổi ngôn ngữ. Game major52; đó không chứng minh mọi JDK8/17/21 chạy được. Modern control plane đề xuất Java21 đã có trên máy; worker dùng cùng JDK nếu PoC qua, fallback runtime riêng nếu compatibility buộc. Không ép legacy vào cùng JVM modern. Chưa thêm dependency/build file trong nghiên cứu.

Nguồn upstream được tra cứu chỉ để kiểm chứng capabilities/compatibility của công cụ, không gửi source/secret và không kết nối game. Không chọn version “latest” tự động; pin version/checksum/license sau approval và smoke test. Overhead dưới đây định tính; mọi CPU/RAM thực tế NOT MEASURED.

| Công nghệ / nguồn official | Use case / lợi ích | Drawback / compatibility / overhead | Alternative / phase đề xuất |
|---|---|---|---|
| Java21 LTS | Control/worker mới, toolchain hiện compile được, giữ Java | Full binary runtime chưa test; JVM per process overhead chưa đo | Java17 worker riêng nếu PoC cần; M2 |
| Legacy Java/JRE | Compatibility fallback cho worker | Không dùng Windows JRE bundle trên Mac/Linux; security/update/attach tools cần pin | Supported host JDK compatible; chỉ sau failure evidence |
| [Maven](https://maven.apache.org/guides/) | Reproducible Java build/dependency lock bằng pinned versions | Lifecycle/XML/plugin learning, tải dependency cần quản lý; build-time overhead | Gradle hoặc javac cho PoC; Maven candidate M3 |
| [Gradle](https://docs.gradle.org/current/userguide/compatibility.html) | Toolchains, packaging/task linh hoạt | Daemon/build complexity; version phải khớp JDK compatibility matrix | Maven đơn giản hơn với dự án Java nhỏ; không dùng cả hai |
| [Picocli](https://picocli.info/) | Command tree/help/validation/completion | Thêm dependency; API/target JDK cần pin; CLI startup JVM vẫn tồn tại | Parser manual cho PoC; M6 khi command tree thật |
| [JLine](https://jline.org/docs/terminal/) | Interactive terminal/completion | Terminal/native-provider differences, không cần daemon; overhead chưa đo | Plain CLI; Could M9+ |
| [Jackson](https://github.com/FasterXML/jackson) | Typed JSON IPC/config DTO | Version/JDK compatibility, bounds/untrusted deserialization; libs heap chưa đo | Minimal explicit codec/JSON library sau protocol prototype; M3/6 |
| [SLF4J](https://www.slf4j.org/manual.html) | Logging facade cho modern code | Cần backend; không tự intercept tất cả legacy prints | JUL/structured sink M2; SLF4J M5 |
| [Logback](https://logback.qos.ch/manual/) | Rotation/structured backend | Appenders/async queues/config/JDK version; overhead phải đo | OS journal + JUL; M5 nếu cần |
| [Resilience4j](https://resilience4j.readme.io/docs/getting-started) | Breaker/retry decorators | v2 cần Java17; không tự persist retry budget và không biết side effect game | Bounded explicit recovery policy nhỏ; M5 chỉ nếu bớt complexity |
| [Quartz](https://www.quartz-scheduler.org/documentation/) | Durable calendar scheduling nếu có nhu cầu | JobStore/misfire/thread model thêm complexity; branch JDK khác nhau | ScheduledExecutor + DB desired deadlines; Could M10 |
| [SQLite + JDBC](https://github.com/xerial/sqlite-jdbc) | Local embedded persistence, không DB server | JDBC driver native extraction/ABI/temp permissions phải test; single writer | Versioned files chỉ config; SQLite M5/6 |
| [Flyway](https://documentation.red-gate.com/flyway) | Migration history/checksum automation | SQLite/version/edition support phải kiểm chứng; dependency startup cost | Transactional numbered SQL + schema table ban đầu; M6+ nếu hữu ích |
| [Micrometer](https://docs.micrometer.io/micrometer/reference/concepts.html) | Counters/timers abstraction, exporters | Registry/labels/cardinality/overhead | OS/JVM JSON samples trước; M9 |
| [Prometheus](https://prometheus.io/docs/introduction/overview/) | Metrics history/query/alerts | Separate process/storage/retention; sizing chưa đo | Local metrics files; Should M9 |
| [Grafana](https://grafana.com/docs/grafana/latest/) | Dashboards cho metrics | Additional service/auth/disk | CLI stats/report files; Could M9 |
| [JUnit5](https://junit.org/junit5/docs/5.14.5/user-guide/) | Unit/contract/integration test modern modules | Pin5.x nếu chọn; current upstream đã có JUnit6, không gọi5 là latest; test-only overhead | Minimal assertion harness PoC; JUnit5/6 sau JDK decision M2/3 |
| [Mockito](https://site.mockito.org/) | Mock nhỏ cho boundary trong test | Instrumentation/version compatibility; legacy static mocking tạo coupling | Explicit FakeRuntime/FakeStore ưu tiên; Could M4 |
| [Awaitility](https://github.com/awaitility/awaitility/wiki/Usage) | Await integration conditions có timeout | Wall-time flaky nếu thay fake clock; test-only | Latch/barrier + FakeClock; Should M6 |
| [Testcontainers](https://java.testcontainers.org/) | Isolated Linux integration/resource fault tests | Docker daemon/images/startup overhead, không cần cho SQLite unit tests | Local child temp dirs/VM; Could M7/8 |
| [Javalin](https://javalin.io/documentation) | Local HTTP API/dashboard khi cần | Embedded server/deps/auth/JDK constraints; chưa cần mặc định | UDS CLI/control; Could M9 |
| [Spring Boot](https://docs.spring.io/spring-boot/system-requirements.html) | Full application conventions nếu control plane tăng lớn | Framework/dependency/startup overhead chưa đo, không có requirement hiện tại | Plain Java daemon; không chọn ban đầu |
| [Docker](https://docs.docker.com/engine/containers/resource_constraints/) | Offline no-egress PoC, reproducible Linux test | Image/VM overhead Mac, native/fonts/volumes, resource caps phải cấu hình | Native systemd production; Should testing M2/M8 |
| [systemd](https://www.freedesktop.org/software/systemd/man/258/systemd.service.html) | Linux daemon boot/restart/limits | Linux-specific/version directives; không sửa game recovery semantics | launchd Mac; M8 |
| [launchd](https://developer.apple.com/library/archive/documentation/MacOSX/Conceptual/BPSystemStartup/Chapters/CreatingLaunchdJobs.html) | Mac background service không phụ thuộc terminal | Agent gắn login khác daemon boot; sleep vẫn ảnh hưởng | Manual fake tests dev; Should local service sau M6 |
| [GitHub Actions](https://docs.github.com/en/actions) | Offline fake/unit build gates | Artifact licensing/secrets/runner platform, minutes/cache quản lý | Local scripts trước; M3+ private CI khi approved |

## Stack tối thiểu đề xuất
M2 chỉ JDK có sẵn, JAR pinned, isolated harness và fake runtime; chưa cần framework. M3 build reproducible bằng một build tool. M5–6 thêm structured logging, SQLite driver, codec IPC và Picocli khi cần. JUnit branch chọn theo JDK và dependency compatibility, không theo thói quen. SQLite driver là dependency mới phải test native trên ARM64/x86_64; không đồng nhất DB embedded với pure Java.

## Trade-off, risks, questions
Chưa có evidence Spring Boot/microservices/reactive/Virtual Threads cải thiện bottleneck. Dependency càng ít càng dễ kiểm provenance/upgrade nhưng không tự viết parser JSON/security infrastructure quá mức. Exact versions và SBOM là gate trước implementation release, không tự điền từ package names decompile. Xem [inventory](../discovery/dependency-inventory.md), [ADR003](../adr/ADR-003-programming-language-runtime.md), [PoC](../roadmap/proof-of-concept.md).
