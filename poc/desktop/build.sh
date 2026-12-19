#!/bin/sh
set -eu
here=$(CDPATH= cd "$(dirname "$0")/.." && pwd -P)
lib="$here/../NSO-CLI/lib"
mkdir -p /private/tmp/nso-poc
out=$(mktemp -d /private/tmp/nso-poc/build-auto-XXXXXX)
NSO_POC_BUILD_OUT="$out" "$here/build.sh"
javac -encoding UTF-8 --release 17 -cp "$out/classes:$lib/MICRO_NST.jar" -d "$out/classes" "$here"/desktop/nso/farm/*.java
mkdir -p "$out/bundled" "$here/build"
cp "$lib/game.jar" "$lib/MICRO_NST.jar" "$out/bundled/"
printf 'Manifest-Version: 1.0\nMain-Class: nso.farm.DesktopGame\nPremain-Class: nso.farm.LegacyGuardAgent\n\n' > "$out/desktop.mf"
jar cfm "$out/NSO-Auto.jar" "$out/desktop.mf" -C "$out/classes" nso -C "$out" bundled -C "$here/farm/resources" farm/servers.json
cp "$out/NSO-Auto.jar" "$here/build/NSO-Auto.jar"
cp "$out/NSO-Auto.jar" "$here/desktop/NSO-Auto.jar"
