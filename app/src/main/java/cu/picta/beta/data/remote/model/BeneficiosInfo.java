package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record BeneficiosInfo(
        @SerializedName("estado") boolean estado,
        @SerializedName("fecha_actualizacion") String fechaActualizacion,
        @SerializedName("fecha_creacion") String fechaCreacion,
        @SerializedName("id") int id,
        @SerializedName("nombre") String nombre,
        @SerializedName("nombre_raw") String nombreRaw,
        @SerializedName("precio") String precio,
        @SerializedName("valor") String valor) {
    public BeneficiosInfo {
        Objects.requireNonNull(fechaActualizacion);
        Objects.requireNonNull(fechaCreacion);
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(nombreRaw);
        Objects.requireNonNull(precio);
        Objects.requireNonNull(valor);
    }
}
