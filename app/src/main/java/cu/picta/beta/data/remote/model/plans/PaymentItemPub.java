package cu.picta.beta.data.remote.model.plans;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record PaymentItemPub(
        @SerializedName("code") String code,
        @SerializedName("date") String date,
        @SerializedName("description") String description,
        @SerializedName("external_id") String externalId,
        @SerializedName("id") int id,
        @SerializedName("name") String name,
        @SerializedName("price") String price,
        @SerializedName("price_type") String priceType,
        @SerializedName("seller") Seller seller,
        @SerializedName("tax") String tax,
        @SerializedName("type") String type) {
    public PaymentItemPub {
        Objects.requireNonNull(code);
        Objects.requireNonNull(date);
        Objects.requireNonNull(description);
        Objects.requireNonNull(externalId);
        Objects.requireNonNull(name);
        Objects.requireNonNull(price);
        Objects.requireNonNull(priceType);
        Objects.requireNonNull(seller);
        Objects.requireNonNull(tax);
        Objects.requireNonNull(type);
    }
}
