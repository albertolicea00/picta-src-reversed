package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

public record ReportPubResponse(
        @SerializedName("estado") String estado,
        @SerializedName("evidencia") Object evidencia,
        @SerializedName("fecha") String fecha,
        @SerializedName("id") int id,
        @SerializedName("publicacion") int publicacion,
        @SerializedName("tipo_denuncia") List<Integer> tipoDenuncia,
        @SerializedName("usuario") int usuario) {
    public ReportPubResponse {
        Objects.requireNonNull(estado);
        Objects.requireNonNull(evidencia);
        Objects.requireNonNull(fecha);
        Objects.requireNonNull(tipoDenuncia);
    }
}
