# Repository guide

- Study Picta (`cu.picta.android`). Keep raw JADX files in src/ and reviewed Java in app/src/main/java/.
- Read [architecture](docs/architecture.md) for scope, evidence and decompiler limits.
- [Security analysis](docs/security.md) documents Android permissions, configuration and review limits.
- [Unmapped source review](docs/unmapped-source-review.md) classifies src/ files that have no clean reconstruction as generated, support or deferred.
- Keep APKs, full JADX exports and smali archives local. Record class links in mappings/classes.json.
- Update TODO.md and run make inventory after reconstruction changes.
- Add dated CHANGELOG.md entries with APK filename and SHA-256. Link new docs here.
