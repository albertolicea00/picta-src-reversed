package cu.picta.beta.data.remote.model.voto;

import java.util.Objects;

public record Voto(int id, String fecha, boolean valor) {
    public Voto {
        Objects.requireNonNull(fecha);
    }
}
