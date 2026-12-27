#!/usr/bin/env bash
set -euo pipefail
artifact_root=${1:-.}
evidence=${KIZUKU_EVIDENCE_DIR:-smoke-evidence}
mkdir -p "$evidence"
host_uid=$(adb shell id -u | tr -d '\r')
manager=io.github.stupidgiraffe.kizuku
client=io.github.stupidgiraffe.kizuku.testclient
trap 'timeout 10 adb logcat -d -s KizukuServer KizukuAxeron KizukuAxeronSmoke AndroidRuntime JavaBinder >"$evidence"/logcat.txt; timeout 10 adb shell cat /data/local/tmp/kizuku-smoke.log >"$evidence"/server.txt 2>/dev/null || true' EXIT
adb shell df -h /data >"$evidence"/storage.txt
while IFS= read -r apk; do adb install -r -t "$apk"; done < <(find "$artifact_root" -name '*.apk' -type f ! -path '*/androidTest/*' ! -path '*/compat/*' | sort)
while IFS= read -r apk; do adb install -r -t "$apk"; done < <(find "$artifact_root" -name '*.apk' -type f -path '*/androidTest/*' | sort)
manager=io.github.stupidgiraffe.kizuku
client=io.github.stupidgiraffe.kizuku.testclient
launch() {
  adb shell "apk=\$(pm path $manager | head -n1 | cut -d: -f2-); CLASSPATH=\"\$apk\" app_process /system/bin --nice-name=kizuku_server $manager.server.ServerMain \"\$apk\" >/data/local/tmp/kizuku-smoke.log 2>&1 </dev/null &"
}
instrument() {
  local package=$1 argument=$2 value=$3
  local class="$package.ManagerSmokeTest" output="$evidence/$argument-$value.txt"
  local extras=()
  if [[ "$package" == "$client" ]]; then class="$package.ProtocolSmokeTest"; fi
  if [[ -n "${4:-}" ]]; then
    class="$package.$4"
    if [[ "$4" == AxeronWireSmokeTest ]]; then output="$evidence/axeron-$value.txt"; fi
  fi
  if [[ "${4:-}" == RuntimeSmokeTest && "${KIZUKU_TEST_THIRD_PARTY:-false}" == true ]]; then
    extras=(-e shevery_fixture /data/local/tmp/kizuku-sysinfo.zip)
  fi
  timeout 95 adb shell am instrument -w -e class "$class" -e host_uid "$host_uid" -e "$argument" "$value" "${extras[@]}" "$package.test/androidx.test.runner.AndroidJUnitRunner" | tee "$output" || return 1
  local count=1
  if [[ "${4:-}" == LabsSmokeTest ]]; then count=3; fi
  grep -E "OK \($count tests?\)" "$output"
}
probe() { adb shell am force-stop "$client"; instrument "$client" stage "$1"; }
axeron_probe() { adb shell am force-stop "$client"; instrument "$client" stage "$1" AxeronWireSmokeTest; }
extra_status=0
if [[ "$host_uid" == 2000 ]]; then
  adb shell appops set "$manager" REQUEST_INSTALL_PACKAGES allow
  instrument "$manager" action updates UpdateSettingsTest || extra_status=1
  instrument "$manager" action companion CompanionLifecycleTest || extra_status=1
fi
while IFS= read -r apk; do adb install -r -t "$apk"; done < <(find "$artifact_root" -name '*.apk' -type f -path '*/compat/*' | sort)
if [[ "${KIZUKU_TEST_ADB:-false}" == true && "$host_uid" == 2000 ]]; then
  if [[ "${KIZUKU_TEST_THIRD_PARTY:-false}" == true ]]; then
    scripts/hail-client-acceptance.sh prepare
  fi
  KIZUKU_EVIDENCE_DIR="$evidence/adb" scripts/adb-acceptance.sh || extra_status=1
fi
adb shell dumpsys package "$manager" >"$evidence"/manager-package.txt
adb shell am start -W --user 0 -n "$manager/.MainActivity"
adb shell screencap -p /data/local/tmp/kizuku-stopped.png
adb pull /data/local/tmp/kizuku-stopped.png "$evidence"/stopped.png
launch
instrument "$manager" action connected
if [[ "${KIZUKU_TEST_THIRD_PARTY:-false}" == true ]]; then
  scripts/prepare-shevery-module-test.sh
  scripts/prepare-axeron-webui-test.sh
  scripts/axsh-client-acceptance.sh
fi
instrument "$manager" action appearance AppearanceTest || extra_status=1
instrument "$manager" action navigation RuntimeNavigationTest || extra_status=1
for page in home modules consent; do
  adb pull "/sdcard/Android/data/$manager/files/runtime-$page.png" "$evidence/runtime-$page.png" || extra_status=1
done
instrument "$manager" action runtime RuntimeSmokeTest || extra_status=1
instrument "$manager" action terminal RuntimeTerminalTest || extra_status=1
instrument "$manager" action app-details AppDetailsTest || extra_status=1
if [[ "${KIZUKU_TEST_THIRD_PARTY:-false}" == true ]]; then
  instrument "$manager" action original-axsh ThirdPartyAxshTest || extra_status=1
fi
instrument "$manager" action labs LabsSmokeTest || extra_status=1
instrument "$manager" action stale
probe denied
axeron_probe denied
instrument "$manager" action legacy
probe legacy
axeron_probe legacy
instrument "$manager" action native
probe native
instrument "$manager" action revoke
probe revoked
instrument "$manager" action axeron_allow
rm -f "$evidence/axeron-held.txt"
axeron_probe held &
axeron_probe_pid=$!
for attempt in $(seq 1 100); do
  if grep -q 'Waiting for manager revoke' "$evidence/axeron-held.txt" 2>/dev/null; then break; fi
  if ! kill -0 "$axeron_probe_pid" 2>/dev/null; then break; fi
  sleep 0.25
done
instrument "$manager" action axeron_revoke
for attempt in $(seq 1 100); do
  if grep -q 'Waiting for manager regrant' "$evidence/axeron-held.txt" 2>/dev/null; then break; fi
  if ! kill -0 "$axeron_probe_pid" 2>/dev/null; then break; fi
  sleep 0.1
done
instrument "$manager" action axeron_allow
wait "$axeron_probe_pid"
instrument "$manager" action axeron_revoke
axeron_probe revoked
instrument "$manager" action axeron_allow
instrument "$manager" action persist
instrument "$manager" action stop
launch
instrument "$manager" action connected
probe persisted
axeron_probe persisted
adb shell content call --uri "content://$manager.core" --method save_grants --extra 'grants:s:[]' 2>&1 | tee "$evidence"/shell-write-denied.txt || true
grep -F 'Unknown controller method' "$evidence"/shell-write-denied.txt
probe persisted
adb shell am start -W -n "$manager/.MainActivity"
sleep 1
adb shell screencap -p /data/local/tmp/kizuku-core.png
adb pull /data/local/tmp/kizuku-core.png "$evidence"/core.png
if [[ "${KIZUKU_TEST_THIRD_PARTY:-false}" == true ]]; then
  scripts/hail-client-acceptance.sh || extra_status=1
fi
instrument "$manager" action automation AutomationSmokeTest
launch
instrument "$manager" action connected
adb uninstall "$manager"
for attempt in $(seq 1 40); do
  if ! adb shell pidof kizuku_server >/dev/null; then echo 'Manager removal terminated its privileged host'; exit "$extra_status"; fi
  sleep 0.25
done
echo 'Privileged host survived removal of its manager'
exit 1
