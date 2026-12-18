package cu.picta.beta.data.remote.model.notification;

import java.util.Objects;

public record Solicitud(int id, String tipo, String estado, String fecha, Object data) {
    public Solicitud {
        Objects.requireNonNull(tipo);
        Objects.requireNonNull(estado);
        Objects.requireNonNull(fecha);
        Objects.requireNonNull(data);
    }
}
