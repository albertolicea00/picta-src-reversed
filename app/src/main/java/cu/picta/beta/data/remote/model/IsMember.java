package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record IsMember(
        @SerializedName("is_member") boolean isMember,
        @SerializedName("username") String username) {
    public IsMember {
        Objects.requireNonNull(username);
    }
}
