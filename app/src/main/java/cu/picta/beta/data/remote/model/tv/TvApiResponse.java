package cu.picta.beta.data.remote.model.tv;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

public record TvApiResponse(
        @SerializedName("canal") Canal canal,
        @SerializedName("programacion") List<Programacion> programacion) {
    public TvApiResponse {
        Objects.requireNonNull(canal);
        Objects.requireNonNull(programacion);
    }
}
