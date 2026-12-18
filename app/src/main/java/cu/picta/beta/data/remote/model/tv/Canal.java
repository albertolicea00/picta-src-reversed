package cu.picta.beta.data.remote.model.tv;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record Canal(
        @SerializedName("created_at") String createdAt,
        @SerializedName("id") int id,
        @SerializedName("idEprog") String idEprog,
        @SerializedName("titulo") String titulo,
        @SerializedName("updated_at") String updatedAt,
        @SerializedName("visitas") int visitas) {
    public Canal {
        Objects.requireNonNull(createdAt);
        Objects.requireNonNull(idEprog);
        Objects.requireNonNull(titulo);
        Objects.requireNonNull(updatedAt);
    }
}
