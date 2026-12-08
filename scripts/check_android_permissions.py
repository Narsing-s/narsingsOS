#!/usr/bin/env python3
"""Fail closed when the companion manifest declares an unreviewed permission."""
from __future__ import annotations

import argparse
import sys
import xml.etree.ElementTree as ET
from pathlib import Path

ANDROID_NS = "{http://schemas.android.com/apk/res/android}"
PERMISSION_TAGS = {"uses-permission", "uses-permission-sdk-23", "uses-permission-sdk-m"}

def read_allowlist(path: Path) -> set[str]:
    entries = set()
    for raw in path.read_text(encoding="utf-8").splitlines():
        value = raw.split("#", 1)[0].strip()
        if value:
            if not value.startswith("android.permission."):
                raise ValueError(f"Invalid Android permission in allowlist: {value}")
            entries.add(value)
    return entries

def declared_permissions(manifest: Path) -> set[str]:
    root = ET.parse(manifest).getroot()
    return {
        element.attrib.get(ANDROID_NS + "name", "")
        for element in root.iter()
        if element.tag.rsplit("}", 1)[-1] in PERMISSION_TAGS
    } - {""}

def check(manifest: Path, allowlist: Path) -> list[str]:
    declared = declared_permissions(manifest)
    approved = read_allowlist(allowlist)
    return sorted(declared - approved) + sorted(approved - declared)

def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--manifest", type=Path, default=Path("companion-android/app/src/main/AndroidManifest.xml"))
    parser.add_argument("--allowlist", type=Path, default=Path("config/android-permissions-allowlist.txt"))
    args = parser.parse_args()
    try:
        differences = check(args.manifest, args.allowlist)
    except (OSError, ET.ParseError, ValueError) as exc:
        print(f"[FAIL] Permission policy could not be evaluated: {exc}", file=sys.stderr)
        return 2
    if differences:
        print("[FAIL] Manifest permissions and reviewed allowlist differ:")
        for permission in differences:
            print(f"  - {permission}")
        print("Review the data flow and update the policy only through an explicitly reviewed change.")
        return 1
    print("[PASS] Android manifest permissions match the reviewed allowlist.")
    return 0

if __name__ == "__main__":
    raise SystemExit(main())
