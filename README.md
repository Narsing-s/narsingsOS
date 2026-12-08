# NarsingOS

**An independent, AOSP-based Android distribution for Google Pixel 10a.**

NarsingOS is a community-driven Android operating system project focused on a distinctive user experience, privacy, security, accessibility, reliability, and thoughtful performance.

> **Current status: Planning / bring-up preparation.**
> This repository does not yet contain a bootable ROM, device tree, kernel, vendor implementation, or installable images. Pixel 10a hardware support must be established and validated before any flashing instructions are published.

## Target device

- Device: Google Pixel 10a
- Device codename: `stallion` (confirmed by Google's factory-image listing and independent device-maintainer references)
- Architecture: ARM64
- Base: Android Open Source Project (AOSP), with a compatible supported Android release
- Initial objective: reproducible source setup and device-support research, followed by a verified bring-up

## Project principles

1. Preserve user data and the ability to return to the stock OS.
2. Never claim hardware support without test evidence.
3. Use device-specific sources; never reuse Xiaomi Mido configurations for Pixel.
4. Respect AOSP, Linux kernel, firmware, and vendor licensing requirements.
5. Keep builds reproducible, auditable, and signed.
6. Publish clear installation, recovery, and known-issues documentation only after validation.

## Planned components

- AOSP platform and product configuration
- Pixel 10a device configuration (only after verified source discovery)
- Compatible kernel source and configuration
- Required proprietary vendor components, handled according to their licenses
- NarsingOS system UI, settings, apps, and branding
- Build automation, tests, release signing, and OTA infrastructure

## Development phases

See [ROADMAP.md](docs/ROADMAP.md), [device support notes](docs/DEVICE_SUPPORT.md), and [Pixel 10a research](docs/PIXEL_10A_RESEARCH.md).

## Free phone-managed development\n\nUse [the free Codespaces setup guide](docs/FREE_DEVELOPMENT.md) for lightweight editing and research from a phone. The repository includes a 2-core development-container configuration. Use only included free quota and cancel if GitHub displays a payment prompt. This environment is not powerful enough to compile AOSP.\n\nFor future capable build hosts, see [the cloud Linux build-host guide](docs/CLOUD_BUILD_HOST.md). GitHub Actions currently runs lightweight repository checks only; it does not compile a ROM or provision cloud infrastructure.\n\n## Safety

Do not flash experimental images on a daily-use phone. Bootloader unlocking and flashing can erase data, affect device security, and make a device unusable if images are incorrect. No image from this repository should be considered safe to install until it is explicitly marked as tested for the exact device/build.

## Contributing

All device support claims must include source references and test evidence. See [CONTRIBUTING.md](CONTRIBUTING.md).

## License

Licensing will be defined per component after upstream sources and applicable license obligations are reviewed. Do not assume one license covers all Android, kernel, firmware, or vendor components.
