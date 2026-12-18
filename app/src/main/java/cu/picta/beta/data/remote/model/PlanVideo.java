package cu.picta.beta.data.remote.model;

import java.util.Objects;

public record PlanVideo(int id, String nombre) {
    public PlanVideo {
        Objects.requireNonNull(nombre);
    }
}
