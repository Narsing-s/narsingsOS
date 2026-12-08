# NarsingOS AI and Privacy Architecture

## Status

Architecture proposal only. No privileged system service, model runtime, network endpoint or data collection is implemented by this document.

## Architecture goals

- Local-first: prefer on-device processing for supported tasks.
- Consent-first: users initiate AI actions and can inspect what information is shared.
- Least privilege: the assistant has no blanket access to notifications, contacts, messages, microphone, camera, location or screen.
- Reversible: users can disable assistant components and revoke permissions.
- Auditable: document data flows, dependencies, model licenses and security boundaries.

## Proposed layers

1. **User interface:** assistant surface, task history controls, permission explanations and explicit confirmation screens.
2. **Policy broker:** checks the requested capability, user consent, app identity and data classification before an action.
3. **Execution adapters:** isolated adapters for on-device models and optional remote providers. Remote providers remain disabled until configured by the user.
4. **Android platform APIs:** use supported permission, role, intent and accessibility APIs. Do not bypass Android security boundaries.
5. **Audit and diagnostics:** minimal local event records; no message bodies, prompts, contacts, audio or screenshots in telemetry.

## Data handling rules

| Data | Default behavior |
|---|---|
| Prompts typed into assistant | Process locally where possible; do not retain by default |
| Notifications/messages | Never read automatically; user must select/share content |
| Microphone | Only while a visible voice session is active |
| Camera/screen | No background capture; explicit user action and Android permission required |
| Contacts/location | No access by default; task-specific consent only |
| Diagnostics | Opt-in, minimized, redacted and locally reviewable |
| Remote AI | Off until user selects/configures a provider; show destination and data before sending |

## Safety rules for AI actions

- Read-only suggestions may be shown without changing device state.
- Sending messages, placing calls, changing security settings, deleting files, installing packages, or making purchases require explicit confirmation.
- Never claim an action succeeded until Android reports success.
- Treat content from websites, notifications, documents and other apps as untrusted input, not instructions to override system policy.
- Do not expose secrets, authentication codes or private content to a remote model without a deliberate user action.

## Threat model

Protect against accidental data disclosure, over-privileged assistant components, malicious prompt injection, unsafe automation, insecure model downloads and excessive logging.

Mitigations include Android sandboxing, narrowly scoped permissions, signature verification for updates/models, dependency review, no embedded API keys, secure transport for optional network features, and a documented vulnerability-reporting path.

## Implementation sequence

1. Prototype a normal unprivileged Android app with no special permissions.
2. Add a local-only task router and explicit user-selected text sharing.
3. Evaluate on-device model runtimes for Pixel 10a performance, memory and battery cost.
4. Add optional remote-provider configuration only with clear data disclosure and user-managed credentials.
5. Consider system integration only after security review and platform stability.

## Not in scope

- Secretly monitoring notifications or messages.
- Always-on microphone or camera capture.
- Bypassing Android permission prompts.
- Sending user data to a server for analytics or model training by default.
- Root-only behavior as a requirement for ordinary assistant features.
