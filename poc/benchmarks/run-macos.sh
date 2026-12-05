#!/bin/sh
# Reproducible macOS benchmarks for the NSO PoC (real pinned game, network sandbox, offline).
# Usage: benchmarks/run-macos.sh [baseline|cycles|soak|multi|all] ; env: CYCLES=100 SOAK_S=1800 INTERVAL_MS=10000
set -eu
here=$(CDPATH= cd "$(dirname "$0")/.." && pwd -P)
lib="$here/../NSO-CLI/lib"
res="$here/benchmarks/results"; mkdir -p "$res"
cli="$here/nso-poc"
env_json() {
  printf '{"date":"%s","host":"%s","os":"%s","cpu":"%s","ncpu":%s,"mem_bytes":%s,"java":"%s"}\n' \
    "$(date -u +%Y-%m-%dT%H:%M:%SZ)" "macOS $(sw_vers -productVersion) $(uname -m)" "$(uname -sr)" \
    "$(sysctl -n machdep.cpu.brand_string)" "$(sysctl -n hw.ncpu)" "$(sysctl -n hw.memsize)" \
    "$(java -version 2>&1 | head -1 | tr -d '"')" > "$res/environment.json"
}
baseline() {
  # Original NSO-CLI, unmodified, idle script, sandboxed, isolated user.home. 5 runs.
  out="$res/baseline-nso-cli.csv"; echo "run,wall_s,user_s,sys_s,max_rss_bytes,exit" > "$out"
  for i in 1 2 3 4 5; do
    d=/private/tmp/nso-poc/bench-baseline; rm -rf $d; mkdir -p $d/home; printf 'wait 10000\nquit\n' > $d/idle.nso
    /usr/bin/time -l sandbox-exec -f "$here/scripts/deny-network.sb" java -Duser.home=$d/home -Djava.awt.headless=true \
      -cp "$lib/nso-cli.jar:$lib/MICRO_NST.jar" NsoCli "$lib/game.jar" $d/idle.nso > $d/out.log 2> $d/time.log; ec=$?
    awk -v r=$i -v ec=$ec '/real/{w=$1;u=$3;s=$5} /maximum resident/{m=$1} END{print r","w","u","s","m","ec}' $d/time.log >> "$out"
  done
}
cycles() {
  "$cli" runtime cycle --state /private/tmp/nso-poc/bench-cycles --count "${CYCLES:-100}" --out "$res/cycles-game.csv"
}
soak() {
  s=/private/tmp/nso-poc/bench-soak
  "$cli" runtime stop --state $s >/dev/null || true
  "$cli" runtime start --state $s > "$res/soak-start.json"
  "$cli" runtime sample --state $s --interval-ms "${INTERVAL_MS:-10000}" --duration-s "${SOAK_S:-1800}" --out "$res/soak-game.csv"
  "$cli" runtime call --state $s -- net > "$res/soak-net.json"
  "$cli" runtime stop --state $s > "$res/soak-stop.json"
}
multi() {
  # N concurrent isolated runtimes (one JVM each); sample each for 120 s.
  n=${MULTI_N:-3}; i=1
  while [ $i -le $n ]; do "$cli" runtime start --state /private/tmp/nso-poc/bench-multi-$i > "$res/multi-start-$i.json"; i=$((i+1)); done
  i=1; while [ $i -le $n ]; do
    "$cli" runtime sample --state /private/tmp/nso-poc/bench-multi-$i --interval-ms 10000 --duration-s 120 --out "$res/multi-$n-proc-$i.csv" &
    i=$((i+1)); done; wait
  i=1; while [ $i -le $n ]; do "$cli" runtime stop --state /private/tmp/nso-poc/bench-multi-$i > /dev/null; i=$((i+1)); done
}
env_json
case "${1:-all}" in
  baseline) baseline;; cycles) cycles;; soak) soak;; multi) multi;;
  all) baseline; cycles; multi; soak;;
esac
echo "results in $res"
