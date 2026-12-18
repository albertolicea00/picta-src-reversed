package cu.picta.beta.data.remote.model.auth;

import com.google.gson.annotations.SerializedName;

public record Code(
        String status,
        @SerializedName("detail") String error) {
}
