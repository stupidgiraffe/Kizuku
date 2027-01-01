<p align="center">
  <img src="docs/media/kizuku-banner.webp" width="100%" alt="Kizuku — Shizuku and Axeron in one Android privilege manager">
</p>

<h1 align="center">Kizuku</h1>

<p align="center">
  One Android privilege manager for Shizuku-compatible apps, Axeron and Shevery modules,
  accessibility services and system controls. Root or ADB, your choice.
</p>

<p align="center">
  <strong><a href="https://github.com/stupidgiraffe/Kizuku/releases">Download latest signed APK · Releases</a></strong>
  &nbsp;·&nbsp;
  <a href="https://github.com/stupidgiraffe/Kizuku/releases">Release notes</a>
  &nbsp;·&nbsp;
  <a href="#quick-start">Quick start</a>
</p>

<p align="center">Android 8+ · Apache 2.0 · <a href="docs/STATUS.md">Latest verified build and status</a></p>

## What you can do

| Feature | What it gives you |
| --- | --- |
| **Shizuku compatibility** | Use the bundled companion for stock SDK discovery, UserService, process streams, `rish` and supported web-link management in apps such as Morphe. |
| **Interactive terminal** | Use a live ANSI terminal over the existing privileged host, with control keys, resizing, search/copy, saved commands and real exit codes. |
| **Scripts and modules** | Save commands and install compatible Axeron and Shevery ZIPs with actions, service scripts, and local WebUIs. Axeron access has its own permission. |
| **App controls** | Apply individual grants or **All ON / All OFF** immediately. Open an app's details for Android permissions, AppOps, force-stop and battery settings. Enable or disable installed apps for the primary Android user with the runtime active. |
| **Startup and recovery** | Start with Wireless ADB, a saved pairing key, local TCP, computer ADB, or root. Use Service Doctor, pause client access with Safe Mode, or trigger startup and shutdown from an automation app. |
| **Accessibility Guard** | Pin the accessibility services you rely on. Monitor changes or restore selected services with your active host. No polling daemon; notifications are optional. |
| **System tools** | Edit system settings, manage accessibility services, and require device authentication for sensitive actions. With Device Owner enrolled, suspend apps or block their removal. |

## New in Preview 8

Accessibility Guard helps keep your selected accessibility services enabled. Pin a service in **Labs → Accessibility services**, choose how Guard should respond to changes, and start monitoring. You can pause or remove a pin whenever you want.

Morphe can also manage supported web links through Kizuku's Shizuku connection, including links for re-signed apps.

[What's new in the latest release](https://github.com/stupidgiraffe/Kizuku/releases) · [Accessibility Guard guide](docs/ACCESSIBILITY-GUARD.md)

## A look inside

<p align="center">
  <img src="docs/media/startup.webp" width="250" alt="Kizuku Home before startup with Wireless ADB, root and computer ADB options">
  &nbsp;
  <img src="docs/media/home-root.webp" width="250" alt="Kizuku Home connected as root, with Shizuku, Axeron and companion status">
</p>

<p align="center"><sub>Startup and connected views from the signed release.</sub></p>

## Quick start

1. **Install the signed APK.** Open [Releases](https://github.com/stupidgiraffe/Kizuku/releases), select the newest signed release, and download the APK under **Assets**. Existing signed Kizuku installations can update in place.
2. **Start Kizuku.** For wireless startup without root, open **Home → Wireless ADB / TCP → Pair with code**, then choose **Pair device with pairing code** in Android’s Wireless debugging settings. Enter the code through Kizuku’s notification while Settings stays open. Use **Start paired device** next time. Wireless debugging requires Android 11 or later. Home also has **Start with root** and **Start from a computer**.
3. **Connect your apps.** Install or update the companion in **Settings → Compatibility companion**. If stock Shizuku or a fork already owns the companion package, remove that conflicting app before installing the companion. Approve access in Kizuku when your client asks, or manage grants in **Apps**.
4. **Run your tools.** Choose **Runtime → Open interactive terminal** for a live session, or use saved commands and compatible modules. For an external terminal, choose **Export rish ZIP** in **Settings** and approve Shizuku access for that terminal app. The [compatibility matrix](docs/UPSTREAMS.md#preview-5-integration) records the supported Axeron interfaces and remaining limits.

## Release verification

Kizuku publishes permanently signed preview builds after Android 16/17 emulator acceptance. The [current implementation status](docs/STATUS.md) records the newest verified version, checksum, CI evidence, and remaining limitations. Get the latest APK from [Releases](https://github.com/stupidgiraffe/Kizuku/releases) rather than an outdated version-specific link. Physical-device and broader third-party compatibility tests remain separate gates.

## Support development

If Kizuku makes your Android setup easier, you can help fund maintenance and device testing.

<p align="center">
  <a href="https://buymeacoffee.com/stupidgiraffe"><img src="docs/media/buy-me-a-coffee-qr.png" width="148" height="148" alt="Scan to support Stupid Giraffe on Buy Me a Coffee"></a>
  <br>
  <strong><a href="https://buymeacoffee.com/stupidgiraffe">☕ Buy me a coffee</a></strong>
</p>

## Source and credits

Kizuku is an independent open-source project built around the Shizuku and Axeron interfaces. [License](LICENSE) · [Upstream credits](NOTICE) · [Architecture](docs/ARCHITECTURE.md) · [Signing and security](SECURITY.md) · [Report an issue](https://github.com/stupidgiraffe/Kizuku/issues)

<details>
<summary>Build from source</summary>

Use JDK 21, Android SDK 37.0, Build Tools 37.0.0, NDK 29.0.14206865, and CMake 3.31.6.

```sh
./gradlew :core:test :manager:assembleDebug :test-client:assembleDebug :manager:lintDebug :test-client:lintDebug :compat:lintDebug
```

The debug APK is at `manager/build/outputs/apk/debug/manager-debug.apk`.

</details>
