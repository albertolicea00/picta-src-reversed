package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record SendCommentResponse(
        @SerializedName("cantidad_respuestas") int cantidadRespuestas,
        @SerializedName("comentario") Object comentario,
        @SerializedName("editado") boolean editado,
        @SerializedName("eliminado") boolean eliminado,
        @SerializedName("fecha") String fecha,
        @SerializedName("id") int id,
        @SerializedName("publicacion") int publicacion,
        @SerializedName("publicado") boolean publicado,
        @SerializedName("texto") String texto,
        @SerializedName("usuario") int usuario) {
    public SendCommentResponse {
        Objects.requireNonNull(fecha);
        Objects.requireNonNull(texto);
    }
}
