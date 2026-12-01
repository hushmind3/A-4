#!/usr/bin/env bash
# Real, signed debug APK on the existing emulator. No synthetic account or bypass.
set -u
chmod +x gradlew
./gradlew :client:connectedDebugAndroidTest --no-daemon
test_status=$?
out=client/build/actual-preview
mkdir -p "$out"
# Capture while the emulator still exists; runner action tears it down before later steps.
timeout 20 adb logcat -d >"$out/android-logcat.txt" 2>&1 || true
apk=client/build/outputs/apk/debug/client-debug.apk
if [[ -f "$apk" ]]; then
  # Reinstall the exact built artifact if instrumentation removed it.
  if adb install -r "$apk" >"$out/install.txt" 2>&1; then
    adb shell am force-stop com.dominion.mobile
    adb shell am start -W -n com.dominion.mobile/.MainActivity >"$out/launch.txt" 2>&1
    # Only capture the actual unauthenticated entry; never seed a fake authenticated account.
    for attempt in $(seq 1 10); do
      adb shell uiautomator dump /sdcard/a4-preview.xml >/dev/null 2>&1 || true
      adb pull /sdcard/a4-preview.xml "$out/entry.xml" >/dev/null 2>&1 || true
      if [[ -s "$out/entry.xml" ]] && grep -q 'package="com.dominion.mobile"' "$out/entry.xml" && ! grep -q 'Loading local data' "$out/entry.xml"; then
        adb exec-out screencap -p >"$out/entry.png"
        break
      fi
      sleep 1
    done
    adb shell rm -f /sdcard/a4-preview.xml >/dev/null 2>&1 || true
  fi
fi
# Preserve original instrumentation exit status, and separately require an actual launch capture.
if [[ "$test_status" -ne 0 ]]; then exit "$test_status"; fi
if [[ ! -s "$out/entry.png" ]]; then echo "Actual startup preview unavailable"; exit 1; fi
