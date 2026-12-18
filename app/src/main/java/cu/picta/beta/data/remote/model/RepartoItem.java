package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;

public record RepartoItem(
        int id,
        String nombre,
        @SerializedName("url_avatar") String urlAvatar) {
}
