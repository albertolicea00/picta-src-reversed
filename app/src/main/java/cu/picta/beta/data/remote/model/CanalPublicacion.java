package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public record CanalPublicacion(
        int id,
        String alias,
        @SerializedName("cantidad_suscripciones") int cantidadSuscripciones,
        String nombre,
        @SerializedName("slug_url") String slugUrl,
        @SerializedName("url_avatar") String urlAvatar,
        @SerializedName("usuario_id") int usuarioId,
        UserCanalPublicacion usuario,
        @SerializedName("planes") List<CanalPlan> planes) {
    public CanalPublicacion {
        Objects.requireNonNull(alias);
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(slugUrl);
        Objects.requireNonNull(urlAvatar);
        Objects.requireNonNull(usuario);
    }

    public List<CanalPlan> planesFiltered() {
        List<CanalPlan> filtered = new ArrayList<>();
        if (planes != null) {
            for (CanalPlan plan : planes) {
                if (plan != null) {
                    filtered.add(plan);
                }
            }
        }
        return filtered;
    }
}
