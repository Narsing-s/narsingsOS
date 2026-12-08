import tempfile
import unittest
from pathlib import Path

from scripts.check_android_permissions import check

MANIFEST = """<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android">
{permissions}
</manifest>
"""
INTERNET = '<uses-permission android:name="android.permission.INTERNET" />'
CAMERA = '<uses-permission android:name="android.permission.CAMERA" />'

class PermissionGuardTests(unittest.TestCase):
    def run_check(self, permissions: str, allowlist: str = "") -> list[str]:
        with tempfile.TemporaryDirectory() as directory:
            root = Path(directory)
            manifest = root / "AndroidManifest.xml"
            approved = root / "allowlist.txt"
            manifest.write_text(MANIFEST.format(permissions=permissions), encoding="utf-8")
            approved.write_text(allowlist, encoding="utf-8")
            return check(manifest, approved)

    def test_empty_manifest_matches_empty_allowlist(self):
        self.assertEqual(self.run_check(""), [])

    def test_unreviewed_internet_permission_is_rejected(self):
        self.assertEqual(self.run_check(INTERNET), ["android.permission.INTERNET"])

    def test_unreviewed_camera_permission_is_rejected(self):
        self.assertEqual(self.run_check(CAMERA), ["android.permission.CAMERA"])

    def test_explicitly_reviewed_permission_matches(self):
        self.assertEqual(self.run_check(CAMERA, "android.permission.CAMERA\n"), [])

    def test_stale_allowlist_entry_is_rejected(self):
        self.assertEqual(self.run_check("", "android.permission.CAMERA\n"), ["android.permission.CAMERA"])

if __name__ == "__main__":
    unittest.main()
