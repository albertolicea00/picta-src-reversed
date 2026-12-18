package cu.picta.beta.data.remote.model;

import java.util.Objects;

public record Precios(String tipo, String valor) {
    public Precios {
        Objects.requireNonNull(tipo);
        Objects.requireNonNull(valor);
    }
}
