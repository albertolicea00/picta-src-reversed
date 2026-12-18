package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record IcecastStatusDto(
        @SerializedName("icestats") IceStatsDto iceStats) {
    public IcecastStatusDto {
        Objects.requireNonNull(iceStats);
    }
}
