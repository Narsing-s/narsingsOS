#!/usr/bin/env bash
set -euo pipefail

MIN_RAM_GIB=64
MIN_DISK_GIB=400

fail=0
say() { printf '%s\n' "$*"; }
check() {
  local label="$1" ok="$2" detail="$3"
  if [[ "$ok" == "yes" ]]; then
    say "[PASS] $label — $detail"
  else
    say "[FAIL] $label — $detail"
    fail=1
  fi
}

if [[ "$(uname -s)" == "Linux" ]]; then
  say "[PASS] Operating system — Linux"
else
  check "Operating system" no "AOSP build host must run Linux; detected $(uname -s)"
fi

arch="$(uname -m)"
if [[ "$arch" == "x86_64" ]]; then
  check "CPU architecture" yes "$arch"
else
  check "CPU architecture" no "AOSP requires 64-bit x86; detected $arch"
fi

if command -v nproc >/dev/null 2>&1; then
  say "[INFO] Logical CPU threads — $(nproc)"
fi

if command -v free >/dev/null 2>&1; then
  ram_kib="$(awk '/^MemTotal:/ {print $2}' /proc/meminfo)"
  ram_gib=$((ram_kib / 1024 / 1024))
  if (( ram_gib >= MIN_RAM_GIB )); then
    check "RAM" yes "${ram_gib} GiB (minimum ${MIN_RAM_GIB} GiB)"
  else
    check "RAM" no "${ram_gib} GiB available; official AOSP guidance asks for at least ${MIN_RAM_GIB} GiB"
  fi
else
  check "RAM" no "free command unavailable"
fi

disk_kib="$(df -Pk . | awk 'NR==2 {print $4}')"
disk_gib=$((disk_kib / 1024 / 1024))
if (( disk_gib >= MIN_DISK_GIB )); then
  check "Free disk space" yes "${disk_gib} GiB (minimum ${MIN_DISK_GIB} GiB)"
else
  check "Free disk space" no "${disk_gib} GiB available; reserve at least ${MIN_DISK_GIB} GiB for checkout and build"
fi

if command -v git >/dev/null 2>&1; then
  say "[PASS] Git — $(git --version)"
else
  check "Git" no "Git is not installed"
fi

if command -v repo >/dev/null 2>&1; then
  say "[PASS] Repo tool — $(repo version 2>/dev/null | head -n1 || true)"
else
  say "[INFO] Repo tool — not installed yet (install after host approval)"
fi

if (( fail == 0 )); then
  say ""
  say "Host passes the basic AOSP hardware gate. This does not verify Pixel 10a sources or guarantee a successful ROM build."
else
  say ""
  say "Host is not ready for a full AOSP build. Do not start a source checkout/build on this machine."
  exit 1
fi
