# Kizuku 0.2.0 Preview 6

- Connected Home shows your current host, live access counts and direct routes to Shizuku apps, the Axeron shell and modules. Activation options return when the service stops.
- Settings > Appearance adds persistent System, Light and Dark mode, plus optional Android 12+ wallpaper colors. System bars and manager permission dialogs follow the selected theme.
- The launcher icon uses the original art with a tighter crop and blue-violet edges.
- Search installed modules by name, ID, author, description or format. Filter by enabled state or WebUI support. Expand Details for service controls, logs, shortcuts and uninstall.
- Choose read-only or allow commands for one WebUI session. Kizuku checks the current privilege level before opening the page.
- Axeron installers that use `SKIPUNZIP=1` can extract their own payload. Kizuku checks the archive before running the installer, then looks for actions, services and WebUI files again.
- Ordinary navigation allows side panels and other user overlays. Sensitive approval dialogs retain overlay protection.

Root and ADB have separate grants and module libraries. Install only trusted ZIPs. Installer scripts can run with the full privileges of the selected host. BusyBox-specific installers and network WebUIs remain outside the tested scope.

When upgrading from a signed preview, use the signed manager APK and restart the service. Update the compatibility companion in Settings if prompted.
