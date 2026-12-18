package cu.picta.beta.data.remote.model.plans;

import java.util.List;
import java.util.Objects;

public record PayRequest(
        String gateway, String type, String buyer, String buyer_phone,
        List<Pay> items, String return_url, Integer canal_id) {
    public PayRequest {
        Objects.requireNonNull(gateway);
        Objects.requireNonNull(type);
        Objects.requireNonNull(buyer);
        Objects.requireNonNull(buyer_phone);
        Objects.requireNonNull(items);
    }
}
