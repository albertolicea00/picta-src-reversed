package cu.picta.beta.data.remote.model.suscripcion;

import java.util.Objects;

public record UsuarioSuscripcion(int id, String username) {
    public UsuarioSuscripcion {
        Objects.requireNonNull(username);
    }
}
