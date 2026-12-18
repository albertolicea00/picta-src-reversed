package cu.picta.beta.data.remote.model;

import java.util.Objects;

public record Downloads(PubDownload publicacion, UserDownload user, String resolution) {
    public Downloads {
        Objects.requireNonNull(publicacion);
        Objects.requireNonNull(user);
        Objects.requireNonNull(resolution);
    }
}
