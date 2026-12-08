#!/usr/bin/env bash
# Read-only Pixel device facts for NarsingOS bring-up. Does not print serial/IMEI.
set -euo pipefail

if ! command -v adb >/dev/null 2>&1; then
  echo "ERROR: Android Debug Bridge (adb) is not installed." >&2
  exit 1
fi

state="$(adb get-state 2>/dev/null || true)"
if [[ "$state" != "device" ]]; then
  echo "ERROR: No authorized Android device found."
  echo "Connect the Pixel with USB debugging enabled and approve the computer's RSA prompt."
  echo "This script does not unlock, wipe, flash, or modify the device."
  exit 2
fi

getprop_value() {
  local prop="$1"
  adb shell getprop "$prop" | tr -d '\r'
}

printf 'NarsingOS read-only device report\n'
printf '%s\n' '-------------------------------'
printf 'Manufacturer: %s\n' "$(getprop_value ro.product.manufacturer)"
printf 'Model: %s\n' "$(getprop_value ro.product.model)"
printf 'Device codename: %s\n' "$(getprop_value ro.product.device)"
printf 'Product: %s\n' "$(getprop_value ro.product.name)"
printf 'Android release: %s\n' "$(getprop_value ro.build.version.release)"
printf 'SDK: %s\n' "$(getprop_value ro.build.version.sdk)"
printf 'Build ID: %s\n' "$(getprop_value ro.build.id)"
printf 'Build fingerprint: %s\n' "$(getprop_value ro.build.fingerprint)"
printf 'Security patch: %s\n' "$(getprop_value ro.build.version.security_patch)"
printf 'Kernel release: %s\n' "$(adb shell uname -r | tr -d '\r')"
printf '\nNo serial number, IMEI, phone number, or user files are read.\n'
