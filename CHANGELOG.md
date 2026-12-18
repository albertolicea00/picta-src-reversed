# Changelog

## 2026-12-17 — Picta - v2.2.5-beta.apk — SHA-256: `bc3bfa651c239e70a4d05a530c9146e9c03a6d11c1a9c1d8fe761f3bbac82348`

- Reconstructed ApiResponse, ActivatePerfilRequest, Detalles, EditUserRequest, PaymentData and WebSocketPaymentMessage as records. Their Kotlin default constructors became explicit no-arg constructors.
- Reconstructed Canal and DownloadEntity as final classes. Canal keeps its private raw fields behind computed getters. DownloadEntity keeps its mutable fields and the R8-specialized copy helper.
- Reconstructed the DownloadDao interface with Continuation, Flow and Unit, which were identified from smali.
- Added docs/unmapped-source-review.md and linked it from AGENTS.md. It classifies R.java and AppDatabase_Impl as generated and seven Gson TypeToken subclasses as support code, and it lists 11 deferred classes with their blockers.
- Compiled all 122 clean files with javac 17 (`-proc:none`) against android-36, Gson 2.10.1, kotlin-stdlib 2.3.20 and kotlinx-coroutines-core-jvm 1.9.0. No stubs were needed.
- Reconstructed HistoryDao, UserInteractionDao and AppDatabase. DAO method names come from the SQL in the generated impls `yd2` and `ip6`. AppDatabase extends RoomDatabase (`s85`).
- Reconstructed AdsObject with Gson (`fb2`), kotlin.Lazy (`xz2`) and OkHttp. The nested item class `a` is now `ADSItem`.
- Documented the DAO operations, the smali trace of `DownloadForegroundService.updateNotifications` and the RadioService lifecycle in docs/architecture.md. Updated the deferred entries in docs/unmapped-source-review.md.
- Compiled all 126 clean files with javac 17 (`-proc:none --release 17`) against android-36, Gson 2.11.0, kotlin-stdlib 2.3.20, kotlinx-coroutines-core-jvm 1.10.2, room-runtime-android 2.8.5, OkHttp 4.12.0 and Okio 3.6.0. No stubs were needed.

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
