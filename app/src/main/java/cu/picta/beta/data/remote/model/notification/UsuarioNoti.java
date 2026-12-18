package cu.picta.beta.data.remote.model.notification;

import java.util.Objects;

public record UsuarioNoti(String avatar, String username) {
    public UsuarioNoti {
        Objects.requireNonNull(avatar);
        Objects.requireNonNull(username);
    }
}
