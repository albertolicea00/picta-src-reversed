package cu.picta.beta.data.local.model.webSocket;

import java.util.Objects;

public record NotificationData(String msg) {
    public NotificationData {
        Objects.requireNonNull(msg);
    }
}
