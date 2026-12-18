package cu.picta.beta.data.remote.model;

import java.util.Objects;

public record Pelicula(String pais, int ano, String imagen_secundaria) {
    public Pelicula {
        Objects.requireNonNull(pais);
        Objects.requireNonNull(imagen_secundaria);
    }
}
