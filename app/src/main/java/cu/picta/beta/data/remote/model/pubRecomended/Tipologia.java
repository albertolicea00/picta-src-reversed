package cu.picta.beta.data.remote.model.pubRecomended;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record Tipologia(
        @SerializedName("id") int id,
        @SerializedName("modelo") String modelo,
        @SerializedName("nombre") String nombre) {
    public Tipologia {
        Objects.requireNonNull(modelo);
        Objects.requireNonNull(nombre);
    }
}
