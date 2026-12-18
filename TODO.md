# Reconstruction checklist

- [x] Verify APK identity and extract Android artifacts
- [x] Document entry points and initial class mappings
- [x] Reconstruct trivial data/remote and data/local model data classes as records
- [ ] Reconstruct remaining non-trivial model classes (ApiResponse, Canal, DownloadEntity, multi-constructor DTOs)
- [ ] Trace updateNotifications in smali
- [ ] Map UserInteractionDao operations
- [ ] Review radio playback lifecycle
- [ ] Review remaining Java inventory against smali
- [ ] Validate reconstructed behavior in an isolated runtime
