package cu.picta.beta.data.local.model;

import java.util.Objects;

public record HistoryEntity(
        long id, int userId, int videoId, long timestamp, String videoTitle,
        String videoThumbnail, long videoDuration, String videoUrl,
        long playbackPosition) {
    public HistoryEntity {
        Objects.requireNonNull(videoTitle);
        Objects.requireNonNull(videoThumbnail);
        Objects.requireNonNull(videoUrl);
    }
}
