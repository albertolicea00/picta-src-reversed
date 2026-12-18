package cu.picta.beta.data.remote.model;

import java.util.Objects;

public record UserCanalPublicacion(int id, String username) {
    public UserCanalPublicacion {
        Objects.requireNonNull(username);
    }
}
