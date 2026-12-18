package cu.picta.beta.data.remote.model;

import java.util.Objects;

public record ListaReproduccionPublicacion(
        String descarga, boolean descargable, String duracion, int id,
        String nombre, int posicion, String slug_url, String url_imagen,
        String url_subtitulo) {
    public ListaReproduccionPublicacion {
        Objects.requireNonNull(descarga);
        Objects.requireNonNull(duracion);
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(slug_url);
        Objects.requireNonNull(url_imagen);
        Objects.requireNonNull(url_subtitulo);
    }
}
