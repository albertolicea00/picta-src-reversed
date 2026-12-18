package cu.picta.beta.data.remote.model.notification;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record Api(
        @SerializedName("msg") String msg) {
    public Api {
        Objects.requireNonNull(msg);
    }
}
