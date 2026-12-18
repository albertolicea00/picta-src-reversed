package cu.picta.beta.data.remote.model;

import java.util.Objects;

public record UserDownload(int id, String username, String email) {
    public UserDownload {
        Objects.requireNonNull(username);
        Objects.requireNonNull(email);
    }
}
