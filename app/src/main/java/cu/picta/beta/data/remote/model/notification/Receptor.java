package cu.picta.beta.data.remote.model.notification;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record Receptor(
        @SerializedName("code") String code,
        @SerializedName("id") int id,
        @SerializedName("username") String username) {
    public Receptor {
        Objects.requireNonNull(code);
        Objects.requireNonNull(username);
    }
}
