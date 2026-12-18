# Picta architecture

The application ID is `cu.picta.android`, while the launcher and application classes use `cu.picta.beta`. [PictaApp](../src/cu/picta/beta/PictaApp.java) initializes its generated component before registering activity lifecycle callbacks. The manifest separates radio playback and foreground downloads into two services.

[UserInteractionEntity](../src/cu/picta/beta/data/local/model/UserInteractionEntity.java) stores visit and playback flags independently. Its string representation supplies the seven field names used in the Java record. The record models the primary constructor and value semantics only. Kotlin default arguments and the original hash implementation remain outside this model.

## Local database operations

[AppDatabase](../app/src/main/java/cu/picta/beta/data/local/database/AppDatabase.java) exposes three DAOs. R8 stripped the Room annotations and renamed DAO methods, so the clean names come from the SQL that each generated impl method runs. The names are inferred. The SQL and parameter binding order are confirmed from smali.

[HistoryDao](../app/src/main/java/cu/picta/beta/data/local/dao/HistoryDao.java) is implemented by `yd2`. Rows are keyed by `user_id` and `video_id`. `insert` uses `INSERT OR REPLACE`. `getHistoryForUser` orders rows by `timestamp DESC`. `countByUserAndVideo`, `getPlaybackPosition` and `deleteByUserAndVideo` address a single video. `updatePlaybackPosition` writes `playback_position` and `timestamp`. `updatePlaybackPositionIfExists` is a Kotlin default method that `yd2` runs inside a transaction. It counts matching rows and updates only when the count is above zero, so it never inserts. Its `timestamp` argument defaults to `System.currentTimeMillis()`. The player code (`wm4`, `xl4`) calls it to save the position.

[UserInteractionDao](../app/src/main/java/cu/picta/beta/data/local/dao/UserInteractionDao.java) is implemented by `ip6`. Rows are keyed by `publicacionId` and `userName`. It has four operations:

| Clean name | Obfuscated | SQL |
| --- | --- | --- |
| `insert` | `a` | `INSERT OR REPLACE INTO user_interaction`, which returns the row id |
| `getInteraction` | `b` | `SELECT * … WHERE publicacionId = ? AND userName = ?`, which returns null when no row exists |
| `markVisited` | `c` | `SET hasVisited = 1, lastVisitTimestamp = ?` |
| `markPlayed` | `d` | `SET hasPlayed = 1, lastPlayTimestamp = ?` |

The two update methods hard-code `1` for the flag. A row must already exist for them to change anything. The DAO is injected into `fi3`, which is not yet reconstructed.

## Download notifications

JADX left a throwing stub in `DownloadForegroundService.updateNotifications`, a suspend method with 766 instruction units. The following is traced from `smali/smali/cu/picta/beta/service/DownloadForegroundService.smali`, and the continuation class is `gh1`.

The method takes a `Map<Long, hj1>` from download ID to download state. The state subclasses are named by their `toString` output: `bj1` Downloading, `dj1` Paused, `ej1` Pending, `fj1` Queued, `aj1` Completed, `cj1` Failed, `gj1` StorageUnavailable and `zi1` Cancelled. If `getCurrentUserId()` is null, the method logs `updateNotifications: userId es null, limpiando notificaciones y deteniendo servicio`, calls `stopDownloadService()` and returns. Otherwise it builds a set of the notification IDs that are visible in this pass. Each ID is computed as `(int) downloadId + 3000`. The method then handles each entry by state:

- Downloading: adds the ID to the visible set and the download to `downloadsWithNotification`. It resolves the name with the suspend call `getDownloadName` and calls `showDownloadingNotification`.
- Paused: only acts when the download is already in `downloadsWithNotification`. In that case it adds the ID and calls `showPausedNotification`. Otherwise it logs `Descarga <id> pausada pero no estaba en tracking, ignorando notificación`.
- Pending and Queued: does nothing.
- Completed: if the download was tracked, it calls `showCompletedNotification`. It always removes the download from tracking.
- Failed: if the download was tracked, it calls `showFailedNotification` with the reason. A null reason becomes `Error desconocido`. It always removes the download from tracking.
- StorageUnavailable: behaves like Failed and passes its reason as given.
- Cancelled: removes the download from tracking and calls `removeNotification`.

After the loop, the method cancels every ID in `activeNotificationIds` that is not in the visible set. If it cancels `currentForegroundNotificationId`, that field is reset to 2001 (`FOREGROUND_NOTIFICATION_ID`). The method then replaces `activeNotificationIds` with the visible set. Two values are computed and discarded: the state's class simpleName plus a `contains` check at the top of each iteration, and an `isEmpty()` check at the end. These are inferred to be logging or branches that R8 stripped.

Completed and failed notifications are posted under the same ID as the earlier progress notification but are never added to the visible set. If that ID was active in the previous pass, the cleanup loop could cancel the completion or failure notification immediately after posting it. This is an inference from the control flow and has not been checked at runtime.

## Radio playback lifecycle

`RadioService` extends Media3 `MediaSessionService` and implements `Player.Listener` (`vi4`). The traced lifecycle runs as follows:

- `onCreate`, and `ACTION_INIT` when there is no player or session, call `initializeService()`. It gets the `AudioManager`, sets up the notification provider, builds the player for `currentStreamUrl`, and creates the media session. The default stream is `https://live.picta.cu/live/463defa0f2a04d27850f35a6950a0a13.m3u8` and the default station is `CubanDjPro Radio`. `ACTION_INIT` reads the `STREAM_URL` and `STATION_NAME` extras. A blank station name falls back to the default. If a player already exists and the URL differs, the service replaces the media item, calls prepare, and starts playback when audio focus is granted.
- `ACTION_PAUSE` sets playWhenReady to false and abandons focus. `ACTION_STOP` stops the player, abandons focus and calls `stopSelf()`. `onStartCommand` always returns `START_STICKY`.
- Audio focus: on `LOSS_TRANSIENT_CAN_DUCK` the volume drops to 0.3. On `LOSS_TRANSIENT` the service pauses and records whether it was playing. On `LOSS` it pauses without resuming later. On `GAIN` it resumes if it was playing and restores the volume to 0.7.
- `onTaskRemoved`: if the session's player is not playing (`hv1.h0()` is `isPlaying`), the service posts `closeServiceCompletely`. That call resets reconnection, abandons focus and stops the player. A second post then releases the session and player and calls `stopForeground(STOP_FOREGROUND_REMOVE)` and `stopSelf()`.
- `onUpdateNotification`: when the player is not playing and foreground is not required, the service calls `stopForeground(STOP_FOREGROUND_DETACH)`.
- `onDestroy` resets reconnection, abandons focus, releases the session's player and the session, and clears both fields.

Reconnection is confirmed in smali. `onPlayerError` schedules a retry only when no retry is in progress and fewer than 10 attempts have been made. It sets `isReconnecting` and posts after `currentReconnectDelay`, which starts at 1 s. `attemptReconnect` increments the attempt count, calls prepare, resumes if it gets focus, and doubles the delay up to a 30 s cap. Only `STATE_READY` clears `isReconnecting`, so a failed retry does not schedule another one. In practice the backoff therefore yields at most one retry per error streak.

## Extraction limits

JADX 1.5.6 reported 194 errors across the entire APK, including dependencies. Only the 142 Java files under `cu/` are inventoried. Obfuscated collaborators outside this namespace remain in local JADX output and smali. Apktool 3.0.3 decoded the manifest and resources. Each DEX has its own directory under `smali/`.

The inventory matches relative Java paths, annotations and explicit class mappings. A match establishes identity only. Runtime behavior remains unverified.
