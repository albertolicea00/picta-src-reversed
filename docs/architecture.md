# Picta architecture

The application ID is `cu.picta.android`, while the launcher and application classes use `cu.picta.beta`. [PictaApp](../src/cu/picta/beta/PictaApp.java) initializes its generated component before registering activity lifecycle callbacks. The manifest separates radio playback and foreground downloads into two services.

[UserInteractionEntity](../src/cu/picta/beta/data/local/model/UserInteractionEntity.java) stores visit and playback flags independently. Its string representation supplies the seven field names used in the Java record. The record models the primary constructor and value semantics only. Kotlin default arguments and the original hash implementation remain outside this model.

JADX left a throwing stub in `DownloadForegroundService.updateNotifications`. Compare it with the method in `smali/smali/cu/picta/beta/service/DownloadForegroundService.smali` before inferring notification behavior.

## Extraction limits

JADX 1.5.6 reported 194 errors across the entire APK, including dependencies. Only the 142 Java files under `cu/` are inventoried. Obfuscated collaborators outside this namespace remain in local JADX output and smali. Apktool 3.0.3 decoded the manifest and resources. Each DEX has its own directory under `smali/`.

The inventory matches relative Java paths, annotations and explicit class mappings. A match establishes identity only. Runtime behavior remains unverified.
