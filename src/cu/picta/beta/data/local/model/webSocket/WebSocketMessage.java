package cu.picta.beta.data.local.model.webSocket;

import androidx.media3.common.MediaItem;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcu/picta/beta/data/local/model/webSocket/WebSocketMessage;", MediaItem.DEFAULT_MEDIA_ID, "tipo", MediaItem.DEFAULT_MEDIA_ID, "identificador", "data", "Lcu/picta/beta/data/local/model/webSocket/NotificationData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcu/picta/beta/data/local/model/webSocket/NotificationData;)V", "getTipo", "()Ljava/lang/String;", "getIdentificador", "getData", "()Lcu/picta/beta/data/local/model/webSocket/NotificationData;", "component1", "component2", "component3", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", MediaItem.DEFAULT_MEDIA_ID, "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WebSocketMessage {
    public static final int $stable = 0;
    private final NotificationData data;
    private final String identificador;
    private final String tipo;

    public WebSocketMessage(String str, String str2, NotificationData notificationData) {
        str.getClass();
        str2.getClass();
        notificationData.getClass();
        this.tipo = str;
        this.identificador = str2;
        this.data = notificationData;
    }

    public static /* synthetic */ WebSocketMessage copy$default(WebSocketMessage webSocketMessage, String str, String str2, NotificationData notificationData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = webSocketMessage.tipo;
        }
        if ((i & 2) != 0) {
            str2 = webSocketMessage.identificador;
        }
        if ((i & 4) != 0) {
            notificationData = webSocketMessage.data;
        }
        return webSocketMessage.copy(str, str2, notificationData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTipo() {
        return this.tipo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIdentificador() {
        return this.identificador;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final NotificationData getData() {
        return this.data;
    }

    public final WebSocketMessage copy(String tipo, String identificador, NotificationData data) {
        tipo.getClass();
        identificador.getClass();
        data.getClass();
        return new WebSocketMessage(tipo, identificador, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebSocketMessage)) {
            return false;
        }
        WebSocketMessage webSocketMessage = (WebSocketMessage) other;
        return qs2.H(this.tipo, webSocketMessage.tipo) && qs2.H(this.identificador, webSocketMessage.identificador) && qs2.H(this.data, webSocketMessage.data);
    }

    public final NotificationData getData() {
        return this.data;
    }

    public final String getIdentificador() {
        return this.identificador;
    }

    public final String getTipo() {
        return this.tipo;
    }

    public int hashCode() {
        return this.data.hashCode() + sn3.k(this.identificador, this.tipo.hashCode() * 31, 31);
    }

    public String toString() {
        String str = this.tipo;
        String str2 = this.identificador;
        NotificationData notificationData = this.data;
        StringBuilder sbO = mk3.o("WebSocketMessage(tipo=", str, ", identificador=", str2, ", data=");
        sbO.append(notificationData);
        sbO.append(")");
        return sbO.toString();
    }
}
