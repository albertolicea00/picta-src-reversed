package cu.picta.beta.data.remote.model.plans;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record Seller(
        @SerializedName("id") int id,
        @SerializedName("name") String name,
        @SerializedName("user") User user) {
    public Seller {
        Objects.requireNonNull(name);
        Objects.requireNonNull(user);
    }
}
