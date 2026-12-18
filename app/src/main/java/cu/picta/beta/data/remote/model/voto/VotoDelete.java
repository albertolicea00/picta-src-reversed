package cu.picta.beta.data.remote.model.voto;

import java.util.List;
import java.util.Objects;

public record VotoDelete(List<String> detalle) {
    public VotoDelete {
        Objects.requireNonNull(detalle);
    }
}
