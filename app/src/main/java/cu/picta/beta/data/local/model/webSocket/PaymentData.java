package cu.picta.beta.data.local.model.webSocket;

public record PaymentData(
        String transaction_uuid, String status_denom, String error, Integer payment_id) {
    public PaymentData() {
        this(null, null, null, null);
    }
}
