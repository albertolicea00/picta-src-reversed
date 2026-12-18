package cu.picta.beta.data.remote.model;

import java.util.Objects;

public record PublicacionRecomended(
        int id, String nombre, String url_imagen, String descripcion,
        String url_manifiesto, String url_descarga, String url_subtitulo,
        String duracion, String slug_url, int cantidad_visitas, String canal,
        String fecha_publicado, String tiempo_creacion) {
    public PublicacionRecomended {
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(duracion);
        Objects.requireNonNull(slug_url);
        Objects.requireNonNull(canal);
        Objects.requireNonNull(fecha_publicado);
        Objects.requireNonNull(tiempo_creacion);
    }
}
