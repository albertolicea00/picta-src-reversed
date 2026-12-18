package cu.picta.beta.data.local.model.webSocket;

import java.util.Objects;

public record WebSocketMessage(String tipo, String identificador, NotificationData data) {
    public WebSocketMessage {
        Objects.requireNonNull(tipo);
        Objects.requireNonNull(identificador);
        Objects.requireNonNull(data);
    }
}
