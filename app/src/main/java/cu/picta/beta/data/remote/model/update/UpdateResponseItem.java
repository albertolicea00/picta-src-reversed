package cu.picta.beta.data.remote.model.update;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Objects;

public record UpdateResponseItem(
        @SerializedName("categories") List<Category> categories,
        @SerializedName("description") String description,
        @SerializedName("download_count") int downloadCount,
        @SerializedName("icon") String icon,
        @SerializedName("in_payed") boolean inPayed,
        @SerializedName("name") String name,
        @SerializedName("package_name") String packageName,
        @SerializedName("price") double price,
        @SerializedName("rating") double rating,
        @SerializedName("sale_count") int saleCount,
        @SerializedName("sha256") String sha256,
        @SerializedName("size") String size,
        @SerializedName("type") String type,
        @SerializedName("version") String version,
        @SerializedName("with_db") boolean withDb) {
    public UpdateResponseItem {
        Objects.requireNonNull(categories);
        Objects.requireNonNull(description);
        Objects.requireNonNull(icon);
        Objects.requireNonNull(name);
        Objects.requireNonNull(packageName);
        Objects.requireNonNull(sha256);
        Objects.requireNonNull(size);
        Objects.requireNonNull(type);
        Objects.requireNonNull(version);
    }
}
