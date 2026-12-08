# Phone-only development workflow

You can help with NarsingOS using only your Pixel 10a and the GitHub mobile app/browser. No Bash, terminal, ADB, root access or computer is required for the research steps below.

## What you can safely share

Open Android Settings and look at:

1. **Settings → About phone**: confirm the device is Pixel 10a.
2. **Settings → About phone → Android version**: note the Android version and Android security update date.
3. If visible, note the **Build number** shown on the Android version screen.

You may type those three values into a GitHub issue or share them with the project maintainer. A screenshot is also acceptable, but crop out personal details such as IMEI, serial number, phone number, email address and device identifiers.

## What not to do

- Do not enable OEM unlocking for this project.
- Do not unlock the bootloader, root the phone, install a custom recovery or flash an image.
- Do not factory-reset or wipe the device.
- Do not install experimental APKs or ROM images from this repository.
- Do not paste ADB output that contains serial numbers or other device identifiers.

## What can be done from the phone

- Read project documentation and review the roadmap.
- Report the Android version, security patch date and build number from Settings.
- Open the project pull request and review proposed changes.
- Report feature ideas and bugs through GitHub Issues.

## What cannot be verified without a development host or test device

The phone-only Settings values are useful for narrowing the firmware baseline, but they are not a complete substitute for the full build fingerprint, kernel release, partition/AVB inspection or a clean build. A real ROM build and hardware validation still require a suitable development host and a controlled test/recovery setup.

The current Pixel 10a remains your daily-use phone. NarsingOS development must not put its data or availability at risk.
