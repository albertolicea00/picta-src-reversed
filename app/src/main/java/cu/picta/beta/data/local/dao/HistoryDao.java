package cu.picta.beta.data.local.dao;

import cu.picta.beta.data.local.model.HistoryEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/**
 * Room DAO for the history table, seen from Java: Kotlin suspend functions
 * take a trailing Continuation and return Object. Room annotations and SQL
 * were stripped by R8; the generated implementation is obfuscated (yd2).
 * Method names are inferred from the SQL each yd2 method runs.
 */
public interface HistoryDao {
    /** {@code UPDATE history SET playback_position = ?, timestamp = ? WHERE user_id = ? AND video_id = ?} */
    Object updatePlaybackPosition(int userId, int videoId, long playbackPosition, long timestamp,
            Continuation<? super Unit> continuation);

    /**
     * Kotlin default method compiled into a static state machine (obfuscated
     * {@code e}): when {@link #countByUserAndVideo} returns a value above 0 it
     * calls {@link #updatePlaybackPosition} with the same arguments, otherwise
     * it does nothing. yd2 overrides it to run that body inside a Room
     * transaction (pv0.P with lambda xd2). The {@code timestamp} parameter
     * has a Kotlin default of {@code System.currentTimeMillis()}; JADX hides
     * the synthetic default bridge {@code g}, which smali shows is called from
     * xl4, wm4 and e0.
     */
    Object updatePlaybackPositionIfExists(int userId, int videoId, long playbackPosition,
            long timestamp, Continuation<? super Unit> continuation);

    /** {@code INSERT OR REPLACE INTO history (...)} */
    Object insert(HistoryEntity history, Continuation<? super Unit> continuation);

    /** {@code DELETE FROM history WHERE user_id = ? AND video_id = ?} */
    Object deleteByUserAndVideo(int userId, int videoId, Continuation<? super Unit> continuation);

    /** {@code SELECT * FROM history WHERE user_id = ? ORDER BY timestamp DESC} */
    Object getHistoryForUser(int userId, Continuation<? super List<HistoryEntity>> continuation);

    /** {@code SELECT COUNT(*) FROM history WHERE user_id = ? AND video_id = ?} */
    Object countByUserAndVideo(int userId, int videoId, Continuation<? super Integer> continuation);

    /** {@code SELECT playback_position FROM history WHERE user_id = ? AND video_id = ? LIMIT 1} */
    Object getPlaybackPosition(int userId, int videoId, Continuation<? super Long> continuation);
}
