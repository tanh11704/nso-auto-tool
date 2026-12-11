#!/bin/sh
# Observation/native-item acceptance, isolated build; the real client runs only under OS deny-all.
set -eu
here=$(CDPATH= cd "$(dirname "$0")/.." && pwd -P)
. "$here/scripts/platform.sh"
out=$(mktemp -d "$NSO_POC_ROOT/build-observed-XXXXXX")
active_hash() { if [ -f "$here/build/nso-poc.jar" ]; then sha256_of "$here/build/nso-poc.jar"; else printf 'missing\n'; fi; }
before=$(active_hash)
NSO_POC_BUILD_OUT="$out" "$here/build.sh"
cp="$out/test-classes:$out/nso-poc.jar:$here/../NSO-CLI/lib/MICRO_NST.jar"
javac --release 21 -encoding UTF-8 -cp "$cp" -d "$out/test-classes" "$here"/farm/tests/*.java
for suite in ObservedTests NativeControlTests MappingTests FarmTests ProgressionTests; do
  java -Djava.awt.headless=true -Dnso.poc.home="$here" -Dnso.poc.game="$here/../NSO-CLI/lib/game.jar" -cp "$cp" "nso.farm.$suite"
done
for suite in PacketMappingTests NativeAppTests; do
  deny_network java -Djava.awt.headless=true -Duser.home="$NSO_POC_ROOT/observed-fixture-$$-$suite" -javaagent:"$out/nso-poc.jar=$here/../NSO-CLI/lib/game.jar" -cp "$cp" "nso.farm.$suite" "$here/../NSO-CLI/lib/game.jar"
done
java -Djava.awt.headless=true -Dnso.poc.home="$here" -cp "$cp" nso.farm.BridgeTests "$out/nso-poc.jar"
node --check "$here/farm/resources/farm/app.js"
for suite in "$here"/farm/tests/UI*Tests.js; do node "$suite"; done
test "$before" = "$(active_hash)"
echo "PASS original daemon/worker JAR unchanged; isolated build: $out"
