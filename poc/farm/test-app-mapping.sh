#!/bin/sh
# Test app-to-web mapping without replacing an active daemon/worker JAR or connecting to a game server.
set -eu
here=$(CDPATH= cd "$(dirname "$0")/.." && pwd -P)
mkdir -p /private/tmp/nso-poc
out=$(mktemp -d /private/tmp/nso-poc/build-app-XXXXXX)
active_hash() {
  if [ -f "$here/build/nso-poc.jar" ]; then shasum -a 256 "$here/build/nso-poc.jar"; else printf 'missing\n'; fi
}
before=$(active_hash)
NSO_POC_BUILD_OUT="$out" "$here/build.sh"
test_classpath="$out/test-classes:$out/nso-poc.jar:$here/../NSO-CLI/lib/MICRO_NST.jar"
javac --release 21 -encoding UTF-8 -cp "$test_classpath" -d "$out/test-classes" \
  "$here/farm/tests/NativeControlTests.java" "$here/farm/tests/NativeAppTests.java" "$here/farm/tests/EquipmentFormTests.java" \
  "$here/farm/tests/PacketMappingTests.java" "$here/farm/tests/BridgeTests.java" \
  "$here/farm/tests/FarmTests.java" "$here/farm/tests/MappingTests.java"
for test in NativeControlTests FarmTests MappingTests; do
  java -Djava.awt.headless=true -Dnso.poc.home="$here" -cp "$test_classpath" "nso.farm.$test"
done
for test in NativeAppTests PacketMappingTests; do
  /usr/bin/sandbox-exec -f "$here/scripts/deny-network.sb" java -Djava.awt.headless=true \
    -Duser.home="/private/tmp/nso-poc/app-fixture-$$-$test" \
    -javaagent:"$out/nso-poc.jar=$here/../NSO-CLI/lib/game.jar" \
    -cp "$test_classpath" "nso.farm.$test" "$here/../NSO-CLI/lib/game.jar"
done
java -Djava.awt.headless=true -Dnso.poc.home="$here" -cp "$test_classpath" nso.farm.BridgeTests "$out/nso-poc.jar"
node --check "$here/farm/resources/farm/app.js"
for test in UIAppTests UIAuthTests UISettingsTests UIVisitTests; do
  node "$here/farm/tests/$test.js"
done
after=$(active_hash)
test "$before" = "$after"
echo "PASS original daemon/worker JAR unchanged; isolated build: $out"
