package cu.picta.beta.data.remote.model.notification;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record Notification(
        @SerializedName("api") Api api,
        @SerializedName("comentario") ComentarioNoti comentario,
        @SerializedName("emisor") String emisor,
        @SerializedName("fecha_creacion") String fechaCreacion,
        @SerializedName("id") int id,
        @SerializedName("identificador") String identificador,
        @SerializedName("publicacion") Publicacion publicacion,
        @SerializedName("receptor") Receptor receptor,
        @SerializedName("solicitud") Solicitud solicitud,
        @SerializedName("tiempo_creacion") String tiempoCreacion,
        @SerializedName("tipo") String tipo,
        @SerializedName("vista") boolean vista) {
    public Notification {
        Objects.requireNonNull(emisor);
        Objects.requireNonNull(fechaCreacion);
        Objects.requireNonNull(identificador);
        Objects.requireNonNull(receptor);
        Objects.requireNonNull(tiempoCreacion);
        Objects.requireNonNull(tipo);
    }
}
