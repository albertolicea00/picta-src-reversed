package cu.picta.beta.data.remote.model.suscripcion;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record SuscripcionResponse(
        int canal,
        String fecha,
        int id,
        @SerializedName("recibir_notificacion") boolean recibirNotificacion,
        int usuario) {
    public SuscripcionResponse {
        Objects.requireNonNull(fecha);
    }
}
