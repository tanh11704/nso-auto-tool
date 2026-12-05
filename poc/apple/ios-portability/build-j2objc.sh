#!/bin/sh
# Build a minimal J2ObjC 3.1 distribution from source (no prebuilt binaries exist since 2025).
# Scope: translator + jre_emul for arm64 iOS Simulator (simulator64) and arm64 macOS (macosx64) only.
# Requires: Xcode (via DEVELOPER_DIR, system setting untouched), JDK 21, Maven (from ~/.m2/wrapper), network for Maven deps.
set -eu
here=$(CDPATH= cd "$(dirname "$0")" && pwd -P)
src="$here/tools/j2objc-src"
export DEVELOPER_DIR=/Applications/Xcode.app/Contents/Developer
export JAVA_HOME="$HOME/.local/share/mise/installs/java/temurin-21.0.13+9.0.LTS"
mvn_home=$(dirname "$(dirname "$(ls -d "$HOME"/.m2/wrapper/dists/apache-maven-3.9.16/*/bin/mvn | head -1)")")
export PATH="$JAVA_HOME/bin:$mvn_home/bin:$PATH"
export J2OBJC_ARCHS="simulator64 macosx64"
# Xcode 27 clang adds -Wimplicit-const-int-float-conversion; J2ObjC 3.1 builds with -Werror (documented WARNINGS knob).
export WARNINGS="${WARNINGS:--Wno-implicit-const-int-float-conversion -Wno-deprecated-declarations}"
cd "$src"
[ -x dist/j2objc ] || { echo "== translator_dist $(date)"; make -j4 translator_dist; }
echo "== jre_emul_dist $(date)"; make -j4 jre_emul_dist
echo "== done $(date)"; ls dist dist/lib | head -40
