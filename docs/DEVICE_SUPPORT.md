# Pixel 10a Device Support Investigation

## Target

- Marketing name: Google Pixel 10a
- Device codename: `stallion` (confirmed by Google's factory-image listing and independent device-maintainer references)
- Architecture: ARM64
- SoC: Google Tensor G4 (Google specification)
- Launch OS: Android 16 (Google specification)
- Exact installed build fingerprint: not yet collected from the user's phone

## Evidence

| Item | Current finding | Evidence / status |
|---|---|---|
| Product/codename mapping | Pixel 10a = `stallion` | Google factory-image listing; see [research notes](PIXEL_10A_RESEARCH.md) |
| SoC | Tensor G4 | Google product specifications |
| Launch Android version | Android 16 | Google product specifications |
| Factory images | Listed for `stallion` | Google Android factory-image page |
| Kernel branch | Not finalized | CalyxOS and LineageOS references indicate 6.1; another evaluated configuration lists 6.6. Must match exact build |
| AOSP/device manifest | Not finalized | Requires branch and firmware compatibility audit |
| Device tree | Not yet audited | Must verify source quality, history, maintainership and completeness |
| Vendor components and licensing | Not yet audited | No blobs committed |
| Bootloader/AVB and partition details | Not yet audited | No flashing instructions |
| Exact user device build | Not collected | Read-only device information needed |

## Source policy

Prefer official Google factory images, Google's public kernel sources, AOSP documentation, and maintained device-specific source repositories. A repository for another device (including Xiaomi Mido) is a learning reference only and must not be copied as Pixel hardware support.

Do not guess repository names, branches, partition names, kernel configurations, vendor paths, or flash commands. Resolve the kernel-version/source discrepancy against the exact stock build before selecting a kernel branch.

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
