# Investigation log

## Phương pháp và tiến trình
1. Đọc đầy đủ pasted request, xác minh workspace root/legacy layout và không thấy AGENTS.md trong workspace. Không có Git root, không tạo repo mới.
2. Quét toàn bộ đường dẫn/import/archive/class headers/native/license metadata; tạo inventory và SHA256 baseline4.226 original files, bỏ `.DS_Store`. Không lưu config values/secrets.
3. Audit CLI source273 dòng, launcher/README; compile temp, help, parser reflection và javap parity. JAR game/emulator trùng bytes embedded PC EXE.
4. Audit PC critical paths lifecycle→loop→Canvas→transport/handler→RMS/mod coordinator, so bytecode entry/empty lifecycle. Nhận diện NoUi raster, memory RMS và optional Windows native paths.
5. Audit Android loader/bootstrap và X1 mappings/features; so source byte equality/version artifact hashes. Entry syntax probes ba bản FAIL. Decode66 benign feature labels có checksum bằng static byte transform.
6. Lập mapping registries/confidence, domain investigation và feature compatibility. Không coi label là behavior đầy đủ.
7. Viết options/weighted scoring/target/ACL/process isolation/lifecycle/engine/persistence/CLI/technology; viết FMEA/recovery/performance/test/soak/deploy/security/runbooks.
8. Independent reviewer kiểm native payload/matrix/lifecycle/transport/reboot/egress semantics; sửa findings và lưu [review](independent-review.md).
9. Bổ sung lexical top-level declarations↔binary class names: remaining B$1/B$2, không kết luận missing classes từ count. Lập10 ADR Proposed, roadmap20 tasks, final report; kiểm docs links/matrix/required files/original integrity. Chi tiết [validation](../evidence/documentation-validation.md).

## Source đã đọc sâu (không phải mọi line trong các file lớn)
| Subsystem | Đường dẫn / phần đọc |
|---|---|
| CLI | `NSO-CLI/src/NsoCli.java` toàn bộ; README, launcher, manifests, packaged bytecode |
| PC lifecycle/loop | `game/nso/GameMidlet.java`, `a.java` run/c, `cj.java`, `cq.java`, `bY.java` liên quan |
| PC connection | `bD.case.java`, `bw.java`, `bH.case.java` selected handler/model initialization, `tham-khao` evidence; không full decode handler |
| PC game/domain/config | `bP.case.java`, `aM.case.java` singleton/container methods, `aT.case.java`, `aW.case.java`, `be/bt/bj/bk`, `bG.case.java`, `B.case.java`, `y.java`, `p.java` selected paths |
| PC emulator | `org/microemu/app/{Headless,Main,Common,MerKeyHook}.java` relevant paths, `J.case.java`, `app/ui/noui/NoUiDisplayComponent.java`, `device/j2se/J2SEDeviceDisplay.java`, SwingDisplayComponent/SystemMonitor native callsites, MIDletBridge |
| APK | GameMidlet/task p/config references; `ru/playsoftware/j2meloader/GameBootActivity.java`/BuildConfig and dependency native callsites; APK ZIP/embedded JAR/licenses portions |
| X1 | GameMidlet, p/i/S/l/n/c/B/y/aa/Z relevant features; handler reference text and checksum string transforms |

Các file còn lại được kiểm inventory/import/hash/archive hoặc symbol search, **chưa đọc sâu thủ công**. Ưu tiên phần chưa đọc: NPC/quest/skill semantics, inbound acknowledgement handlers, dynamic resource loading, toàn bộ license/version provenance, all thread start/stop call paths. [Domain gaps](../reverse-engineering/domain-investigation.md).

## Giả thuyết đã bác bỏ / đính chính
- “CLI là full automation/session daemon”: không, chỉ script runner.
- “Headless đồng nghĩa không render”: NoUi vẫn paint image.
- “Decompiled exports build được”: entry syntax probes FAIL.
- “Tên class/method giống nhau giữa version có nghĩa giống”: X1 shifts mappings/method F→G.
- “Không có Darwin JNA native”: inventory đầu bỏ suffix `.jnilib`; đã sửa, reviewer xác nhận payload có.
- “JDK17 registered là JDK javap đã dùng”: sai; PATH/mise dùng Temurin21.0.13, evidence đã sửa.
- “Network deny/no packet chứng minh zero attempts”: sai; cần attempt audit, thiếu coverage INCONCLUSIVE.
- “OS reboot graceful stop phải ghi desired STOPPED”: sai cho auto-resume policy; tách explicit stop và service drain.

## 01/12/2026 — PoC Phase 2 (macOS, runtime thật)
- Sandbox `sandbox-exec` deny network: TCP/DNS/loopback EPERM; log kernel Sandbox không đọc được → thêm audit JVM 3 lớp + canary.
- Baseline NSO-CLI trong sandbox: READY, exit 0, RSS ~166 MB.
- Game thử HTTP + DNS lúc khởi động từ `bv.s` (ngoài GCF) — bị chặn, game tiếp tục.
- `--rms file` ghi đè `--rms memory` của Headless → RMS file-backed; game tạo 6 store `vj*`.
- `pauseApp`/`destroyApp` no-op xác nhận runtime; thread game kẹt `serviceRepaints` sau destroy, sống qua terminator 5 s.
- Sai lầm đã sửa: phân loại thread game bằng tên class ngắn (trùng `a` giữa MICRO_NST và game) → đổi sang `MIDletThread` instance; Fake MIDlet dùng `System.getProperty(k,def)` → `NoSuchMethodError` do instrumentation `Injected`; canary DNS lặp bị negative cache.
- Người dùng chốt mục tiêu macOS CLI → iOS; dừng thử Linux.

## Commands và evidence
[CLI checks](../evidence/cli-checks.md), [PC bytecode](../evidence/pc-bytecode-checks.md), [variant checks](../evidence/variant-checks.md), [inventory](../evidence/inventory.json), [feature labels](../evidence/feature-labels.json). Tooling không tự game startup. Chỉ tham khảo public official technology docs để kiểm capabilities hiện tại; không gửi source hoặc connect game host.
