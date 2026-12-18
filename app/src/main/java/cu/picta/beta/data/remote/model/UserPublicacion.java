package cu.picta.beta.data.remote.model;

import java.util.Objects;

public record UserPublicacion(String username) {
    public UserPublicacion {
        Objects.requireNonNull(username);
    }
}
