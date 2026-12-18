package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public record IceStatsDto(
        @SerializedName("admin") String admin,
        @SerializedName("host") String host,
        @SerializedName("location") String location,
        @SerializedName("server_id") String serverId,
        @SerializedName("server_start") String serverStart,
        @SerializedName("server_start_iso8601") String serverStartIso8601,
        @SerializedName("source") List<IcecastSourceDto> sources) {
}
