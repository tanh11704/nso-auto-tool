#!/bin/sh
# P2 end to end: a Linux farm daemon (--mode fake, --public-origin https://farm.test:8443 --viewer --keep-token) behind
# Caddy with an internal TLS certificate, both in one --network none namespace, with LOCAL images only (--pull never).
# Checks Host/Origin forwarding, CSRF and DNS-rebinding refusals, admin vs viewer rights, SSE through the proxy and that
# the daemon writes no token to its log without a terminal.
# Usage: poc/scripts/test-remote-caddy.sh   (NSO_LINUX_IMAGE / NSO_CADDY_IMAGE override the images)
set -eu
here=$(CDPATH= cd "$(dirname "$0")/.." && pwd -P)
. "$here/scripts/platform.sh"
jdk=${NSO_LINUX_IMAGE:-apache/kafka:4.1.2}; caddy=${NSO_CADDY_IMAGE:-caddy:2.10.2-alpine}
lib="$here/../NSO-CLI/lib"
out=$(mktemp -d "$NSO_POC_ROOT/build-remote-XXXXXX"); state=$(mktemp -d "$NSO_POC_ROOT/remote-state-XXXXXX"); chmod 777 "$state"
active="$here/build/nso-poc.jar"; before=$( [ -f "$active" ] && sha256_of "$active" | cut -d' ' -f1 || echo none )
NSO_POC_BUILD_OUT="$out" "$here/build.sh" >/dev/null
name="nso-remote-e2e-$$"; result="$here/farm/results/remote-caddy-last-run.txt"; mkdir -p "$here/farm/results"
# shellcheck disable=SC2329 # invoked by the EXIT trap
cleanup() { docker rm -f "$name" >/dev/null 2>&1 || true; }
trap cleanup EXIT
status=0
{
  echo "images: $jdk + $caddy $(date -u +%Y-%m-%dT%H:%M:%SZ)"
  docker run -d --pull never --name "$name" --network none --entrypoint /opt/java/openjdk/bin/java \
    -v "$out:/b:ro" -v "$lib:/lib2:ro" -v "$state:/state" --tmpfs /tmp:rw,exec "$jdk" \
    -Djava.awt.headless=true -Duser.home=/tmp -cp /b/nso-poc.jar:/lib2/MICRO_NST.jar nso.farm.FarmDaemon \
    --mode fake --state /state --port 8787 --public-origin https://farm.test:8443 --viewer --keep-token >/dev/null
  docker run --rm --pull never --network "container:$name" -v "$here/scripts/remote-caddy/Caddyfile:/etc/caddy/Caddyfile:ro" \
    -v "$here/scripts/remote-caddy/checks.sh:/checks.sh:ro" -v "$state:/state:ro" --entrypoint /bin/sh "$caddy" /checks.sh || status=1
  token=$(cat "$state/token"); viewer=$(cat "$state/viewer-token"); log=$(docker logs "$name" 2>&1)
  if printf '%s' "$log" | grep -q -e "$token" -e "$viewer"; then echo "FAIL daemon log contains a token"; status=1; else echo "PASS daemon log (no terminal) contains no token"; fi
  after=$( [ -f "$active" ] && sha256_of "$active" | cut -d' ' -f1 || echo none )
  if [ "$before" = "$after" ]; then echo "PASS active poc/build/nso-poc.jar unchanged; isolated build: $out"; else echo "FAIL active poc/build/nso-poc.jar changed"; status=1; fi
  echo "overall status=$status"
} > "$result" 2>&1 || status=1
cat "$result"
exit $status
