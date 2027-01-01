# Implementation state

Updated 2027-01-01. Canonical Plane mainline #3:
`68ff91b5-1e6c-4a37-b755-8d284b4fffb4`.

## Preview 8 · Accessibility Guard and app links

Version code 11, permanently signed. Adds opt-in accessibility monitoring and restoration,
optional notification visibility, and the Shizuku package-service app-link commands used
by Morphe Manager. See [release notes](RELEASE_NOTES.md) and the
[Guard guide](ACCESSIBILITY-GUARD.md).

- [Candidate signed build and acceptance](https://github.com/stupidgiraffe/Kizuku/actions/runs/53064167549):
  compile, lint, core tests, signature verification, both device-policy suites and
  Android 16 runtime (ADB, root and signed Preview 5 update) passed.
  Android 17 ADB runtime passed Labs and Shizuku wire tests, then lost the adbd transport
  while switching to root. The release harness now verifies the actual UID after bounded
  transport retries; it does not waive either privilege-mode test.
- Publication requires successful signed Android 16/17 runtime and device-policy acceptance.
  The in-place update fixture is the published Preview 6 APK with the pinned SHA-256 digest.
  The existing permanent manager and companion signing identities are unchanged.

## Historical: Preview 6 appearance follow-up

Preview 6 runtime changes were squash-merged as PR #8. Appearance settings
add persistent System, Light and Dark modes and optional Android 12+ wallpaper
colors. The shared Compose theme covers the manager and standalone Compose
permission dialogs. Terminal keeps its dedicated dark palette; third-party
WebUI content retains its own styling. Appearance instrumentation is added to
the smoke suite. Debug build, lint and full Android 16 smoke passed in run
[52106680707](https://github.com/stupidgiraffe/Kizuku/actions/runs/52106680707).
The Android 17 runner timed out at emulator framework startup before app
installation. Signed acceptance on both Android versions remains mandatory
for publication.

## Historical: Preview 6 home and modules

Based on main `6f888b5` with the overlay and installer changes from PR #7
(`dbac74f`). Development candidate 0.2.0-preview.6 (9). No signing, companion identity or grant migrations.
Preview 5 remains the published build. Signed-upgrade and physical-device acceptance are pending.

- Home replaces inactive startup controls with routes to Apps, Runtime and
  Modules while connected. Counts use live grants for the current role. Missing
  or incomplete app inventories do not become zero counts.
- Runtime uses a searchable, filtered, lazy module list. Review details for
  service settings, logs, shortcuts and uninstall. Root and ADB stay separate.
- WebUI commands require a session choice for Axeron and shell-capable Shevery
  modules. The manager checks the selected host UID again before opening.
  Read-only sessions have a server-side command-denial assertion.
- The launcher retains the original art, with an inset adjustment and a blue
  gradient under transparent edges. Check circle and squircle masks on device.
- PR #7 adds a custom-extraction fixture. Verify action and WebUI discovery
  after `SKIPUNZIP=1`, overlay coexistence, protected permission dialogs, and
  runtime role changes. Full BusyBox and boot compatibility remain open.

[Debug build and Android 16/17 emulator acceptance](https://github.com/stupidgiraffe/Kizuku/actions/runs/52068121825)
passed on source `f0f9380`. All 22 core tests passed. The four lint reports
totalled 0 errors and 57 warnings. The debug APK and bundled companions are
version code 9. Its SHA-256 is
`f274df6b4bb2413cf204cb9ba21249bfa0812c57e1b7ab9f24958e7de3a5321f`.
Debug signing cannot update the published APK.

Both shell and root passed Home → Modules navigation, disabled filtering,
WebUI consent presentation, runtime and installer fixtures, terminal and
original axsh checks on both emulators. The CI evidence contains Home,
Modules and consent screenshots in each role. Both versions also passed
notification and assisted pairing, reconnect and TCP. An earlier run on
`8cee26c` hit a system Settings timeout on API 37 and an upstream helper
timeout on API 36 root. The passing run used bounded bidirectional Settings
navigation and individual helper invocations after WebUI readiness. Concurrent
helper execution remains unverified.

The signed upgrade script now requires a version above Preview 5 for
publication. Its previous-release fixture matches the published APK. Run
the signed suite before shipping. Check that the UID, keys and separate
grants survive, then verify launcher masks, overlays and real root-manager
prompts on an explicitly authorized device.

## Historical: Published 0.2.0 Preview 5

[Download the signed APK](https://github.com/stupidgiraffe/Kizuku/releases/download/v0.2.0-preview.5/Kizuku-v0.2.0-preview.5.apk) · [Release notes and checksum](https://github.com/stupidgiraffe/Kizuku/releases/tag/v0.2.0-preview.5) · [Signed Android 16/17 acceptance](https://github.com/stupidgiraffe/Kizuku/actions/runs/45746966514) · [Compatibility matrix](UPSTREAMS.md#preview-5-integration)

- Source `608c92482c5bb45995ee791e74c6ed6c72733016`, version code 8. The public
  18,454,940 byte APK matches the tested artifact byte-for-byte and SHA-256
  `59d8928c8507f4767652cb44a0dcec8f5b966b3b74ea5a5ae5dba46bec75bf85`.
  Its public update-feed URL, size and digest match the downloaded APK.
- The build verified signatures, non-debuggable manifests, native ABIs, companion
  payloads and license notices. The downloaded manager and both embedded companions
  independently match the existing certificate
  `83c9b70c57b2666f8eb48f0cfe74013053c804fd0b452addfdeed451629d2bce`.
- All four signed acceptance jobs passed, followed by successful publication and
  public checksum verification. The Android 17 runtime job needed one retry: the
  injected streaming test could set its started flag before the original helper
  JavaScript loaded. That race was reproduced independently. Test-only commit
  `46ede480ac934b735fe72f5c3db167e1930c35f6` adds a readiness guard and visible
  regrant progress, and passed compilation, unit tests and lint. The retried job
  used the exact original signed APK; application code was unchanged.

| Verified path | Actual acceptance |
| --- | --- |
| Interactive terminal | Android activity over the existing PTY: live input, ANSI red rendering, actual root/shell UID, resize and exit 23 on Android 16/17. Search/copy, control keys, termination and persistent snippets are implemented. |
| Original AxManager client | Unmodified DemoAxsh v2 APK with its own native binary/default ProcessBuilder runner: custom command output, stderr, exit 17 and actual host UID in shell and root on both versions. Other runners and arbitrary SDK/client combinations are not claimed. |
| Axeron wire and files | Independent cross-UID provider/Parcel tests, package/plugin queries, native channels, pipe transfer and fsync completion, revoked process cleanup, and the same cached file Binder denied after revocation then usable after explicit reapproval. |
| Plugins and local WebUI | Original Test Function v2 ZIP install/update/action/remove; original JavaScript helpers; live streamed output before exit; update/disable stops both heartbeat and clean-environment child processes. Original Shevery Sys Info action/WebUI also passed. Donor-specific diagnostics are not all equivalent. |
| App details | Android dangerous permission grant/revoke, AppOps readback, force-stop and rejection of stale host-role snapshots. Battery management opens Android's own settings. |
| Existing compatibility | Hail Shizuku calls, stock rish, custom SU path with truthful shell/root UID, immediate grant controls, hidden companion lifecycle, automatic/manual pairing and reconnect. |
| Android Device Policy | Both Android versions passed genuine Device Owner and managed-profile Profile Owner, Amarok package-access delegation, policy reversal and profile cleanup on emulators. |
| Preview 4 update | Production download/verification and Android installer flow on both versions. App UID, ADB key and separately remembered root/shell scopes survived; the previous running host exited after APK replacement. |

Install in place, then start the host again to load the new runtime. The user
confirmed every personally tested Preview 4 feature worked; those paths, identities
and existing data are preserved. No physical phone was changed.

This remains 0.2.0 Preview 5. Full AxManager compatibility and 0.3 Beta are not
established. Standalone axsh export, Axeron UserService/manager-control APIs,
BusyBox-specific installers, complete donor boot/log-FD conventions, network
WebUIs and broader client/OEM root-manager acceptance remain incomplete. Dhizuku
remains limited to explicitly authorized Android package delegation. The original
Test Function uninstall helper can return nonzero; removal still cleans up and
reports the script's actual exit and output.

## Published 0.2.0 Preview 4

[Download the signed APK](https://github.com/stupidgiraffe/Kizuku/releases/download/v0.2.0-preview.4/Kizuku-v0.2.0-preview.4.apk) · [Release notes](https://github.com/stupidgiraffe/Kizuku/releases/tag/v0.2.0-preview.4) · [Signed Android 16 and 17 acceptance](https://github.com/stupidgiraffe/Kizuku/actions/runs/44005813896)

- Source `3b47f8995e9847bf1e7510f9ffd87166018c7fe4`, version code 7. The public 18,277,225 byte APK matches the accepted build and SHA-256 `303bde32afa6e03ad9ea5154dddaa6f70c97f8a7ee7cb70474ddb694fbff2d2a`.
- All four signed runtime and device-policy jobs passed. Updating from Preview 3 preserved the app UID, ADB identity and remembered shell grants under the permanent signing certificate.
- All ON, All OFF and individual app switches apply changes immediately. Each app’s access menu offers grant duration, and root and ADB-shell approvals remain separate.
- The Shizuku companion has no launcher activity. Existing companion installs can use Settings → Compatibility companion → Update. The installed package remains the Shizuku discovery identity.
- Settings includes GitHub, Buy Me a Coffee, manual checks, optional daily checks and automatic APK downloads. Emulator coverage exercised release selection, scheduling and APK identity checks. Android asks for approval to install. The full in-app download-and-install flow was accepted in Preview 5 above.
- Automatic pairing reads the current address and code from the same Android Settings dialog, avoiding stale discovery endpoints. Manual notification pairing passed on both emulators.

## Published 0.2.0 Preview 3

[Download the signed APK](https://github.com/stupidgiraffe/Kizuku/releases/download/v0.2.0-preview.3/Kizuku-v0.2.0-preview.3.apk) · [Release notes](https://github.com/stupidgiraffe/Kizuku/releases/tag/v0.2.0-preview.3) · [Signed Android 16 and 17 acceptance](https://github.com/stupidgiraffe/Kizuku/actions/runs/43984722474) · [Feature matrix](UPSTREAMS.md#selective-integration--november-17-2026)

- Source `1b541c82bec469aaf015f98a6952efee6b702d2e`, version code 6. The published 18,261,989 byte APK matches the tested artifact and its SHA-256 `b634a1099a4cb6c736f5436b82662f5422f174b0bffc80f2e84eb31c32fbee0d`.
- Signed in-place upgrades from Preview 2 retained the app UID, ADB identity and stored shell grants. Root grants require fresh approval. The existing signing certificate and Shizuku compatibility companion passed verification.
- Both runtime jobs passed temporary automatic pairing, manual notification pairing, Hail Shizuku calls, stock rish, the UID-checked custom SU path in ADB-shell and root modes, and Axeron PTY input, resize, output and exit status. Tests used the original AxManager and Shevery WebUIs.
- Both device-policy jobs passed Device Owner, managed-profile Profile Owner, Amarok package-access delegation through the separately managed Dhizuku companion, and profile cleanup. Dhizuku coverage is limited to Android package access. Raw Binder forwarding and Dhizuku UserService are unavailable.
- The upstream radar compares exact stable and prerelease tags and commits, keeps one update issue for relevant changes, and can retain opt-in reference APKs as short-lived test artifacts. [Main workflow verification](https://github.com/stupidgiraffe/Kizuku/actions/runs/43984681119)

## Published 0.2.0 Preview 2

[Download the signed APK](https://github.com/stupidgiraffe/Kizuku/releases/download/v0.2.0-preview.2/Kizuku-v0.2.0-preview.2.apk) ·
[Release notes](https://github.com/stupidgiraffe/Kizuku/releases/tag/v0.2.0-preview.2) ·
[Passed signed workflow](https://github.com/stupidgiraffe/Kizuku/actions/runs/43749949949)

- Source `5df4a477775f4c9f3232d217241e33662d3af526`, version code 5.
- APK size 17,594,874 bytes. SHA-256
  `14ab7db569f40f853d18fbd9274995ecdbf135aa99f7df6a8b52a83edff68295`. The public download and published checksum match
  the signed acceptance artifact.
- Android 16 and 17 emulators updated in place from Preview 1, preserving
  the app UID, remembered Shizuku and Axeron grants, wireless pairing preference,
  and ADB key. The APK verified against the permanent signing certificate.
- Both emulators passed fresh installs as shell UID 2000 and root UID 0.
  Tests covered All ON and All OFF with eligible and mixed counts, the companion
  lifecycle, wireless pairing and reconnect, local TCP and computer ADB,
  stock Shizuku IPC and rish, and separate Axeron authorization.
- Hail 1.11.0 exercised a real Shizuku force-stop. Sys Info 2.2 exercised a real
  Shevery WebUI and its command bridge. Additional tests covered action and service
  lifecycle, authenticated status and stop, rejected keys, accessibility toggles,
  the Labs authentication gate, and Device Owner enrollment, suspension,
  uninstall protection, policy reversal, and ownership removal.
  Runtime evidence artifacts are 14175987456 for API 36 and 14176845170 for API 37.

### Shevery 14.6.5 integration

The [official APK comparison](https://github.com/stupidgiraffe/Kizuku/actions/runs/43746124198)
verified the release archive and signer, captured stopped and running Home screens,
and started Shevery over computer ADB as shell UID 2000 on Android 16.
The [feature comparison](UPSTREAMS.md#shevery-1465-comparison) records the exact
tag and source, plus implemented, partial, missing, and unsuitable features.

Preview 2 adds visible bulk controls, local Shevery module compatibility,
authenticated lifecycle intents, app and companion authentication, accessibility
toggles, structured Service Doctor export, and opt-in Device Owner controls.
External Dhizuku, Profile Owner, network WebUI APIs, the full module catalog,
and native Tasker integration remain open. Automated startup requires a saved
root or paired Wireless ADB method. Emulator root uses `adb root`.
OEM root-manager prompts, physical-device behavior, and successful real
biometric unlocking still need device acceptance.

## Published 0.2.0 Preview 1

[Download the signed APK](https://github.com/stupidgiraffe/Kizuku/releases/download/v0.2.0-preview.1/Kizuku-v0.2.0-preview.1.apk) ·
[Release](https://github.com/stupidgiraffe/Kizuku/releases/tag/v0.2.0-preview.1) ·
[Passed signed workflow](https://github.com/stupidgiraffe/Kizuku/actions/runs/43200546463)

- Source: `6c8acc2eb5e87bd7a0b929c755230e16e90dbc1b`, version code 4.
- Signed APK: 17,512,658 bytes. SHA-256
  `47c49d93dc0ecef1b87e088182212ec8eb0039489b7fd5cc434aa739a829198c`.
  The public download matches both the published checksum and the signed
  acceptance artifact byte-for-byte.
- Verified permanent signatures, non-debuggable builds, pairing and rish
  libraries for four ABIs, and the embedded signed companion and notices.
- Android 16 (API 36) and 17 (API 37) Google APIs x86_64 emulators passed
  in-place update from the public Preview 2 APK, retaining the manager UID
  and remembered Shizuku grant. Both also passed fresh-install acceptance as
  shell UID 2000 and root UID 0. Evidence artifacts: 13935961443 and 13936200533.
- Acceptance covered companion system confirmation, cancel and removal, app
  grants and bulk revoke, TCP startup, notification pairing and saved-key
  reconnect, computer ADB startup, stock Shizuku SDK discovery and Binder
  transactions, process streams, UserService, the stock rish loader, independent
  Axeron authorization and revocation, plugin lifecycle and WebUI, Labs, and host
  teardown. Android 17 also verified denied local-network permission.
- Emulator root uses `adb root`. OEM root-manager prompts and physical devices
  still need testing.

The release integrates stock legacy process pipes, UserService
and rish server support, an independently authorized Axeron 3.0 command endpoint,
and a manager runtime for saved commands, plugin ZIP lifecycle, local WebUI,
primary-user app enable/disable and settings editing. It also adds app filters and
bulk Shizuku grants, a Service Doctor, accessibility inventory, opt-in device
authentication, companion installer results, adaptive layouts and both supplied
launcher icons.

The runtime uses one privileged host with separate shell and root directories.
A remembered Shizuku or Axeron grant follows the active host privilege. Consent
discloses that a later root start confers root execution for the authorized wire.
Axeron's interactive PTY and native socket/file service, complete plugin WebUI API,
BusyBox-specific installers, broader third-party compatibility, SU bridge,
automation and Device Owner/Dhizuku are outstanding. Runtime status is measured
independently of legacy host availability. Physical device and OEM behavior
remain unverified.

The [November 10 Android CI run](https://github.com/stupidgiraffe/Kizuku/actions/runs/42773418551)
passed build and lint. Android 16 and 17 both booted and reached the companion
installer. On cancel, the manager discarded the recorded session when Android
removed it, before Android sent the final result. The test stopped on the
generic message in both jobs, before ADB and runtime acceptance. The follow-up
keeps the session ID until the final callback or explicit reset. Companion
failures still fail acceptance while allowing the remaining suite to run.

The [November 12 rerun](https://github.com/stupidgiraffe/Kizuku/actions/runs/43072452390)
passed companion install/cancel/removal, ADB activation, shell plugin lifecycle,
and Labs on both API 36 and 37. The stock process test timed out with stdin still
open because the host pump did not flush the Java process stream. Root runtime
acceptance reached the WebUI file transfer, where the regular-file Binder
transaction failed while the host remained alive. The follow-up flushes command
streams and serves WebUI assets through a pipe.

The branch adds a Settings export with the stock Shizuku v13.6.0 rish launcher
and DEX. Their SHA-256 values match the original release. The stock loader
end-to-end case is separate from the raw rish Binder tests.

The [command and WebUI fix run](https://github.com/stupidgiraffe/Kizuku/actions/runs/43074205462)
passed build and lint, the complete Android 17 shell/root matrix, and Android 16
root. Android 16 shell passed companion install/cancel/removal, app grants,
activation cancellation and TCP. It failed before entering the wireless pairing
code, during Android's network trust prompt. The pairing test now waits for the
enabled Settings option and handles that prompt only on its SystemUI screen.

The [next debug run](https://github.com/stupidgiraffe/Kizuku/actions/runs/43198811373)
passed pairing and reconnect on both APIs. Android 17's grant test checked the
confirmation before the target was visible. The first signed build also hit
missing Kotlin dependency metadata. The final candidate puts the targets higher
in the dialog, waits for them to appear, and refreshes signed build dependencies.

## Published Preview 2

[0.1.0 Preview 2](https://github.com/stupidgiraffe/Kizuku/releases/tag/v0.1.0-preview.2)
ships on-device notification pairing, saved-key Wireless ADB reconnect, classic
local TCP startup and installed-app permission switches.

- Source: `65d0b5180a5382357c3f8d447a7632dd6faa86f3`.
- [Signed acceptance and publication](https://github.com/stupidgiraffe/Kizuku/actions/runs/41845954990):
  build, acceptance and publication passed. The build ran 21 unit tests, lint,
  permanent-certificate checks and bundled companion/notice/native ABI checks.
- API 37 Google APIs x86_64 emulator: app grants/revocation, local-network denial,
  cancellation, custom TCP port 37055, notification code pairing, and reconnect
  with the persisted key. Full cross-UID Binder suites passed as shell and root.
- APK: `Kizuku-v0.1.0-preview.2.apk`, 16,352,194 bytes.
  SHA-256 `487c76dab988ce3f0cc5c3952b83207737a97849553befe7e158f1905772f11f`
  matches both the tested artifact and the GitHub release asset.
- Runtime fixes cover the classic ADB PTY hangup and the race between publishing
  the pairing reply action and making the controller available for pairing.
  No physical device was modified or tested.

## Previous published checkpoint

[0.1.0 Preview 1](https://github.com/stupidgiraffe/Kizuku/releases/tag/v0.1.0-preview.1)
is published with a permanent signing identity. It is a developer preview of the
core, not the full alpha described in the product brief.

- Source: `9e77971dfad82820cc5594ea82bd6892ba687d92`.
- [Signed build and runtime acceptance](https://github.com/stupidgiraffe/Kizuku/actions/runs/41323692790): all three jobs passed, including publication.
- APK: `Kizuku-v0.1.0-preview.1.apk`, 13,141,845 bytes.
- APK SHA-256: `5c397a641224ad3ef29ca966be360bf225f78ed82de2920dffc4c26e73e0e26f`.
- Published download independently fetched and matched against that SHA-256.
- Signing certificate, recovery procedure and permanent-key guard: SECURITY.md.

## What was proved

- Release compilation, 16 policy/identity unit tests, release lint and DEX shim guard.
- Actual release APKs are non-debuggable and use the permanent certificate.
- Embedded legacy companion exactly matches its separately signed build;
  LICENSE and NOTICE are bundled and byte-checked.
- API 37 Google APIs x86_64 emulator, Pixel 7 profile: complete signed suite as
  shell UID 2000 and root UID 0. Root host was launched through `adb root`;
  this does not prove a physical device's `su` prompt or OEM behavior.
- Native negotiation and denial, stock SDK automatic discovery and a real system
  Binder transaction, independent grants, revocation, stale approval rejection,
  permanent grants across host restart, same-process death detection, denial of
  shell grant-store writes and host termination after manager removal.
- Both role suites retained 12 distinct instrumentation records (some stages run
  repeatedly), logs and screenshots in artifact 13090088748. Core stopped and
  connected states visually inspected on that emulator viewport.
- No physical phone was installed or modified. No telemetry/cloud backend added.

## Measured fixes leading to release

| Candidate | Result and correction |
|---|---|
| fc637dc | Manager restart/grants/revocation/persistence passed after rooting the Binder token and death recipient. Corrected a malformed content-CLI extra in the test script. |
| ec43e8c | Release D8 found duplicate legacy classes. Moved unchanged legacy AIDL into the server adapter; native API no longer exports them. |
| d406c3f | Full signed shell suite passed. Root host restart caught a manager-provider availability race during configuration loading. Added bounded read retries with no empty-trust fallback. |
| 9e77971 | Signed build, complete shell/root suites and publication passed. |

Earlier emulator infrastructure and missing Refine integration failures are
preserved in git history. No unchanged failure was blindly rerun.

## Remaining acceptance and feature work

1. Physical Android 16/17 and OEM acceptance, including root-manager prompts,
   accessibility-assisted pairing, on-device install/update, and broader
   third-party Shizuku, Axeron and Dhizuku client testing.
2. Axeron PTY basics now pass emulator acceptance. Full native socket/file APIs,
   plugin installers, module background lifecycle and wider WebUI compatibility
   still require implementation and real-module tests.
3. The custom-path SU bridge is implemented and tested in shell/root modes;
   it does not provide universal root or claim success for unavailable operations.
   Dhizuku package-access delegation works in emulator policy tests; raw Binder
   forwarding, Dhizuku UserService, additional delegated scopes, and wider
   external-client compatibility remain incomplete.
4. Boot-time automation, native Tasker plugin integration, certificate-lineage
   rotation, physical biometric acceptance, and a full in-app updater
   download-to-install cycle against a newer signed APK remain open.


### 2027-01-01 — Preview 8 implementation and candidate checks
- Accessibility Guard retains the real foreground-service lifecycle with notification drawer visibility optional; user can pause in Labs or Android active-app controls. Notify-only pins report in Labs when notifications are blocked.
- Morphe Manager's supported web links use stock Shizuku Binder shell-command forwarding to the package manager, not newProcess. Allow only the two user-selected app-link commands on the actual package service, at the authenticated host UID and existing Shizuku capability. Validate and reconstruct the parcel; reject arbitrary shell commands, other service targets and cross-user/all-package syntax.
- Test additions cover the exact Morphe bulk and individual wire calls, denied grants, unrelated commands, app-link readback, and blocked notification-channel startup. The previous Preview 7 Android 37 runtime and both device-policy acceptance jobs passed; Android 36 runtime failed in the wireless pairing-dialog timeout, not an observed Guard failure.
- Owner's Pixel 9 Pro already showed all five Ground News domains selected; no device settings were changed. No production merge or release until owner tests.
