# Production deployment plan — chưa triển khai

## Entry gates
PoC approved+PASS, Linux headless contract/lifecycle PASS, persistence/restore verified, 168h soak phù hợp workload, rights/authorized endpoints rõ, operator chốt ADR và rollback policy. Không có capacity sizing trước benchmark.

## Process management
systemd service foreground nonroot cho daemon, working/state dirs riêng. `Restart=on-failure`, bounded `StartLimitIntervalSec/StartLimitBurst`, `TimeoutStopSec` lớn hơn drain deadline; worker failures do daemon policy không restart cả daemon. Đề xuất systemd KillMode=control-group cho unit daemon và worker descendants: stop/restart unit không để child cũ sống sau cleanup deadline. Daemon cố reap graceful trước; manager kill còn lại là containment có log, không graceful PASS. Adoption chỉ áp dụng khi daemon được khởi động lại mà verified owned child thật sự còn sống (ví dụ supervisor crash ngoài unit restart); không giả định worker luôn survive systemd unit restart. Boot/OS SIGTERM giữ desired RUNNING và ghi drain intent; explicit CLI stop mới ghi STOPPED. Daemon crash cần reconcile/fencing tránh song song child cũ/mới. Restart/rate-limit semantics tham chiếu [systemd.service](https://www.freedesktop.org/software/systemd/man/258/systemd.service.html). Đây là plan, chưa tạo/cài unit.

macOS dev service dùng launchd khi cần độc lập terminal; sleep vẫn suspend workload. Không cài service hay tự thay power settings trong nghiên cứu. Linux VPS đơn giản hơn MacBook cho24/7 chỉ sau compatibility gate.

## Checklist vận hành
- [ ] Pin release/game/emulator/adapter hash; verify trước start; state/config ngoài release dir.
- [ ] Config validated offline; endpoint allowlist; dedicated user, private0700 dir/0600 secrets.
- [ ] Memory/CPU/TasksMax/FD/cgroup limits calibrated; log/WAL/dump quota và disk floor.
- [ ] Local control socket private; health phân biệt daemon/worker/game readiness/progress.
- [ ] Log rotation và retention; local metrics trước optional Prometheus/Grafana.
- [ ] Daily consistent DB+config backup, RMS backup khi worker stopped; restore drill offline.
- [ ] Startup lock/fencing; reconnect permissions/retry budgets persisted.
- [ ] Upgrade: drain→backup→validate migration→canary→rollout; rollback matching schema/profile.
- [ ] SSH key access; dashboard off, no public JMX/control API; optional notifications explicitly configured.
- [ ] Host reboot simulation có evidence expected desired/observed transitions.

## Rollback và disaster recovery
Không downgrade DB schema mù. Stop/fence tất cả worker liên quan, restore verified snapshot sang temp path kiểm integrity, secrets restore riêng, desired STOPPED, start daemon offline; operator re-enable sau validate identity/authorization. Log incident/version/hash để triage. Không khôi phục task “đang chạy” thành success hay replay command từ backup.

## Risks và câu hỏi
Systemd version khác nhau cần dùng directives hỗ trợ trên host thực; OS restarting daemon không sửa permanent game errors. Network/host outage ngoài SLO ứng dụng; cần phân biệt availability host và correctness engine. Xem [runbook](../runbooks/incident-response.md), [recovery](../reliability/recovery-strategy.md).
