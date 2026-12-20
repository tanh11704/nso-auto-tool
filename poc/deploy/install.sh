#!/bin/sh
# Install or update the NSO farm on a Linux host, from an unpacked bundle (poc/deploy/bundle.sh). Run as root.
#   sudo ./poc/deploy/install.sh [--prefix /opt/nso] [--no-systemd]
# Does: verify bundle checksums and the pinned legacy jars, check Java 21+ and unshare, create the system user `nso`,
# install files to PREFIX (previous install kept as PREFIX.prev), the dedicated unshare copy (+ AppArmor profile when
# the host restricts user namespaces), /etc/nso-farm/nso-farmd.env (kept if present), the systemd unit and the secrets
# key credential. It never starts or restarts the service: enabling live play is the operator's decision.
set -eu
prefix=/opt/nso; use_systemd=1
while [ $# -gt 0 ]; do
  case "$1" in
    --prefix) prefix=$2; shift 2 ;;
    --no-systemd) use_systemd=0; shift ;;
    *) echo "usage: install.sh [--prefix DIR] [--no-systemd]" >&2; exit 2 ;;
  esac
done
bundle=$(CDPATH= cd "$(dirname "$0")/../.." && pwd -P)
say() { printf '%s\n' "$*"; }
die() { printf 'LỖI: %s\n' "$*" >&2; exit 1; }

