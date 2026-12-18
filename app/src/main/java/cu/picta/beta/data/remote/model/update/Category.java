package cu.picta.beta.data.remote.model.update;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record Category(
        @SerializedName("group") String group,
        @SerializedName("icon") String icon,
        @SerializedName("icon_url") String iconUrl,
        @SerializedName("name") String name) {
    public Category {
        Objects.requireNonNull(group);
        Objects.requireNonNull(icon);
        Objects.requireNonNull(iconUrl);
        Objects.requireNonNull(name);
    }
}
