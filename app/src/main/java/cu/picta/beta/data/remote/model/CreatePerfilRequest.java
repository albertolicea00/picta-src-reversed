package cu.picta.beta.data.remote.model;

import java.util.Objects;

public record CreatePerfilRequest(
        String nombre, String tipo, PerfilPreferenciasDto preferencias,
        Boolean activo) {
    public CreatePerfilRequest {
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(tipo);
    }
}
