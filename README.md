# NarsingOS

**Your Phone. Your Intelligence. Your Freedom.**

An independent, AOSP-based Android distribution for Google Pixel 10a, built around **AI, privacy and performance**.

NarsingOS is intended for everyday users, with transparent engineering, accessible design, local-first intelligence and measured performance. It is community-driven and independent of Google.

> **Current status: Foundation and device bring-up research.** This repository does not yet contain a bootable ROM or validated Pixel 10a system image. Do not flash anything from this project.

## Product direction

- **Useful AI:** consent-based assistant features, local-first where practical, with clear controls over any remote processing.
- **Privacy:** understandable permission controls, least privilege, no hidden analytics and explicit data-flow disclosure.
- **Performance:** responsive UI, predictable background work and repeatable battery/thermal measurements.

Read [the product vision](docs/PRODUCT_VISION.md), [AI and privacy architecture](docs/AI_PRIVACY_ARCHITECTURE.md), and [community plan](docs/COMMUNITY.md).

## Target device

- Device: Google Pixel 10a
- Device codename: `stallion`
- SoC: Google Tensor G4
- Architecture: ARM64
- Base: AOSP, on a stable release with verified matching device and firmware sources

See [device support notes](docs/DEVICE_SUPPORT.md), [upstream source audit](docs/PIXEL_10A_UPSTREAM_SOURCE_AUDIT.md), [Pixel 10a research](docs/PIXEL_10A_RESEARCH.md), and [implementation plan](docs/PIXEL_10A_IMPLEMENTATION_PLAN.md). Kernel and vendor source selection remains gated on exact-build verification.

## Project principles

1. Preserve user data and a documented route back to stock.
2. Never claim hardware support without test evidence.
3. Use device-specific sources; never reuse Xiaomi Mido configurations for Pixel.
4. Respect AOSP, Linux kernel, firmware and vendor licensing.
5. Keep builds reproducible, auditable and signed.
6. Publish installation, recovery and known-issues documentation only after validation.
7. Keep development infrastructure free; do not create paid resources without explicit owner approval.

## Development status

See [ROADMAP.md](docs/ROADMAP.md) for milestones and release gates. If you are contributing from your phone, see the [phone-only workflow](docs/PHONE_ONLY_WORKFLOW.md). The [companion app specification](docs/COMPANION_APP_SPEC.md) defines the first user-facing feature track. An early native Android prototype is now in [companion-android](companion-android/README.md); it is separate from the ROM. GitHub Actions builds a debug APK and SHA-256 checksum, but the app has not yet been physically tested on a Pixel 10a.

### Free development

Use [the free Codespaces setup guide](docs/FREE_DEVELOPMENT.md) for lightweight editing and research. Select only a free 2-core environment within included quota; cancel if GitHub displays a payment prompt. A small Codespace is not powerful enough to compile AOSP.

GitHub Actions runs lightweight repository checks only. No paid cloud host, runner, storage, domain or API is provisioned by this project.

## Safety

Do not flash experimental images on a daily-use phone. Bootloader unlocking and flashing can erase data, affect device security and make a device unusable if images are incorrect. No image from this repository should be considered safe to install until it is explicitly marked as tested for the exact device/build. Do not unlock, erase, flash or change critical partitions as part of repository setup.

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md) and [community guidelines](docs/COMMUNITY.md). Device support claims must include source references and test evidence.

## License

Licensing will be defined per component after upstream sources and applicable license obligations are reviewed. Do not assume one license covers all Android, kernel, firmware or vendor components.
