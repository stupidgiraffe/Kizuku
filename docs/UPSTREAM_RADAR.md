# Kizuku upstream radar

Last changed: 2027-01-02 02:28 UTC. Automated metadata check; **not** a source-code, security, or compatibility audit.

Source discovery is best-effort and not exhaustive. No upstream code, APKs, or dependencies are copied or upgraded.

## Recent signals

- **[devprateekagrawal/shizuku-next-enhanced](https://github.com/devprateekagrawal/shizuku-next-enhanced/releases/tag/v14.1.25-next-enhanced)** — Release v14.1.24-next-enhanced → v14.1.25-next-enhanced
  - The Start icon in the "Shizuku is stopped" banner is easy to see on its button, on every screen.
  - On a OnePlus 13R with Android 17: updating from 14.1.24, Home, and Hiding check reading an app.
  - On Android 17, apps can't see Developer options, USB debugging or Wireless debugging, so those always show as hidden.
- **[QFYNAwn/shizuku-extra](https://github.com/QFYNAwn/shizuku-extra/releases/tag/v1.1.0beta1.0)** — Release v1.0.9beta2.0 → v1.1.0beta1.0
  - Shizuku Extra v1.1.0beta1.0
  - Optional service watchdog in Settings - Startup: restarts a stopped or frozen Shizuku service using the last start method (root or wireless ADB), with a persistent notification, pe
  - User, ADB, ADB Root, and Root modes
- **[krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku/releases/tag/v3.0.0-main.2315)** — Release v3.0.0-main.2281 → v3.0.0-main.2315
  - OmniShizuku v3.0.0-main.2315
  - Changes Since:** `v3.0.0-dev.104` ([Full Diff](https://github.com/krishna3163/OmniShizuku/compare/v3.0.0-dev.104...975ef29715a7c2c2740c919bf76acb16d4516c3b))
  - 1 Universal Release APK (Recommended) `01-omnishizuku-v3.0.0-main.2315-universal-release.apk`
- **[thejaustin/ShizukuPlus](https://github.com/thejaustin/ShizukuPlus/releases/tag/13.7.0.r3822)** — Release 13.7.0.r3806 → 13.7.0.r3822
  - 🚀 **Most recent major release — [13.7.0.r3806](https://github.com/thejaustin/ShizukuPlus/releases/tag/13.7.0.r3806)**
  - Shorter What's New; Dhizuku apps that run their own code (experimental); One start card (experimental); Try it from What's New
  - [Full changelog](https://github.com/thejaustin/ShizukuPlus/blob/master/CHANGELOG.md)
- **[d4rken-org/porter](https://github.com/d4rken-org/porter)** — New HEAD Merge pull request #212 from d4rken-org/docs/common-setups
  - docs: add a common setups page for combining startup settings
  - feat(manager): turn USB debugging off on TCP and after a boot-start stop
  - fix(build): keep the FOSS release reproducible after F-Droid's build preparation (#211)
- **[rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next)** — New HEAD chore: bump version to 14.0.49 [skip ci]
  - Merge pull request #453 from ArneBouten/fix/wait-for-wifi
  - fix(start): keep the Wi-Fi wait and wake on any Wi-Fi
  - fix(start): own the Wi-Fi wait and recover from constraint stops
- **[cr1437/Shizako](https://github.com/cr1437/Shizako)** — New HEAD docs: 刷新徽章计数
  - fix: 修复全量审查发现的 36 个问题
  - fix: 修复 ServiceStartHelper 缺少 import 与 RemoteProcessBinder 非内部类引用错误
  - fix: 撤销 Shizuku 权限时清理该应用的用户服务

## Feature opportunities to evaluate

- **ADB activation and service recovery** — [d4rken-org/porter](https://github.com/d4rken-org/porter): docs: add a common setups page for combining startup settings
- **Device Owner / Dhizuku interoperability** — [thejaustin/ShizukuPlus](https://github.com/thejaustin/ShizukuPlus/releases/tag/13.7.0.r3822): 🚀 **Most recent major release — [13.7.0.r3806](https://github.com/thejaustin/ShizukuPlus/releases/tag/13.7.0.r3806)**
- **Device Owner / Dhizuku interoperability** — [rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next): Merge pull request #453 from ArneBouten/fix/wait-for-wifi
- **Capability security and grants** — [krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku/releases/tag/v3.0.0-main.2315): OmniShizuku v3.0.0-main.2315
- **Device Owner / Dhizuku interoperability** — [cr1437/Shizako](https://github.com/cr1437/Shizako): fix: 修复全量审查发现的 36 个问题
- **Android 16/17 and stock Shizuku compatibility** — [devprateekagrawal/shizuku-next-enhanced](https://github.com/devprateekagrawal/shizuku-next-enhanced/releases/tag/v14.1.25-next-enhanced): The Start icon in the "Shizuku is stopped" banner is easy to see on its button, on every screen.
- **ADB activation and service recovery** — [QFYNAwn/shizuku-extra](https://github.com/QFYNAwn/shizuku-extra/releases/tag/v1.1.0beta1.0): Shizuku Extra v1.1.0beta1.0

## Tracked projects

| Project | Role | Release | Last push | License |
|---|---|---|---|---|
| [AMINODa/aMiNo-App](https://github.com/AMINODa/aMiNo-App) | ADB workflows and client compatibility | v1.4.2 | 2026-11-10 | Apache-2.0 |
| [corvexis/Axora](https://github.com/corvexis/Axora) | Axeron family alternative | 26.10.21 | 2026-10-21 | Apache-2.0 |
| [cr1437/Shizako](https://github.com/cr1437/Shizako) | compatibility and manager UX | zako4.51元旦特供 | 2027-01-01 | Apache-2.0 |
| [d4rken-org/porter](https://github.com/d4rken-org/porter) | compatibility, companion, authorization | v0.8.2-rc0 | 2027-01-01 | Apache-2.0 |
| [fahrez182/AxManager](https://github.com/fahrez182/AxManager) | Axeron, plugins, WebUI and security | v3.0.0 | 2026-11-01 | Apache-2.0 |
| [HmnDev-Tech/shevery](https://github.com/HmnDev-Tech/shevery) | UX, permissions, Dhizuku, modules | 15.0.r1190 | 2026-12-30 | Apache-2.0 |
| [HSSkyBoy/Shizuku](https://github.com/HSSkyBoy/Shizuku) | device and wireless fixes | v13.6.2 | 2026-12-29 | Apache-2.0 |
| [iamr0s/Dhizuku](https://github.com/iamr0s/Dhizuku) | Device Owner protocol reference | v2.14.0 | 2026-12-28 | GPL-3.0 |
| [kerneldroid/Nightzuku](https://github.com/kerneldroid/Nightzuku) | Android platform fixes; paused project | v13.7.1-r68 | 2026-12-28 | Apache-2.0 |
| [krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku) | app management and utilities | v3.0.0-main.2315 | 2027-01-01 | GPL-3.0 |
| [qianyumeng0228/ShizukuX](https://github.com/qianyumeng0228/ShizukuX) | compatibility features | v13.7.0.k2019 | 2026-12-16 | Apache-2.0 |
| [revBlackCore/RevCoreManager](https://github.com/revBlackCore/RevCoreManager) | Axora-derived plugin runtime compatibility and UI reference | v26.10.21.r1 | 2026-11-17 | Apache-2.0 |
| [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku) | baseline protocol | v13.6.0 | 2025-06-18 | Apache-2.0 |
| [roro2239/Stellar](https://github.com/roro2239/Stellar) | boot recovery and script execution | v1.1(101000) | 2026-12-10 | MPL-2.0 |
| [rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next) | ADB and diagnostics | v14.0.48-next | 2027-01-02 | Apache-2.0 |
| [Sharif-bot-cmd/ShizuPosed](https://github.com/Sharif-bot-cmd/ShizuPosed) | optional Labs inspiration | 1.5.1 | 2026-11-22 | Apache-2.0 |
| [thedjchi/Shizuku](https://github.com/thedjchi/Shizuku) | legacy startup and automation | v13.7.0-thedjchi | 2026-07-15 | Apache-2.0 |
| [thejaustin/ShizukuPlus](https://github.com/thejaustin/ShizukuPlus) | extended compatibility and SU bridge | 13.7.0.r3822 | 2027-01-01 | Apache-2.0 |
| [xeonleonreal/Xhizuku](https://github.com/xeonleonreal/Xhizuku) | module lifecycle and diagnostics | v4.0.0 | 2026-11-21 | Apache-2.0 |
| [Youngupdatesource/fOxygen](https://github.com/Youngupdatesource/fOxygen) | AxManager-derived terminal PTY, axsh, WebUI, plugin lifecycle, low-power recovery and UI performance | v1.4 | 2026-11-30 | Apache-2.0 |
| [asrtroh-netizen/shizuku](https://github.com/asrtroh-netizen/shizuku) | discovered — review before adoption | V15.6.0 | 2026-12-23 | Apache-2.0 |
| [azg-dev/Shizuku-Next](https://github.com/azg-dev/Shizuku-Next) | discovered — review before adoption | — | 2026-12-14 | Apache-2.0 |
| [devprateekagrawal/shizuku-next-enhanced](https://github.com/devprateekagrawal/shizuku-next-enhanced) | discovered — review before adoption | v14.1.25-next-enhanced | 2027-01-01 | Apache-2.0 |
| [HyperCriSiS/Tsuyu-Check](https://github.com/HyperCriSiS/Tsuyu-Check) | discovered — review before adoption | v1.0.1 | 2026-12-29 | Apache-2.0 |
| [ilikemuseaidev/Mizi](https://github.com/ilikemuseaidev/Mizi) | discovered — review before adoption | v0.2-beta | 2026-12-30 | Apache-2.0 |
| [QFYNAwn/shizuku-extra](https://github.com/QFYNAwn/shizuku-extra) | discovered — review before adoption | v1.1.0beta1.0 | 2027-01-01 | Apache-2.0 |
| [XbibzOfficial777/Shizaki](https://github.com/XbibzOfficial777/Shizaki) | discovered — review before adoption | v14.0.47-shizaki.12 | 2026-12-26 | Apache-2.0 |
| [xilin883/shizuku-ultra](https://github.com/xilin883/shizuku-ultra) | discovered — review before adoption | v0.2.6.c2d9811 | 2026-12-21 | Apache-2.0 |

## Other reference sources

- https://shizustore.com/apps/xhizuku
- https://shizustore.com/apps/adb-captain
- https://shizustore.com/apps/shizuku-next
- https://f-droid.org/en/packages/adb.captain/
- https://shizukux.xyz/

## Decision rule

Treat a release note as a lead, not proof. Review actual diffs and licenses, assess Kizuku's gaps, then implement behind its existing single-host, caller-identity, capability-grant and compatibility contracts. Prioritize security/Android regressions, Shizuku compatibility, Axeron parity, and user-visible reliability before cosmetic changes.
