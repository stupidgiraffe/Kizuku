# Kizuku upstream radar

Last changed: 2026-12-10 02:36 UTC. Automated metadata check; **not** a source-code, security, or compatibility audit.

Source discovery is best-effort and not exhaustive. No upstream code, APKs, or dependencies are copied or upgraded.

## Recent signals

- **[kerneldroid/Nightzuku](https://github.com/kerneldroid/Nightzuku/releases/tag/v13.7.1-r67-hotfix)** — Release v13.7.1-r66-hotfix → v13.7.1-r67-hotfix
  - Bumped APK `versionCode` / `versionName` counter to `67` (`13.7.1.r67.*`), fixing the `r66` version metadata in the initial `v13.7.1-r67` build.
  - Hardened Android 17+ and multi-user (HSUM) compatibility, including fallback to the full admin user on headless systems when no main user is set, permission ownership checks, proxy
  - Hardened manager provider IPC, permission grant dispatch, foreground service fallback, async diagnostics, and shell spool ownership in the Rust starter.
- **[secretoplatatito-wq/Mozuku](https://github.com/secretoplatatito-wq/Mozuku/releases/tag/v1.0.10)** — Release v1.0.7 → v1.0.10
  - Signed non-debuggable Release APK targeting **Android 17** & **Honor MagicOS 11**
  - Built-in UID-2000 Core Engine with Android 17 & support
  - Persistent foreground pairing watcher () + filtered Error-Only log export
- **[HmnDev-Tech/shevery](https://github.com/HmnDev-Tech/shevery/releases/tag/15.0.r1151)** — Release 15.0.r1102 → 15.0.r1151
  - Fixed a root startup hang reported on ColorOS and KernelSU by writing the process ID and newline together ([#417](https://github.com/HmnDev-Tech/shevery/issues/417)).
  - Fixed custom launcher names in Stealth APKs ([#418](https://github.com/HmnDev-Tech/shevery/issues/418)) and corrected the themed launcher icon ([#413](https://github.com/HmnDev-Tec
  - Improved ADB discovery and boot recovery, and added support for Headless System User Mode (HSUM) ([#416](https://github.com/HmnDev-Tech/shevery/pull/416)).
- **[rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next)** — New HEAD chore(i18n): new translations from Crowdin
  - fix(manage): keep each bulk app op on its user
  - fix(apps): key app selection by uid
  - fix(apps): key grant filters by uid
- **[kasimeka/kirizuku](https://github.com/kasimeka/kirizuku)** — New HEAD refactor: kirizuku's Java rewritten in Kotlin
  - fix(adb): harden the ADB client and pairing
  - feat(kish): kish natives in Rust, and the shared log crate in kirizuku-api
  - feat(pairing): pairing in Rust over BoringSSL
- **[cr1437/Shizako](https://github.com/cr1437/Shizako)** — New HEAD docs: 刷新徽章计数
- **[Kohlrabenschwarz/Shizuku](https://github.com/Kohlrabenschwarz/Shizuku)** — No longer in the active discovery shortlist

## Feature opportunities to evaluate

- **Device Owner / Dhizuku interoperability** — [HmnDev-Tech/shevery](https://github.com/HmnDev-Tech/shevery/releases/tag/15.0.r1151): Fixed a root startup hang reported on ColorOS and KernelSU by writing the process ID and newline together ([#417](https://github.com/HmnDev-
- **Capability security and grants** — [rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next): fix(manage): keep each bulk app op on its user
- **Capability security and grants** — [kerneldroid/Nightzuku](https://github.com/kerneldroid/Nightzuku/releases/tag/v13.7.1-r67-hotfix): Bumped APK `versionCode` / `versionName` counter to `67` (`13.7.1.r67.*`), fixing the `r66` version metadata in the initial `v13.7.1-r67` bu
- **Device Owner / Dhizuku interoperability** — [cr1437/Shizako](https://github.com/cr1437/Shizako): docs: 刷新徽章计数
- **ADB activation and service recovery** — [kasimeka/kirizuku](https://github.com/kasimeka/kirizuku): fix(adb): harden the ADB client and pairing
- **Android 16/17 and stock Shizuku compatibility** — [secretoplatatito-wq/Mozuku](https://github.com/secretoplatatito-wq/Mozuku/releases/tag/v1.0.10): Signed non-debuggable Release APK targeting **Android 17** & **Honor MagicOS 11**

## Tracked projects

| Project | Role | Release | Last push | License |
|---|---|---|---|---|
| [AMINODa/aMiNo-App](https://github.com/AMINODa/aMiNo-App) | ADB workflows and client compatibility | v1.4.2 | 2026-11-10 | Apache-2.0 |
| [corvexis/Axora](https://github.com/corvexis/Axora) | Axeron family alternative | 26.10.21 | 2026-10-21 | Apache-2.0 |
| [cr1437/Shizako](https://github.com/cr1437/Shizako) | compatibility and manager UX | zako4.02 | 2026-12-09 | Apache-2.0 |
| [d4rken-org/porter](https://github.com/d4rken-org/porter) | compatibility, companion, authorization | v0.8.2-rc0 | 2026-12-07 | Apache-2.0 |
| [fahrez182/AxManager](https://github.com/fahrez182/AxManager) | Axeron, plugins, WebUI and security | v3.0.0 | 2026-11-01 | Apache-2.0 |
| [HmnDev-Tech/shevery](https://github.com/HmnDev-Tech/shevery) | UX, permissions, Dhizuku, modules | 15.0.r1151 | 2026-12-09 | Apache-2.0 |
| [HSSkyBoy/Shizuku](https://github.com/HSSkyBoy/Shizuku) | device and wireless fixes | v13.6.2 | 2026-12-06 | Apache-2.0 |
| [iamr0s/Dhizuku](https://github.com/iamr0s/Dhizuku) | Device Owner protocol reference | v2.13.1 | 2026-12-07 | GPL-3.0 |
| [kerneldroid/Nightzuku](https://github.com/kerneldroid/Nightzuku) | Android platform fixes; paused project | v13.7.1-r67-hotfix | 2026-12-09 | Apache-2.0 |
| [krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku) | app management and utilities | v2.0.46 | 2026-12-07 | GPL-3.0 |
| [qianyumeng0228/ShizukuX](https://github.com/qianyumeng0228/ShizukuX) | compatibility features | v13.7.0.k2019 | 2026-11-30 | Apache-2.0 |
| [revBlackCore/RevCoreManager](https://github.com/revBlackCore/RevCoreManager) | Axora-derived plugin runtime compatibility and UI reference | v26.10.21.r1 | 2026-11-17 | Apache-2.0 |
| [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku) | baseline protocol | v13.6.0 | 2025-06-18 | Apache-2.0 |
| [roro2239/Stellar](https://github.com/roro2239/Stellar) | boot recovery and script execution | v1.1(101000) | 2026-10-18 | MPL-2.0 |
| [rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next) | ADB and diagnostics | v14.0.43-next | 2026-12-09 | Apache-2.0 |
| [Sharif-bot-cmd/ShizuPosed](https://github.com/Sharif-bot-cmd/ShizuPosed) | optional Labs inspiration | 1.5.1 | 2026-11-22 | Apache-2.0 |
| [thedjchi/Shizuku](https://github.com/thedjchi/Shizuku) | legacy startup and automation | v13.7.0-thedjchi | 2026-07-15 | Apache-2.0 |
| [thejaustin/ShizukuPlus](https://github.com/thejaustin/ShizukuPlus) | extended compatibility and SU bridge | 13.7.0.r3511 | 2026-12-08 | Apache-2.0 |
| [xeonleonreal/Xhizuku](https://github.com/xeonleonreal/Xhizuku) | module lifecycle and diagnostics | v4.0.0 | 2026-11-21 | Apache-2.0 |
| [Youngupdatesource/fOxygen](https://github.com/Youngupdatesource/fOxygen) | AxManager-derived terminal PTY, axsh, WebUI, plugin lifecycle, low-power recovery and UI performance | v1.4 | 2026-11-30 | Apache-2.0 |
| [567tyu/stellar-next](https://github.com/567tyu/stellar-next) | discovered — review before adoption | v2.1-next | 2026-12-04 | Apache-2.0 |
| [anxkhn/QuietBridge](https://github.com/anxkhn/QuietBridge) | discovered — review before adoption | v0.1.0 | 2026-11-26 | Apache-2.0 |
| [bugragungoz/shizuqu](https://github.com/bugragungoz/shizuqu) | discovered — review before adoption | v13.7.0 | 2026-10-30 | Apache-2.0 |
| [devprateekagrawal/shizuku-next-enhanced](https://github.com/devprateekagrawal/shizuku-next-enhanced) | discovered — review before adoption | v14.0.43-enhanced | 2026-12-07 | Apache-2.0 |
| [ivankwanpn/slate-fork](https://github.com/ivankwanpn/slate-fork) | discovered — review before adoption | slate-v0.3.7 | 2026-11-12 | Apache-2.0 |
| [kasimeka/kirizuku](https://github.com/kasimeka/kirizuku) | discovered — review before adoption | v1.4.6 | 2026-12-10 | GPL-3.0 |
| [seandyadryan/GPS-changer-Shizuku-Pro](https://github.com/seandyadryan/GPS-changer-Shizuku-Pro) | discovered — review before adoption | v14.0.32.r1995-pro | 2026-11-05 | Apache-2.0 |
| [secretoplatatito-wq/Mozuku](https://github.com/secretoplatatito-wq/Mozuku) | discovered — review before adoption | v1.0.10 | 2026-12-10 | NOASSERTION |
| [tanmaysoren/SU-Manager](https://github.com/tanmaysoren/SU-Manager) | discovered — review before adoption | v1.0 | 2026-10-31 | NOASSERTION |
| [yagribochek/shevery-info-via-prop](https://github.com/yagribochek/shevery-info-via-prop) | discovered — review before adoption | — | 2026-11-15 | MIT |
| [Zoefiro/Shizuku-Stable-Debugg-Fix](https://github.com/Zoefiro/Shizuku-Stable-Debugg-Fix) | discovered — review before adoption | 13.7.0_DebuggFix | 2026-10-10 | Apache-2.0 |

## Other reference sources

- https://shizustore.com/apps/xhizuku
- https://shizustore.com/apps/adb-captain
- https://shizustore.com/apps/shizuku-next
- https://f-droid.org/en/packages/adb.captain/
- https://shizukux.xyz/

## Decision rule

Treat a release note as a lead, not proof. Review actual diffs and licenses, assess Kizuku's gaps, then implement behind its existing single-host, caller-identity, capability-grant and compatibility contracts. Prioritize security/Android regressions, Shizuku compatibility, Axeron parity, and user-visible reliability before cosmetic changes.
