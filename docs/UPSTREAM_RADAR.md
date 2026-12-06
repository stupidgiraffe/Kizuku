# Kizuku upstream radar

Last changed: 2026-12-06 02:30 UTC. Automated metadata check; **not** a source-code, security, or compatibility audit.

Source discovery is best-effort and not exhaustive. No upstream code, APKs, or dependencies are copied or upgraded.

## Recent signals

- **[kerneldroid/Nightzuku](https://github.com/kerneldroid/Nightzuku/releases/tag/v13.7.1-r66-hotfix)** — Release v13.7.1-r65 → v13.7.1-r66-hotfix
  - Version 13.7.1 r66-hotfix. Signed default, stealth, and compatibility stub APKs plus Sigstore provenance bundle are attached.
  - Fixed Wireless ADB pairing `NoSuchMethodError` by switching API 31+ (Android 12–17+) to the public `android.net.ssl.SSLSockets.exportKeyingMaterial` API (keeping `Conscrypt` as And
  - Added missing R8 `-keep` rule for `org.lsposed.hiddenapibypass.HiddenApiBypass` so hidden-API exemption works in release builds.
- **[rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next/releases/tag/v14.0.43-next)** — Release v14.0.42-next → v14.0.43-next
  - start:** require opt-in for ADB fallback from root
  - ADB fallback is off by default. A Root start on a
  - pairing:** stop hiding pairing after a pairing with no port
- **[cr1437/Shizako](https://github.com/cr1437/Shizako/releases/tag/zako4.02)** — Release zako4.01 → zako4.02
  - Profile Owner 现在会被单独识别并提供“取消配置文件所有者”入口，不再误走普通设备管理员撤销流程；Device Owner 继续使用独立退出路径。
  - 精简外观设置，只保留实际生效的选项；API 日志入口统一由底部栏管理，不再重复出现两个互相覆盖的开关。
  - This release moves the notification and background keep-alive requirements into the first-run preparation flow, simplifies appearance settings, and fixes false failures when removi
- **[krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku/releases/tag/v1.0.0)** — Release latest → v1.0.0
  - Fix call recorder and Android build defects by @krishna3163 in https://github.com/krishna3163/OmniShizuku/pull/44
  - Add WallYou wallpaper browser integration by @krishna3163 in https://github.com/krishna3163/OmniShizuku/pull/45
  - chore(deps): bump codacy/codacy-analysis-cli-action from 1.1.0 to 4.4.7 by @dependabot[bot] in https://github.com/krishna3163/OmniShizuku/pull/46
- **[niait/Cinnazuku](https://github.com/niait/Cinnazuku)** — New tracked source
- **[d4rken-org/porter](https://github.com/d4rken-org/porter)** — New HEAD feat(ci): attest build provenance for release APKs (#193)
- **[iamr0s/Dhizuku](https://github.com/iamr0s/Dhizuku)** — New HEAD Translated using Weblate (French)
- **[retrom-project/cmvs-rs](https://github.com/retrom-project/cmvs-rs)** — No longer in the active discovery shortlist
- **[kasimeka/kirizuku-api](https://github.com/kasimeka/kirizuku-api)** — No longer in the active discovery shortlist

## Feature opportunities to evaluate

- **ADB activation and service recovery** — [d4rken-org/porter](https://github.com/d4rken-org/porter): feat(ci): attest build provenance for release APKs (#193)
- **ADB activation and service recovery** — [rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next/releases/tag/v14.0.43-next): start:** require opt-in for ADB fallback from root
- **Capability security and grants** — [kerneldroid/Nightzuku](https://github.com/kerneldroid/Nightzuku/releases/tag/v13.7.1-r66-hotfix): Version 13.7.1 r66-hotfix. Signed default, stealth, and compatibility stub APKs plus Sigstore provenance bundle are attached.
- **Axeron runtime, modules and WebUI** — [krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku/releases/tag/v1.0.0): Fix call recorder and Android build defects by @krishna3163 in https://github.com/krishna3163/OmniShizuku/pull/44
- **Device Owner / Dhizuku interoperability** — [cr1437/Shizako](https://github.com/cr1437/Shizako/releases/tag/zako4.02): Profile Owner 现在会被单独识别并提供“取消配置文件所有者”入口，不再误走普通设备管理员撤销流程；Device Owner 继续使用独立退出路径。
- **Device Owner / Dhizuku interoperability** — [iamr0s/Dhizuku](https://github.com/iamr0s/Dhizuku): Translated using Weblate (French)

## Tracked projects

| Project | Role | Release | Last push | License |
|---|---|---|---|---|
| [AMINODa/aMiNo-App](https://github.com/AMINODa/aMiNo-App) | ADB workflows and client compatibility | v1.4.2 | 2026-11-10 | Apache-2.0 |
| [corvexis/Axora](https://github.com/corvexis/Axora) | Axeron family alternative | 26.10.21 | 2026-10-21 | Apache-2.0 |
| [cr1437/Shizako](https://github.com/cr1437/Shizako) | compatibility and manager UX | zako4.02 | 2026-12-06 | Apache-2.0 |
| [d4rken-org/porter](https://github.com/d4rken-org/porter) | compatibility, companion, authorization | v0.8.2-rc0 | 2026-12-05 | Apache-2.0 |
| [fahrez182/AxManager](https://github.com/fahrez182/AxManager) | Axeron, plugins, WebUI and security | v3.0.0 | 2026-11-01 | Apache-2.0 |
| [HmnDev-Tech/shevery](https://github.com/HmnDev-Tech/shevery) | UX, permissions, Dhizuku, modules | 15.0.r1102 | 2026-12-05 | Apache-2.0 |
| [HSSkyBoy/Shizuku](https://github.com/HSSkyBoy/Shizuku) | device and wireless fixes | v13.6.2 | 2026-11-08 | Apache-2.0 |
| [iamr0s/Dhizuku](https://github.com/iamr0s/Dhizuku) | Device Owner protocol reference | v2.13.1 | 2026-12-05 | GPL-3.0 |
| [kerneldroid/Nightzuku](https://github.com/kerneldroid/Nightzuku) | Android platform fixes; paused project | v13.7.1-r66-hotfix | 2026-12-05 | Apache-2.0 |
| [krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku) | app management and utilities | v1.0.0 | 2026-12-05 | GPL-3.0 |
| [qianyumeng0228/ShizukuX](https://github.com/qianyumeng0228/ShizukuX) | compatibility features | v13.7.0.k2019 | 2026-11-30 | Apache-2.0 |
| [revBlackCore/RevCoreManager](https://github.com/revBlackCore/RevCoreManager) | Axora-derived plugin runtime compatibility and UI reference | v26.10.21.r1 | 2026-11-17 | Apache-2.0 |
| [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku) | baseline protocol | v13.6.0 | 2025-06-18 | Apache-2.0 |
| [roro2239/Stellar](https://github.com/roro2239/Stellar) | boot recovery and script execution | v1.1(101000) | 2026-10-18 | MPL-2.0 |
| [rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next) | ADB and diagnostics | v14.0.43-next | 2026-12-05 | Apache-2.0 |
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
| [Kohlrabenschwarz/Shizuku](https://github.com/Kohlrabenschwarz/Shizuku) | discovered — review before adoption | v13.6.1 | 2026-09-19 | Apache-2.0 |
| [niait/Cinnazuku](https://github.com/niait/Cinnazuku) | discovered — review before adoption | Beta | 2026-09-05 | Apache-2.0 |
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
