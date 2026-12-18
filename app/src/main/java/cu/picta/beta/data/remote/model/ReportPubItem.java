package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record ReportPubItem(
        @SerializedName("id") int id,
        @SerializedName("tipo") String tipo) {
    public ReportPubItem {
        Objects.requireNonNull(tipo);
    }
}
