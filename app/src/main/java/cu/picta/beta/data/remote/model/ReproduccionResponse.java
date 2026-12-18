package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record ReproduccionResponse(
        @SerializedName("fecha") String fecha,
        @SerializedName("id") int id,
        @SerializedName("publicacion") int publicacion,
        @SerializedName("usuario") int usuario) {
    public ReproduccionResponse {
        Objects.requireNonNull(fecha);
    }
}
