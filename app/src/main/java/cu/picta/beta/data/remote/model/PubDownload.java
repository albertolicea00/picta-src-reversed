package cu.picta.beta.data.remote.model;

import java.util.Objects;

public record PubDownload(int id, String name, String slug, String image) {
    public PubDownload {
        Objects.requireNonNull(name);
        Objects.requireNonNull(slug);
        Objects.requireNonNull(image);
    }
}
