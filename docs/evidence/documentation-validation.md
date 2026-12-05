# Validation tài liệu và integrity snapshot

## Scope
Kiểm required documents, relative file links, explicit unfinished markers và weighted matrix arithmetic bằng `tooling/check_docs.py --matrix`. Kiểm SHA256 original bằng `tooling/audit_snapshot.py --check`; không chạy game/runtime/network. CLI checks được ghi riêng ở [cli-checks](cli-checks.md).

Preflight trước tạo index phát hiện README và validation target chưa xuất hiện; đã bổ sung trước final validation. Source/bytecode conclusions cần human/source review riêng, link checker không chứng minh semantics hoặc Mermaid rendering.

## Commands
```sh
python3 tooling/check_docs.py --matrix
python3 tooling/audit_snapshot.py --check
```

## Kết quả và giới hạn

- CLI offline script compile/help/parser/disassembly parity PASS,6 parser assertions trên cả packaged và rebuilt; không game.jar classpath.
- Three legacy GameMidlet syntax probes FAIL như dự kiến do invalid decompile, không phải full build.
- Source integrity:4.226 baseline files,0 missing,0 added,0 changed; `.DS_Store` bỏ khỏi baseline.
- Tooling Python AST parse và evidence JSON parse PASS.
- Class completeness script stdout trùng exact JSON đã lưu (`cmp` exit0); không classloading hoặc runtime linkage proof.
- Independent review R01–R10 đã sửa và xác minh, không còn P1/P2 mở trong phạm vi tài liệu; runtime research unknowns vẫn còn.

Counts/link verdict cuối được ghi ở block bên dưới sau các cập nhật review. Link check không kiểm external URL availability, fragment anchors, code-block examples, hoặc line-range semantics. Mermaid diagrams đã kiểm source/contract bằng đọc, chưa render bằng Mermaid engine. Không gọi audit static này là runtime/production certification.

## Final validation — kết quả thực tế

```json
{
  "markdown_files": 68,
  "relative_links_checked": 382,
  "weighted_matrix_and_required_paths": "PASS",
  "documentation_errors": [],
  "original_baseline_files": 4226,
  "original_current_files": 4226,
  "missing": [],
  "added": [],
  "changed": [],
  "integrity": "PASS"
}
```

Kết quả sau cập nhật review và class completeness; không game startup/network/runtime benchmarks. Việc thêm block kết quả này không thêm file hay link, không thay source gốc.

## Cập nhật 05/12/2026 — adapter farm và chuẩn bị P5

- Mapping 10/10, packet PC binary fixture 9/9, worker bridge offline 9/9, farm daemon 19/19, PoC regression 34/34, P5 local network 15/15: tổng 96 kiểm tra PASS. Kết quả farm tại `poc/farm/results/`, PoC tại `poc/tests/results/last-run.txt`.
- P5 local dùng TCP server loopback giả; xác nhận GCF exact URI, chặn alias/port/protocol khác, OS chặn raw NIO kể cả đích được duyệt, DNS deny, relay/socket expiry, boot/stop worker thật và policy không tự gia hạn. Không dùng credential thật hoặc kết nối Bisento.
- Keychain thật chỉ kiểm sự tồn tại credential; endpoint Bisento/tài khoản phụ ô 01 là xác nhận do người dùng cung cấp, không phải kiểm chứng qua mạng. Review chỉ còn blocker `P5_NETWORK_APPROVAL_REQUIRED`, policy thật `approved=false`.
- JS syntax PASS; docs/matrix/link PASS; integrity 4.226 file gốc không thêm/xóa/đổi. Chưa kiểm UI trực quan, chưa acceptance login/hiệu ứng server thật, chưa lượt proxy hoặc soak P6.

## Sau quyết định P5 live 05/12/2026

Người dùng đã duyệt lượt ô01/Bisento/direct tối đa60 phút, sau đó yêu cầu map14/khu tự chọn. Login/select đúng nhân vật và tới map14 đã quan sát được; đoạn đo trước khi sửa frame có EXP +279, một lần HP0 rồi phục hồi và yên -10.000. Hạn 16:51:03 giờ Việt Nam không đổi qua các lần dừng/rebuild, chưa đạt 1h liên tục hoặc cast scheduler buff/proxy live.

Bổ sung regression task map14 (packet:10 PASS) và frame repaint mới (farm:20 PASS); bridge9 PASS, local-network15 PASS. Mapping10 và PoC34 đã qua trước đó: tổng98 kiểm tra. JS/docs/matrix/integrity tiếp tục PASS, 4.226 file gốc không đổi. Các ảnh từ đường getData trước bản sửa bị stale; chỉ dùng capture getRGB mới cho đối chiếu hình ảnh tiếp theo. Monitor ghi snapshot mỗi5s, metrics/audit/frame mỗi60s, tự tổng hợp private theo cửa sổ policy và không tự cấp PASS.

Đối chiếu sau bản sửa: hai PNG live cách nhau2s có hash khác nhau; socket OS chỉ thấy daemon relay→Bisento, worker không có TCP INET trực tiếp. Bằng chứng cục bộ ở `p5-evidence/live-tcp-audit.json` và `fresh-frame-0.png`/`fresh-frame-1.png` dưới state private. Monitor đang ghi lượt tiếp tục; không suy ra PASS1h từ thời gian bật daemon.

## Bỏ duyệt lặp theo yêu cầu người dùng (05/12/2026)

Farm21 PASS (thêm HTTP profile/account/role edit, preflight lặp không thu hồi/gia hạn policy, cấu hình farBuff chưa hỗ trợ không biến thành lỗi approval, offline giữ deny). P5 local15 PASS (profile edit dùng lại cửa sổ, server/slot/proxy/hash/hết hạn vẫn chặn; relay/OS/GCF không đổi). Tổng cùng các bộ trước là99 kiểm tra. Không tự đăng nhập profile mới trong kiểm thử/preflight.

## Auto buff bám theo sau nghiệm thu chức năng của operator

Người dùng dừng test và chấp nhận chức năng; evidence giữ nhận định server lag riêng với dữ liệu socket/retry, không biến quan sát33m30s thành1h liên tục. Auto buff sửa để tự tới map/tìm khu/tiếp cận, vẫn giữ các kiểm skill. Follow14 + mapping10 + farm21 + packet13 + bridge9:67 kiểm tra liên quan PASS, ba lần packet fixture lặp sau sửa transaction capture đều13/13. Root JAR active giữ nguyên trong lúc bài live cũ chạy; sau khi user dừng mới cập nhật build chạy. Live mới không tự khởi động.
