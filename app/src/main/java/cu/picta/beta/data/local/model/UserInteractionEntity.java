package cu.picta.beta.data.local.model;

import java.util.Objects;

public record UserInteractionEntity(
        long id, int publicacionId, String userName, boolean hasVisited,
        boolean hasPlayed, long lastVisitTimestamp, Long lastPlayTimestamp) {
    public UserInteractionEntity {
        Objects.requireNonNull(userName);
    }
}
