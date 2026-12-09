#!/bin/sh
# Plan B offline suites, isolated build; never replaces a running daemon's jar.
set -eu
here=$(CDPATH= cd "$(dirname "$0")/.." && pwd -P)
. "$here/scripts/platform.sh"
out=$(mktemp -d "$NSO_POC_ROOT/build-progression-XXXXXX")
active_hash() { if [ -f "$here/build/nso-poc.jar" ]; then sha256_of "$here/build/nso-poc.jar"; else printf 'missing\n'; fi; }
before=$(active_hash)
NSO_POC_BUILD_OUT="$out" "$here/build.sh"
cp="$out/test-classes:$out/nso-poc.jar:$here/../NSO-CLI/lib/MICRO_NST.jar"
javac --release 21 -encoding UTF-8 -cp "$cp" -d "$out/test-classes" "$here/farm/tests/ProgressionTests.java" "$here/farm/tests/PacketMappingTests.java" "$here/farm/tests/FarmTests.java"
java -Djava.awt.headless=true -Dnso.poc.home="$here" -cp "$cp" nso.farm.ProgressionTests
java -Djava.awt.headless=true -Dnso.poc.home="$here" -cp "$cp" nso.farm.FarmTests
deny_network java -Djava.awt.headless=true -Duser.home="$NSO_POC_ROOT/progression-fixture-$$" -javaagent:"$out/nso-poc.jar=$here/../NSO-CLI/lib/game.jar" -cp "$cp" nso.farm.PacketMappingTests "$here/../NSO-CLI/lib/game.jar"
node --check "$here/farm/resources/farm/app.js"
for test in "$here"/farm/tests/UI*Tests.js; do node "$test"; done
test "$before" = "$(active_hash)"
echo "PASS original daemon/worker JAR unchanged; isolated build: $out"
