package cu.picta.beta.data.remote.model.auth;

import java.util.Objects;

public record RegisterResponse(
        int id, String avatar, String phone_number, String email,
        String username, String date_joined, boolean registrado,
        String first_surname, String second_surname, boolean baja,
        String fecha_nacimiento, boolean has_subscription, int total_downloads) {
    public RegisterResponse {
        Objects.requireNonNull(phone_number);
        Objects.requireNonNull(username);
        Objects.requireNonNull(date_joined);
        Objects.requireNonNull(first_surname);
        Objects.requireNonNull(second_surname);
        Objects.requireNonNull(fecha_nacimiento);
    }
}
