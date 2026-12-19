#!/bin/bash
set -eu
here=$(CDPATH= cd "$(dirname "$0")/.." && pwd -P)
. "$here/scripts/platform.sh"
lib="$here/../NSO-CLI/lib"
out=$(mktemp -d "$NSO_POC_ROOT/build-route-XXXXXX")
NSO_POC_BUILD_OUT="$out" "$here/build.sh"
cp="$out/test-classes:$out/nso-poc.jar:$lib/MICRO_NST.jar"
javac -encoding UTF-8 --release 21 -cp "$cp" -d "$out/test-classes" "$here"/desktop/nso/farm/*.java "$here"/desktop/tests/*.java "$here"/farm/tests/{FarmTests,MappingTests,EquipForgeTests,PacketMappingTests}.java
for suite in StoneRouteTests MappingTests EquipForgeTests PacketMappingTests; do
 deny_network java -Duser.home="$out" -Djava.awt.headless=true -javaagent:"$out/nso-poc.jar=$lib/game.jar" -cp "$cp" "nso.farm.$suite" "$lib/game.jar"
done
