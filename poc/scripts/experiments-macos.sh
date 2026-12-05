#!/bin/sh
# Experiments A (JVM headless on/off), JDK compatibility, same-JVM re-init, missing resource. macOS, sandboxed, offline.
# Output: benchmarks/results/experiments/*.json|log
set -u
here=$(CDPATH= cd "$(dirname "$0")/.." && pwd -P)
lib="$here/../NSO-CLI/lib"; out="$here/benchmarks/results/experiments"; mkdir -p "$out"
cli="$here/nso-poc"
run_probe() { # name, extra launcher args...
  name=$1; shift; s=/private/tmp/nso-poc/exp-$name
  rm -rf $s
  "$cli" runtime start --state $s "$@" > "$out/$name-start.json"
  sleep 5
  for c in health metrics threads net frame; do "$cli" runtime call --state $s -- $c > "$out/$name-$c.json"; done
  "$cli" runtime stop --state $s > "$out/$name-stop.json"
  cp $s/logs/worker.log "$out/$name-worker.log" 2>/dev/null
}
# A1: headless=true (default PoC) ; A2: java.awt.headless NOT set (override to false)
run_probe headless-true
run_probe headless-false --jvm-opt -Djava.awt.headless=false
# JDK 17 (Corretto, arm64) — if installed
J17=$(/usr/libexec/java_home -v 17 2>/dev/null)
if [ -n "$J17" ]; then run_probe jdk17 --java "$J17/bin/java"; else echo '{"skipped":"no JDK 17"}' > "$out/jdk17-start.json"; fi
# Same-JVM re-init (static state)
s=/private/tmp/nso-poc/exp-reinit; rm -rf $s
"$cli" runtime start --state $s > "$out/reinit-start.json"; sleep 3
"$cli" runtime call --state $s -- reinit 15000 > "$out/reinit-result.json"
"$cli" runtime call --state $s -- health > "$out/reinit-health.json"
"$cli" runtime stop --state $s > "$out/reinit-stop.json"; cp $s/logs/worker.log "$out/reinit-worker.log"
# Missing resource: COPY of game.jar without its icon + first image resource (original untouched)
d=/private/tmp/nso-poc/exp-missing; rm -rf $d; mkdir -p $d
cp "$lib/game.jar" $d/game-missing.jar
victim=$(unzip -Z1 $d/game-missing.jar | grep -E '^(x1/hd/|font/)' | grep -v '/$')
printf '%s\n' "$victim" > "$out/missing-removed-entries.txt"
zip -q -d $d/game-missing.jar $victim
run_probe missing-resource --game $d/game-missing.jar
echo "done -> $out"
