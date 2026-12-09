#!/bin/sh
# Runs in the caddy container that shares the daemon container's (network none) namespace; see test-remote-caddy.sh.
set -u
for _ in $(seq 1 50); do [ -f /state/viewer-token ] && [ -f /state/token ] && break; sleep 0.2; done
A=$(cat /state/token); V=$(cat /state/viewer-token)
caddy start --config /etc/caddy/Caddyfile --adapter caddyfile >/tmp/caddy.log 2>&1
for _ in $(seq 1 50); do curl -sk --resolve farm.test:8443:127.0.0.1 -o /dev/null https://farm.test:8443/ && break; sleep 0.2; done
C="curl -sk --resolve farm.test:8443:127.0.0.1 --resolve evil.test:8443:127.0.0.1"
code() { $C -o /dev/null -w '%{http_code}' "$@"; }
pass=0; fail=0
t() { if [ "$2" = "$3" ]; then echo "PASS $1"; pass=$((pass+1)); else echo "FAIL $1: got $2 want $3"; fail=$((fail+1)); fi; }
t "UI over HTTPS via Caddy (Host farm.test:8443 forwarded)" "$(code https://farm.test:8443/)" 200
t "admin API with browser Origin" "$(code -H "Authorization: Bearer $A" -H 'Origin: https://farm.test:8443' https://farm.test:8443/api/slots)" 200
t "admin write with Origin" "$(code -X PUT -H "Authorization: Bearer $A" -H 'Origin: https://farm.test:8443' -H 'Content-Type: application/json' --data '{"host":"p.test","port":1080,"username":"u1","maxSlots":2}' https://farm.test:8443/api/proxies/proxy-01)" 200
t "foreign Origin refused (CSRF)" "$(code -H "Authorization: Bearer $A" -H 'Origin: https://evil.test' https://farm.test:8443/api/slots)" 403
t "Caddy serves no other host (TLS refused, never reaches the daemon)" "$(code https://evil.test:8443/)" 000
t "daemon refuses a foreign Host itself (DNS rebinding)" "$(code -H 'Host: evil.test' http://127.0.0.1:8787/)" 403
t "no token refused" "$(code https://farm.test:8443/api/slots)" 401
t "viewer reads slots" "$(code -H "Authorization: Bearer $V" https://farm.test:8443/api/slots)" 200
t "viewer role reported" "$($C -H "Authorization: Bearer $V" https://farm.test:8443/api/info | grep -o '"role":"viewer"')" '"role":"viewer"'
t "viewer cannot write" "$(code -X POST -H "Authorization: Bearer $V" -H 'Origin: https://farm.test:8443' https://farm.test:8443/api/slots/01/start)" 403
t "viewer sees no proxy host" "$($C -H "Authorization: Bearer $V" https://farm.test:8443/api/proxies | grep -c 'p.test')" 0
t "SSE streams through Caddy" "$($C -m 3 -N -H "Authorization: Bearer $V" https://farm.test:8443/api/events | head -c 13)" "event: status"
t "direct plain HTTP to the daemon port still works on loopback" "$(code -H "Authorization: Bearer $A" http://127.0.0.1:8787/api/slots)" 200
echo "TOTAL e2e pass=$pass fail=$fail"; [ $fail -eq 0 ]
