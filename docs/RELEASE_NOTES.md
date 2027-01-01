# Kizuku 0.2.0 Preview 8

Keep the accessibility tools you rely on working, without constantly returning to Android Settings.

## Accessibility Guard

- In Labs, pin an enabled accessibility service and choose **Keep enabled** or **Notify me**. Guard watches for changes and can restore a selected service after a confirmed loss.
- Uses the connected Root or ADB host. Monitoring is event-driven; there is no separate privileged daemon or continuous polling.
- Notifications are optional. When disabled, Guard continues to work and its status and Pause control remain in Labs.
- Pause, unpin or disable a service in Kizuku at any time. External Settings changes may be reversed for a pin set to Keep enabled; uncertain or repeated losses are held for review.

## Shizuku compatibility

- Morphe's **Enable automatically** and individual supported-web-link toggles can use Kizuku's Shizuku connection. Select links for re-signed apps without approving each domain in Android Settings.
- App-link commands use the current authenticated host and the client's existing Shizuku grant. The package-service command path is limited to link selection and handling.

## Installing

Download **Kizuku-v0.2.0-preview.8.apk** under Assets. Existing permanently signed Kizuku installations can update in place. Restart the Kizuku host after updating, and update the compatibility companion in Settings if prompted.

Guard starts off until you enable it with a pin. After stopping Kizuku or rebooting, resume Guard manually. Android and OEM behavior can vary, and this is still a preview.
