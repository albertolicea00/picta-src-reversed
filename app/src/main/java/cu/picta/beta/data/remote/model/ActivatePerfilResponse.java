package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record ActivatePerfilResponse(
        int id,
        String nombre,
        String tipo,
        String clasificacion,
        boolean activo,
        @SerializedName("active_on_device") Integer activeOnDevice,
        @SerializedName("last_active") String lastActive,
        String usuario,
        @SerializedName("puede_eliminar") boolean puedeEliminar,
        @SerializedName("fecha_creacion") String fechaCreacion,
        @SerializedName("usuario_activo") boolean usuarioActivo,
        @SerializedName("usuario_de_baja") boolean usuarioDeBaja,
        @SerializedName("is_active") boolean isActive,
        String detail) {
    public ActivatePerfilResponse {
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(tipo);
        Objects.requireNonNull(clasificacion);
    }
}