[ "$(id -u)" = 0 ] || die "cần chạy bằng root (sudo)"
[ "$(uname -s)" = Linux ] || die "chỉ cài trên Linux"
case "$prefix" in /*) ;; *) die "--prefix phải là đường dẫn tuyệt đối" ;; esac
[ "$prefix" != "/" ] || die "--prefix không được là /"

# 1. Bundle integrity and pinned legacy artifacts (same hashes as nso.poc.launcher.NsoPoc PINNED).
[ -f "$bundle/SHA256SUMS" ] || die "thiếu SHA256SUMS: hãy giải nén bundle từ bundle.sh"
(cd "$bundle" && sha256sum -c SHA256SUMS >/dev/null) || die "bundle hỏng: SHA256SUMS không khớp"
game_sha=$(sha256sum "$bundle/NSO-CLI/lib/game.jar" | cut -d' ' -f1)
[ "$game_sha" = "aaf40eba6793fd1ad23c0acf81e73cd7b2fc5eca98ecc85b1a3677c06057d3de" ] || die "game.jar không phải bản đã ghim"

# 2. Host requirements.
command -v java >/dev/null 2>&1 || die "thiếu Java (cài JRE/JDK 21, ví dụ: apt install openjdk-21-jre-headless)"
java_spec=$(java -XshowSettings:properties -version 2>&1 | sed -n 's/^ *java.specification.version = //p')
[ "${java_spec%%.*}" -ge 21 ] 2>/dev/null || die "cần Java 21 trở lên (đang có: ${java_spec:-không rõ})"
unshare_src=$(command -v unshare 2>/dev/null || true)
[ -n "$unshare_src" ] || die "thiếu unshare (gói util-linux)"

# 3. System user.
if ! id nso >/dev/null 2>&1; then
  if command -v useradd >/dev/null 2>&1; then
    useradd --system --user-group --home-dir /var/lib/nso-farm --no-create-home --shell /usr/sbin/nologin nso
  else
    addgroup -S nso && adduser -S -D -H -h /var/lib/nso-farm -s /sbin/nologin -G nso nso
  fi
  say "Đã tạo user hệ thống nso"
fi

# 4. Files: stage, then swap; the previous install stays as PREFIX.prev (running JVMs keep their open files).
rm -rf "$prefix.new"
mkdir -p "$prefix.new/bin"
cp -R "$bundle/poc" "$bundle/NSO-CLI" "$bundle/SHA256SUMS" "$bundle/VERSION" "$prefix.new/"
# The dedicated unshare copy: a real binary (busybox applets are symlinks; copy the target, it dispatches on argv[0]).
cp "$(readlink -f "$unshare_src")" "$prefix.new/bin/unshare"
chown -R root:root "$prefix.new"
chmod -R u+rwX,go+rX,go-w "$prefix.new"
chmod 0755 "$prefix.new/bin/unshare"
if [ -d "$prefix" ]; then rm -rf "$prefix.prev"; mv "$prefix" "$prefix.prev"; fi
mv "$prefix.new" "$prefix"
say "Đã cài vào $prefix"

# 5. State directory (systemd's StateDirectory also creates it; made here for --no-systemd and for the key step).
mkdir -p /var/lib/nso-farm/state /var/lib/nso-farm/runtime
chown -R nso:nso /var/lib/nso-farm
chmod 0700 /var/lib/nso-farm /var/lib/nso-farm/state /var/lib/nso-farm/runtime

# 6. Configuration (operator's file is never overwritten).
mkdir -p /etc/nso-farm
if [ ! -f /etc/nso-farm/nso-farmd.env ]; then
  install -m 0644 "$prefix/poc/deploy/nso-farmd.env" /etc/nso-farm/nso-farmd.env
  say "Đã tạo /etc/nso-farm/nso-farmd.env (mặc định offline)"
fi

# 7. AppArmor (Ubuntu 24.04+): allow user namespaces for PREFIX/bin/unshare only.
restrict=/proc/sys/kernel/apparmor_restrict_unprivileged_userns
if [ -r "$restrict" ] && [ "$(cat "$restrict")" = 1 ]; then
  command -v apparmor_parser >/dev/null 2>&1 || die "host chặn user namespace nhưng thiếu apparmor_parser"
  sed "s|@PREFIX@|$prefix|g" "$prefix/poc/deploy/apparmor-nso-farm-unshare.in" > /etc/apparmor.d/nso-farm-unshare
  apparmor_parser -r /etc/apparmor.d/nso-farm-unshare
  say "Đã nạp profile AppArmor nso-farm-unshare (chỉ cho $prefix/bin/unshare)"
fi

if [ "$use_systemd" = 1 ]; then
  command -v systemctl >/dev/null 2>&1 || die "không có systemd; dùng --no-systemd"
  # 8. Secrets key as an encrypted credential (systemd-creds). An existing state key is migrated, never replaced:
  #    secrets already stored stay readable.
  if command -v systemd-creds >/dev/null 2>&1 && [ ! -f /etc/credstore.encrypted/nso-farm.key ]; then
    mkdir -p /etc/credstore.encrypted && chmod 0700 /etc/credstore.encrypted
    if [ -f /var/lib/nso-farm/state/secret.key ]; then
      systemd-creds encrypt --name=nso-farm.key /var/lib/nso-farm/state/secret.key /etc/credstore.encrypted/nso-farm.key
      rm -f /var/lib/nso-farm/state/secret.key
      say "Đã chuyển khoá bí mật sang credential mã hoá của systemd"
    else
      head -c 32 /dev/urandom | systemd-creds encrypt --name=nso-farm.key - /etc/credstore.encrypted/nso-farm.key
      say "Đã tạo khoá bí mật dạng credential mã hoá của systemd"
    fi
  fi
  # 9. Unit.
  sed "s|@PREFIX@|$prefix|g" "$prefix/poc/deploy/nso-farmd.service.in" > /etc/systemd/system/nso-farmd.service
  chmod 0644 /etc/systemd/system/nso-farmd.service
  systemctl daemon-reload
  systemctl enable nso-farmd >/dev/null 2>&1 || true
  say "Đã cài unit nso-farmd (enable, CHƯA start)."
  say "Kiểm tra host:   sudo $prefix/poc/deploy/check-host.sh"
  say "Chạy / áp dụng:  sudo systemctl restart nso-farmd   ·   Log: journalctl -u nso-farmd -f"
else
  say "Bỏ qua systemd (--no-systemd)."
fi
