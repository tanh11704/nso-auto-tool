#!/bin/sh
set -eu
here=$(CDPATH= cd "$(dirname "$0")/.." && pwd -P)
. "$here/scripts/platform.sh"
out=$(mktemp -d "$NSO_POC_ROOT/build-p5-network-XXXXXX")
NSO_POC_BUILD_OUT="$out" "$here/build.sh" >/dev/null
javac --release 21 -encoding UTF-8 -cp "$out/nso-poc.jar:$here/../NSO-CLI/lib/MICRO_NST.jar" -d "$out/test-classes" "$here/farm/tests/P5NetworkTests.java"
mkdir -p "$here/farm/results"
if java -Dnso.poc.home="$here" -cp "$out/test-classes:$out/nso-poc.jar:$here/../NSO-CLI/lib/MICRO_NST.jar" nso.farm.P5NetworkTests > "$here/farm/results/p5-network-last-run.txt" 2>&1; then
  cat "$here/farm/results/p5-network-last-run.txt"
else
  cat "$here/farm/results/p5-network-last-run.txt"
  exit 1
fi
