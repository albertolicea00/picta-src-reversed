package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

public record UserEditResponse(
        @SerializedName("avatar") String avatar,
        @SerializedName("baja") boolean baja,
        @SerializedName("date_joined") String dateJoined,
        @SerializedName("email") String email,
        @SerializedName("fecha_nacimiento") String fechaNacimiento,
        @SerializedName("first_name") String firstName,
        @SerializedName("first_surname") String firstSurname,
        @SerializedName("groups") List<Integer> groups,
        @SerializedName("has_subscription") boolean hasSubscription,
        @SerializedName("id") int id,
        @SerializedName("is_active") boolean isActive,
        @SerializedName("is_staff") boolean isStaff,
        @SerializedName("is_superuser") boolean isSuperuser,
        @SerializedName("last_login") Object lastLogin,
        @SerializedName("last_name") String lastName,
        @SerializedName("phone_number") String phoneNumber,
        @SerializedName("registrado") boolean registrado,
        @SerializedName("second_surname") String secondSurname,
        @SerializedName("subscription_plan") SubscriptionPlan subscriptionPlan,
        @SerializedName("theme") String theme,
        @SerializedName("total_downloads") int totalDownloads,
        @SerializedName("user_permissions") List<Object> userPermissions,
        @SerializedName("username") String username) {
    public UserEditResponse {
        Objects.requireNonNull(avatar);
        Objects.requireNonNull(dateJoined);
        Objects.requireNonNull(email);
        Objects.requireNonNull(fechaNacimiento);
        Objects.requireNonNull(firstName);
        Objects.requireNonNull(firstSurname);
        Objects.requireNonNull(groups);
        Objects.requireNonNull(lastName);
        Objects.requireNonNull(phoneNumber);
        Objects.requireNonNull(secondSurname);
        Objects.requireNonNull(subscriptionPlan);
        Objects.requireNonNull(theme);
        Objects.requireNonNull(userPermissions);
        Objects.requireNonNull(username);
    }
}
