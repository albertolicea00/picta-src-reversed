package cu.picta.beta.data.remote.model.plans;

import com.google.gson.annotations.SerializedName;
import java.util.Objects;

public record Qr(
        @SerializedName("id_transaccion") String idTransaccion,
        @SerializedName("importe") double importe,
        @SerializedName("moneda") String moneda,
        @SerializedName("numero_proveedor") String numeroProveedor,
        @SerializedName("version") String version) {
    public Qr {
        Objects.requireNonNull(idTransaccion);
        Objects.requireNonNull(moneda);
        Objects.requireNonNull(numeroProveedor);
        Objects.requireNonNull(version);
    }
}
