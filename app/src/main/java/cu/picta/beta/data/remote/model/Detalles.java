package cu.picta.beta.data.remote.model;

import com.google.gson.annotations.SerializedName;

public record Detalles(
        @SerializedName("detalle") String detalle,
        @SerializedName("error") String error,
        @SerializedName("error_description") String errorDescription) {
    public Detalles() {
        this(null, null, null);
    }
}
