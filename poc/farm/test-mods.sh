#!/bin/sh
# Mod upload, compatibility, web user/account RBAC, direct web play & PNG stream tests (isolated build).
set -eu
here=$(CDPATH= cd "$(dirname "$0")/.." && pwd -P)
. "$here/scripts/platform.sh"

out=$(mktemp -d "$NSO_POC_ROOT/build-mods-XXXXXX")
active_hash() { if [ -f "$here/build/nso-poc.jar" ]; then sha256_of "$here/build/nso-poc.jar"; else printf 'missing\n'; fi; }
before=$(active_hash)

NSO_POC_BUILD_OUT="$out" "$here/build.sh" >/dev/null
cp="$out/test-classes:$out/nso-poc.jar:$here/../NSO-CLI/lib/MICRO_NST.jar"
javac --release 21 -encoding UTF-8 -cp "$cp" -d "$out/test-classes" "$here"/farm/tests/*.java

log="$here/farm/results/mods-last-run.txt"
mkdir -p "$(dirname "$log")"
run_all() {
  echo "=== test-mods.sh ($(date -u +%Y-%m-%dT%H:%M:%SZ)) ==="
  for suite in ModPlayTests FarmTests MappingTests; do
    echo "--- nso.farm.$suite ---"
    java -Djava.awt.headless=true -Dnso.poc.home="$here" -Dnso.poc.game="$here/../NSO-CLI/lib/game.jar" -cp "$cp" "nso.farm.$suite"
  done
  echo "--- node --check ---"
  node --check "$here/farm/resources/farm/app.js"
  node --check "$here/farm/resources/farm/play.js"
  echo "PASS node --check app.js & play.js"
  for suite in "$here"/farm/tests/UI*Tests.js; do
    echo "--- $(basename "$suite") ---"
    node "$suite"
  done
  test "$before" = "$(active_hash)"
  echo "PASS original daemon/worker JAR unchanged; isolated build: $out"
}

if run_all > "$log" 2>&1; then
  cat "$log"
else
  cat "$log"
  exit 1
fi
