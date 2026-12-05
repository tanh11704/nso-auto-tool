#!/bin/sh
# Run a PoC launcher command inside a Linux container with NO network (docker --network none).
# Uses a locally available image with a JDK (default: apache/kafka:4.1.2 = Alpine + Temurin 21, linux/arm64 here).
# Usage: scripts/linux-container.sh runtime probe|doctor|cycle ... [launcher options]
set -eu
here=$(CDPATH= cd "$(dirname "$0")/.." && pwd -P)
image=${NSO_POC_IMAGE:-apache/kafka:4.1.2}
platform=${NSO_POC_PLATFORM:-}
exec docker run --rm --network none ${platform:+--platform "$platform"} \
  --entrypoint /opt/java/openjdk/bin/java \
  -v "$here/build:/poc/build:ro" -v "$here/scripts:/poc/scripts:ro" \
  -v "$here/../NSO-CLI/lib:/NSO-CLI/lib:ro" -v "$here/benchmarks/results:/poc/benchmarks/results" \
  --tmpfs /tmp:rw,exec,size=512m \
  "$image" -Dnso.poc.home=/poc -cp /poc/build/nso-poc.jar:/NSO-CLI/lib/MICRO_NST.jar nso.poc.launcher.NsoPoc "$@" --no-sandbox --java /opt/java/openjdk/bin/java
