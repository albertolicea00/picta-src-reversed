package cu.picta.beta.data.remote.model;

import java.util.Objects;

public record Categoria(
        int id, Tipologia tipologia, Live live, Pelicula pelicula,
        Capitulo capitulo) {
    public Categoria {
        Objects.requireNonNull(tipologia);
    }
}
