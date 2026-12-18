package cu.picta.beta.data.remote.model.auth;

import java.util.Objects;

public record EditUserRequest(
        String avatar, String first_name, String last_name, String fecha_nacimiento,
        String phone_number, String email, String country_code) {
    public EditUserRequest {
        Objects.requireNonNull(country_code);
    }

    public EditUserRequest() {
        this(null, null, null, null, null, null, "+53");
    }
}
