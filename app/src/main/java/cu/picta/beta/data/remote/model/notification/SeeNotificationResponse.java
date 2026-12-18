package cu.picta.beta.data.remote.model.notification;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record SeeNotificationResponse(
        @SerializedName("emisor") String emisor,
        @SerializedName("fecha_creacion") String fechaCreacion,
        @SerializedName("id") int id,
        @SerializedName("identificador") String identificador,
        @SerializedName("receptor") int receptor,
        @SerializedName("tipo") String tipo,
        @SerializedName("vista") boolean vista) {
    public SeeNotificationResponse {
        Objects.requireNonNull(emisor);
        Objects.requireNonNull(fechaCreacion);
        Objects.requireNonNull(identificador);
        Objects.requireNonNull(tipo);
    }
}
