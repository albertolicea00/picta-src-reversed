package cu.picta.beta.data.remote.model.notification;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record Canal(
        @SerializedName("id") int id,
        @SerializedName("nombre") String nombre,
        @SerializedName("url_avatar") String urlAvatar) {
    public Canal {
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(urlAvatar);
    }
}
