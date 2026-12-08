# Pixel 10a Research Notes

Last reviewed: 2026-12-08

## Confirmed identity

- Google Pixel 10a.
- Device codename: `stallion`.
- Tensor G4 shared platform codename referenced by upstream device sources: `zumapro`.
- ARM64 device.

References:
- Google Pixel factory images: https://developers.google.com/android/images
- LineageOS Pixel 10a device page: https://lineageos.github.io/lineage_wiki/devices/stallion/
- LineageOS Pixel 10a device source: https://github.com/LineageOS/android_device_google_stallion/tree/lineage-24.0

## Device source discovery

The LineageOS `android_device_google_stallion` repository exists on branch `lineage-24.0`. Its `lineage.dependencies` file declares:
- `android_device_google_zumapro` at `device/google/zumapro`
- `android_device_google_stallion-kernels` at `device/google/stallion-kernels`

The device tree has AOSP and LineageOS product makefiles. Its LineageOS product metadata references Android 17 and build `CP3A.261005.005`. This is upstream build metadata only and is not evidence of the build installed on the user's phone.

The matching LineageOS kernel manifest repository is `android_kernel_google_gs-6.1_manifest`, branch `lineage-24.0`. Its manifest uses a Google common kernel tag in the Android 14 6.1 family and includes a stallion kernel build script in the kernel device definitions repository.

References:
- Device tree: https://github.com/LineageOS/android_device_google_stallion/tree/lineage-24.0
- Shared Tensor G4 configuration: https://github.com/LineageOS/android_device_google_zumapro
- Device kernel prebuilts: https://github.com/LineageOS/android_device_google_stallion-kernels/tree/lineage-24.0
- Kernel manifest: https://github.com/LineageOS/android_kernel_google_gs-6.1_manifest/tree/lineage-24.0
- Kernel device build definitions: https://github.com/LineageOS/android_kernel_google_gs-6.1_devices/tree/lineage-24.0

## Baseline decision

Use LineageOS `lineage-24.0` as the first device-tree research candidate because it contains Pixel 10a product configuration and dependencies. Do not yet adopt it as the NarsingOS build baseline. Before pinning source revisions, confirm the user's installed build fingerprint, stable Android release compatibility, factory firmware, kernel release, vendor components, licenses, AVB and OTA requirements.

## Build host

A complete AOSP build needs a capable 64-bit x86_64 Linux host, substantial memory and free disk space. GitHub Actions and a small free Codespace are for lightweight checks and editing, not a full platform build. No paid build host may be provisioned without explicit approval.

Reference: https://source.android.com/docs/setup/start/requirements

## Next gates

1. Collect the user's Pixel 10a build fingerprint and Android security patch level using read-only commands.
2. Match it to the official Google factory image and checksum.
3. Inspect the stock kernel release and corresponding official source.
4. Audit upstream device, shared platform, kernel and vendor dependencies, including license terms.
5. Pin exact commits and manifest revisions.
6. Only then begin source synchronization and a clean build on a suitable host.

## Safety

No bootloader unlock, wipe, flash or partition changes during research. Do not publish flashing instructions until exact-device validation and a recovery plan exist.
