# Pixel 10a Implementation Plan

## Target identity

- Device: Google Pixel 10a
- Codename: `stallion`
- SoC: Google Tensor G4
- Architecture: ARM64

See [DEVICE_SUPPORT.md](DEVICE_SUPPORT.md) and [PIXEL_10A_RESEARCH.md](PIXEL_10A_RESEARCH.md) for evidence and unresolved questions.

## Workstream A — Establish the exact baseline

- Record the phone's model identifier and full build fingerprint using read-only Android settings/ADB commands.
- Confirm the currently installed Android release and security patch level.
- Match the factory image, boot image and kernel source to that exact build.
- Preserve factory image checksums and recovery documentation.
- Do not unlock the bootloader or change device state during this workstream.

## Workstream B — Source audit

- Inspect official AOSP release branches and Google device/kernel source availability.
- Verify maintained device configuration repositories by source history, license, active maintenance and compatibility.
- Audit vendor components and their redistribution terms.
- Resolve kernel version/source discrepancies against the exact stock build.
- Record all upstream revisions in a pinned manifest before syncing.

## Workstream C — Build foundation

- Use only free included development quota for lightweight editing and checks.
- No cloud VM, paid runner, paid storage, domain, API or subscription is to be created.
- Full AOSP builds require substantial x86_64 Linux resources; a 2-core phone Codespace is not suitable.
- If no suitable free host is available, keep development to source audit, manifests, scripts and documentation rather than pretending a ROM build can complete.

## Workstream D — Bring-up and validation

Track each capability with the exact build fingerprint and test evidence:
- Boot, recovery, encryption and verified boot
- Display, touch, refresh rate and graphics
- Audio, microphone and cameras
- Cellular calls, SMS, mobile data and emergency calling
- Wi-Fi, Bluetooth, GPS and NFC
- Fingerprint, sensors, USB and charging
- Suspend/resume, thermals, battery and performance
- OTA update, signature verification and rollback/recovery

## Workstream E — NarsingOS features

After the base OS is stable:
1. Branding and accessible launcher experience.
2. Privacy dashboard with accurate Android permission data.
3. Local-first assistant prototype as an ordinary app.
4. Performance telemetry limited to local, user-visible measurements.
5. Optional system integration after threat modeling and review.

## Release gates

No public flashable image until the exact device has passed the critical hardware matrix, recovery is documented and tested, release signing is established, and known limitations are published.
