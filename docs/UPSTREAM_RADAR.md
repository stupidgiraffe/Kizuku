# Kizuku upstream radar

Last changed: 2026-12-31 02:29 UTC. Automated metadata check; **not** a source-code, security, or compatibility audit.

Source discovery is best-effort and not exhaustive. No upstream code, APKs, or dependencies are copied or upgraded.

## Recent signals

- **[ilikemuseaidev/Mizi](https://github.com/ilikemuseaidev/Mizi/releases/tag/v0.2-beta)** — Release v0.1-beta → v0.2-beta
  - Mizi 0.2 Beta is a maintenance update based on research into upstream Shizuku over the last five days. Upstream RikkaApps/Shizuku is still at v13.6.0, so Mizi stays on that base; t
  - Exporting rish no longer risks deleting a folder that happens to be named `rish` or `rish_shizuku.dex`: Mizi now checks both target names first and, if a folder uses either name, s
  - An app installed after the service started no longer disappears from app management after its permission is toggled for the first time; its package membership is now recorded corre
- **[krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku/releases/tag/v3.0.0-dev.92)** — Release v3.0.0-main.2156 → v3.0.0-dev.92
- **[thejaustin/ShizukuPlus](https://github.com/thejaustin/ShizukuPlus/releases/tag/13.7.0.r3806)** — Release 13.7.0.r3610 → 13.7.0.r3806
  - Dhizuku apps that run their own code (experimental)** — apps built on newer Dhizuku versions can use their user services and commands with Shizuku+ as Device Owner. That gives them
  - Script modules (experimental)** — Modules & Plugins can install script modules made for Shevery, Nightzuku or Shizuku-Next from a .zip, run their action and show its output live. Y
  - Easier add-ons** — Modules & Plugins can install an add-on from a file, so it works offline too. If something goes wrong it now says what (no connection, nothing published for your
- **[XbibzOfficial777/Shizaki](https://github.com/XbibzOfficial777/Shizaki)** — New tracked source
- **[rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next)** — New HEAD fix(stealth): rename resource table package in hidden copies
  - feat(manager): finish Compose migration and manager UI polish
  - feat(dhizuku): support device owner ownership transfer
  - fix(adb): turn wireless debugging off after every start
- **[cr1437/Shizako](https://github.com/cr1437/Shizako)** — New HEAD Merge branch 'main' of https://github.com/cr1437/Shizako

## Feature opportunities to evaluate

- **Device Owner / Dhizuku interoperability** — [thejaustin/ShizukuPlus](https://github.com/thejaustin/ShizukuPlus/releases/tag/13.7.0.r3806): Dhizuku apps that run their own code (experimental)** — apps built on newer Dhizuku versions can use their user services and commands with S
- **Device Owner / Dhizuku interoperability** — [rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next): feat(manager): finish Compose migration and manager UI polish
- **Capability security and grants** — [krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku/releases/tag/v3.0.0-dev.92): Merge pull request #1634 from krishna3163/dev
- **Review change against Kizuku feature gaps** — [cr1437/Shizako](https://github.com/cr1437/Shizako): Merge branch 'main' of https://github.com/cr1437/Shizako
- **Capability security and grants** — [ilikemuseaidev/Mizi](https://github.com/ilikemuseaidev/Mizi/releases/tag/v0.2-beta): Mizi 0.2 Beta is a maintenance update based on research into upstream Shizuku over the last five days. Upstream RikkaApps/Shizuku is still a

## Tracked projects

| Project | Role | Release | Last push | License |
|---|---|---|---|---|
| [AMINODa/aMiNo-App](https://github.com/AMINODa/aMiNo-App) | ADB workflows and client compatibility | v1.4.2 | 2026-11-10 | Apache-2.0 |
| [corvexis/Axora](https://github.com/corvexis/Axora) | Axeron family alternative | 26.10.21 | 2026-10-21 | Apache-2.0 |
| [cr1437/Shizako](https://github.com/cr1437/Shizako) | compatibility and manager UX | zako4.50 | 2026-12-31 | Apache-2.0 |
| [d4rken-org/porter](https://github.com/d4rken-org/porter) | compatibility, companion, authorization | v0.8.2-rc0 | 2026-12-20 | Apache-2.0 |
| [fahrez182/AxManager](https://github.com/fahrez182/AxManager) | Axeron, plugins, WebUI and security | v3.0.0 | 2026-11-01 | Apache-2.0 |
| [HmnDev-Tech/shevery](https://github.com/HmnDev-Tech/shevery) | UX, permissions, Dhizuku, modules | 15.0.r1190 | 2026-12-30 | Apache-2.0 |
| [HSSkyBoy/Shizuku](https://github.com/HSSkyBoy/Shizuku) | device and wireless fixes | v13.6.2 | 2026-12-29 | Apache-2.0 |
| [iamr0s/Dhizuku](https://github.com/iamr0s/Dhizuku) | Device Owner protocol reference | v2.14.0 | 2026-12-28 | GPL-3.0 |
| [kerneldroid/Nightzuku](https://github.com/kerneldroid/Nightzuku) | Android platform fixes; paused project | v13.7.1-r68 | 2026-12-28 | Apache-2.0 |
| [krishna3163/OmniShizuku](https://github.com/krishna3163/OmniShizuku) | app management and utilities | v3.0.0-dev.92 | 2026-12-31 | GPL-3.0 |
| [qianyumeng0228/ShizukuX](https://github.com/qianyumeng0228/ShizukuX) | compatibility features | v13.7.0.k2019 | 2026-12-16 | Apache-2.0 |
| [revBlackCore/RevCoreManager](https://github.com/revBlackCore/RevCoreManager) | Axora-derived plugin runtime compatibility and UI reference | v26.10.21.r1 | 2026-11-17 | Apache-2.0 |
| [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku) | baseline protocol | v13.6.0 | 2025-06-18 | Apache-2.0 |
| [roro2239/Stellar](https://github.com/roro2239/Stellar) | boot recovery and script execution | v1.1(101000) | 2026-12-10 | MPL-2.0 |
| [rushiranpise/Shizuku-Next](https://github.com/rushiranpise/Shizuku-Next) | ADB and diagnostics | v14.0.48-next | 2026-12-30 | Apache-2.0 |
| [Sharif-bot-cmd/ShizuPosed](https://github.com/Sharif-bot-cmd/ShizuPosed) | optional Labs inspiration | 1.5.1 | 2026-11-22 | Apache-2.0 |
| [thedjchi/Shizuku](https://github.com/thedjchi/Shizuku) | legacy startup and automation | v13.7.0-thedjchi | 2026-07-15 | Apache-2.0 |
| [thejaustin/ShizukuPlus](https://github.com/thejaustin/ShizukuPlus) | extended compatibility and SU bridge | 13.7.0.r3806 | 2026-12-30 | Apache-2.0 |
| [xeonleonreal/Xhizuku](https://github.com/xeonleonreal/Xhizuku) | module lifecycle and diagnostics | v4.0.0 | 2026-11-21 | Apache-2.0 |
| [Youngupdatesource/fOxygen](https://github.com/Youngupdatesource/fOxygen) | AxManager-derived terminal PTY, axsh, WebUI, plugin lifecycle, low-power recovery and UI performance | v1.4 | 2026-11-30 | Apache-2.0 |
| [567tyu/stellar-next](https://github.com/567tyu/stellar-next) | discovered — review before adoption | v2.1-next | 2026-12-04 | Apache-2.0 |
| [asrtroh-netizen/shizuku](https://github.com/asrtroh-netizen/shizuku) | discovered — review before adoption | V15.6.0 | 2026-12-23 | Apache-2.0 |
| [azg-dev/Shizuku-Next](https://github.com/azg-dev/Shizuku-Next) | discovered — review before adoption | — | 2026-12-14 | Apache-2.0 |
| [devprateekagrawal/shizuku-next-enhanced](https://github.com/devprateekagrawal/shizuku-next-enhanced) | discovered — review before adoption | v14.1.21-next-enhanced | 2026-12-28 | Apache-2.0 |
| [HyperCriSiS/Tsuyu-Check](https://github.com/HyperCriSiS/Tsuyu-Check) | discovered — review before adoption | v1.0.1 | 2026-12-29 | Apache-2.0 |
| [ilikemuseaidev/Mizi](https://github.com/ilikemuseaidev/Mizi) | discovered — review before adoption | v0.2-beta | 2026-12-30 | Apache-2.0 |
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
