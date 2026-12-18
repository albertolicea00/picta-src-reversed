package cu.picta.beta.data.remote.model;

import java.util.Objects;

public record CanalListReproduccion(int id, String nombre) {
    public CanalListReproduccion {
        Objects.requireNonNull(nombre);
    }
}
