package cu.picta.beta.data.remote.model.plans;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record User(
        @SerializedName("id") int id,
        @SerializedName("username") String username) {
    public User {
        Objects.requireNonNull(username);
    }
}
