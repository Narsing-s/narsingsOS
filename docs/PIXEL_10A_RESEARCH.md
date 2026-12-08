# Pixel 10a Research Notes

Last reviewed: 2026-12-08

## Confirmed device identity

- Marketing name: Google Pixel 10a.
- Device codename: `stallion`.
- Google lists the Pixel 10a as launching with Android 16.
- Google lists the Tensor G4 processor, 8 GB RAM, 128/256 GB storage, and a 5100 mAh typical battery.
- Google factory-image listings include Pixel 10a under `stallion`.

Sources:
- Google Pixel 10a specifications: https://store.google.com/in/product/pixel_10a_specs?hl=en-IN
- Google Pixel factory images: https://developers.google.com/android/images
- LineageOS device page (secondary device-maintainer reference): https://lineageos.github.io/lineage_wiki/devices/stallion/
- CalyxOS kernel build documentation (secondary project reference): https://calyxos.org/docs/development/build/kernel/

## Android baseline

Google's product specifications say the device launched with Android 16. Google's current Android 17 QPR3 factory-image page also lists a Pixel 10a preview build. A preview build is not automatically the right foundation for a new ROM.

**Decision:** Do not pin a manifest to a preview or guessed branch yet. Select the newest stable AOSP release that has matching Pixel 10a device support, firmware compatibility, and source availability. Record the exact build fingerprint and branch before syncing sources.

References:
- Android 17 QPR3 factory images / preview listing: https://developer.android.com/about/versions/17/qpr3/download
- AOSP build setup and requirements: https://source.android.com/docs/setup/start/requirements

## Kernel research — discrepancy to resolve

CalyxOS's current kernel documentation maps `stallion` (Pixel 10a) to `gs-6.1`. The LineageOS device page also lists kernel 6.1. A separate NIAP evaluation document surfaced in research lists Pixel 10a with kernel 6.6 for its evaluated Android 16 configuration. These references may describe different builds, configurations, or evaluation scope.

**Do not select a kernel branch based on a version number alone.** Before integration, inspect the exact stock build fingerprint, boot image/kernel release, Google's matching kernel source/manifest, and the device-specific build instructions. Confirm the source branch against the actual target build.

## Host build requirements

The current AOSP requirements page specifies:
- 64-bit x86 workstation (not an ARM laptop/phone)
- 64-bit Linux
- At least 400 GB free disk space
- Minimum 64 GB RAM

This is the official AOSP recommendation for a full current-source build, not a guarantee that every custom ROM build has identical resource needs. A practical workstation should use a fast SSD/NVMe and reliable broadband. A Windows PC can be used only as a host for a supported Linux environment; the Pixel phone itself is not a practical AOSP build machine.

Reference: https://source.android.com/docs/setup/start/requirements

## Next technical gates

1. Confirm the exact model/build fingerprint on the user's Pixel 10a without changing device state.
2. Download and preserve the matching official factory image and checksum on the build host.
3. Inspect official kernel source and matching branch for that build.
4. Locate and audit maintained device configuration sources; do not assume a device tree is complete or suitable merely because it exists.
5. Audit vendor blobs, licensing, AVB, dynamic partitions, boot/recovery and OTA requirements.
6. Only then choose a stable AOSP manifest and begin the first source sync/build.

## Safety rules

- No bootloader unlock, wipe, flash, or partition changes during research.
- Keep the exact matching stock factory image and checksum.
- Do not publish flash commands until the image and recovery process are validated on the exact model.
- Never commit private signing keys, device identifiers, logs containing personal data, or proprietary vendor files without a license review.
