package cu.picta.beta.data.remote.model.suscripcion;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record Suscripcion(
        int id,
        String fecha,
        @SerializedName("recibir_notificacion") boolean recibirNotificacion,
        CanalSuscripcion canal,
        UsuarioSuscripcion usuario) {
    public Suscripcion {
        Objects.requireNonNull(fecha);
        Objects.requireNonNull(canal);
        Objects.requireNonNull(usuario);
    }
}
