package cu.picta.beta.data.remote.model;

import java.util.List;
import java.util.Objects;

public record Detalle(List<String> detalle) {
    public Detalle {
        Objects.requireNonNull(detalle);
    }
}
