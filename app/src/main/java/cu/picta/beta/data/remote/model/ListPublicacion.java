package cu.picta.beta.data.remote.model;

import java.util.List;
import java.util.Objects;

public record ListPublicacion(
        CanalListReproduccion canal, Tipologia categoria, String duracion,
        int id, String nombre, boolean only_subs, List<Precios> precios,
        String slug_url, String url_imagen, String url_manifiesto, String tipo) {
    public ListPublicacion {
        Objects.requireNonNull(canal);
        Objects.requireNonNull(categoria);
        Objects.requireNonNull(duracion);
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(precios);
        Objects.requireNonNull(slug_url);
        Objects.requireNonNull(url_imagen);
        Objects.requireNonNull(url_manifiesto);
        Objects.requireNonNull(tipo);
    }
}
