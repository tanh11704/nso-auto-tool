#!/bin/sh
set -eu
here=$(CDPATH= cd "$(dirname "$0")/.." && pwd -P)
mkdir -p /private/tmp/nso-poc
out=$(mktemp -d /private/tmp/nso-poc/build-follow-XXXXXX)
before=$(shasum -a 256 "$here/build/nso-poc.jar")
mkdir -p "$here/farm/results"
run() {
  NSO_POC_BUILD_OUT="$out" "$here/build.sh" || return
  javac --release 21 -encoding UTF-8 -cp "$out/nso-poc.jar:$here/../NSO-CLI/lib/MICRO_NST.jar" -d "$out/test-classes" "$here/farm/tests/FollowTests.java" "$here/farm/tests/MappingTests.java" "$here/farm/tests/FarmTests.java" "$here/farm/tests/PacketMappingTests.java" "$here/farm/tests/BridgeTests.java" || return
  for test in FollowTests MappingTests FarmTests; do
    java -Djava.awt.headless=true -Dnso.poc.home="$here" -cp "$out/test-classes:$out/nso-poc.jar:$here/../NSO-CLI/lib/MICRO_NST.jar" "nso.farm.$test" || return
  done
  /usr/bin/sandbox-exec -f "$here/scripts/deny-network.sb" java -Djava.awt.headless=true -Duser.home=/private/tmp/nso-poc/follow-packet-fixture -javaagent:"$out/nso-poc.jar=$here/../NSO-CLI/lib/game.jar" -cp "$out/test-classes:$out/nso-poc.jar:$here/../NSO-CLI/lib/MICRO_NST.jar" nso.farm.PacketMappingTests "$here/../NSO-CLI/lib/game.jar" || return
  java -Djava.awt.headless=true -Dnso.poc.home="$here" -cp "$out/test-classes:$out/nso-poc.jar:$here/../NSO-CLI/lib/MICRO_NST.jar" nso.farm.BridgeTests "$out/nso-poc.jar" || return
  after=$(shasum -a 256 "$here/build/nso-poc.jar")
  test "$before" = "$after" || return
  echo "PASS active daemon/worker JAR unchanged; isolated build: $out"
}
if run > "$here/farm/results/follow-last-run.txt" 2>&1; then
  cat "$here/farm/results/follow-last-run.txt"
else
  cat "$here/farm/results/follow-last-run.txt"
  exit 1
fi
