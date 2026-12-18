package cu.picta.beta.data.remote.model.plans;

import java.util.Objects;

public record PayEzResponse(String payment_url, String code) {
    public PayEzResponse {
        Objects.requireNonNull(payment_url);
        Objects.requireNonNull(code);
    }
}
