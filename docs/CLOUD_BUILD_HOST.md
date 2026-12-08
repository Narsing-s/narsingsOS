# Cloud Linux Build Host

This guide is for developing NarsingOS from a phone while running the heavy build on a separate Linux x86_64 cloud machine.

## Important: no cloud server is provisioned yet

This repository does not have cloud-provider credentials, a billing authorization, or a configured remote runner. Do not enter payment details or create a paid instance without reviewing the provider's current price, storage charges, data-transfer charges, and shutdown policy.

GitHub-hosted Actions runners are suitable for lightweight repository checks. They are not suitable for a complete AOSP build: Google's current AOSP guidance specifies a 64-bit x86 machine, at least 64 GB RAM, and 400 GB free disk space. See [official AOSP build requirements](https://source.android.com/docs/setup/start/requirements).

## Recommended machine profile

For a first serious build host, target:

- Linux x86_64 (Ubuntu LTS is a practical choice)
- 64 GB RAM minimum
- 500 GB or larger fast SSD/NVMe volume (400 GB free is the documented minimum; extra headroom is useful)
- Modern multi-core CPU
- Reliable high-bandwidth internet
- Persistent disk or snapshot support so source checkout and build cache survive restarts

A smaller machine may be useful for editing, source inspection, and lightweight tests, but should not be treated as a reliable full AOSP build host.

## Phone-only workflow

1. Open this repository in the GitHub mobile app or browser.
2. Review and edit source/docs using GitHub's web editor.
3. Let the `Project checks` workflow validate repository basics on pushes and pull requests.
4. When a suitable cloud host is approved and available, register it as a **self-hosted GitHub Actions runner** for this repository using GitHub's official runner instructions.
5. Apply the label `narsingos-build` to that runner and verify it is online before enabling any build job.
6. Run `scripts/check-build-host.sh` on the cloud host before checking out AOSP sources.

Official runner setup: https://docs.github.com/en/actions/how-tos/manage-runners/self-hosted-runners/add-runners

## Host preflight

From a Linux terminal, after cloning this repository:

```bash
bash scripts/check-build-host.sh
```

The script checks Linux, x86_64, RAM, free disk space, and Git. It does not install packages, download Android source, access the phone, or flash anything.

## Cost and security controls

- Prefer an on-demand instance with a persistent disk; stop the compute instance when not building.
- Check whether persistent disks continue billing while compute is stopped.
- Never store cloud credentials, GitHub personal access tokens, signing keys, or private keys in this repository.
- Use a narrowly scoped GitHub runner registration token and follow GitHub's runner security guidance.
- Do not run untrusted pull-request code on a privileged self-hosted runner.
- Keep signing keys offline or in a dedicated secret-management system; never expose them to ordinary CI.
- Do not attach the Pixel 10a or enable USB flashing as part of this initial setup.

## What is still blocked

A cloud host alone does not make a Pixel 10a ROM build possible. We still need to pin the exact stock build fingerprint, verify matching kernel source and device configuration, audit vendor components and licenses, and select a compatible stable AOSP baseline. See [Pixel 10a research](PIXEL_10A_RESEARCH.md).
