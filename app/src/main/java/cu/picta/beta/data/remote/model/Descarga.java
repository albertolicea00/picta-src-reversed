package cu.picta.beta.data.remote.model;

import java.util.Objects;

public record Descarga(int descargas, String url_descarga) {
    public Descarga {
        Objects.requireNonNull(url_descarga);
    }
}
