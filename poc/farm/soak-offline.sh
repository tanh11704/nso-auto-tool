#!/bin/sh
# Offline soak of real guarded workers (no login, OS deny-all). Usage: soak-offline.sh [MINUTES=5] [WORKERS=2]
# Builds into an isolated $NSO_POC_ROOT/build-soak-* so a running daemon's poc/build JAR is never replaced.
set -eu
here=$(CDPATH= cd "$(dirname "$0")/.." && pwd -P)
. "$here/scripts/platform.sh"
minutes=${1:-5}; workers=${2:-2}
testClass=SoakOffline; report="soak-offline-${workers}-${minutes}m"
if [ -n "${NSO_WORKER_HEAP_MIB:-}" ]; then report="$report-heap"; fi
if [ "$minutes" = frames ]; then testClass=FrameCost; report=frame-cost; fi
out=$(mktemp -d "$NSO_POC_ROOT/build-soak-XXXXXX")
state=$(mktemp -d "$NSO_POC_ROOT/soak-XXXXXX")
active="$here/build/nso-poc.jar"; before=$( [ -f "$active" ] && sha256_of "$active" | cut -d' ' -f1 || echo none )
NSO_POC_BUILD_OUT="$out" "$here/build.sh" >/dev/null
javac --release 21 -encoding UTF-8 -cp "$out/nso-poc.jar:$here/../NSO-CLI/lib/MICRO_NST.jar" -d "$out/test-classes" "$here/farm/tests/$testClass.java"
mkdir -p "$here/farm/results"
status=0
java -Dnso.poc.home="$here" -Dnso.soak.jar="$out/nso-poc.jar" -cp "$out/test-classes:$out/nso-poc.jar:$here/../NSO-CLI/lib/MICRO_NST.jar" nso.farm.$testClass "$minutes" "$workers" "$state" > "$here/farm/results/$report.txt" 2>&1 || status=$?
after=$( [ -f "$active" ] && sha256_of "$active" | cut -d' ' -f1 || echo none )
[ "$before" = "$after" ] || { echo "FAIL active poc/build/nso-poc.jar changed" >> "$here/farm/results/$report.txt"; status=1; }
echo "metrics: $state/metrics" >> "$here/farm/results/$report.txt"
cat "$here/farm/results/$report.txt"
exit $status
