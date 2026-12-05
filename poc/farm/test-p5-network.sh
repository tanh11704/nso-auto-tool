#!/bin/sh
set -eu
here=$(CDPATH= cd "$(dirname "$0")/.." && pwd -P)
"$here/build.sh" >/dev/null
javac --release 21 -encoding UTF-8 -cp "$here/build/nso-poc.jar:$here/../NSO-CLI/lib/MICRO_NST.jar" -d "$here/build/test-classes" "$here/farm/tests/P5NetworkTests.java"
mkdir -p "$here/farm/results"
if java -Dnso.poc.home="$here" -cp "$here/build/test-classes:$here/build/nso-poc.jar:$here/../NSO-CLI/lib/MICRO_NST.jar" nso.farm.P5NetworkTests > "$here/farm/results/p5-network-last-run.txt" 2>&1; then
  cat "$here/farm/results/p5-network-last-run.txt"
else
  cat "$here/farm/results/p5-network-last-run.txt"
  exit 1
fi
