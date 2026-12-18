package cu.picta.beta.data.remote.model;

import java.util.Objects;

public record Tipologia(Integer id, String nombre, String modelo) {
    public Tipologia {
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(modelo);
    }
}
