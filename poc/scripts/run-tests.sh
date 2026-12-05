#!/bin/sh
# Build + run PoC unit and integration tests (offline). Usage: scripts/run-tests.sh [unit|integration|all]
set -eu
here=$(CDPATH= cd "$(dirname "$0")/.." && pwd -P)
"$here/build.sh" >/dev/null
exec java -Dnso.poc.home="$here" -cp "$here/build/test-classes:$here/build/nso-poc.jar:$here/../NSO-CLI/lib/MICRO_NST.jar" nso.poc.tests.PocTests "${1:-all}"
