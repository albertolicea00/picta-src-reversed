package cu.picta.beta.data.remote.model;

import java.util.Objects;

public record UserComent(String avatar, String username) {
    public UserComent {
        Objects.requireNonNull(avatar);
        Objects.requireNonNull(username);
    }
}
