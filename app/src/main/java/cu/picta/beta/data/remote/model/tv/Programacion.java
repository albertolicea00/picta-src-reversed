package cu.picta.beta.data.remote.model.tv;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

public record Programacion(
        @SerializedName("dia") String dia,
        @SerializedName("fecha") String fecha,
        @SerializedName("programas") List<Programa> programas) {
    public Programacion {
        Objects.requireNonNull(dia);
        Objects.requireNonNull(fecha);
        Objects.requireNonNull(programas);
    }
}
