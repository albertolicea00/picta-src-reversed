package cu.picta.beta.data.remote.model.pubRecomended;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record Categoria(
        @SerializedName("id") int id,
        @SerializedName("live") Live live,
        @SerializedName("tipologia") Tipologia tipologia) {
    public Categoria {
        Objects.requireNonNull(tipologia);
    }
}
