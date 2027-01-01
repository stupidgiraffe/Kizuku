#!/usr/bin/env bash
set -euo pipefail
mkdir -p smoke-evidence
export ANDROID_USER_HOME="${RUNNER_TEMP:-/tmp}/kizuku-android"
export ANDROID_AVD_HOME="$ANDROID_USER_HOME/avd"
export ANDROID_SERIAL=emulator-5554
target=${KIZUKU_EMULATOR_TARGET:-android-37.0}
case "$target" in
  android-36) expected_api=36 ;;
  android-37.0) expected_api=37 ;;
  *) echo "Unsupported emulator target: $target"; exit 1 ;;
esac
image=${KIZUKU_EMULATOR_IMAGE:-google_apis}
case "$image" in
  google_apis|default) ;;
  *) echo "Unsupported emulator image: $image"; exit 1 ;;
esac
printf '%s\n' "$image" >smoke-evidence/emulator-image.txt
mkdir -p "$ANDROID_AVD_HOME"
printf 'no\n' | avdmanager create avd --force -n kizuku-ci --path "$ANDROID_AVD_HOME/kizuku-ci.avd" --package "system-images;$target;$image;x86_64" --device pixel_7
avdmanager list avd >smoke-evidence/avds.txt
cp "$ANDROID_AVD_HOME/kizuku-ci.ini" smoke-evidence/avd-target.ini
grep -Fxq "target=$target" smoke-evidence/avd-target.ini
test -f "$ANDROID_AVD_HOME/kizuku-ci.avd/config.ini"
printf 'disk.dataPartition.size=6G\n' >>"$ANDROID_AVD_HOME/kizuku-ci.avd/config.ini"
"$ANDROID_HOME/emulator/emulator" -port 5554 -avd kizuku-ci -no-window -gpu software -no-snapshot -noaudio -no-boot-anim -camera-back none -memory 4096 -partition-size 6144 >smoke-evidence/emulator.log 2>&1 &
emulator_pid=$!
cleanup() {
  set +e
  # Android's debug image logs temporary pairing codes under this system tag.
  timeout 10 adb logcat -d -b crash -b system 'AdbDebuggingManager:S' '*:V' >smoke-evidence/framework.log
  timeout 10 adb shell df -h /data >smoke-evidence/storage.txt
  adb emu kill
  kill "$emulator_pid" 2>/dev/null
}
trap cleanup EXIT
timeout 120 adb wait-for-device
# sys.boot_completed alone was observed true before input/settings were ready.
# Require the actual package, activity, input and settings command services.
ready=0
for attempt in $(seq 1 90); do
  services=$(adb shell cmd -l 2>/dev/null | tr -d '\r' || true)
  if [[ $(adb shell getprop sys.boot_completed 2>/dev/null | tr -d '\r') == 1 ]] &&
      grep -qE '^[[:space:]]+package$' <<<"$services" &&
      grep -qE '^[[:space:]]+activity$' <<<"$services" &&
      grep -qE '^[[:space:]]+input$' <<<"$services" &&
      grep -qE '^[[:space:]]+settings$' <<<"$services"; then
    ready=$((ready+1))
    if (( ready >= 3 )); then break; fi
  else ready=0; fi
  sleep 2
done
if (( ready < 3 )); then echo 'Android framework services did not become stable'; exit 1; fi
adb shell getprop ro.build.version.sdk | tr -d '\r' | tee smoke-evidence/android-api.txt
grep -Fxq "$expected_api" smoke-evidence/android-api.txt
# The previous image restarted SurfaceFlinger/system_server during first boot and
# left user 0 locked. An installed CE-only activity cannot resolve until unlock.
adb shell am unlock-user 0 || true
for attempt in $(seq 1 60); do
  user_state=$(adb shell am get-started-user-state 0 2>/dev/null | tr -d '\r' || true)
  [[ "$user_state" == *RUNNING_UNLOCKED* ]] && break
  sleep 2
done
adb shell am get-started-user-state 0 >smoke-evidence/user-state.txt
grep -q RUNNING_UNLOCKED smoke-evidence/user-state.txt
# Sending MENU during cold first boot caused a launcher ANR and then a system
# ANR before Kizuku was opened. Wait for Android's boot broadcasts, and dismiss
# the keyguard directly instead of injecting an input event into that launcher.
timeout 90 adb shell am wait-for-broadcast-idle --flush-broadcast-loopers >smoke-evidence/boot-broadcasts.txt
timeout 15 adb shell wm dismiss-keyguard
adb shell settings put global window_animation_scale 0
adb shell settings put global transition_animation_scale 0
adb shell settings put global animator_duration_scale 0
if [[ "${KIZUKU_TEST_SHEVERY_COMPARISON:-false}" == true ]]; then
  scripts/shevery-comparison.sh
  exit
fi
case "${KIZUKU_TEST_DEVICE_OWNER:-false}" in
  only) scripts/device-owner-acceptance.sh "${1:-artifacts}"; exit 0 ;;
  true) scripts/device-owner-acceptance.sh "${1:-artifacts}" ;;
esac
# adbd can close its own transport while changing privilege. The command's
# exit code alone is not evidence of the resulting UID. Retry only the
# transport transition, and require the real expected UID before any tests.
switch_adb_uid() {
  local action=$1 expected_uid=$2 actual_uid
  for attempt in $(seq 1 4); do
    timeout 15 adb wait-for-device || true
    actual_uid=$(timeout 10 adb shell id -u 2>/dev/null | tr -d '\r' || true)
    if [[ "$actual_uid" == "$expected_uid" ]]; then return 0; fi
    echo "Switching emulator adbd to UID $expected_uid (attempt $attempt)"
    timeout 15 adb "$action" || true
    timeout 30 adb wait-for-device || true
    actual_uid=$(timeout 10 adb shell id -u 2>/dev/null | tr -d '\r' || true)
    if [[ "$actual_uid" == "$expected_uid" ]]; then return 0; fi
    sleep 2
  done
  echo "Could not establish emulator adbd UID $expected_uid"
  return 1
}

shell_status=0
root_status=0
KIZUKU_EVIDENCE_DIR=smoke-evidence/shell scripts/emulator-smoke.sh "${1:-artifacts}" || shell_status=$?
if [[ "${KIZUKU_TEST_ROOT:-false}" == true ]]; then
  switch_adb_uid root 0
  if (( shell_status != 0 )); then
    adb shell pkill -x kizuku_server || true
    adb uninstall io.github.stupidgiraffe.kizuku || true
    adb uninstall io.github.stupidgiraffe.kizuku.testclient || true
  fi
  KIZUKU_EVIDENCE_DIR=smoke-evidence/root scripts/emulator-smoke.sh "${1:-artifacts}" || root_status=$?
fi
update_status=0
if [[ "${KIZUKU_TEST_SIGNED_UPDATE:-false}" == true ]]; then
  # Finish the isolated upgrade scenario last: Android's replacement installer
  # can leave its completion Activity over later installer confirmations.
  adb shell pkill -x kizuku_server || true
  switch_adb_uid unroot 2000
  for package in io.github.stupidgiraffe.kizuku.test io.github.stupidgiraffe.kizuku.testclient io.github.stupidgiraffe.kizuku; do
    adb uninstall "$package" || true
  done
  scripts/signed-update-acceptance.sh "${1:-artifacts}" || update_status=$?
fi
if (( shell_status != 0 )); then exit "$shell_status"; fi
if (( root_status != 0 )); then exit "$root_status"; fi
exit "$update_status"
