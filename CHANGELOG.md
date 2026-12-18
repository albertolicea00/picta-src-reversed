# Changelog

## 2026-12-17 — Picta - v2.2.5-beta.apk — SHA-256: `bc3bfa651c239e70a4d05a530c9146e9c03a6d11c1a9c1d8fe761f3bbac82348`

- Reconstructed 112 Kotlin data classes from data/remote/model and data/local/model as Java records with Gson serialized names and constructor null checks.
- Added one mappings/classes.json entry per reconstructed class. Compiled all records with javac 17 against a local Gson annotation stub.
- Left 10 non-trivial model classes and 4 TypeToken subclasses in data/local/preferences unreconstructed. TODO.md lists the follow-up.

## 2026-12-16 — Picta - v2.2.5-beta.apk — SHA-256: `bc3bfa651c239e70a4d05a530c9146e9c03a6d11c1a9c1d8fe761f3bbac82348`

- Added the security analysis and linked it from the project overview.
- Extracted 142 application Java files, manifest, resources and assets. Archived local smali.
- Documented Android entry points and mapped 1 initial Java reconstructions.
- Added verification, search, progress and inventory tooling and cross-repository links.
- Excluded local analysis outputs, signing files and compiled artifacts from Git.
- Limited tracked resources to base Android XML and selected text assets. Full decoded resources remain local.
