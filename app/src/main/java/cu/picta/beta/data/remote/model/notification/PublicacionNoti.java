package cu.picta.beta.data.remote.model.notification;

import java.util.Objects;

public record PublicacionNoti(String nombre, String slug_url) {
    public PublicacionNoti {
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(slug_url);
    }
}
