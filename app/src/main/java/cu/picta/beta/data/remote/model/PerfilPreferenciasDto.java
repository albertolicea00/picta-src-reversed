package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

public record PerfilPreferenciasDto(
        @SerializedName("preferencia_generos") List<String> preferenciaGeneros,
        @SerializedName("prefencia_canal") List<String> preferenciaCanal,
        @SerializedName("prefencia_interprete") List<String> preferenciaInterprete,
        @SerializedName("prefencia_actor") List<String> preferenciaActor,
        @SerializedName("prefencia_director") List<String> preferenciaDirector) {
    public PerfilPreferenciasDto {
        Objects.requireNonNull(preferenciaGeneros);
        Objects.requireNonNull(preferenciaCanal);
        Objects.requireNonNull(preferenciaInterprete);
        Objects.requireNonNull(preferenciaActor);
        Objects.requireNonNull(preferenciaDirector);
    }

    public PerfilPreferenciasDto() {
        this(List.of(), List.of(), List.of(), List.of(), List.of());
    }
}
