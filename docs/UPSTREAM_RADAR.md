# Kizuku upstream radar

Last changed: 2027-01-01 02:29 UTC. Automated metadata check; **not** a source-code, security, or compatibility audit.

Source discovery is best-effort and not exhaustive. No upstream code, APKs, or dependencies are copied or upgraded.

## Recent signals

- **[devprateekagrawal/shizuku-next-enhanced](https://github.com/devprateekagrawal/shizuku-next-enhanced/releases/tag/v14.1.24-next-enhanced)** — Release v14.1.21-next-enhanced → v14.1.24-next-enhanced
  - Starter** (`libshizuku.so`), the program that starts the Shizuku server over ADB or root. Its messages, exit codes,
  - Wireless pairing** (`libadb.so`): the key exchange and encryption steps behind the pairing code. (14.1.22)
  - The thin layer that connects the pairing code to the app, and BoringSSL, which does the cryptography itself.
- **[cr1437/Shizako](https://github.com/cr1437/Shizako/releases/tag/zako4.51%E5%85%83%E6%97%A6%E7%89%B9%E4%BE%9B)** — Release zako4.50 → zako4.51元旦特供
  - 这一版新增「转移设备所有者」与 MD3 Material 3 Expressive 官方组件升级，并集中修复存储代理、Dhizuku、自动化与三种界面风格在安全、对比度与交互上的多处问题。**
  - 新增「转移设备所有者」：在 Dhizuku 页面可以把 Shizako 持有的设备所有者转移给另一个已声明支持所有权转移的 Device Admin 应用（Android 9 及以上）。选择目标并二次确认后完成转移；成功后 Shizako 自动关闭 Dhizuku 模式并清空本地授权白名单，失败时保持原状态并给出原因。
  - 修复“撤销本批次”在快照缺失时按“原本无授权”处理、可能误删用户已有授权或清空已有 Dhizuku 委派的问题，现在缺少快照会跳过该项并说明原因。
- **[krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku/releases/tag/v3.0.0-main.2281)** — Release v3.0.0-dev.92 → v3.0.0-main.2281
  - OmniShizuku v3.0.0-main.2281
  - Changes Since:** `v3.0.0-dev.99` ([Full Diff](https://github.com/krishna3163/OmniShizuku/compare/v3.0.0-dev.99...b77f097499630ef19c4724a9faba5cc99e651d03))
  - 1 Universal Release APK (Recommended) `01-omnishizuku-v3.0.0-main.2281-universal-release.apk`
- **[QFYNAwn/shizuku-extra](https://github.com/QFYNAwn/shizuku-extra)** — New tracked source
- **[rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next)** — New HEAD chore(i18n): new translations from Crowdin
- **[567tyu/stellar-next](https://github.com/567tyu/stellar-next)** — No longer in the active discovery shortlist

## Feature opportunities to evaluate

- **Device Owner / Dhizuku interoperability** — [rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next): chore(i18n): new translations from Crowdin
- **Axeron runtime, modules and WebUI** — [krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku/releases/tag/v3.0.0-main.2281): OmniShizuku v3.0.0-main.2281
- **Device Owner / Dhizuku interoperability** — [cr1437/Shizako](https://github.com/cr1437/Shizako/releases/tag/zako4.51%E5%85%83%E6%97%A6%E7%89%B9%E4%BE%9B): 这一版新增「转移设备所有者」与 MD3 Material 3 Expressive 官方组件升级，并集中修复存储代理、Dhizuku、自动化与三种界面风格在安全、对比度与交互上的多处问题。**
- **ADB activation and service recovery** — [devprateekagrawal/shizuku-next-enhanced](https://github.com/devprateekagrawal/shizuku-next-enhanced/releases/tag/v14.1.24-next-enhanced): Starter** (`libshizuku.so`), the program that starts the Shizuku server over ADB or root. Its messages, exit codes,

## Tracked projects

| Project | Role | Release | Last push | License |
|---|---|---|---|---|
| [AMINODa/aMiNo-App](https://github.com/AMINODa/aMiNo-App) | ADB workflows and client compatibility | v1.4.2 | 2026-11-10 | Apache-2.0 |
| [corvexis/Axora](https://github.com/corvexis/Axora) | Axeron family alternative | 26.10.21 | 2026-10-21 | Apache-2.0 |
| [cr1437/Shizako](https://github.com/cr1437/Shizako) | compatibility and manager UX | zako4.51元旦特供 | 2027-01-01 | Apache-2.0 |
| [d4rken-org/porter](https://github.com/d4rken-org/porter) | compatibility, companion, authorization | v0.8.2-rc0 | 2026-12-20 | Apache-2.0 |
| [fahrez182/AxManager](https://github.com/fahrez182/AxManager) | Axeron, plugins, WebUI and security | v3.0.0 | 2026-11-01 | Apache-2.0 |
| [HmnDev-Tech/shevery](https://github.com/HmnDev-Tech/shevery) | UX, permissions, Dhizuku, modules | 15.0.r1190 | 2026-12-30 | Apache-2.0 |
| [HSSkyBoy/Shizuku](https://github.com/HSSkyBoy/Shizuku) | device and wireless fixes | v13.6.2 | 2026-12-29 | Apache-2.0 |
| [iamr0s/Dhizuku](https://github.com/iamr0s/Dhizuku) | Device Owner protocol reference | v2.14.0 | 2026-12-28 | GPL-3.0 |
| [kerneldroid/Nightzuku](https://github.com/kerneldroid/Nightzuku) | Android platform fixes; paused project | v13.7.1-r68 | 2026-12-28 | Apache-2.0 |
| [krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku) | app management and utilities | v3.0.0-main.2281 | 2026-12-31 | GPL-3.0 |
| [qianyumeng0228/ShizukuX](https://github.com/qianyumeng0228/ShizukuX) | compatibility features | v13.7.0.k2019 | 2026-12-16 | Apache-2.0 |
| [revBlackCore/RevCoreManager](https://github.com/revBlackCore/RevCoreManager) | Axora-derived plugin runtime compatibility and UI reference | v26.10.21.r1 | 2026-11-17 | Apache-2.0 |
| [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku) | baseline protocol | v13.6.0 | 2025-06-18 | Apache-2.0 |
| [roro2239/Stellar](https://github.com/roro2239/Stellar) | boot recovery and script execution | v1.1(101000) | 2026-12-10 | MPL-2.0 |
| [rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next) | ADB and diagnostics | v14.0.48-next | 2026-12-31 | Apache-2.0 |
| [Sharif-bot-cmd/ShizuPosed](https://github.com/Sharif-bot-cmd/ShizuPosed) | optional Labs inspiration | 1.5.1 | 2026-11-22 | Apache-2.0 |
| [thedjchi/Shizuku](https://github.com/thedjchi/Shizuku) | legacy startup and automation | v13.7.0-thedjchi | 2026-07-15 | Apache-2.0 |
| [thejaustin/ShizukuPlus](https://github.com/thejaustin/ShizukuPlus) | extended compatibility and SU bridge | 13.7.0.r3806 | 2026-12-30 | Apache-2.0 |
| [xeonleonreal/Xhizuku](https://github.com/xeonleonreal/Xhizuku) | module lifecycle and diagnostics | v4.0.0 | 2026-11-21 | Apache-2.0 |
| [Youngupdatesource/fOxygen](https://github.com/Youngupdatesource/fOxygen) | AxManager-derived terminal PTY, axsh, WebUI, plugin lifecycle, low-power recovery and UI performance | v1.4 | 2026-11-30 | Apache-2.0 |
| [asrtroh-netizen/shizuku](https://github.com/asrtroh-netizen/shizuku) | discovered — review before adoption | V15.6.0 | 2026-12-23 | Apache-2.0 |
| [azg-dev/Shizuku-Next](https://github.com/azg-dev/Shizuku-Next) | discovered — review before adoption | — | 2026-12-14 | Apache-2.0 |
| [devprateekagrawal/shizuku-next-enhanced](https://github.com/devprateekagrawal/shizuku-next-enhanced) | discovered — review before adoption | v14.1.24-next-enhanced | 2026-12-31 | Apache-2.0 |
| [HyperCriSiS/Tsuyu-Check](https://github.com/HyperCriSiS/Tsuyu-Check) | discovered — review before adoption | v1.0.1 | 2026-12-29 | Apache-2.0 |
| [ilikemuseaidev/Mizi](https://github.com/ilikemuseaidev/Mizi) | discovered — review before adoption | v0.2-beta | 2026-12-30 | Apache-2.0 |
| [QFYNAwn/shizuku-extra](https://github.com/QFYNAwn/shizuku-extra) | discovered — review before adoption | v1.0.9beta2.0 | 2027-01-01 | Apache-2.0 |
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
