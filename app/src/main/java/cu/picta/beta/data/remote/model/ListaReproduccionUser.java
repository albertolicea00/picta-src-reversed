package cu.picta.beta.data.remote.model;

import cu.picta.beta.data.remote.model.plans.User;
import java.util.List;
import java.util.Objects;

public record ListaReproduccionUser(
        String fecha, int id, String nombre, int posicion,
        List<ListPublicacion> publicacion, String tipo, User usuario) {
    public ListaReproduccionUser {
        Objects.requireNonNull(fecha);
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(publicacion);
        Objects.requireNonNull(tipo);
        Objects.requireNonNull(usuario);
    }
}
