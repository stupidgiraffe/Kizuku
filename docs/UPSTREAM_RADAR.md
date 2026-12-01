# Kizuku upstream radar

Last changed: 2026-12-01 02:38 UTC. Automated metadata check; **not** a source-code, security, or compatibility audit.

Source discovery is best-effort and not exhaustive. No upstream code, APKs, or dependencies are copied or upgraded.

## Recent signals

- **[kerneldroid/Nightzuku](https://github.com/kerneldroid/Nightzuku/releases/tag/v13.7.1-r65)** — Release v13.7.1-r64 → v13.7.1-r65
  - This release introduces a major architectural cleanup, a new authenticated Automation & Intents control plane, ADB/boot reliability fixes, and `nightzuku-api` v13.2.2.
  - Removed ADB Modules** (embedded runtime, WebUI asset server, JS bridge, module catalog, installer, and updater).
  - Removed LPE Connectors** (`ShizukuConnectorProvider` and obsolete `test_activator.sh`).
- **[rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next/releases/tag/v14.0.42-next)** — Release v14.0.41-next → v14.0.42-next
  - Full Changelog**: https://github.com/rushiranpise/Shizuku-Next/compare/v14.0.41-next...v14.0.42-next
  - [Scan report](https://www.virustotal.com/gui/file/593eba6e17923d5e45ba8ce6badc972cfcb6706db60b05e3a29b2d4f9a182005)
- **[qianyumeng0228/ShizukuX](https://github.com/qianyumeng0228/ShizukuX/releases/tag/v13.7.0.k2019)** — Release v13.7.0.k2018 → v13.7.0.k2019
  - 版本亮点：液态玻璃界面收口 + 模块 WebUI 强制模式修复 + 商店镜像迁入 Cloudflare R2
  - 本版完成液态玻璃界面的最后一轮统一与外观项精简，修复模块 WebUI 在 SELinux Enforcing 设备上执行脚本报 `exit 127` 的问题，并把模块/应用商店镜像从腾讯云 COS 迁到 Cloudflare R2。商店同步现在会清理过期对象并逐个校验 catalog 下载地址；旧 COS 商店与更新包链路继续保留。
  - 商店镜像从腾讯云 COS 切换到 Cloudflare R2，`cdn.shizukux.xyz/store` 继续作为统一入口，客户端无需改地址
- **[d4rken-org/porter](https://github.com/d4rken-org/porter)** — New HEAD build: bump api from `2f28052` to `309e12a` (#189)
  - build: bump api from `2f28052` to `309e12a` (#189)
- **[Youngupdatesource/fOxygen](https://github.com/Youngupdatesource/fOxygen)** — New HEAD fix animation error, adjust search function in procces manager
  - Add Process Manager; fix QuickShell foreground commands being treated as background tasks
  - redesign task manager ui
  - fix animation error
- **[cr1437/Shizako](https://github.com/cr1437/Shizako)** — New HEAD docs: 刷新徽章计数
- **[krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku)** — New HEAD Merge pull request #98 from krishna3163/codex/labs-ui-batch-controls-ci
  - fix(#96): strip 'adb shell' prefix in on-device terminal and handle starter command when Shizuku is already running
  - ui(labs): use Material theme colors and add dismiss button on default installer banner
  - feat(ui): add an antigravity mode to the app shell
- **[thejaustin/ShizukuPlus](https://github.com/thejaustin/ShizukuPlus)** — New HEAD Update copyright notice in NOTICE file

## Feature opportunities to evaluate

- **ADB activation and service recovery** — [d4rken-org/porter](https://github.com/d4rken-org/porter): build: bump api from `2f28052` to `309e12a` (#189)
- **ADB activation and service recovery** — [thejaustin/ShizukuPlus](https://github.com/thejaustin/ShizukuPlus): Update copyright notice in NOTICE file
- **Capability security and grants** — [qianyumeng0228/ShizukuX](https://github.com/qianyumeng0228/ShizukuX/releases/tag/v13.7.0.k2019): 版本亮点：液态玻璃界面收口 + 模块 WebUI 强制模式修复 + 商店镜像迁入 Cloudflare R2
- **Review change against Kizuku feature gaps** — [rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next/releases/tag/v14.0.42-next): Full Changelog**: https://github.com/rushiranpise/Shizuku-Next/compare/v14.0.41-next...v14.0.42-next
- **Capability security and grants** — [kerneldroid/Nightzuku](https://github.com/kerneldroid/Nightzuku/releases/tag/v13.7.1-r65): This release introduces a major architectural cleanup, a new authenticated Automation & Intents control plane, ADB/boot reliability fixes, a
- **Capability security and grants** — [krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku): fix(#96): strip 'adb shell' prefix in on-device terminal and handle starter command when Shizuku is already running
- **Android 16/17 and stock Shizuku compatibility** — [cr1437/Shizako](https://github.com/cr1437/Shizako): docs: 刷新徽章计数
- **Axeron runtime, modules and WebUI** — [Youngupdatesource/fOxygen](https://github.com/Youngupdatesource/fOxygen): Add Process Manager; fix QuickShell foreground commands being treated as background tasks

## Tracked projects

| Project | Role | Release | Last push | License |
|---|---|---|---|---|
| [AMINODa/aMiNo-App](https://github.com/AMINODa/aMiNo-App) | ADB workflows and client compatibility | v1.4.2 | 2026-11-10 | Apache-2.0 |
| [corvexis/Axora](https://github.com/corvexis/Axora) | Axeron family alternative | 26.10.21 | 2026-10-21 | Apache-2.0 |
| [cr1437/Shizako](https://github.com/cr1437/Shizako) | compatibility and manager UX | zako4 | 2026-12-01 | Apache-2.0 |
| [d4rken-org/porter](https://github.com/d4rken-org/porter) | compatibility, companion, authorization | v0.8.2-rc0 | 2026-11-30 | Apache-2.0 |
| [fahrez182/AxManager](https://github.com/fahrez182/AxManager) | Axeron, plugins, WebUI and security | v3.0.0 | 2026-11-01 | Apache-2.0 |
| [HmnDev-Tech/shevery](https://github.com/HmnDev-Tech/shevery) | UX, permissions, Dhizuku, modules | 15.0.r1102 | 2026-11-30 | Apache-2.0 |
| [HSSkyBoy/Shizuku](https://github.com/HSSkyBoy/Shizuku) | device and wireless fixes | v13.6.2 | 2026-11-08 | Apache-2.0 |
| [iamr0s/Dhizuku](https://github.com/iamr0s/Dhizuku) | Device Owner protocol reference | v2.13.1 | 2026-11-28 | GPL-3.0 |
| [kerneldroid/Nightzuku](https://github.com/kerneldroid/Nightzuku) | Android platform fixes; paused project | v13.7.1-r65 | 2026-11-30 | Apache-2.0 |
| [krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku) | app management and utilities | latest | 2026-11-30 | Apache-2.0 |
| [qianyumeng0228/ShizukuX](https://github.com/qianyumeng0228/ShizukuX) | compatibility features | v13.7.0.k2019 | 2026-11-30 | Apache-2.0 |
| [revBlackCore/RevCoreManager](https://github.com/revBlackCore/RevCoreManager) | Axora-derived plugin runtime compatibility and UI reference | v26.10.21.r1 | 2026-11-17 | Apache-2.0 |
| [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku) | baseline protocol | v13.6.0 | 2025-06-18 | Apache-2.0 |
| [roro2239/Stellar](https://github.com/roro2239/Stellar) | boot recovery and script execution | v1.1(101000) | 2026-10-18 | MPL-2.0 |
| [rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next) | ADB and diagnostics | v14.0.42-next | 2026-11-30 | Apache-2.0 |
| [Sharif-bot-cmd/ShizuPosed](https://github.com/Sharif-bot-cmd/ShizuPosed) | optional Labs inspiration | 1.5.1 | 2026-11-22 | Apache-2.0 |
| [thedjchi/Shizuku](https://github.com/thedjchi/Shizuku) | legacy startup and automation | v13.7.0-thedjchi | 2026-07-15 | Apache-2.0 |
| [thejaustin/ShizukuPlus](https://github.com/thejaustin/ShizukuPlus) | extended compatibility and SU bridge | 13.7.0.r3460 | 2026-11-30 | Apache-2.0 |
| [xeonleonreal/Xhizuku](https://github.com/xeonleonreal/Xhizuku) | module lifecycle and diagnostics | v4.0.0 | 2026-11-21 | Apache-2.0 |
| [Youngupdatesource/fOxygen](https://github.com/Youngupdatesource/fOxygen) | AxManager-derived terminal PTY, axsh, WebUI, plugin lifecycle, low-power recovery and UI performance | v1.4 | 2026-11-30 | Apache-2.0 |
| [anxkhn/QuietBridge](https://github.com/anxkhn/QuietBridge) | discovered — review before adoption | v0.1.0 | 2026-11-26 | Apache-2.0 |
| [asrtroh-netizen/shizuku](https://github.com/asrtroh-netizen/shizuku) | discovered — review before adoption | V15.5.0 | 2026-09-06 | Apache-2.0 |
| [Batestinha/shizuku-thedjchi-daemonstatebroadcast](https://github.com/Batestinha/shizuku-thedjchi-daemonstatebroadcast) | discovered — review before adoption | v13.7.0.r1365-thedjchi | 2026-09-10 | Apache-2.0 |
| [bugragungoz/shizuqu](https://github.com/bugragungoz/shizuqu) | discovered — review before adoption | v13.7.0 | 2026-10-30 | Apache-2.0 |
| [ivankwanpn/slate-fork](https://github.com/ivankwanpn/slate-fork) | discovered — review before adoption | slate-v0.3.7 | 2026-11-12 | Apache-2.0 |
| [Kohlrabenschwarz/Shizuku](https://github.com/Kohlrabenschwarz/Shizuku) | discovered — review before adoption | v13.6.1 | 2026-09-19 | Apache-2.0 |
| [niait/Cinnazuku](https://github.com/niait/Cinnazuku) | discovered — review before adoption | Beta | 2026-09-05 | Apache-2.0 |
| [seandyadryan/GPS-changer-Shizuku-Pro](https://github.com/seandyadryan/GPS-changer-Shizuku-Pro) | discovered — review before adoption | v14.0.32.r1995-pro | 2026-11-05 | Apache-2.0 |
| [tanmaysoren/SU-Manager](https://github.com/tanmaysoren/SU-Manager) | discovered — review before adoption | v1.0 | 2026-10-31 | NOASSERTION |
| [Terminator7245/Kitsune-Shizuku](https://github.com/Terminator7245/Kitsune-Shizuku) | discovered — review before adoption | — | 2026-08-26 | UNKNOWN |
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
