# Reconstruction checklist

- [x] Verify APK identity and extract Android artifacts
- [x] Document entry points and initial class mappings
- [x] Reconstruct trivial data/remote and data/local model data classes as records
- [x] Reconstruct remaining non-trivial model classes (ApiResponse, Canal, DownloadEntity, multi-constructor DTOs)
- [x] Classify generated and TypeToken support sources in docs/unmapped-source-review.md
- [x] Reconstruct HistoryDao, UserInteractionDao, AppDatabase and AdsObject
- [ ] Reconstruct deferred app classes (PictaApp, activities, services, BootReceiver) after mapping their obfuscated dependencies
- [x] Trace updateNotifications in smali
- [x] Map UserInteractionDao operations
- [x] Review radio playback lifecycle
- [ ] Review remaining Java inventory against smali
- [ ] Validate reconstructed behavior in an isolated runtime
