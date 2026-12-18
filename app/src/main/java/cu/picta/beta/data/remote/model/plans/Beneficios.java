package cu.picta.beta.data.remote.model.plans;

import java.util.Objects;

public record Beneficios(int id, String nombre, String valor, String precio, boolean estado) {
    public Beneficios {
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(valor);
        Objects.requireNonNull(precio);
    }
}
