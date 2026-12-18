package cu.picta.beta.data.remote.model.plans;

import java.util.Objects;

public record PayTrResponse(int payment, Qr qr, String ticket) {
    public PayTrResponse {
        Objects.requireNonNull(qr);
        Objects.requireNonNull(ticket);
    }
}
