package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;

public record IcecastSourceDto(
        @SerializedName("server_name") String serverName,
        @SerializedName("server_type") String serverType,
        @SerializedName("stream_start") String streamStart,
        @SerializedName("stream_start_iso8601") String streamStartIso8601,
        @SerializedName("listener_peak") Integer listenerPeak,
        @SerializedName("listeners") Integer listeners,
        @SerializedName("listenurl") String listenUrl,
        @SerializedName("genre") String genre) {
}
