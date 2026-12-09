#!/bin/sh
# Offline build of the NSO PoC. Requires only a JDK 21 (javac, jar). No downloads.
set -eu
here=$(CDPATH= cd "$(dirname "$0")" && pwd -P)
lib="$here/../NSO-CLI/lib"
out="${NSO_POC_BUILD_OUT:-$here/build}"
if [ "$out" != "$here/build" ]; then
  case "$out" in
    /private/tmp/nso-poc/build-*|/tmp/nso-poc/build-*|"${NSO_POC_ROOT:-/private/tmp/nso-poc}"/build-*|"$here"/build-*) ;;
    *) echo "Build override must use a dedicated nso-poc/build-* directory" >&2; exit 2 ;;
  esac
fi
rm -rf "$out"; mkdir -p "$out/classes" "$out/fixture-classes" "$out/test-classes"
find "$here/runtime-adapter/src" "$here/runtime-launcher/src" "$here/persistence-adapter/src" "$here/farm/src" -name '*.java' ! -name AuditResolverProvider.java > "$out/sources.txt"
# Worker/launcher target Java 17 so the JDK 17 runtime can be tested; the DNS audit SPI needs JDK 18+ and is compiled
# separately (a JDK 17 runtime never loads it -> DNS audit layer absent on 17, documented).
javac -encoding UTF-8 --release 17 -Xlint:-options -cp "$lib/MICRO_NST.jar" -d "$out/classes" @"$out/sources.txt"
javac -encoding UTF-8 --release 21 -Xlint:-options -cp "$out/classes:$lib/MICRO_NST.jar" -d "$out/classes" "$here/runtime-adapter/src/nso/poc/worker/AuditResolverProvider.java"
cp -R "$here/runtime-adapter/resources/." "$out/classes/"
cp -R "$here/farm/resources/." "$out/classes/"
printf 'Manifest-Version: 1.0\nPremain-Class: nso.farm.LegacyGuardAgent\n\n' > "$out/agent.mf"
jar cfm "$out/nso-poc.jar" "$out/agent.mf" -C "$out/classes" .
# Fake MIDlet compiled to Java 8 bytecode (same level as legacy CLDC jars run by MicroEmulator).
javac -encoding UTF-8 --release 8 -Xlint:-options -cp "$lib/MICRO_NST.jar" -d "$out/fixture-classes" "$here/test-fixtures/src/fake/FakeMidlet.java"
printf 'Manifest-Version: 1.0\nMIDlet-1: fake,/icon.png,fake.FakeMidlet\nMIDlet-Name: fakepoc\nMIDlet-Vendor: NSO-PoC\nMIDlet-Version: 1.0.0\nMicroEdition-Configuration: CLDC-1.1\nMicroEdition-Profile: MIDP-2.0\n' > "$out/fake.mf"
jar cfm "$out/fake-midlet.jar" "$out/fake.mf" -C "$out/fixture-classes" .
if [ -d "$here/tests/src" ]; then
  find "$here/tests/src" -name '*.java' > "$out/test-sources.txt"
  javac -encoding UTF-8 --release 21 -cp "$out/nso-poc.jar:$lib/MICRO_NST.jar" -d "$out/test-classes" @"$out/test-sources.txt"
fi
echo "build OK: $out/nso-poc.jar $out/fake-midlet.jar"
