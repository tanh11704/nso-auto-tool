#!/bin/sh
# Build a deploy bundle (tar.gz) on the development machine: compiled jars, scripts, deploy files and the pinned legacy
# jars, with SHA256SUMS. Builds into an isolated directory: the active poc/build JAR (a running daemon) is untouched.
#   poc/deploy/bundle.sh [-o FILE.tar.gz]
set -eu
here=$(CDPATH= cd "$(dirname "$0")/.." && pwd -P)
. "$here/scripts/platform.sh"
output=""
while [ $# -gt 0 ]; do case "$1" in -o) output=$2; shift 2 ;; *) echo "usage: bundle.sh [-o FILE.tar.gz]" >&2; exit 2 ;; esac; done
lib="$here/../NSO-CLI/lib"
work=$(mktemp -d "$NSO_POC_ROOT/bundle-XXXXXX")
# build.sh accepts only */build-* overrides: build next to the stage, under the runtime root.
build=$(mktemp -d "$NSO_POC_ROOT/build-bundle-XXXXXX")
NSO_POC_BUILD_OUT="$build" "$here/build.sh" >/dev/null
mkdir -p "$build/soak-classes"
javac --release 17 -encoding UTF-8 -cp "$build/nso-poc.jar:$lib/MICRO_NST.jar" -d "$build/soak-classes" "$here/farm/tests/SoakOffline.java"
jar cf "$build/nso-soak.jar" -C "$build/soak-classes" .
stage="$work/nso-farm"
mkdir -p "$stage/poc/build" "$stage/poc/scripts" "$stage/poc/deploy" "$stage/NSO-CLI/lib"
cp "$build/nso-poc.jar" "$build/nso-soak.jar" "$stage/poc/build/"
cp "$here/nso-farmd" "$stage/poc/"
cp "$here/scripts/platform.sh" "$here/scripts/deny-network.sb" "$stage/poc/scripts/"
cp "$here/deploy/install.sh" "$here/deploy/check-host.sh" "$here/deploy/nso-farmd.service.in" "$here/deploy/nso-farmd.env" "$here/deploy/apparmor-nso-farm-unshare.in" "$stage/poc/deploy/"
cp "$lib/game.jar" "$lib/MICRO_NST.jar" "$stage/NSO-CLI/lib/"
version=$(git -C "$here" rev-parse --short HEAD 2>/dev/null || echo unknown)
dirty=$(git -C "$here" status --porcelain 2>/dev/null | head -1)
printf '%s%s\n' "$version" "${dirty:+-dirty}" > "$stage/VERSION"
(cd "$stage" && find . -type f | sed 's|^\./||' | LC_ALL=C sort | while read -r f; do sha256_of "$f"; done > "$work/SHA256SUMS")
mv "$work/SHA256SUMS" "$stage/SHA256SUMS"
[ -n "$output" ] || output="$work/nso-farm-$(cat "$stage/VERSION").tar.gz"
tar -C "$work" -czf "$output" nso-farm
rm -rf "$build"
echo "$output"
