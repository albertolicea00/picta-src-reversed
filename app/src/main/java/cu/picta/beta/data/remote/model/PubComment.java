package cu.picta.beta.data.remote.model;

import java.util.Objects;

public record PubComment(int id, String nombre, String slug_url, CanalPubComment canal) {
    public PubComment {
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(slug_url);
        Objects.requireNonNull(canal);
    }
}
