# Kizuku upstream radar

Last changed: 2026-12-12 02:34 UTC. Automated metadata check; **not** a source-code, security, or compatibility audit.

Source discovery is best-effort and not exhaustive. No upstream code, APKs, or dependencies are copied or upgraded.

## Recent signals

- **[kasimeka/kirizuku](https://github.com/kasimeka/kirizuku/releases/tag/v1.11.1)** — Release v1.8.0 → v1.11.1
  - Hotfix on top of `v1.11.0` for `kish` on Android 14+:
  - `kish` now opts into `BroadcastOptions.setShareIdentityEnabled(true)` and `ActivityOptions.setShareIdentityEnabled(true)` on API 34+ so `BinderRequestReceiver` and `ShellRequestHan
  - Kept strict fail-closed sender-UID verification on Android 14+ (legacy anonymous `REQUEST_BINDER` callers without shared identity are rejected).
- **[cr1437/Shizako](https://github.com/cr1437/Shizako/releases/tag/zako4.03hp)** — Release zako4.02 → zako4.03hp
  - ﻿**这是一次 Dhizuku 集成热修复：现在可以直接接管设备上已经激活的兼容 Dhizuku Device Owner，并明确区分 Device Admin、Device Owner 与普通 Shizuku 兼容主服务。**
  - 当设备已有其它兼容 Dhizuku 的 Device Owner 时，激活页、Dhizuku 应用页和首次引导会提供“接管设备所有者”入口。旧应用授权并允许所有权变更后，Android 9 及以上可直接把设备所有权转移给 Shizako，无需 ADB 或恢复出厂设置。
  - 修复 F-Droid、README 和 App 内文案容易让人误以为普通设备管理员或 Dhizuku 模式可以启动 Shizuku 兼容主服务的问题。现在明确说明：主服务仍需要 Root、无线调试或电脑 ADB；Dhizuku 模式只向使用 Dhizuku API 的应用提供 Device Owner 特权。
- **[slipuzz/Kira](https://github.com/slipuzz/Kira)** — New tracked source
- **[d4rken-org/porter](https://github.com/d4rken-org/porter)** — New HEAD Merge pull request #206 from d4rken-org/docs/fix-tcp-dialog-titles
  - feat(manager): tell when a background start keeps ADB on wireless debugging for Shizuku
  - fix(manager): show the Shizuku notice once per boot, only when it can be seen, and clear it after a switch
  - fix(manager): keep a debug recording across reboots until it is stopped (#202)
- **[secretoplatatito-wq/Mozuku](https://github.com/secretoplatatito-wq/Mozuku)** — New HEAD chore: update dynamic README, SVG stats & latest APK release links
- **[krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku)** — New HEAD feat: Phase 4.3/4.4 - Adaptive navigation + Startup animation settings
  - ci: fix APK generation by adding shell/stub build dependencies
  - feat: Phase 4.3/4.4 - Adaptive navigation + Startup animation settings
- **[iamr0s/Dhizuku](https://github.com/iamr0s/Dhizuku)** — New HEAD Translated using Weblate (Spanish)

## Feature opportunities to evaluate

- **Capability security and grants** — [d4rken-org/porter](https://github.com/d4rken-org/porter): feat(manager): tell when a background start keeps ADB on wireless debugging for Shizuku
- **ADB activation and service recovery** — [krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku): ci: fix APK generation by adding shell/stub build dependencies
- **Device Owner / Dhizuku interoperability** — [cr1437/Shizako](https://github.com/cr1437/Shizako/releases/tag/zako4.03hp): ﻿**这是一次 Dhizuku 集成热修复：现在可以直接接管设备上已经激活的兼容 Dhizuku Device Owner，并明确区分 Device Admin、Device Owner 与普通 Shizuku 兼容主服务。**
- **Device Owner / Dhizuku interoperability** — [iamr0s/Dhizuku](https://github.com/iamr0s/Dhizuku): Translated using Weblate (Spanish)
- **Capability security and grants** — [kasimeka/kirizuku](https://github.com/kasimeka/kirizuku/releases/tag/v1.11.1): Hotfix on top of `v1.11.0` for `kish` on Android 14+:
- **Android 16/17 and stock Shizuku compatibility** — [secretoplatatito-wq/Mozuku](https://github.com/secretoplatatito-wq/Mozuku): chore: update dynamic README, SVG stats & latest APK release links

## Tracked projects

| Project | Role | Release | Last push | License |
|---|---|---|---|---|
| [AMINODa/aMiNo-App](https://github.com/AMINODa/aMiNo-App) | ADB workflows and client compatibility | v1.4.2 | 2026-11-10 | Apache-2.0 |
| [corvexis/Axora](https://github.com/corvexis/Axora) | Axeron family alternative | 26.10.21 | 2026-10-21 | Apache-2.0 |
| [cr1437/Shizako](https://github.com/cr1437/Shizako) | compatibility and manager UX | zako4.03hp | 2026-12-11 | Apache-2.0 |
| [d4rken-org/porter](https://github.com/d4rken-org/porter) | compatibility, companion, authorization | v0.8.2-rc0 | 2026-12-12 | Apache-2.0 |
| [fahrez182/AxManager](https://github.com/fahrez182/AxManager) | Axeron, plugins, WebUI and security | v3.0.0 | 2026-11-01 | Apache-2.0 |
| [HmnDev-Tech/shevery](https://github.com/HmnDev-Tech/shevery) | UX, permissions, Dhizuku, modules | 15.0.r1152 | 2026-12-10 | Apache-2.0 |
| [HSSkyBoy/Shizuku](https://github.com/HSSkyBoy/Shizuku) | device and wireless fixes | v13.6.2 | 2026-12-06 | Apache-2.0 |
| [iamr0s/Dhizuku](https://github.com/iamr0s/Dhizuku) | Device Owner protocol reference | v2.13.1 | 2026-12-11 | GPL-3.0 |
| [kerneldroid/Nightzuku](https://github.com/kerneldroid/Nightzuku) | Android platform fixes; paused project | v13.7.1-r67-hotfix | 2026-12-09 | Apache-2.0 |
| [krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku) | app management and utilities | v2.0.57 | 2026-12-11 | GPL-3.0 |
| [qianyumeng0228/ShizukuX](https://github.com/qianyumeng0228/ShizukuX) | compatibility features | v13.7.0.k2019 | 2026-11-30 | Apache-2.0 |
| [revBlackCore/RevCoreManager](https://github.com/revBlackCore/RevCoreManager) | Axora-derived plugin runtime compatibility and UI reference | v26.10.21.r1 | 2026-11-17 | Apache-2.0 |
| [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku) | baseline protocol | v13.6.0 | 2025-06-18 | Apache-2.0 |
| [roro2239/Stellar](https://github.com/roro2239/Stellar) | boot recovery and script execution | v1.1(101000) | 2026-12-10 | MPL-2.0 |
| [rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next) | ADB and diagnostics | v14.0.43-next | 2026-12-11 | Apache-2.0 |
| [Sharif-bot-cmd/ShizuPosed](https://github.com/Sharif-bot-cmd/ShizuPosed) | optional Labs inspiration | 1.5.1 | 2026-11-22 | Apache-2.0 |
| [thedjchi/Shizuku](https://github.com/thedjchi/Shizuku) | legacy startup and automation | v13.7.0-thedjchi | 2026-07-15 | Apache-2.0 |
| [thejaustin/ShizukuPlus](https://github.com/thejaustin/ShizukuPlus) | extended compatibility and SU bridge | 13.7.0.r3511 | 2026-12-11 | Apache-2.0 |
| [xeonleonreal/Xhizuku](https://github.com/xeonleonreal/Xhizuku) | module lifecycle and diagnostics | v4.0.0 | 2026-11-21 | Apache-2.0 |
| [Youngupdatesource/fOxygen](https://github.com/Youngupdatesource/fOxygen) | AxManager-derived terminal PTY, axsh, WebUI, plugin lifecycle, low-power recovery and UI performance | v1.4 | 2026-11-30 | Apache-2.0 |
| [567tyu/stellar-next](https://github.com/567tyu/stellar-next) | discovered — review before adoption | v2.1-next | 2026-12-04 | Apache-2.0 |
| [anxkhn/QuietBridge](https://github.com/anxkhn/QuietBridge) | discovered — review before adoption | v0.1.0 | 2026-11-26 | Apache-2.0 |
| [bugragungoz/shizuqu](https://github.com/bugragungoz/shizuqu) | discovered — review before adoption | v13.7.0 | 2026-10-30 | Apache-2.0 |
| [devprateekagrawal/shizuku-next-enhanced](https://github.com/devprateekagrawal/shizuku-next-enhanced) | discovered — review before adoption | v14.0.43-enhanced | 2026-12-12 | Apache-2.0 |
| [ivankwanpn/slate-fork](https://github.com/ivankwanpn/slate-fork) | discovered — review before adoption | slate-v0.3.7 | 2026-11-12 | Apache-2.0 |
| [kasimeka/kirizuku](https://github.com/kasimeka/kirizuku) | discovered — review before adoption | v1.11.1 | 2026-12-11 | GPL-3.0 |
| [seandyadryan/GPS-changer-Shizuku-Pro](https://github.com/seandyadryan/GPS-changer-Shizuku-Pro) | discovered — review before adoption | v14.0.32.r1995-pro | 2026-11-05 | Apache-2.0 |
| [secretoplatatito-wq/Mozuku](https://github.com/secretoplatatito-wq/Mozuku) | discovered — review before adoption | v1.0.10 | 2026-12-11 | NOASSERTION |
| [slipuzz/Kira](https://github.com/slipuzz/Kira) | discovered — review before adoption | kira-debug-9 | 2026-12-11 | UNKNOWN |
| [tanmaysoren/SU-Manager](https://github.com/tanmaysoren/SU-Manager) | discovered — review before adoption | v1.0 | 2026-10-31 | NOASSERTION |
| [yagribochek/shevery-info-via-prop](https://github.com/yagribochek/shevery-info-via-prop) | discovered — review before adoption | — | 2026-11-15 | MIT |

## Other reference sources

- https://shizustore.com/apps/xhizuku
- https://shizustore.com/apps/adb-captain
- https://shizustore.com/apps/shizuku-next
- https://f-droid.org/en/packages/adb.captain/
- https://shizukux.xyz/

## Decision rule

Treat a release note as a lead, not proof. Review actual diffs and licenses, assess Kizuku's gaps, then implement behind its existing single-host, caller-identity, capability-grant and compatibility contracts. Prioritize security/Android regressions, Shizuku compatibility, Axeron parity, and user-visible reliability before cosmetic changes.
