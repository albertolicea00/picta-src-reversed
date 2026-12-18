package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record ActiveOnDevice(
        String user,
        @SerializedName("device_type") String deviceType,
        @SerializedName("ua_string") String uaString,
        @SerializedName("last_used") String lastUsed) {
    public ActiveOnDevice {
        Objects.requireNonNull(user);
        Objects.requireNonNull(deviceType);
        Objects.requireNonNull(uaString);
        Objects.requireNonNull(lastUsed);
    }
}
