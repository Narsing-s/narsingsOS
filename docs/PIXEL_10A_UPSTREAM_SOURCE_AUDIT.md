# Pixel 10a Upstream Source Audit

Last checked: 2026-12-08

## Outcome

A maintained Pixel 10a (`stallion`) device configuration exists in the LineageOS source organization. This materially reduces initial device-tree discovery work, but it does not prove that an independent NarsingOS build is bootable or that all source/license requirements have been satisfied.

## Verified upstream repositories

| Role | Repository | Branch / observed data |
|---|---|---|
| Pixel 10a device configuration | https://github.com/LineageOS/android_device_google_stallion | `lineage-24.0` |
| Shared Tensor G4 platform configuration | https://github.com/LineageOS/android_device_google_zumapro | Referenced by device dependencies |
| Pixel 10a kernel prebuilts | https://github.com/LineageOS/android_device_google_stallion-kernels | `lineage-24.0` |
| Google GS 6.1 kernel manifest | https://github.com/LineageOS/android_kernel_google_gs-6.1_manifest | `lineage-24.0` |
| Google GS 6.1 kernel device build definitions | https://github.com/LineageOS/android_kernel_google_gs-6.1_devices | `lineage-24.0` |

These are upstream references, not copies or endorsements. Review each repository's license, commit history, maintainers, branch state and applicable contribution terms before importing or redistributing code.

## Findings from source inspection

The LineageOS Pixel 10a device tree's `lineage.dependencies` currently declares:

- `android_device_google_zumapro` -> `device/google/zumapro`
- `android_device_google_stallion-kernels` -> `device/google/stallion-kernels`

Its product makefiles include an AOSP product and a LineageOS product. The LineageOS product inherits the AOSP device product and a vendor makefile under `vendor/google/stallion`.

The LineageOS device product currently identifies Android 17 build `CP3A.261005.005` in its build-property overrides. **This is upstream build metadata, not the build fingerprint collected from the user's phone.** Do not assume it matches the user's installed firmware.

The LineageOS kernel manifest uses the Google GS 6.1 kernel source family and includes a kernel common tag `android14-6.1-2026-03_r26`. This is evidence for the referenced LineageOS branch only; the exact stock kernel release and matching firmware must still be checked against the user's device.

## Candidate source strategy

1. Keep the LineageOS `lineage-24.0` device tree as a reference candidate, not a blind copy.
2. Identify the exact stable Android/AOSP base and matching firmware for the user's installed Pixel 10a build.
3. Inspect the exact upstream commit IDs and all dependency revisions; pin them in a manifest only after compatibility review.
4. Determine how the `vendor/google/stallion` components are generated and verify extraction rules and redistribution restrictions. Do not commit proprietary blobs without legal review.
5. Review the shared `zumapro` configuration for common hardware assumptions and Pixel 10a-specific overrides.
6. Confirm kernel source, kernel prebuilts, module ABI, boot image layout and AVB requirements for the exact firmware.
7. Build on a suitable x86_64 Linux host, then test on a spare/test device or after a user-approved backup and recovery plan.

## Not yet verified

- Exact installed build fingerprint and security patch level of the user's phone.
- Matching official Google factory image and checksum.
- Exact stock kernel release and kernel source commit.
- Vendor blob extraction completeness and licensing.
- Build success from a clean, pinned manifest.
- Boot, recovery, radio, camera, fingerprint, encryption and OTA functionality.

## Safety and licensing

Do not unlock the bootloader, wipe data, flash partitions or sideload experimental images during this research stage. Google factory images are for restoring personal devices and are subject to Google's stated terms; do not redistribute them in this repository. Preserve upstream copyright notices and licenses for all source-derived work.
