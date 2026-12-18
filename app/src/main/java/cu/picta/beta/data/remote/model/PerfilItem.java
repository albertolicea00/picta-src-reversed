package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record PerfilItem(
        int id,
        String nombre,
        String tipo,
        String clasificacion,
        boolean activo,
        @SerializedName("active_on_device") ActiveOnDevice activeOnDevice,
        @SerializedName("last_active") String lastActive,
        @SerializedName("fecha_creacion") String fechaCreacion) {
    public PerfilItem {
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(tipo);
        Objects.requireNonNull(clasificacion);
    }
}
