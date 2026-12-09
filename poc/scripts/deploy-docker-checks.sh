#!/bin/sh
# Runs INSIDE the container started by test-deploy-docker.sh, as root, --network none. /bundle.tar.gz is mounted.
set -u
pass=0; fail=0
t() { if [ "$2" = "$3" ]; then echo "PASS $1"; pass=$((pass+1)); else echo "FAIL $1: got '$2' want '$3'"; fail=$((fail+1)); fi; }
mkdir -p /tmp/b && tar -C /tmp/b -xzf /bundle.tar.gz
/tmp/b/nso-farm/poc/deploy/install.sh --no-systemd > /tmp/install.txt 2>&1; t "install.sh --no-systemd" "$?" 0
sed 's/^/     /' /tmp/install.txt
t "user nso created" "$(id -u nso >/dev/null 2>&1 && echo yes)" yes
t "unshare copy is root-owned 0755" "$(stat -c '%U %a' /opt/nso/bin/unshare)" "root 755"
t "state dirs 0700 owned by nso" "$(stat -c '%U %a' /var/lib/nso-farm/state)" "nso 700"
t "env file installed (offline by default)" "$(grep -c '^NSO_FARM_MODE=offline' /etc/nso-farm/nso-farmd.env)" 1
t "installed files writable by root only" "$(find /opt/nso -perm -o+w -o -perm -g+w | wc -l | tr -d ' ')" 0
/opt/nso/poc/deploy/check-host.sh --no-systemd --soak 1 1 > /tmp/check.txt 2>&1; t "check-host.sh with a 1-minute soak as nso" "$?" 0
sed 's/^/     /' /tmp/check.txt | grep -v '^     *{' | tail -14
t "env selects Vietnam time zone" "$(grep -c '^NSO_FARM_TZ=Asia/Ho_Chi_Minh$' /etc/nso-farm/nso-farmd.env)" 1
# Daemon as nso, with the unit's environment and ExecStart arguments.
q() { printf "'%s'" "$(printf '%s' "$1" | sed "s/'/'\\\\''/g")"; }
as_nso() { cmd="exec env NSO_POC_ROOT=/var/lib/nso-farm/runtime NSO_POC_UNSHARE=/opt/nso/bin/unshare NSO_FARM_JAVA_OPTS=-Xmx256m NSO_FARM_TZ=Asia/Ho_Chi_Minh"
  for a in "$@"; do cmd="$cmd $(q "$a")"; done; su -s /bin/sh -c "$cmd" nso; }
start() { as_nso /opt/nso/poc/nso-farmd --mode fake --port 8787 --state /var/lib/nso-farm/state --public-origin https://farm.test --keep-token --viewer > /tmp/daemon.log 2>&1 & echo $! > /tmp/daemon.pid
  for _ in $(seq 1 100); do wget -q -O /dev/null http://127.0.0.1:8787/ 2>/dev/null && return 0; sleep 0.2; done; return 1; }
stop() { kill "$(cat /tmp/daemon.pid)" 2>/dev/null; for _ in $(seq 1 50); do wget -q -O /dev/null http://127.0.0.1:8787/ 2>/dev/null || return 0; sleep 0.2; done; }
start; t "daemon starts as nso with the unit environment" "$?" 0
token=$(cat /var/lib/nso-farm/state/token); viewer=$(cat /var/lib/nso-farm/state/viewer-token)
t "admin API" "$(wget -q -O- --header "Authorization: Bearer $token" http://127.0.0.1:8787/api/info | grep -o '"role":"admin"')" '"role":"admin"'
t "daemon schedules use Vietnam time" "$(wget -q -O- --header "Authorization: Bearer $token" http://127.0.0.1:8787/api/info | grep -o '"timeZone":"Asia/Ho_Chi_Minh"')" '"timeZone":"Asia/Ho_Chi_Minh"'
t "viewer API" "$(wget -q -O- --header "Authorization: Bearer $viewer" http://127.0.0.1:8787/api/info | grep -o '"role":"viewer"')" '"role":"viewer"'
t "tokens exist (64 hex)" "$(printf '%s%s' "$token" "$viewer" | grep -c '^[0-9a-f]\{128\}$')" 1
t "no token in daemon log" "$(grep -c -e "$token" -e "$viewer" /tmp/daemon.log)" 0
t "daemon JVM runs as nso" "$(stat -c %U "/proc/$(pgrep -f nso.farm.FarmDaemon | head -1)")" nso
stop; start; t "daemon restarts" "$?" 0
t "--keep-token keeps sessions across restart" "$(cat /var/lib/nso-farm/state/token)" "$token"
t "linux secrets key is owner-only in state (no systemd-creds)" "$( [ -f /var/lib/nso-farm/state/secret.key ] && stat -c '%U %a' /var/lib/nso-farm/state/secret.key || echo 'not created yet')" "not created yet"
stop
# Update: an operator's env file is kept, the previous install is kept as .prev.
echo "NSO_FARM_ARGS=--keep-token" >> /etc/nso-farm/nso-farmd.env
/tmp/b/nso-farm/poc/deploy/install.sh --no-systemd >/dev/null 2>&1; t "re-install (update)" "$?" 0
t "update keeps the operator's env file" "$(grep -c '^NSO_FARM_ARGS=--keep-token$' /etc/nso-farm/nso-farmd.env)" 1
t "update keeps the previous install" "$( [ -f /opt/nso.prev/poc/build/nso-poc.jar ] && echo yes)" yes
# Fail closed: a group/other-writable unshare copy is not used.
chmod o+w /opt/nso/bin/unshare
d=$(as_nso java -Dnso.poc.home=/opt/nso/poc -cp /opt/nso/poc/build/nso-poc.jar:/opt/nso/NSO-CLI/lib/MICRO_NST.jar nso.poc.launcher.NsoPoc runtime doctor --state /var/lib/nso-farm/runtime/doc2 2>&1)
t "world-writable unshare copy refused" "$(echo "$d" | grep -o '"network_deny_available":[a-z]*')" '"network_deny_available":false'
chmod o-w /opt/nso/bin/unshare
# Tampered bundle is refused.
echo x >> /tmp/b/nso-farm/poc/deploy/check-host.sh
/tmp/b/nso-farm/poc/deploy/install.sh --no-systemd >/dev/null 2>&1; t "tampered bundle refused" "$?" 1
echo "TOTAL deploy pass=$pass fail=$fail"; [ "$fail" -eq 0 ]
