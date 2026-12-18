package cu.picta.beta.data.remote.model.notification;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record Publicacion(
        @SerializedName("canal") Canal canal,
        @SerializedName("id") int id,
        @SerializedName("nombre") String nombre,
        @SerializedName("slug_url") String slugUrl,
        @SerializedName("tiempo_publicada") String tiempoPublicada,
        @SerializedName("url_imagen") String urlImagen) {
    public Publicacion {
        Objects.requireNonNull(canal);
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(slugUrl);
        Objects.requireNonNull(tiempoPublicada);
        Objects.requireNonNull(urlImagen);
    }
}
