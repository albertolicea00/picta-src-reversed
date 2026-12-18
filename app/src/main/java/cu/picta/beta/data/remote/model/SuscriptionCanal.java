package cu.picta.beta.data.remote.model;

import cu.picta.beta.data.remote.model.suscripcion.CanalSuscripcion;
import java.util.Objects;

public record SuscriptionCanal(CanalSuscripcion canal) {
    public SuscriptionCanal {
        Objects.requireNonNull(canal);
    }
}
