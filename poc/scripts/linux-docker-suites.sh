#!/bin/sh
# Runs INSIDE the container started by test-linux-docker.sh. Mounts: /work/poc (ro, build overlaid), /work/NSO-CLI (ro).
# Usage: linux-docker-suites.sh suites|fail-closed
here=/work/poc; out=$here/build; lib=/work/NSO-CLI/lib
. "$here/scripts/platform.sh"
HOME=/tmp/home; export HOME; mkdir -p "$HOME"
cp="$out/test-classes:$out/nso-poc.jar:$lib/MICRO_NST.jar"
status=0
run() { name=$1; shift; "$@" > "/tmp/$name.txt" 2>&1; rc=$?; echo "== $name exit=$rc"; grep -E "^FAIL|TOTAL" "/tmp/$name.txt" | tail -4; [ $rc -eq 0 ] || { tail -15 "/tmp/$name.txt"; status=1; }; }
case "${1:-suites}" in
suites)
  echo "host: $(uname -srm) user=$(id -un) root=$NSO_POC_ROOT interfaces=$(tail -n +3 /proc/self/net/dev | cut -d: -f1 | tr -d ' ' | tr '\n' ' ')"
  run PocTests java -Djava.awt.headless=true -Dnso.poc.home=$here -Dnso.poc.results=/tmp -cp "$cp" nso.poc.tests.PocTests all
  for t in MappingTests FollowTests VisitTests NativeControlTests FarmTests P5NetworkTests; do
    run "$t" java -Djava.awt.headless=true -Dnso.poc.home=$here -cp "$cp" "nso.farm.$t"
  done
  for t in PacketMappingTests NativeAppTests; do
    count=1
    if [ "$t" = PacketMappingTests ]; then count=${NSO_PACKET_REPEAT:-1}; fi
    case "$count" in [1-9]|[1-4][0-9]|50) ;; *) exit 2 ;; esac
    i=1
    while [ "$i" -le "$count" ]; do
      mkdir -p "$NSO_POC_ROOT/fixture-$t-$i"
      run "$t-$i" deny_network java -Djava.awt.headless=true -Duser.home="$NSO_POC_ROOT/fixture-$t-$i" -javaagent:"$out/nso-poc.jar=$lib/game.jar" -cp "$cp" "nso.farm.$t" "$lib/game.jar"
      i=$((i+1))
    done
  done
  run BridgeTests java -Djava.awt.headless=true -Dnso.poc.home=$here -cp "$cp" nso.farm.BridgeTests "$out/nso-poc.jar"
  # Worker self-check: a netns with an extra (dummy) interface must make the real worker refuse to boot.
  unshare -r -n -- /bin/sh -c "ip link add d0 type dummy && java -Djava.awt.headless=true -cp '$cp' nso.poc.worker.WorkerMain --game '$lib/game.jar' --state '$NSO_POC_ROOT/selfcheck' --rms memory" > /tmp/selfcheck.txt 2>&1
  rc=$?
  if [ $rc -eq 4 ] && grep -q "WORKER_NETWORK_NOT_ISOLATED \[d0\]" /tmp/selfcheck.txt; then echo "PASS worker refuses a netns with interface d0 (exit 4)"; else echo "FAIL worker self-check rc=$rc"; cat /tmp/selfcheck.txt; status=1; fi ;;
fail-closed)
  if deny_network /bin/true 2>/dev/null; then echo "FAIL unshare unexpectedly available"; exit 1; fi
  echo "PASS deny_network refuses (exit 3) without user namespaces"
  run LinuxFailClosedProbe java -Djava.awt.headless=true -Dnso.poc.home=$here -cp "$cp" nso.farm.LinuxFailClosedProbe
  if grep -q "ProcessWorker refused: OS_NETWORK_DENY_REQUIRED" /tmp/LinuxFailClosedProbe.txt && grep -q "prefix refused: LINUX_NETNS_UNAVAILABLE" /tmp/LinuxFailClosedProbe.txt; then
    echo "PASS farm refuses real workers without a network namespace"
  else cat /tmp/LinuxFailClosedProbe.txt; status=1; fi ;;
esac
exit $status
