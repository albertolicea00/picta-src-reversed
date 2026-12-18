package cu.picta.beta.data.remote.model.suscripcion;

import java.util.Objects;

public record CanalSuscripcion(
        String alias, String nombre, int id, String slug_url,
        int cantidad_suscripciones, String url_avatar) {
    public CanalSuscripcion {
        Objects.requireNonNull(alias);
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(slug_url);
        Objects.requireNonNull(url_avatar);
    }
}
