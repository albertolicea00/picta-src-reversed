package cu.picta.beta.data.local.dao;

import cu.picta.beta.data.local.model.UserInteractionEntity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/**
 * Room DAO for the user_interaction table, seen from Java: Kotlin suspend
 * functions take a trailing Continuation and return Object. Room annotations
 * and SQL were stripped by R8; the generated implementation is obfuscated
 * (ip6). Method names are inferred from the SQL each ip6 method runs.
 */
public interface UserInteractionDao {
    /** {@code INSERT OR REPLACE INTO user_interaction (...)}; returns the row id. */
    Object insert(UserInteractionEntity interaction, Continuation<? super Long> continuation);

    /** {@code SELECT * FROM user_interaction WHERE publicacionId = ? AND userName = ?}; null when absent. */
    Object getInteraction(int publicacionId, String userName,
            Continuation<? super UserInteractionEntity> continuation);

    /** {@code UPDATE user_interaction SET hasVisited = 1, lastVisitTimestamp = ? WHERE publicacionId = ? AND userName = ?} */
    Object markVisited(int publicacionId, String userName, long lastVisitTimestamp,
            Continuation<? super Unit> continuation);

    /** {@code UPDATE user_interaction SET hasPlayed = 1, lastPlayTimestamp = ? WHERE publicacionId = ? AND userName = ?} */
    Object markPlayed(int publicacionId, String userName, long lastPlayTimestamp,
            Continuation<? super Unit> continuation);
}
