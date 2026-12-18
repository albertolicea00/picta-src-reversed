package cu.picta.beta.data.remote.model.update;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

public record UpdateRequest(
        @SerializedName("apps") List<App> apps,
        @SerializedName("sdk") int sdk) {
    public UpdateRequest {
        Objects.requireNonNull(apps);
    }
}
