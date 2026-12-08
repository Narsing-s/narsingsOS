# Android permission policy

The NarsingOS Companion prototype follows a fail-closed permission policy.

## Current baseline

- The Android manifest declares no permissions.
- In particular, it has no `INTERNET`, location, camera, microphone, contacts, SMS, phone, or storage permission.
- The reviewed allowlist is `config/android-permissions-allowlist.txt` and is intentionally empty.

## Change process

A permission must not be added casually. Before proposing one:

1. Explain the user-visible feature that requires it and why a less-privileged alternative is insufficient.
2. Document what data is accessed, when access occurs, where data goes, retention, and how the user can revoke access.
3. Identify whether data leaves the device. Remote AI or network features require a separate explicit privacy design and must remain off by default.
4. Obtain maintainer/user approval before adding the exact permission to the reviewed allowlist.
5. Add or update automated tests and verify the manifest and allowlist match.

The CI guard parses the Android XML manifest and compares every declared permission with the allowlist. It fails on unreviewed permissions, missing approvals, stale allowlist entries, malformed XML, or unreadable policy files. The allowlist is not a substitute for review.

This guard applies to the current companion manifest. ROM/system permission policy will require separate review as platform bring-up progresses.
