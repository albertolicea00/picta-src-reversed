package cu.picta.beta.data.remote.model.auth;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record UserResponse(
        int id,
        String username,
        String email,
        String avatar,
        @SerializedName("code") String codeUser,
        @SerializedName("date_joined") String dateJoined,
        @SerializedName("phone_number") String phone,
        @SerializedName("fecha_nacimiento") String birthDate,
        @SerializedName("first_name") String firstName,
        @SerializedName("last_name") String lastName,
        @SerializedName("has_subscription") boolean hasSubscription,
        @SerializedName("total_downloads") Integer totalDownloads,
        @SerializedName("dias_restantes") Integer remainingDays,
        @SerializedName("subscription_plan") SubscriptionPlan subscriptionPlan) {
    public UserResponse {
        Objects.requireNonNull(username);
        Objects.requireNonNull(avatar);
        Objects.requireNonNull(codeUser);
        Objects.requireNonNull(dateJoined);
        Objects.requireNonNull(birthDate);
        Objects.requireNonNull(firstName);
        Objects.requireNonNull(lastName);
    }
}
