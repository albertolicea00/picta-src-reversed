package cu.picta.beta.data.remote.model.notification;

import java.util.Objects;

public record ComentarioNoti(
        int id, String texto, String fecha, boolean publicado,
        UsuarioNoti usuario, PublicacionNoti publicacion) {
    public ComentarioNoti {
        Objects.requireNonNull(texto);
        Objects.requireNonNull(fecha);
        Objects.requireNonNull(usuario);
        Objects.requireNonNull(publicacion);
    }
}
