package cu.picta.beta.data.remote.model.auth;

import java.util.Objects;

public record UserBeneficios(String nombre_raw, String valor) {
    public UserBeneficios {
        Objects.requireNonNull(nombre_raw);
        Objects.requireNonNull(valor);
    }
}
