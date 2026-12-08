# NarsingOS Companion and First Feature Specification

## Purpose

While the Pixel 10a ROM source and build environment are being audited, NarsingOS can develop its first user-facing experience as an ordinary Android application. This allows early design and usability feedback without modifying Android partitions or replacing the installed operating system.

The companion app is not the NarsingOS operating system and must never claim to provide system-level controls that Android does not grant it.

## First release scope

1. **Privacy checkup**
   - Explain Android permission categories in plain language.
   - Link users to the relevant Android Settings pages where supported.
   - Show user-entered privacy preferences locally.
   - Never claim to scan all apps or revoke permissions unless the platform API actually permits it.

2. **AI privacy controls**
   - Remote AI disabled by default.
   - No API key bundled in the app.
   - No automatic upload of notifications, messages, contacts, photos, microphone audio, location or screen content.
   - Before a future AI request, show what text/data will be sent and to which provider; require an explicit user action.
   - Provide a clear way to delete locally stored conversation history.

3. **Performance education**
   - Explain battery, thermal and background-app settings using Android Settings links.
   - Do not promise battery gains or use hidden background services.
   - Do not request Accessibility, VPN, Device Admin or notification-listener privileges for the first release.

4. **Transparency**
   - A visible data-use page listing every permission, network destination and local data category.
   - No advertising SDK or hidden analytics.
   - Optional diagnostics must be opt-in and scrub personal identifiers.

## Non-goals

- No root-only functionality.
- No system partition overlays or privileged permissions.
- No bootloader, recovery, AVB or OTA modifications.
- No custom ROM flashing or automatic firmware changes.
- No remote AI integration until provider, cost, data handling and consent flow are reviewed.

## Acceptance criteria

- App can be installed and removed like a normal Android app.
- Core screens work offline.
- No network request occurs during first launch.
- No sensitive Android permission is requested at first launch.
- All data storage and deletion behavior is documented.
- Every system-setting shortcut is tested on a supported Android release.
- Privacy claims are verified against the actual implementation before release.

## Relationship to the ROM

The companion app is a parallel, low-risk product track. It does not unblock or replace device-tree integration, a full AOSP build, kernel/vendor compatibility work or hardware validation. The ROM remains a separate engineering milestone.
