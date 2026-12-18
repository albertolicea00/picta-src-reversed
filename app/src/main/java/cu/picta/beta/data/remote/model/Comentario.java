package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record Comentario(
        int id,
        String texto,
        UserComent usuario,
        String fecha,
        @SerializedName("cantidad_respuestas") int cantidadRespuestas,
        boolean editado,
        boolean eliminado,
        PubComment publicacion) {
    public Comentario {
        Objects.requireNonNull(texto);
        Objects.requireNonNull(usuario);
        Objects.requireNonNull(fecha);
        Objects.requireNonNull(publicacion);
    }
}
