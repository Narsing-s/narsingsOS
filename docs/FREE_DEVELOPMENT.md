# Free development setup

This project is configured for lightweight development in GitHub Codespaces.
Use it for source editing, device-support research, scripts, and repository checks.

## Cost safeguards

- Personal GitHub Free accounts currently include 120 core-hours and 15 GB-month of Codespaces storage. A 2-core machine uses 2 core-hours per active hour, so that is up to 60 active hours if you use no other Codespaces compute.
- Choose the **2-core** machine option. Verify the current allowance in your billing settings because GitHub can change plan allowances.
- Check the current included core-hour and storage allowance in GitHub account billing/settings before creating a Codespace; allowances can change.
- Stop the Codespace when finished and delete it when it is no longer needed.
- Do not upgrade, enable paid usage, raise spending limits, or select a paid machine.
- If GitHub displays a payment prompt or says the session will be billed, cancel and use the GitHub web editor instead.
- If no payment method is configured, GitHub says Codespaces use is blocked when the included quota is exhausted. If a payment method is configured, excess use can be billed. This repository cannot enforce your account billing limit.

## Create from a phone

1. Open https://github.com/Narsing-s/narsingsOS.
2. Tap **Code**, then **Codespaces**.
3. Select **Create codespace on main**.
4. If asked for a machine size, select **2 cores** only.
5. Confirm GitHub shows that the session is covered by your included free quota. If a payment or paid-usage prompt appears, do not continue.
6. Wait for VS Code in the browser to open. The setup script installs a few lightweight tools.

## What this environment supports

- Edit Markdown, YAML, JSON, and shell scripts.
- Run lightweight repository validation.
- Inspect Git history and prepare device-support research.
- Use the Android `repo` launcher for learning and manifest preparation, subject to disk and network limits.

## Full AOSP build limitation

A free 2-core Codespace is **not** a full AOSP build machine. It does not meet this project's previously documented target of roughly 64 GB RAM and 400 GB free disk. Do not attempt a full Android platform build here; it is likely to run out of memory, storage, or included quota.

This setup does not produce a bootable NarsingOS image. It does not unlock, wipe, flash, or modify your Pixel.

## Run lightweight checks

```bash
bash -n scripts/check-build-host.sh
python3 -m json.tool .devcontainer/devcontainer.json >/dev/null
```

The host preflight script may report that this small environment is unsuitable for a full AOSP build. That is expected.

## Phone-only fallback

If Codespaces is unavailable or asks for payment, edit files with GitHub's browser editor and use the free public-repository Actions checks. Do not create a cloud VM or other paid resource.
