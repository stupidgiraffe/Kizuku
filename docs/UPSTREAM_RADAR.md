# Kizuku upstream radar

Last changed: 2026-12-20 02:27 UTC. Automated metadata check; **not** a source-code, security, or compatibility audit.

Source discovery is best-effort and not exhaustive. No upstream code, APKs, or dependencies are copied or upgraded.

## Recent signals

- **[rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next/releases/tag/v14.0.47-next)** — Release v14.0.46-next → v14.0.47-next
  - server:** skip non-running apps when sending binders
  - adb:** keep wireless debugging on after a TCP start
  - settings:** hide persistent ADB port without privileged access
- **[cr1437/Shizako](https://github.com/cr1437/Shizako/releases/tag/zako4.20)** — Release zako4.03hp → zako4.20
  - 这一版集中修复存储代理、XAPK 安装、应用列表查询与 Dhizuku 授权等安全边界，并兼容 Android 16 的启动方身份变化。**
  - Dhizuku 授权弹窗现会核对系统记录的真实启动方 UID，并拒绝在锁屏未解锁状态下处理授权请求；Android 16 上对未共享启动方身份的旧版客户端保留仅弹窗确认的兼容路径，不再静默回传既有授权状态或自动放行。
  - 旧版 Tasker/MacroDroid 广播现仅允许 adb shell 或 root 发送，普通第三方应用直接发送会被系统拒绝，需改由 root/shell 环境调用；`DOWNLOAD_UPDATE` 更新下载只接受 HTTPS 地址，F-Droid 版禁用该入口。
- **[krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku/releases/tag/v3.0.0-main.1291)** — Release v3.0.0-main.1191 → v3.0.0-main.1291
  - OmniShizuku v3.0.0-main.1291
  - Changes Since:** `v3.0.0-main.1261` ([Full Diff](https://github.com/krishna3163/OmniShizuku/compare/v3.0.0-main.1261...3b96d7cc8b8f850a8c3a184e2d2a55708bb05ce7))
  - 1 Universal Release APK (Recommended) `01-omnishizuku-v3.0.0-main.1291-universal-release.apk`
- **[HmnDev-Tech/shevery](https://github.com/HmnDev-Tech/shevery/releases/tag/15.0.r1168)** — Release 15.0.r1152 → 15.0.r1168
  - fix(adb): don't enable Wireless debugging for TV boot start over TCP by @vivekiist in https://github.com/HmnDev-Tech/shevery/pull/430
  - fix(modules): make bundled files readable in ADB mode by @zgat in https://github.com/HmnDev-Tech/shevery/pull/432
- **[XbibzOfficial777/Shizaki](https://github.com/XbibzOfficial777/Shizaki)** — New tracked source
- **[d4rken-org/porter](https://github.com/d4rken-org/porter)** — New HEAD feat(manager): compact settings with switches beside their names (#216)
- **[xilin883/shizuku-ultra](https://github.com/xilin883/shizuku-ultra)** — New HEAD Merge pull request #1 from xilin883/cursor/update-readme-logo-97a0
  - Update README for Shizuku Ultra and add logo
- **[secretoplatatito-wq/Mozuku](https://github.com/secretoplatatito-wq/Mozuku)** — No longer in the active discovery shortlist

## Feature opportunities to evaluate

- **ADB activation and service recovery** — [d4rken-org/porter](https://github.com/d4rken-org/porter): feat(manager): compact settings with switches beside their names (#216)
- **Capability security and grants** — [HmnDev-Tech/shevery](https://github.com/HmnDev-Tech/shevery/releases/tag/15.0.r1168): fix(adb): don't enable Wireless debugging for TV boot start over TCP by @vivekiist in https://github.com/HmnDev-Tech/shevery/pull/430
- **Axeron runtime, modules and WebUI** — [rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next/releases/tag/v14.0.47-next): server:** skip non-running apps when sending binders
- **Capability security and grants** — [krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku/releases/tag/v3.0.0-main.1291): OmniShizuku v3.0.0-main.1291
- **Device Owner / Dhizuku interoperability** — [cr1437/Shizako](https://github.com/cr1437/Shizako/releases/tag/zako4.20): 这一版集中修复存储代理、XAPK 安装、应用列表查询与 Dhizuku 授权等安全边界，并兼容 Android 16 的启动方身份变化。**
- **Axeron runtime, modules and WebUI** — [xilin883/shizuku-ultra](https://github.com/xilin883/shizuku-ultra): Update README for Shizuku Ultra and add logo

## Tracked projects

| Project | Role | Release | Last push | License |
|---|---|---|---|---|
| [AMINODa/aMiNo-App](https://github.com/AMINODa/aMiNo-App) | ADB workflows and client compatibility | v1.4.2 | 2026-11-10 | Apache-2.0 |
| [corvexis/Axora](https://github.com/corvexis/Axora) | Axeron family alternative | 26.10.21 | 2026-10-21 | Apache-2.0 |
| [cr1437/Shizako](https://github.com/cr1437/Shizako) | compatibility and manager UX | zako4.20 | 2026-12-20 | Apache-2.0 |
| [d4rken-org/porter](https://github.com/d4rken-org/porter) | compatibility, companion, authorization | v0.8.2-rc0 | 2026-12-19 | Apache-2.0 |
| [fahrez182/AxManager](https://github.com/fahrez182/AxManager) | Axeron, plugins, WebUI and security | v3.0.0 | 2026-11-01 | Apache-2.0 |
| [HmnDev-Tech/shevery](https://github.com/HmnDev-Tech/shevery) | UX, permissions, Dhizuku, modules | 15.0.r1168 | 2026-12-19 | Apache-2.0 |
| [HSSkyBoy/Shizuku](https://github.com/HSSkyBoy/Shizuku) | device and wireless fixes | v13.6.2 | 2026-12-06 | Apache-2.0 |
| [iamr0s/Dhizuku](https://github.com/iamr0s/Dhizuku) | Device Owner protocol reference | v2.13.1 | 2026-12-16 | GPL-3.0 |
| [kerneldroid/Nightzuku](https://github.com/kerneldroid/Nightzuku) | Android platform fixes; paused project | v13.7.1-r67-hotfix | 2026-12-18 | Apache-2.0 |
| [krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku) | app management and utilities | v3.0.0-main.1291 | 2026-12-19 | GPL-3.0 |
| [qianyumeng0228/ShizukuX](https://github.com/qianyumeng0228/ShizukuX) | compatibility features | v13.7.0.k2019 | 2026-12-16 | Apache-2.0 |
| [revBlackCore/RevCoreManager](https://github.com/revBlackCore/RevCoreManager) | Axora-derived plugin runtime compatibility and UI reference | v26.10.21.r1 | 2026-11-17 | Apache-2.0 |
| [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku) | baseline protocol | v13.6.0 | 2025-06-18 | Apache-2.0 |
| [roro2239/Stellar](https://github.com/roro2239/Stellar) | boot recovery and script execution | v1.1(101000) | 2026-12-10 | MPL-2.0 |
| [rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next) | ADB and diagnostics | v14.0.47-next | 2026-12-19 | Apache-2.0 |
| [Sharif-bot-cmd/ShizuPosed](https://github.com/Sharif-bot-cmd/ShizuPosed) | optional Labs inspiration | 1.5.1 | 2026-11-22 | Apache-2.0 |
| [thedjchi/Shizuku](https://github.com/thedjchi/Shizuku) | legacy startup and automation | v13.7.0-thedjchi | 2026-07-15 | Apache-2.0 |
| [thejaustin/ShizukuPlus](https://github.com/thejaustin/ShizukuPlus) | extended compatibility and SU bridge | 13.7.0.r3511 | 2026-12-15 | Apache-2.0 |
| [xeonleonreal/Xhizuku](https://github.com/xeonleonreal/Xhizuku) | module lifecycle and diagnostics | v4.0.0 | 2026-11-21 | Apache-2.0 |
| [Youngupdatesource/fOxygen](https://github.com/Youngupdatesource/fOxygen) | AxManager-derived terminal PTY, axsh, WebUI, plugin lifecycle, low-power recovery and UI performance | v1.4 | 2026-11-30 | Apache-2.0 |
| [567tyu/stellar-next](https://github.com/567tyu/stellar-next) | discovered — review before adoption | v2.1-next | 2026-12-04 | Apache-2.0 |
| [anxkhn/QuietBridge](https://github.com/anxkhn/QuietBridge) | discovered — review before adoption | v0.1.0 | 2026-11-26 | Apache-2.0 |
| [azg-dev/Shizuku-Next](https://github.com/azg-dev/Shizuku-Next) | discovered — review before adoption | — | 2026-12-14 | Apache-2.0 |
| [devprateekagrawal/shizuku-next-enhanced](https://github.com/devprateekagrawal/shizuku-next-enhanced) | discovered — review before adoption | v14.0.43-next-enhanced | 2026-12-17 | Apache-2.0 |
| [ivankwanpn/slate-fork](https://github.com/ivankwanpn/slate-fork) | discovered — review before adoption | slate-v0.3.7 | 2026-11-12 | Apache-2.0 |
| [seandyadryan/GPS-changer-Shizuku-Pro](https://github.com/seandyadryan/GPS-changer-Shizuku-Pro) | discovered — review before adoption | v14.0.32.r1995-pro | 2026-11-05 | Apache-2.0 |
| [tanmaysoren/SU-Manager](https://github.com/tanmaysoren/SU-Manager) | discovered — review before adoption | v1.0 | 2026-10-31 | NOASSERTION |
| [XbibzOfficial777/Shizaki](https://github.com/XbibzOfficial777/Shizaki) | discovered — review before adoption | v14.0.47-next-shizaki.7 | 2026-12-20 | Apache-2.0 |
| [xilin883/shizuku-ultra](https://github.com/xilin883/shizuku-ultra) | discovered — review before adoption | v0.1.1 | 2026-12-19 | Apache-2.0 |
| [yagribochek/shevery-info-via-prop](https://github.com/yagribochek/shevery-info-via-prop) | discovered — review before adoption | — | 2026-11-15 | MIT |

## Other reference sources

- https://shizustore.com/apps/xhizuku
- https://shizustore.com/apps/adb-captain
- https://shizustore.com/apps/shizuku-next
- https://f-droid.org/en/packages/adb.captain/
- https://shizukux.xyz/

## Decision rule

Treat a release note as a lead, not proof. Review actual diffs and licenses, assess Kizuku's gaps, then implement behind its existing single-host, caller-identity, capability-grant and compatibility contracts. Prioritize security/Android regressions, Shizuku compatibility, Axeron parity, and user-visible reliability before cosmetic changes.
