# Kizuku upstream radar

Last changed: 2026-12-24 02:28 UTC. Automated metadata check; **not** a source-code, security, or compatibility audit.

Source discovery is best-effort and not exhaustive. No upstream code, APKs, or dependencies are copied or upgraded.

## Recent signals

- **[kerneldroid/Nightzuku](https://github.com/kerneldroid/Nightzuku/releases/tag/v13.7.1-r68)** — Release v13.7.1-r67-hotfix → v13.7.1-r68
  - Opt-in Offline restart and Standby modes (Restart only, 15 minutes, 1 hour, 6 hours, or until session ends) for restarting or pausing an active ADB session without Wi-Fi while the 
  - Streamlined Android TV and Wear OS interfaces with shared Settings controls (`Security & Access`, `ADB options`, `Appearance and language`) and improved D-pad and swipe navigation.
  - Kept the `app_process` command line compact in the server, starter, and Rust supervisor to avoid One UI startup failures (`Genymobile/scrcpy#7169`).
- **[devprateekagrawal/shizuku-next-enhanced](https://github.com/devprateekagrawal/shizuku-next-enhanced/releases/tag/v14.1.21-next-enhanced)** — Release v14.0.43-next-enhanced → v14.1.21-next-enhanced
  - Adds the newer Shizuku-Next features, each tested on a phone one at a time. Hiding and Restart work as in 14.1.4.
  - Permission history
  - Not included yet: persistent ADB port, work profile support, start without Wi-Fi.
- **[krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku/releases/tag/v3.0.0-main.1714)** — Release v3.0.0-main.1658 → v3.0.0-main.1714
  - OmniShizuku v3.0.0-main.1714
  - Changes Since:** `v3.0.0-dev.38` ([Full Diff](https://github.com/krishna3163/OmniShizuku/compare/v3.0.0-dev.38...7fe6604ea252d7fb8aa2c8b3bf2dd7b4a596a689))
  - 1 Universal Release APK (Recommended) `01-omnishizuku-v3.0.0-main.1714-universal-release.apk`
- **[asrtroh-netizen/shizuku](https://github.com/asrtroh-netizen/shizuku)** — New tracked source
- **[udmodz0/adb-cloner](https://github.com/udmodz0/adb-cloner)** — New tracked source
- **[rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next)** — New HEAD fix(tiles): show private dns and network mode tiles in the picker
  - fix(tiles): separate the hide private dns tile from private dns
  - fix(tiles): show private dns and network mode tiles in the picker
- **[cr1437/Shizako](https://github.com/cr1437/Shizako)** — New HEAD docs: 刷新徽章计数

## Feature opportunities to evaluate

- **Android 16/17 and stock Shizuku compatibility** — [rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next): fix(tiles): separate the hide private dns tile from private dns
- **Capability security and grants** — [kerneldroid/Nightzuku](https://github.com/kerneldroid/Nightzuku/releases/tag/v13.7.1-r68): Opt-in Offline restart and Standby modes (Restart only, 15 minutes, 1 hour, 6 hours, or until session ends) for restarting or pausing an act
- **Capability security and grants** — [krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku/releases/tag/v3.0.0-main.1714): OmniShizuku v3.0.0-main.1714
- **Device Owner / Dhizuku interoperability** — [cr1437/Shizako](https://github.com/cr1437/Shizako): docs: 刷新徽章计数
- **Capability security and grants** — [devprateekagrawal/shizuku-next-enhanced](https://github.com/devprateekagrawal/shizuku-next-enhanced/releases/tag/v14.1.21-next-enhanced): Adds the newer Shizuku-Next features, each tested on a phone one at a time. Hiding and Restart work as in 14.1.4.

## Tracked projects

| Project | Role | Release | Last push | License |
|---|---|---|---|---|
| [AMINODa/aMiNo-App](https://github.com/AMINODa/aMiNo-App) | ADB workflows and client compatibility | v1.4.2 | 2026-11-10 | Apache-2.0 |
| [corvexis/Axora](https://github.com/corvexis/Axora) | Axeron family alternative | 26.10.21 | 2026-10-21 | Apache-2.0 |
| [cr1437/Shizako](https://github.com/cr1437/Shizako) | compatibility and manager UX | zako4.20 | 2026-12-23 | Apache-2.0 |
| [d4rken-org/porter](https://github.com/d4rken-org/porter) | compatibility, companion, authorization | v0.8.2-rc0 | 2026-12-20 | Apache-2.0 |
| [fahrez182/AxManager](https://github.com/fahrez182/AxManager) | Axeron, plugins, WebUI and security | v3.0.0 | 2026-11-01 | Apache-2.0 |
| [HmnDev-Tech/shevery](https://github.com/HmnDev-Tech/shevery) | UX, permissions, Dhizuku, modules | 15.0.r1190 | 2026-12-23 | Apache-2.0 |
| [HSSkyBoy/Shizuku](https://github.com/HSSkyBoy/Shizuku) | device and wireless fixes | v13.6.2 | 2026-12-06 | Apache-2.0 |
| [iamr0s/Dhizuku](https://github.com/iamr0s/Dhizuku) | Device Owner protocol reference | v2.13.1 | 2026-12-22 | GPL-3.0 |
| [kerneldroid/Nightzuku](https://github.com/kerneldroid/Nightzuku) | Android platform fixes; paused project | v13.7.1-r68 | 2026-12-23 | Apache-2.0 |
| [krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku) | app management and utilities | v3.0.0-main.1714 | 2026-12-23 | GPL-3.0 |
| [qianyumeng0228/ShizukuX](https://github.com/qianyumeng0228/ShizukuX) | compatibility features | v13.7.0.k2019 | 2026-12-16 | Apache-2.0 |
| [revBlackCore/RevCoreManager](https://github.com/revBlackCore/RevCoreManager) | Axora-derived plugin runtime compatibility and UI reference | v26.10.21.r1 | 2026-11-17 | Apache-2.0 |
| [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku) | baseline protocol | v13.6.0 | 2025-06-18 | Apache-2.0 |
| [roro2239/Stellar](https://github.com/roro2239/Stellar) | boot recovery and script execution | v1.1(101000) | 2026-12-10 | MPL-2.0 |
| [rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next) | ADB and diagnostics | v14.0.47-next | 2026-12-23 | Apache-2.0 |
| [Sharif-bot-cmd/ShizuPosed](https://github.com/Sharif-bot-cmd/ShizuPosed) | optional Labs inspiration | 1.5.1 | 2026-11-22 | Apache-2.0 |
| [thedjchi/Shizuku](https://github.com/thedjchi/Shizuku) | legacy startup and automation | v13.7.0-thedjchi | 2026-07-15 | Apache-2.0 |
| [thejaustin/ShizukuPlus](https://github.com/thejaustin/ShizukuPlus) | extended compatibility and SU bridge | 13.7.0.r3511 | 2026-12-23 | Apache-2.0 |
| [xeonleonreal/Xhizuku](https://github.com/xeonleonreal/Xhizuku) | module lifecycle and diagnostics | v4.0.0 | 2026-11-21 | Apache-2.0 |
| [Youngupdatesource/fOxygen](https://github.com/Youngupdatesource/fOxygen) | AxManager-derived terminal PTY, axsh, WebUI, plugin lifecycle, low-power recovery and UI performance | v1.4 | 2026-11-30 | Apache-2.0 |
| [567tyu/stellar-next](https://github.com/567tyu/stellar-next) | discovered — review before adoption | v2.1-next | 2026-12-04 | Apache-2.0 |
| [anxkhn/QuietBridge](https://github.com/anxkhn/QuietBridge) | discovered — review before adoption | v0.1.0 | 2026-11-26 | Apache-2.0 |
| [asrtroh-netizen/shizuku](https://github.com/asrtroh-netizen/shizuku) | discovered — review before adoption | V15.6.0 | 2026-12-23 | Apache-2.0 |
| [azg-dev/Shizuku-Next](https://github.com/azg-dev/Shizuku-Next) | discovered — review before adoption | — | 2026-12-14 | Apache-2.0 |
| [devprateekagrawal/shizuku-next-enhanced](https://github.com/devprateekagrawal/shizuku-next-enhanced) | discovered — review before adoption | v14.1.21-next-enhanced | 2026-12-23 | Apache-2.0 |
| [ivankwanpn/slate-fork](https://github.com/ivankwanpn/slate-fork) | discovered — review before adoption | slate-v0.3.7 | 2026-11-12 | Apache-2.0 |
| [udmodz0/adb-cloner](https://github.com/udmodz0/adb-cloner) | discovered — review before adoption | v2.0.0 | 2026-12-23 | UNKNOWN |
| [XbibzOfficial777/Shizaki](https://github.com/XbibzOfficial777/Shizaki) | discovered — review before adoption | v14.0.47-shizaki.12 | 2026-12-21 | Apache-2.0 |
| [xilin883/shizuku-ultra](https://github.com/xilin883/shizuku-ultra) | discovered — review before adoption | v0.2.6.c2d9811 | 2026-12-21 | Apache-2.0 |
| [yagribochek/shevery-info-via-prop](https://github.com/yagribochek/shevery-info-via-prop) | discovered — review before adoption | — | 2026-11-15 | MIT |

## Other reference sources

- https://shizustore.com/apps/xhizuku
- https://shizustore.com/apps/adb-captain
- https://shizustore.com/apps/shizuku-next
- https://f-droid.org/en/packages/adb.captain/
- https://shizukux.xyz/

## Decision rule

Treat a release note as a lead, not proof. Review actual diffs and licenses, assess Kizuku's gaps, then implement behind its existing single-host, caller-identity, capability-grant and compatibility contracts. Prioritize security/Android regressions, Shizuku compatibility, Axeron parity, and user-visible reliability before cosmetic changes.
