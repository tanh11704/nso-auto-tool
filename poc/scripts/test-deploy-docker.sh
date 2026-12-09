#!/bin/sh
# P3: the deploy path on Linux in a LOCAL image (--pull never, --network none, root, seccomp=unconfined for userns):
# bundle.sh -> install.sh --no-systemd -> check-host.sh (+1 min soak as nso) -> daemon as nso with the unit's
# environment, restart, update, fail-closed refusals. systemd itself (unit, credentials) needs a real host.
set -eu
here=$(CDPATH= cd "$(dirname "$0")/.." && pwd -P)
. "$here/scripts/platform.sh"
image=${NSO_LINUX_IMAGE:-apache/kafka:4.1.2}
active="$here/build/nso-poc.jar"; before=$( [ -f "$active" ] && sha256_of "$active" | cut -d' ' -f1 || echo none )
bundle=$("$here/deploy/bundle.sh")
result="$here/farm/results/deploy-docker-last-run.txt"; mkdir -p "$here/farm/results"
status=0
{
  echo "image=$image bundle=$(basename "$bundle") $(date -u +%Y-%m-%dT%H:%M:%SZ)"
  docker run --rm --pull never --network none --user root --security-opt seccomp=unconfined --entrypoint /bin/sh \
    -v "$bundle:/bundle.tar.gz:ro" -v "$here/scripts/deploy-docker-checks.sh:/checks.sh:ro" --tmpfs /tmp:rw,exec,size=1g \
    "$image" /checks.sh || status=1
  after=$( [ -f "$active" ] && sha256_of "$active" | cut -d' ' -f1 || echo none )
  if [ "$before" = "$after" ]; then echo "PASS active poc/build/nso-poc.jar unchanged"; else echo "FAIL active poc/build/nso-poc.jar changed"; status=1; fi
  echo "overall status=$status"
} > "$result" 2>&1 || status=1
cat "$result"
exit $status
