package cu.picta.beta.data.remote.model.plans;

import java.util.Objects;

public record PaymentItem(
        String code, String date, String description, String external_id,
        int id, String name, String price, String price_type, String seller,
        String tax, String type) {
    public PaymentItem {
        Objects.requireNonNull(code);
        Objects.requireNonNull(date);
        Objects.requireNonNull(description);
        Objects.requireNonNull(external_id);
        Objects.requireNonNull(name);
        Objects.requireNonNull(price);
        Objects.requireNonNull(price_type);
        Objects.requireNonNull(tax);
        Objects.requireNonNull(type);
    }
}
