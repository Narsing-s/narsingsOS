# NarsingOS Companion Android prototype

This is the first installable-app source prototype, separate from the NarsingOS ROM.

## Current scope
- Native Android dashboard with privacy checkup shortcuts.
- Read-only device snapshot showing manufacturer/model, Android release/API level, security patch, battery percentage, charging state and battery temperature using Android system APIs.
- Pixel-friendly quick controls for Display, Sound, Wi-Fi, Storage and Accessibility; these open Android Settings and never silently change device configuration.
- Offline local assistant preview with a temporary in-memory scratchpad and live word/character counts.
- Explicit notice that no AI model is installed or connected; this is a UI and local text-tool prototype, not generative AI.
- Android privacy, security and battery settings shortcuts.
- A local-only preference switch for a possible future remote-AI feature. It does not connect to an AI provider.
- A confirmation-protected action to clear the app's local preference.
- A transparency dialog describing app data and permissions.
- TalkBack descriptions for the local-only AI preference and action buttons.
- Minimum 48dp touch targets for action buttons.

## Privacy baseline
- No `INTERNET` permission.
- No contacts, messages, photos, camera, microphone, location, accessibility, VPN, device-admin or notification-listener permission.
- No analytics, advertising SDK, account, cloud service or background worker.
- One local preference is stored in app-private SharedPreferences.
- Scratchpad text is held only in the active screen's memory and is discarded when leaving that screen; it is not persisted.
- Core screen works offline.
- Reset local preferences clears the stored preference after confirmation.
- Settings shortcuts only open Android's own settings screens; the app does not change device security settings.

## Accessibility

The preference control exposes a state-aware content description for TalkBack. Action buttons announce their action and related description, and use at least 48dp height. This is an initial accessibility baseline, not a substitute for testing with TalkBack, large font/display settings and switch access on real devices.

## Build
Open this directory as an Android Gradle project in Android Studio, or use a compatible Gradle 8.9 + JDK 17 environment with Android SDK platform 35:

```sh
gradle assembleDebug
```

The APK output, if a build succeeds, is under `app/build/outputs/apk/debug/`. CI uploads the debug APK with a SHA-256 checksum.

## Important limitations
This is an early prototype, not a release APK and not the NarsingOS operating system. CI has successfully built the debug APK, but it has not been installed or tested on a physical Pixel 10a. Settings shortcuts can vary by Android version and OEM. Verify behavior on supported devices before release.
