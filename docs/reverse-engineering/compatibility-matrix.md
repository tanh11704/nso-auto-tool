# Feature Compatibility Matrix

## Cách đọc

**V** = có bằng chứng source/artifact; **L** = chỉ nhãn/entry, chưa xác minh behavior; **H** = tương đương được suy luận từ call structure; **?** = chưa biết. Không có ô nào biểu thị đã chạy thành công game. Các bằng chứng và method boundaries nằm ở [feature inventory](feature-inventory.md), [cross-version comparison](cross-version-comparison.md).

| Component / feature | APK | PC | X1 | Tính tương thích / adapter |
|---|---|---|---|---|
| MIDlet lifecycle | V | V | V | H skeleton, cần binding riêng |
| Session registration | V `bD/bH` | V `bD/bH` | V `bC/bG` | Không bind theo cùng tên class |
| Canvas/display startup | V `cj` | V `cj` | V `ci` | MIDP abstraction, rendering chưa chứng minh tách |
| Auto nhận đồ (`p`) | V | V | V | H logic, packet semantic và server ? |
| Đổi chữ (`i`) | L | L | L | HIGH cùng intent, safety/preconditions chưa hoàn tất |
| Auto nhóm/buff | L | L | L | Nhãn xác minh offline; chuỗi mode cần trace |
| Khoảng cách nhặt/đánh | L | L | L | Map config semantic trước migrate |
| Auto level/nhiệm vụ | L | L | L | Không suy ra coverage từ menu |
| Auto boss/tinh anh | L | L | L | Contract plugin chưa thiết kế chi tiết theo feature |
| RMS/config serialization | V | V | V | Record migration chưa xác minh |
| Android Activity/context | V | Không wrapper Android | Không wrapper Android | Không portable sang JVM desktop |
| MicroEmulator desktop | Không trong wrapper APK | V | Không đi kèm | X1 có thể cần emulator, chưa chạy |
| Direct `java -jar` game | Không đủ | Không đủ | Không đủ | Manifest MIDlet khác Main-Class |
| Headless không display | ? | ? | ? | PoC chưa thực hiện |
| Nhiều session một JVM | ?/rủi ro static | ?/rủi ro static | ?/rủi ro static | Đề xuất process/session |
| Linux VPS 24/7 | ? | ? | ? | Chưa đo build/runtime/soak |

## Host compatibility: artifact không phải bằng chứng chạy

| Host | CLI + PC runtime | Android APK trực tiếp | X1 JAR |
|---|---|---|---|
| macOS ARM64 | Candidate; JNA darwin-aarch64 có trong jar, run UNKNOWN | Cần Android runtime/emulator; chưa kiểm tra | Cần MIDP runtime; UNKNOWN |
| macOS x86_64 | Candidate; JNA darwin-x86-64 có; UNKNOWN | Như trên | Như trên |
| Linux ARM64 | Candidate; JNA linux-aarch64 có; AWT/headless UNKNOWN | Android ABI arm64 không phải GNU/Linux executable | Như trên |
| Linux x86_64 | Candidate; JNA linux-x86-64 có; UNKNOWN | Android x86_64 không chứng minh host support | Như trên |
| Windows | Desktop launcher exe có; run UNKNOWN | Cần Android runtime | Như trên |

JNA/native payload có thể là optional third-party capability; chưa chứng minh đường startup thực sự load từng thư viện. Xem [dependency inventory](../discovery/dependency-inventory.md). Không đưa native binary không cần thiết vào runtime mới trước khi chứng minh reachability.
