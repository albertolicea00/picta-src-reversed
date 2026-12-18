package cu.picta.beta.data.remote.model.voto;

import java.util.Objects;

public record VotoResponse(String fecha, int id, int publicacion, int usuario, boolean valor) {
    public VotoResponse {
        Objects.requireNonNull(fecha);
    }
}
