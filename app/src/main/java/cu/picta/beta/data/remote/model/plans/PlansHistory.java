package cu.picta.beta.data.remote.model.plans;

import java.util.Objects;

public record PlansHistory(
        int id, String estado, String fecha_fin, String fecha_inicio,
        PlansMembresia plan) {
    public PlansHistory {
        Objects.requireNonNull(estado);
        Objects.requireNonNull(fecha_fin);
        Objects.requireNonNull(fecha_inicio);
    }
}
