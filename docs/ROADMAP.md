# NarsingOS Development Roadmap

## Phase 0 — Project foundation
- [x] Create official GitHub repository
- [x] Define project scope and safety principles
- [x] Verify Pixel 10a identity and codename
- [x] Define product pillars: AI, privacy and performance
- [x] Document consent-first AI and privacy architecture
- [x] Define community transparency and contribution approach
- [ ] Select compatible stable AOSP baseline after exact-build/source audit
- [ ] Record exact installed device build fingerprint

## Phase 1 — Device research and source audit
- [ ] Locate authoritative Google factory images and device documentation
- [ ] Identify official kernel source and matching kernel branch/configuration
- [ ] Determine whether a maintained Pixel 10a device tree exists
- [ ] Identify required vendor files and lawful extraction/source process
- [ ] Record partition layout, boot chain, AVB and update constraints
- [ ] Establish hardware support matrix with evidence

## Phase 2 — Free build infrastructure
- [x] Configure lightweight repository checks on GitHub Actions
- [x] Document free Codespaces guardrails
- [ ] Pin repo manifests and toolchain versions after source audit
- [ ] Add build scripts with strict preflight checks
- [ ] Record build provenance and checksums
- [ ] Confirm a suitable free build host exists before attempting a full AOSP build

## Phase 3 — Device bring-up
- [ ] Integrate verified device configuration
- [ ] Integrate compatible kernel and vendor components
- [ ] Build initial images
- [ ] Validate boot in a controlled test process
- [ ] Test display, touch, audio, camera, cellular, Wi-Fi, Bluetooth, GPS, NFC, fingerprint, sensors and charging
- [ ] Document failures and recovery procedures

## Phase 4 — NarsingOS experience
- [ ] Branding, boot animation and wallpapers
- [ ] Accessible launcher and system UI customizations
- [ ] Privacy dashboard based on accurate Android permission data
- [ ] Local-first assistant prototype as an unprivileged app
- [ ] Optional remote AI only with user-managed credentials and explicit data disclosure
- [ ] Battery and thermal-aware profiles validated by measurement
- [ ] Community feedback and feature voting

## Phase 5 — Release engineering
- [ ] Reproducible release builds
- [ ] Release signing and key custody documentation
- [ ] OTA update design and rollback safeguards
- [ ] Security update process
- [ ] Independent test checklist and release notes
- [ ] Alpha release only after device validation

## Non-negotiable release gates

- No unsupported device claims.
- No proprietary binaries committed without license review.
- No public flashing instructions before exact-device validation.
- No OTA rollout without signing, integrity checks and recovery strategy.
- No paid infrastructure without explicit owner approval.
- No AI feature may silently access or transmit private user data.
