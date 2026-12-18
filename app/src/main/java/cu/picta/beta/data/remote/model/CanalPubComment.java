package cu.picta.beta.data.remote.model;

import java.util.List;
import java.util.Objects;

public record CanalPubComment(int id, String nombre, List<Ids> usuarios_asociados) {
    public CanalPubComment {
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(usuarios_asociados);
    }
}
