# NarsingOS Development Roadmap

## Phase 0 — Project foundation
- [x] Create official GitHub repository
- [x] Define project scope and safety principles
- [x] Verify Pixel 10a identity and codename
- [x] Define product pillars: AI, privacy and performance
- [x] Document consent-first AI and privacy architecture
- [x] Define community transparency and contribution approach
- [ ] Select compatible stable AOSP baseline after exact-build/source audit
- [x] Document a safe phone-only method to report Android version, security patch and build number
- [ ] Record exact installed device build fingerprint

## Phase 1 — Device research and source audit
- [x] Locate a maintained Pixel 10a device tree
- [x] Identify the declared shared platform and device-kernel dependencies
- [x] Locate the matching LineageOS Google GS 6.1 kernel manifest and device build definitions
- [x] Document upstream source findings and limitations
- [ ] Confirm user's exact installed build fingerprint and security patch
- [ ] Match official Google factory image and checksum
- [ ] Verify stock kernel release and matching official source revision
- [ ] Audit vendor components, extraction process and licensing
- [ ] Pin exact upstream commits and compatible manifest
- [ ] Record partition layout, boot chain, AVB and OTA constraints
- [ ] Establish hardware support matrix with evidence

## Phase 2 — Free build infrastructure
- [x] Configure lightweight repository checks on GitHub Actions
- [x] Document free Codespaces guardrails
- [x] Add a read-only Pixel device facts collector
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
- [x] Define a low-risk companion app track that runs as a normal Android app
- [x] Specify first-release privacy checkup and consent-first AI requirements
- [x] Create the first native Android companion dashboard prototype
- [x] Add state-aware TalkBack description for the local-only AI preference and 48dp action-button targets
- [x] Add Android security settings shortcut without changing device settings
- [x] Add contextual TalkBack descriptions to action buttons
- [x] Build debug APK and SHA-256 checksum in GitHub Actions
- [x] Add a privacy-minimal manifest and a free GitHub Actions debug-build workflow
- [ ] Build and test the companion app on supported Android versions
- [ ] Verify all Android Settings shortcuts on Pixel 10a
- [ ] Branding, boot animation and wallpapers
- [ ] Accessible launcher and system UI customizations
- [ ] Privacy dashboard based on accurate Android permission data
- [x] Add an unprivileged offline assistant preview with an in-memory scratchpad and live text counts (no model connected)
- [x] Add a read-only device snapshot for model, Android version, security patch and battery status
- [x] Add quick links to Display, Sound, Wi-Fi, Storage and Accessibility settings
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
