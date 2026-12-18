package cu.picta.beta.data.remote.model.plans;

import java.util.Objects;

public record PayLpResponse(String code, int payment, String payment_url, String payment_url_lite) {
    public PayLpResponse {
        Objects.requireNonNull(code);
        Objects.requireNonNull(payment_url);
        Objects.requireNonNull(payment_url_lite);
    }
}
