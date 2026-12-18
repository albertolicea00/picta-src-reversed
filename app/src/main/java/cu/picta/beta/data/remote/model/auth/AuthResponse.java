package cu.picta.beta.data.remote.model.auth;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record AuthResponse(
        @SerializedName("access_token") String accessToken,
        @SerializedName("token_type") String tokenType,
        @SerializedName("expires_in") int expiresIn,
        @SerializedName("refresh_token") String refreshToken,
        String username) {
    public AuthResponse {
        Objects.requireNonNull(accessToken);
        Objects.requireNonNull(tokenType);
        Objects.requireNonNull(refreshToken);
    }
}
