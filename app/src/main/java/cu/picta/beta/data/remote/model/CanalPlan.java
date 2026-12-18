package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record CanalPlan(
        @SerializedName("alias") String alias,
        @SerializedName("descripcion") String descripcion,
        @SerializedName("duracion") int duracion,
        @SerializedName("id") int id,
        @SerializedName("internacional") boolean internacional,
        @SerializedName("moneda") String moneda,
        @SerializedName("nombre") String nombre,
        @SerializedName("precio") double precio,
        @SerializedName("visible") boolean visible) {
    public CanalPlan {
        Objects.requireNonNull(alias);
        Objects.requireNonNull(descripcion);
        Objects.requireNonNull(moneda);
        Objects.requireNonNull(nombre);
    }
}
