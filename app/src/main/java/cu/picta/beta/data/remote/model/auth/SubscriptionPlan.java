package cu.picta.beta.data.remote.model.auth;

import java.util.List;
import java.util.Objects;

public record SubscriptionPlan(String nombre, int duracion, List<UserBeneficios> beneficios) {
    public SubscriptionPlan {
        Objects.requireNonNull(nombre);
        Objects.requireNonNull(beneficios);
    }
}
