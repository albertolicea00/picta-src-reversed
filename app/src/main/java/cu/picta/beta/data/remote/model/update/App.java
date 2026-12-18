package cu.picta.beta.data.remote.model.update;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record App(
        @SerializedName("pn") String pn,
        @SerializedName("vc") int vc) {
    public App {
        Objects.requireNonNull(pn);
    }
}
