#!/bin/sh
set -eu
here=$(CDPATH= cd "$(dirname "$0")/.." && pwd -P)
"$here/build.sh" >/dev/null
javac --release 21 -encoding UTF-8 -cp "$here/build/nso-poc.jar:$here/../NSO-CLI/lib/MICRO_NST.jar" -d "$here/build/test-classes" "$here/farm/tests/MappingTests.java"
mkdir -p "$here/farm/results"
if java -cp "$here/build/test-classes:$here/build/nso-poc.jar:$here/../NSO-CLI/lib/MICRO_NST.jar" nso.farm.MappingTests > "$here/farm/results/mapping-last-run.txt" 2>&1; then
  cat "$here/farm/results/mapping-last-run.txt"
else
  cat "$here/farm/results/mapping-last-run.txt"
  exit 1
fi
