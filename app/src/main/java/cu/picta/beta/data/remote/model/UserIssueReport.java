package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record UserIssueReport(
        @SerializedName("email") String email,
        @SerializedName("phone_number") String phoneNumber,
        @SerializedName("username") String username) {
    public UserIssueReport {
        Objects.requireNonNull(username);
    }
}
