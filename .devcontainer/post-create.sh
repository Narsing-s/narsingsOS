#!/usr/bin/env bash
set -euo pipefail

echo "Preparing the lightweight NarsingOS development environment..."

if command -v sudo >/dev/null 2>&1; then
  sudo apt-get update
  sudo apt-get install -y --no-install-recommends bc jq ripgrep shellcheck unzip zip
fi

mkdir -p "$HOME/.local/bin"
if ! command -v repo >/dev/null 2>&1 && [ ! -x "$HOME/.local/bin/repo" ]; then
  curl -fsSL https://storage.googleapis.com/git-repo-downloads/repo -o "$HOME/.local/bin/repo"
  chmod a+rx "$HOME/.local/bin/repo"
fi

if ! grep -q 'HOME/.local/bin' "$HOME/.bashrc" 2>/dev/null; then
  echo 'export PATH="$HOME/.local/bin:$PATH"' >> "$HOME/.bashrc"
fi

echo "Lightweight development tools are ready."
echo "This container is for source editing and research, NOT full AOSP compilation."
echo "Never store signing keys, passwords, or private tokens in the repository."
