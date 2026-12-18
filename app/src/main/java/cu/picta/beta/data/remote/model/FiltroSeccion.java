package cu.picta.beta.data.remote.model;

import java.util.Objects;

public record FiltroSeccion(String key, String value) {
    public FiltroSeccion {
        Objects.requireNonNull(key);
        Objects.requireNonNull(value);
    }
}
