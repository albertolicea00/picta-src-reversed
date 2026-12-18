package cu.picta.beta.data.remote.model;

import java.util.List;
import java.util.Objects;

public record ListaReproduccionCanal(
        boolean descarga, String fecha_creacion, int id, String nombre,
        int precio, List<ListaReproduccionPublicacion> publicaciones,
        String tiempo_creacion, String tipo, String url_imagen) {
    public ListaReproduccionCanal {
        Objects.requireNonNull(fecha_creacion);
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(publicaciones);
        Objects.requireNonNull(tiempo_creacion);
        Objects.requireNonNull(tipo);
        Objects.requireNonNull(url_imagen);
    }
}
