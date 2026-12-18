package cu.picta.beta.data.remote.model.pubRecomended;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record Live(
        @SerializedName("clave_emision") String claveEmision,
        @SerializedName("fecha_finalizado") String fechaFinalizado,
        @SerializedName("finalizado") boolean finalizado,
        @SerializedName("id") int id) {
    public Live {
        Objects.requireNonNull(claveEmision);
        Objects.requireNonNull(fechaFinalizado);
    }
}
