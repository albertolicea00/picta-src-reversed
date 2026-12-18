package cu.picta.beta.data.remote.model;

import java.util.Objects;

public record ListaReproduccion(int id, String nombre, boolean publicado) {
    public ListaReproduccion {
        Objects.requireNonNull(nombre);
    }
}
