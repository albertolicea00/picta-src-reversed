package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record Genero(
        @SerializedName("id") int id,
        @SerializedName("nombre") String nombre,
        @SerializedName("tipo") String tipo) {
    public Genero {
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(tipo);
    }
}
