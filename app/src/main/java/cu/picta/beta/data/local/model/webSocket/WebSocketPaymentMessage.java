package cu.picta.beta.data.local.model.webSocket;

public record WebSocketPaymentMessage(
        String tipo, String ticket, String username, PaymentData data, String external) {
    public WebSocketPaymentMessage() {
        this(null, null, null, null, null);
    }
}
