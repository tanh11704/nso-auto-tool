#!/bin/sh
# Linux verification of the farm on this Mac through a LOCAL docker image (never pulled): JDK 21 JRE + unshare.
# Compiles on the host into an isolated build (the active poc/build JAR is untouched), then runs every offline suite in
# a container with --network none, as an unprivileged user:
#   1. seccomp=unconfined so `unshare -rn` works: all suites, real workers inside their own network namespace;
#   2. default docker seccomp (user namespaces blocked): the farm must refuse to start real workers.
# Usage: poc/scripts/test-linux-docker.sh   (NSO_LINUX_IMAGE overrides the image, default apache/kafka:4.1.2)
set -eu
here=$(CDPATH= cd "$(dirname "$0")/.." && pwd -P)
. "$here/scripts/platform.sh"
image=${NSO_LINUX_IMAGE:-apache/kafka:4.1.2}
docker image inspect "$image" >/dev/null || { echo "Cần Docker đang chạy và image cục bộ $image"; exit 1; }
lib="$here/../NSO-CLI/lib"
out=$(mktemp -d "$NSO_POC_ROOT/build-linux-XXXXXX")
active="$here/build/nso-poc.jar"; before=$( [ -f "$active" ] && sha256_of "$active" | cut -d' ' -f1 || echo none )
NSO_POC_BUILD_OUT="$out" "$here/build.sh" >/dev/null
javac --release 21 -encoding UTF-8 -cp "$out/nso-poc.jar:$lib/MICRO_NST.jar" -d "$out/test-classes" "$here"/farm/tests/*.java
mkdir -p "$here/farm/results"; result="$here/farm/results/linux-docker-last-run.txt"
mounts() { echo "-v $here:/work/poc:ro -v $out:/work/poc/build:ro -v $lib/..:/work/NSO-CLI:ro --tmpfs /tmp:rw,exec,size=1g"; }
status=0
{
  echo "image=$image $(date -u +%Y-%m-%dT%H:%M:%SZ)"
  echo "--- run 1: netns available (seccomp=unconfined, --network none)"
  # shellcheck disable=SC2046
  docker run --rm --pull never --network none -e "NSO_PACKET_REPEAT=${NSO_PACKET_REPEAT:-1}" --security-opt seccomp=unconfined --entrypoint /bin/sh $(mounts) "$image" /work/poc/scripts/linux-docker-suites.sh suites || status=1
  echo "--- run 2: user namespaces blocked (default seccomp, --network none)"
  # shellcheck disable=SC2046
  docker run --rm --pull never --network none --entrypoint /bin/sh $(mounts) "$image" /work/poc/scripts/linux-docker-suites.sh fail-closed || status=1
  after=$( [ -f "$active" ] && sha256_of "$active" | cut -d' ' -f1 || echo none )
  [ "$before" = "$after" ] && echo "PASS active poc/build/nso-poc.jar unchanged; isolated build: $out" || { echo "FAIL active poc/build/nso-poc.jar changed"; status=1; }
  echo "overall status=$status"
} > "$result" 2>&1 || status=1
cat "$result"
exit $status
