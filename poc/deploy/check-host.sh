#!/bin/sh
# Check a host after install.sh, as the service user `nso` and with the service's environment. Run as root.
#   sudo /opt/nso/poc/deploy/check-host.sh [--prefix /opt/nso] [--no-systemd] [--soak MINUTES WORKERS]
# Checks: Java 21+, the dedicated unshare gives user nso a network namespace with only 'lo', the launcher doctor
# (pinned jars, OS network-deny layer, runtime root), AppArmor, secrets credential, systemd unit. --soak then runs
# real guarded workers offline (never log in, no network) and judges RSS/thread/FD drift (poc/farm/tests/SoakOffline).
set -u
prefix=/opt/nso; use_systemd=1; soak_min=""; soak_workers=""
while [ $# -gt 0 ]; do
  case "$1" in
    --prefix) prefix=$2; shift 2 ;;
    --no-systemd) use_systemd=0; shift ;;
    --soak) soak_min=$2; soak_workers=$3; shift 3 ;;
    *) echo "usage: check-host.sh [--prefix DIR] [--no-systemd] [--soak MINUTES WORKERS]" >&2; exit 2 ;;
  esac
done
root=/var/lib/nso-farm/runtime
cp="$prefix/poc/build/nso-poc.jar:$prefix/NSO-CLI/lib/MICRO_NST.jar"
fails=0
ok() { printf 'OK   %s\n' "$*"; }
bad() { printf 'LỖI  %s\n' "$*"; fails=$((fails+1)); }
note() { printf '     %s\n' "$*"; }
# Shell-quote one argument (for su -c, which takes a single command string).
q() { printf "'%s'" "$(printf '%s' "$1" | sed "s/'/'\\\\''/g")"; }
# Run as nso with the unit's environment (runuser on util-linux hosts, su elsewhere).
as_nso() {
  if command -v runuser >/dev/null 2>&1; then
    runuser -u nso -- env NSO_POC_ROOT="$root" NSO_POC_UNSHARE="$prefix/bin/unshare" HOME=/var/lib/nso-farm "$@"
  else
    cmd="exec env NSO_POC_ROOT=$(q "$root") NSO_POC_UNSHARE=$(q "$prefix/bin/unshare") HOME=/var/lib/nso-farm"
    for a in "$@"; do cmd="$cmd $(q "$a")"; done
    su -s /bin/sh -c "$cmd" nso
  fi
}

[ "$(id -u)" = 0 ] || { echo "cần chạy bằng root (sudo)" >&2; exit 2; }
if id nso >/dev/null 2>&1; then ok "user nso tồn tại"; else bad "chưa có user nso (chạy install.sh)"; fi

spec=$(java -XshowSettings:properties -version 2>&1 | sed -n 's/^ *java.specification.version = //p')
if [ "${spec%%.*}" -ge 21 ] 2>/dev/null; then ok "Java $spec"; else bad "cần Java 21+ (đang có: ${spec:-không rõ})"; fi

restrict=/proc/sys/kernel/apparmor_restrict_unprivileged_userns
if [ -r "$restrict" ] && [ "$(cat "$restrict")" = 1 ]; then
  if grep -q '^nso-farm-unshare ' /sys/kernel/security/apparmor/profiles 2>/dev/null; then ok "AppArmor chặn user namespace; profile nso-farm-unshare đã nạp"
  else bad "AppArmor chặn user namespace nhưng profile nso-farm-unshare chưa nạp (chạy lại install.sh)"; fi
else
  note "AppArmor không chặn user namespace (không cần profile)"
fi

ifaces=$(as_nso "$prefix/bin/unshare" -r -n -- /bin/sh -c 'tail -n +3 /proc/self/net/dev | cut -d: -f1 | tr -d " " | tr "\n" " "' 2>&1)
if [ "$(echo "$ifaces" | tr -d ' ')" = "lo" ]; then ok "user nso tạo được network namespace riêng (chỉ có lo)"
else bad "user nso không tạo được network namespace: $ifaces"; fi

doctor=$(as_nso java -Djava.awt.headless=true -Dnso.poc.home="$prefix/poc" -cp "$cp" nso.poc.launcher.NsoPoc runtime doctor --state "$root/doctor" 2>&1)
if echo "$doctor" | grep -q '"network_deny_available":true' && echo "$doctor" | grep -q '"ok":true'; then
  ok "doctor: jar đã ghim, lớp chặn mạng có sẵn, runtime root $root"
else
  bad "doctor báo lỗi:"; note "$(echo "$doctor" | grep -o '"problems":\[[^]]*\]' | head -1)"; note "$(echo "$doctor" | grep -o '"network_deny_available":[a-z]*')"
fi

if [ "$use_systemd" = 1 ]; then
  if [ -f /etc/credstore.encrypted/nso-farm.key ]; then ok "khoá bí mật: credential mã hoá của systemd"
  else note "khoá bí mật: file trong /var/lib/nso-farm/state/secret.key (không có systemd-creds)"; fi
  if out=$(systemd-analyze verify /etc/systemd/system/nso-farmd.service 2>&1); then ok "unit nso-farmd hợp lệ"
  else bad "systemd-analyze verify:"; note "$out"; fi
  note "trạng thái: $(systemctl is-enabled nso-farmd 2>/dev/null) / $(systemctl is-active nso-farmd 2>/dev/null)"
fi

if [ -n "$soak_min" ]; then
  case "$soak_min$soak_workers" in *[!0-9]*) echo "--soak cần hai số" >&2; exit 2 ;; esac
  set -- "$soak_min" "$soak_workers"
  dir="$root/soak-$(date +%Y%m%d-%H%M%S)"
  note "soak offline $1 phút, $2 worker: $dir (worker thật, không đăng nhập, không mạng)"
  if as_nso java -Djava.awt.headless=true -Dnso.poc.home="$prefix/poc" -cp "$prefix/poc/build/nso-soak.jar:$cp" nso.farm.SoakOffline "$1" "$2" "$dir"; then
    ok "soak offline đạt"
  else bad "soak offline không đạt (xem $dir/metrics)"; fi
fi

if [ "$fails" -eq 0 ]; then echo "TỔNG: đạt"; else echo "TỔNG: $fails lỗi"; fi
[ "$fails" -eq 0 ]
