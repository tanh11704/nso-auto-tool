#!/bin/sh
# Reproduce the iOS portability PoC end-to-end (offline). Results -> results/, logs -> logs/.
# Requires: JDK 21 (javac/java), Xcode at /Applications/Xcode.app (used via DEVELOPER_DIR; xcode-select untouched).
# Optional: tools/j2objc-src/dist (build with ./build-j2objc.sh) for the J2ObjC candidate.
set -u
here=$(CDPATH= cd "$(dirname "$0")" && pwd -P)
cd "$here"
export DEVELOPER_DIR=/Applications/Xcode.app/Contents/Developer
SIM=${NSO_SIM_UDID:-$(xcrun simctl list devices available | grep -m1 -oE 'iPhone[^(]*\(([0-9A-F-]{36})\)' | grep -oE '[0-9A-F-]{36}')}
mkdir -p build results logs
ls fixtures/rms | sed 's#^#rms/#' > fixtures/manifest.txt
pass=0; fail=0
check() { if diff -q results/java-macos.txt "$2" >/dev/null 2>&1; then echo "PASS  $1"; pass=$((pass+1)); else echo "FAIL  $1"; fail=$((fail+1)); fi; }

echo "== 1. Java canonical (JVM, macOS arm64)"
rm -rf build/java && mkdir -p build/java
javac -encoding UTF-8 --release 8 -Xlint:-options -nowarn -d build/java java-core/src/nso/core/*.java > logs/javac-core.log 2>&1
java -cp build/java nso.core.CoreSelfTest fixtures > results/java-macos.txt; tail -1 results/java-macos.txt

echo "== 2. Swift port, macOS arm64"
mkdir -p build/swift-macos
xcrun swiftc -O -target arm64-apple-macos14.0 -sdk "$(xcrun --sdk macosx --show-sdk-path)" swift-core/Sources/*.swift \
  -o build/swift-macos/nso-core-selftest > logs/swiftc-macos.log 2>&1 && build/swift-macos/nso-core-selftest fixtures > results/swift-macos.txt
check "swift macOS arm64" results/swift-macos.txt

echo "== 3. Swift port, iOS Simulator arm64 (CLI via simctl spawn)"
mkdir -p build/swift-iossim build/swift-ios
xcrun swiftc -O -target arm64-apple-ios17.0-simulator -sdk "$(xcrun --sdk iphonesimulator --show-sdk-path)" swift-core/Sources/*.swift \
  -o build/swift-iossim/nso-core-selftest > logs/swiftc-iossim.log 2>&1
xcrun simctl boot "$SIM" >/dev/null 2>&1; xcrun simctl bootstatus "$SIM" -b >/dev/null 2>&1
xcrun simctl spawn "$SIM" "$here/build/swift-iossim/nso-core-selftest" "$here/fixtures" > results/swift-iossim.txt 2> logs/simctl-spawn.log
check "swift iOS Simulator (CLI)" results/swift-iossim.txt

echo "== 4. Swift port, iOS Simulator .app (bundle resources, sandbox container)"
A=build/NSOCoreSelfTest.app; rm -rf $A; mkdir -p $A/fixtures; cp -R fixtures/* $A/fixtures/; cp swift-core/AppMain/Info.plist $A/Info.plist
xcrun swiftc -O -target arm64-apple-ios17.0-simulator -sdk "$(xcrun --sdk iphonesimulator --show-sdk-path)" swift-core/Sources/NSOCore.swift \
  swift-core/AppMain/main.swift -o $A/NSOCoreSelfTest > logs/swiftc-iossim-app.log 2>&1
codesign -s - --force $A > logs/codesign-adhoc.log 2>&1
xcrun simctl install "$SIM" $A && xcrun simctl launch --console-pty --terminate-running-process "$SIM" local.nso.poc.coreselftest > results/swift-iossim-app.raw 2>&1
tr -d '\r' < results/swift-iossim-app.raw | grep -vE '^(WROTE|local\.nso)' | sed '/^$/d' > results/swift-iossim-app.txt
check "swift iOS Simulator (.app)" results/swift-iossim-app.txt

echo "== 5. Swift port, iPhoneOS device build (compile+link only; running needs signing)"
xcrun swiftc -O -target arm64-apple-ios17.0 -sdk "$(xcrun --sdk iphoneos --show-sdk-path)" swift-core/Sources/*.swift \
  -o build/swift-ios/nso-core-selftest > logs/swiftc-iphoneos.log 2>&1 && echo "BUILT iphoneos (not executed: BLOCKED by signing)"

J2=tools/j2objc-src/dist
if [ -x "$J2/j2objc" ] && [ -f "$J2/lib/macosx/libjre_emul.a" ]; then
  echo "== 6. J2ObjC: translate + compile + run (macOS arm64, iOS Simulator arm64)"
  rm -rf build/j2objc-gen && mkdir -p build/j2objc-gen
  "$J2/j2objc" -d build/j2objc-gen -sourcepath java-core/src java-core/src/nso/core/*.java > logs/j2objc-translate-core.log 2>&1
  for target in macos iossim; do
    if [ $target = macos ]; then sdk=macosx; tgt=arm64-apple-macos14.0; libdir=macosx; else sdk=iphonesimulator; tgt=arm64-apple-ios17.0-simulator; libdir=simulator; fi
    extra=""; [ $target = iossim ] && extra="-framework UIKit"  # jre_emul System.o references UIDevice on iOS
    out=build/j2objc-$target; mkdir -p $out
    xcrun --sdk $sdk clang -O1 -target $tgt -fobjc-arc-exceptions -I"$J2/include" -Ibuild/j2objc-gen \
      build/j2objc-gen/nso/core/*.m j2objc-harness/main.m -L"$J2/lib/$libdir" -ljre_emul -ObjC -framework Foundation -framework Security $extra \
      -lz -liconv -o $out/nso-core-selftest > logs/clang-j2objc-$target.log 2>&1 || { echo "FAIL  j2objc link $target (see logs)"; fail=$((fail+1)); continue; }
    if [ $target = macos ]; then $out/nso-core-selftest fixtures > results/j2objc-macos.txt 2> logs/j2objc-run-macos.log
    else xcrun simctl spawn "$SIM" "$here/$out/nso-core-selftest" "$here/fixtures" > results/j2objc-iossim.txt 2> logs/j2objc-run-iossim.log; fi
    check "j2objc $target" results/j2objc-$target.txt
  done
else
  echo "SKIP  J2ObjC (toolchain not built: run ./build-j2objc.sh)"
fi
echo "TOTAL pass=$pass fail=$fail"
