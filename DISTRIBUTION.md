# Distribution artifacts

For every distribution version, keep the final installable packages in `dist/<version>/` at the project root.

Copy each finished artifact there as soon as it is generated, or at the latest before pausing for the day. Include all final formats produced for that version: `.deb`, `.rpm`, `.exe`, `.msi`, `.msix`, `.apk`, and `.aab` as applicable. Keep filenames versioned and identify debug builds clearly. Do not copy stale or intermediate outputs as final release artifacts.

## 0.1.1

- `micro-phone_0.1.1_amd64.deb` — Linux desktop package.
- `micro-phone-0.1.1-github-debug.apk` — installable GitHub debug APK; not release-signed.
