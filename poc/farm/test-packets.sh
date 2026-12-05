#!/bin/sh
set -eu
here=$(CDPATH= cd "$(dirname "$0")/.." && pwd -P)
"$here/build.sh" >/dev/null
javac --release 21 -encoding UTF-8 -cp "$here/build/nso-poc.jar:$here/../NSO-CLI/lib/MICRO_NST.jar" -d "$here/build/test-classes" "$here/farm/tests/PacketMappingTests.java"
mkdir -p "$here/farm/results"
if /usr/bin/sandbox-exec -f "$here/scripts/deny-network.sb" java -Djava.awt.headless=true -Duser.home=/private/tmp/nso-poc/packet-fixture -javaagent:"$here/build/nso-poc.jar=$here/../NSO-CLI/lib/game.jar" -cp "$here/build/test-classes:$here/build/nso-poc.jar:$here/../NSO-CLI/lib/MICRO_NST.jar" nso.farm.PacketMappingTests "$here/../NSO-CLI/lib/game.jar" > "$here/farm/results/packets-last-run.txt" 2>&1; then
  cat "$here/farm/results/packets-last-run.txt"
else
  cat "$here/farm/results/packets-last-run.txt"
  exit 1
fi
