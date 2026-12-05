# Kizuku upstream radar

Last changed: 2026-12-05 02:29 UTC. Automated metadata check; **not** a source-code, security, or compatibility audit.

Source discovery is best-effort and not exhaustive. No upstream code, APKs, or dependencies are copied or upgraded.

## Recent signals

- **[cr1437/Shizako](https://github.com/cr1437/Shizako/releases/tag/zako4.01)** — Release zako4 → zako4.01
  - 这一版补齐 Dhizuku 与设备管理器的完整生命周期，修复 root 服务重启后的授权恢复，并改善玻璃材质授权弹窗的可读性。**
  - 普通「设备管理员」状态现在会被单独识别：激活页与 Dhizuku 应用页都会提供关闭入口，确认后无需 ADB 即可撤销；Device Owner 仍使用独立的「取消设备所有者」流程。
  - 修复设备尚未解锁时 Dhizuku Provider 访问凭据加密存储导致的进程崩溃，root 开机自启不再受影响；Dhizuku 特权会在解锁后恢复可用。
- **[thejaustin/ShizukuPlus](https://github.com/thejaustin/ShizukuPlus/releases/tag/13.7.0.r3470)** — Release 13.7.0.r3460 → 13.7.0.r3470
  - 🛠 Fixes & Improvements
  - Restart after an update now restarts** — the "running service is on the old version" prompt's Restart button stops the old service and starts one on the new build, once, with your 
  - Android 17: apps in a work profile or second user get Shizuku+ again after a restart (#728)** — On Android 17 the system only offers the one-argument user list, so Shizuku+ saw use
- **[567tyu/stellar-next](https://github.com/567tyu/stellar-next)** — New tracked source
- **[kasimeka/kirizuku-api](https://github.com/kasimeka/kirizuku-api)** — New tracked source
- **[rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next)** — New HEAD fix(pairing): stop hiding pairing after a pairing with no port
  - fix: open pairing when a fresh install finds no adb port
  - fix: stop asking to pair again after pairing succeeds
  - fix(pairing): stop hiding pairing after a pairing with no port
- **[krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku)** — New HEAD Let users add their own services to the Labs list
  - Fix release.yml auto-tag on main push and remove duplicate tab_dolphy
  - Fix Icons.Filled.RocketLaunch in ShizukuApp.kt
  - Merge pull request #110 from krishna3163/codex/labs-ui-batch-controls-ci
- **[niait/Cinnazuku](https://github.com/niait/Cinnazuku)** — No longer in the active discovery shortlist
- **[567tyu/stellar](https://github.com/567tyu/stellar)** — No longer in the active discovery shortlist

## Feature opportunities to evaluate

- **Capability security and grants** — [thejaustin/ShizukuPlus](https://github.com/thejaustin/ShizukuPlus/releases/tag/13.7.0.r3470): 🛠 Fixes & Improvements
- **ADB activation and service recovery** — [rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next): fix: open pairing when a fresh install finds no adb port
- **Axeron runtime, modules and WebUI** — [krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku): Fix release.yml auto-tag on main push and remove duplicate tab_dolphy
- **Device Owner / Dhizuku interoperability** — [cr1437/Shizako](https://github.com/cr1437/Shizako/releases/tag/zako4.01): 这一版补齐 Dhizuku 与设备管理器的完整生命周期，修复 root 服务重启后的授权恢复，并改善玻璃材质授权弹窗的可读性。**

## Tracked projects

| Project | Role | Release | Last push | License |
|---|---|---|---|---|
| [AMINODa/aMiNo-App](https://github.com/AMINODa/aMiNo-App) | ADB workflows and client compatibility | v1.4.2 | 2026-11-10 | Apache-2.0 |
| [corvexis/Axora](https://github.com/corvexis/Axora) | Axeron family alternative | 26.10.21 | 2026-10-21 | Apache-2.0 |
| [cr1437/Shizako](https://github.com/cr1437/Shizako) | compatibility and manager UX | zako4.01 | 2026-12-05 | Apache-2.0 |
| [d4rken-org/porter](https://github.com/d4rken-org/porter) | compatibility, companion, authorization | v0.8.2-rc0 | 2026-12-04 | Apache-2.0 |
| [fahrez182/AxManager](https://github.com/fahrez182/AxManager) | Axeron, plugins, WebUI and security | v3.0.0 | 2026-11-01 | Apache-2.0 |
| [HmnDev-Tech/shevery](https://github.com/HmnDev-Tech/shevery) | UX, permissions, Dhizuku, modules | 15.0.r1102 | 2026-12-04 | Apache-2.0 |
| [HSSkyBoy/Shizuku](https://github.com/HSSkyBoy/Shizuku) | device and wireless fixes | v13.6.2 | 2026-11-08 | Apache-2.0 |
| [iamr0s/Dhizuku](https://github.com/iamr0s/Dhizuku) | Device Owner protocol reference | v2.13.1 | 2026-12-01 | GPL-3.0 |
| [kerneldroid/Nightzuku](https://github.com/kerneldroid/Nightzuku) | Android platform fixes; paused project | v13.7.1-r65 | 2026-12-05 | Apache-2.0 |
| [krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku) | app management and utilities | latest | 2026-12-04 | NOASSERTION |
| [qianyumeng0228/ShizukuX](https://github.com/qianyumeng0228/ShizukuX) | compatibility features | v13.7.0.k2019 | 2026-11-30 | Apache-2.0 |
| [revBlackCore/RevCoreManager](https://github.com/revBlackCore/RevCoreManager) | Axora-derived plugin runtime compatibility and UI reference | v26.10.21.r1 | 2026-11-17 | Apache-2.0 |
| [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku) | baseline protocol | v13.6.0 | 2025-06-18 | Apache-2.0 |
| [roro2239/Stellar](https://github.com/roro2239/Stellar) | boot recovery and script execution | v1.1(101000) | 2026-10-18 | MPL-2.0 |
| [rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next) | ADB and diagnostics | v14.0.42-next | 2026-12-04 | Apache-2.0 |
| [Sharif-bot-cmd/ShizuPosed](https://github.com/Sharif-bot-cmd/ShizuPosed) | optional Labs inspiration | 1.5.1 | 2026-11-22 | Apache-2.0 |
| [thedjchi/Shizuku](https://github.com/thedjchi/Shizuku) | legacy startup and automation | v13.7.0-thedjchi | 2026-07-15 | Apache-2.0 |
| [thejaustin/ShizukuPlus](https://github.com/thejaustin/ShizukuPlus) | extended compatibility and SU bridge | 13.7.0.r3470 | 2026-12-05 | Apache-2.0 |
| [xeonleonreal/Xhizuku](https://github.com/xeonleonreal/Xhizuku) | module lifecycle and diagnostics | v4.0.0 | 2026-11-21 | Apache-2.0 |
| [Youngupdatesource/fOxygen](https://github.com/Youngupdatesource/fOxygen) | AxManager-derived terminal PTY, axsh, WebUI, plugin lifecycle, low-power recovery and UI performance | v1.4 | 2026-11-30 | Apache-2.0 |
| [567tyu/stellar-next](https://github.com/567tyu/stellar-next) | discovered — review before adoption | v2.1-next | 2026-12-04 | Apache-2.0 |
| [anxkhn/QuietBridge](https://github.com/anxkhn/QuietBridge) | discovered — review before adoption | v0.1.0 | 2026-11-26 | Apache-2.0 |
| [asrtroh-netizen/shizuku](https://github.com/asrtroh-netizen/shizuku) | discovered — review before adoption | V15.5.0 | 2026-09-06 | Apache-2.0 |
| [Batestinha/shizuku-thedjchi-daemonstatebroadcast](https://github.com/Batestinha/shizuku-thedjchi-daemonstatebroadcast) | discovered — review before adoption | v13.7.0.r1365-thedjchi | 2026-09-10 | Apache-2.0 |
| [bugragungoz/shizuqu](https://github.com/bugragungoz/shizuqu) | discovered — review before adoption | v13.7.0 | 2026-10-30 | Apache-2.0 |
| [ivankwanpn/slate-fork](https://github.com/ivankwanpn/slate-fork) | discovered — review before adoption | slate-v0.3.7 | 2026-11-12 | Apache-2.0 |
| [kasimeka/kirizuku-api](https://github.com/kasimeka/kirizuku-api) | discovered — review before adoption | — | 2026-12-04 | GPL-3.0 |
| [Kohlrabenschwarz/Shizuku](https://github.com/Kohlrabenschwarz/Shizuku) | discovered — review before adoption | v13.6.1 | 2026-09-19 | Apache-2.0 |
| [retrom-project/cmvs-rs](https://github.com/retrom-project/cmvs-rs) | discovered — review before adoption | retrom-core-gdae2df5a4538-r1 | 2026-12-03 | Apache-2.0 |
| [seandyadryan/GPS-changer-Shizuku-Pro](https://github.com/seandyadryan/GPS-changer-Shizuku-Pro) | discovered — review before adoption | v14.0.32.r1995-pro | 2026-11-05 | Apache-2.0 |
| [tanmaysoren/SU-Manager](https://github.com/tanmaysoren/SU-Manager) | discovered — review before adoption | v1.0 | 2026-10-31 | NOASSERTION |
| [yagribochek/shevery-info-via-prop](https://github.com/yagribochek/shevery-info-via-prop) | discovered — review before adoption | — | 2026-11-15 | MIT |
| [zirvepaul/AX-Manager-Forked-Shizuku-Auto-Starter](https://github.com/zirvepaul/AX-Manager-Forked-Shizuku-Auto-Starter) | discovered — review before adoption | v1.0.0 | 2026-09-08 | UNKNOWN |
| [Zoefiro/Shizuku-Stable-Debugg-Fix](https://github.com/Zoefiro/Shizuku-Stable-Debugg-Fix) | discovered — review before adoption | 13.7.0_DebuggFix | 2026-10-10 | Apache-2.0 |

## Other reference sources

- https://shizustore.com/apps/xhizuku
- https://shizustore.com/apps/adb-captain
- https://shizustore.com/apps/shizuku-next
- https://f-droid.org/en/packages/adb.captain/
- https://shizukux.xyz/

## Decision rule

Treat a release note as a lead, not proof. Review actual diffs and licenses, assess Kizuku's gaps, then implement behind its existing single-host, caller-identity, capability-grant and compatibility contracts. Prioritize security/Android regressions, Shizuku compatibility, Axeron parity, and user-visible reliability before cosmetic changes.
