# Pixel 10a Device Support Investigation

## Target

- Marketing name: Google Pixel 10a
- Codename: `stallion`
- SoC family: Google Tensor G4 / shared platform codename `zumapro`
- Architecture: ARM64
- Exact installed build fingerprint: not yet collected from the user's phone

## Current source status

A maintained LineageOS Pixel 10a device tree has been found. Its declared dependencies are the shared Google `zumapro` device configuration and Pixel 10a kernel prebuilts. The associated LineageOS kernel manifest uses the Google GS 6.1 kernel source family.

See [Pixel 10a upstream source audit](PIXEL_10A_UPSTREAM_SOURCE_AUDIT.md) for the repositories, branches and inspected makefile/dependency findings.

This is a starting point for independent bring-up—not proof that NarsingOS builds or boots. Do not copy device configurations blindly or assume upstream proprietary vendor components can be redistributed.

## Evidence matrix

| Item | Current finding | Status |
|---|---|---|
| Product/codename | Pixel 10a = `stallion` | Confirmed by device maintainer and Google factory image references |
| SoC platform | Tensor G4 / `zumapro` | Upstream device tree references shared `zumapro` config |
| Device tree | LineageOS `android_device_google_stallion` | Found; audit and license review pending |
| Shared platform config | LineageOS `android_device_google_zumapro` | Declared dependency |
| Device kernel prebuilts | LineageOS `android_device_google_stallion-kernels` | Declared dependency |
| Kernel source family | Google GS 6.1 | Used by inspected LineageOS kernel manifest |
| Android product baseline | LineageOS `lineage-24.0` product metadata identifies Android 17 | Candidate only; not selected for NarsingOS |
| Upstream product fingerprint | `google/stallion/stallion:17/CP3A.261005.005/16271449:user/release-keys` | Upstream metadata only; not user's device |
| User's exact build fingerprint | Not collected | Required before pinning firmware |
| Vendor blobs / redistribution | Vendor makefile referenced | Extraction, completeness and licensing audit pending |
| Boot/AVB/OTA compatibility | Not yet validated for NarsingOS | Blocked |

## Source policy

Prefer official Google factory images and kernel sources, AOSP documentation, and maintained device-specific source repositories. Never reuse unrelated device trees (including Xiaomi Mido) as Pixel hardware support.

Do not guess repository names, branches, partition names, vendor paths, kernel configuration, or flash commands. Pin exact upstream commits only after compatibility and license review.

## Hardware validation matrix

Track each feature as Not tested, Pass, Fail, or Blocked, with build fingerprint and test notes.

- Boot and recovery
- Display, refresh rate and touch
- Audio, microphone and speakers
- Rear and front cameras
- Cellular voice, SMS and mobile data
- Wi-Fi, Bluetooth and GPS
- NFC and fingerprint
- Sensors and haptics
- USB, charging and battery reporting
- Suspend/resume, thermal behavior and battery drain
- Encryption, verified boot and OTA update

## Safety

Keep the stock factory image and recovery path available. Back up user data before any bootloader operation. Do not unlock, erase, flash, or change critical partitions as part of repository setup.
