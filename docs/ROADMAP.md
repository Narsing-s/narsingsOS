# NarsingOS Development Roadmap

## Phase 0 — Project foundation
- [x] Create official GitHub repository
- [x] Define project scope and safety principles
- [x] Verify Pixel 10a identity, codename, SoC and launch OS; collect exact installed build and resolve kernel branch before integration
- [ ] Select compatible AOSP baseline
- [x] Document official AOSP host requirements; reproducible setup still pending

## Phase 1 — Device research and source audit
- [ ] Locate authoritative Google factory images and device documentation
- [ ] Identify official kernel source and matching kernel branch/configuration
- [ ] Determine whether a maintained Pixel 10a device tree exists
- [ ] Identify required vendor files and lawful extraction/source process
- [ ] Record partition layout, boot chain, AVB and update constraints
- [ ] Establish hardware support matrix with evidence

## Phase 2 — Build infrastructure
- [ ] Prepare supported Linux build host
- [ ] Pin repo manifests and toolchain versions
- [ ] Add build scripts with strict checks
- [ ] Add CI for documentation, manifests and static validation
- [ ] Record build provenance and checksums

## Phase 3 — Device bring-up
- [ ] Integrate verified device configuration
- [ ] Integrate compatible kernel and vendor components
- [ ] Build initial images
- [ ] Validate boot in a controlled test process
- [ ] Test display, touch, audio, camera, cellular, Wi-Fi, Bluetooth, GPS, NFC, fingerprint, sensors and charging
- [ ] Document failures and recovery procedures

## Phase 4 — NarsingOS experience
- [ ] Branding, boot animation and wallpapers
- [ ] Launcher and system UI customizations
- [ ] Settings and privacy dashboard
- [ ] Accessibility and language improvements
- [ ] Battery and thermal-aware profiles
- [ ] Optional assistant features with explicit privacy controls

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
