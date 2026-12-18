package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

public record IssueReport(
        @SerializedName("client_ip") String clientIp,
        @SerializedName("created_at") String createdAt,
        @SerializedName("description") String description,
        @SerializedName("id") int id,
        @SerializedName("image") String image,
        @SerializedName("interactions") List<IssueInteraction> interactions,
        @SerializedName("issue_state") String issueState,
        @SerializedName("issue_type") String issueType,
        @SerializedName("title") String title,
        @SerializedName("updated_at") String updatedAt,
        @SerializedName("user") UserIssueReport user,
        @SerializedName("user_agent") String userAgent) {
    public IssueReport {
        Objects.requireNonNull(clientIp);
        Objects.requireNonNull(createdAt);
        Objects.requireNonNull(description);
        Objects.requireNonNull(interactions);
        Objects.requireNonNull(issueState);
        Objects.requireNonNull(issueType);
        Objects.requireNonNull(title);
        Objects.requireNonNull(updatedAt);
        Objects.requireNonNull(user);
        Objects.requireNonNull(userAgent);
    }
}
