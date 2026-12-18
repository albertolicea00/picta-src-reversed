package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

public record SubscriptionPlan(
        @SerializedName("activo") boolean activo,
        @SerializedName("beneficios") List<Integer> beneficios,
        @SerializedName("beneficios_info") List<BeneficiosInfo> beneficiosInfo,
        @SerializedName("descripcion") String descripcion,
        @SerializedName("duracion") int duracion,
        @SerializedName("estado") boolean estado,
        @SerializedName("fecha_actualizacion") String fechaActualizacion,
        @SerializedName("fecha_creacion") String fechaCreacion,
        @SerializedName("id") int id,
        @SerializedName("nombre") String nombre,
        @SerializedName("pago") boolean pago,
        @SerializedName("precio") String precio) {
    public SubscriptionPlan {
        Objects.requireNonNull(beneficios);
        Objects.requireNonNull(beneficiosInfo);
        Objects.requireNonNull(descripcion);
        Objects.requireNonNull(fechaActualizacion);
        Objects.requireNonNull(fechaCreacion);
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(precio);
    }
}
