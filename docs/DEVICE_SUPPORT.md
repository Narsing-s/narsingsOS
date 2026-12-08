# Pixel 10a Device Support Investigation

## Target

- Marketing name: Google Pixel 10a
- Candidate codename: `stallion`
- CPU architecture: ARM64 (expected; verify from authoritative device sources)
- SoC, kernel branch, Android release and partition details: **not yet verified in this repository**

## Evidence required before implementation

Record each fact with an authoritative source URL and the exact build/device revision:

| Item | Status | Evidence |
|---|---|---|
| Product/codename mapping | Needs verification | Pending |
| Factory image availability | Needs verification | Pending |
| AOSP compatibility | Needs verification | Pending |
| Kernel source and branch | Needs verification | Pending |
| Device tree availability | Needs verification | Pending |
| Vendor components and licensing | Needs verification | Pending |
| Bootloader/AVB constraints | Needs verification | Pending |
| Partition and flashing layout | Needs verification | Pending |

## Source policy

Prefer official Google Android factory images, Google's public kernel sources, AOSP documentation, and clearly maintained device-specific source repositories. A repository for another device (including Xiaomi Mido) is a learning reference only and must not be copied as Pixel hardware support.

Do not guess repository names, branches, partition names, kernel configurations, vendor paths, or flash commands.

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
