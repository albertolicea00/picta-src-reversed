package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record IssueInteraction(
        @SerializedName("id") int id,
        @SerializedName("created_at") String createdAt,
        @SerializedName("image") String image,
        @SerializedName("issue") int issue,
        @SerializedName("message") String message,
        @SerializedName("updated_at") String updatedAt,
        @SerializedName("user") int userId) {
    public IssueInteraction {
        Objects.requireNonNull(createdAt);
        Objects.requireNonNull(updatedAt);
    }
}
