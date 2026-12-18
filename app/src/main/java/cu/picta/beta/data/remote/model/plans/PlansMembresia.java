package cu.picta.beta.data.remote.model.plans;

import java.util.List;
import java.util.Objects;

public record PlansMembresia(
        int id, String nombre, String descripcion, String precio, int duracion,
        List<Integer> beneficios, List<Beneficios> beneficios_info,
        boolean activo) {
    public PlansMembresia {
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(descripcion);
        Objects.requireNonNull(precio);
        Objects.requireNonNull(beneficios);
        Objects.requireNonNull(beneficios_info);
    }
}
