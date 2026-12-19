#!/bin/sh
set -eu
here=$(CDPATH= cd "$(dirname "$0")/.." && pwd -P)
. "$here/scripts/platform.sh"
n=${1:-30}
case "$n" in [1-9]|[1-9][0-9]) ;; *) echo "1–99"; exit 2 ;; esac
out=$(mktemp -d "$NSO_POC_ROOT/build-repeat-XXXXXX")
lib="$here/../NSO-CLI/lib"
NSO_POC_BUILD_OUT="$out" "$here/build.sh"
cp="$out/test-classes:$out/nso-poc.jar:$lib/MICRO_NST.jar"
javac --release 21 -encoding UTF-8 -cp "$cp" -d "$out/test-classes" "$here/farm/tests/FarmTests.java" "$here/farm/tests/PacketMappingTests.java" "$here/farm/tests/MappingTests.java"
log="$here/farm/results/packet-repeat-$n.txt"
fail=0
echo "offline $(uname -s) $n" > "$log"
for i in $(seq 1 "$n"); do
  mkdir "$out/home-$i"
  if deny_network java -Duser.home="$out/home-$i" -Djava.awt.headless=true -javaagent:"$out/nso-poc.jar=$lib/game.jar" -cp "$cp" nso.farm.PacketMappingTests "$lib/game.jar" > "$out/$i.log" 2>&1; then
    echo "$i PASS" >> "$log"
  else
    fail=$((fail+1)); echo "$i FAIL" >> "$log"; tail -6 "$out/$i.log" >> "$log"
  fi
done
echo "pass=$((n-fail)) fail=$fail" | tee -a "$log"
test "$fail" = 0
