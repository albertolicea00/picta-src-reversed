package cu.picta.beta.data.remote.model.tv;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record Programa(
        @SerializedName("amPm") String amPm,
        @SerializedName("channelName") String channelName,
        @SerializedName("description") String description,
        @SerializedName("eventEndDateTime") String eventEndDateTime,
        @SerializedName("eventInitialDateTime") String eventInitialDateTime,
        @SerializedName("extendedDescription") String extendedDescription,
        @SerializedName("horaInicio") String horaInicio,
        @SerializedName("image_url") String imageUrl,
        @SerializedName("title") String title,
        @SerializedName("transmission") String transmission) {
    public Programa {
        Objects.requireNonNull(amPm);
        Objects.requireNonNull(channelName);
        Objects.requireNonNull(description);
        Objects.requireNonNull(eventEndDateTime);
        Objects.requireNonNull(eventInitialDateTime);
        Objects.requireNonNull(extendedDescription);
        Objects.requireNonNull(horaInicio);
        Objects.requireNonNull(imageUrl);
        Objects.requireNonNull(title);
        Objects.requireNonNull(transmission);
    }
}
