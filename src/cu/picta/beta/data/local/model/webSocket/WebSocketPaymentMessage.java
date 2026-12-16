package cu.picta.beta.data.local.model.webSocket;

import androidx.media3.common.MediaItem;
import defpackage.i61;
import defpackage.mk3;
import defpackage.qs2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcu/picta/beta/data/local/model/webSocket/WebSocketPaymentMessage;", MediaItem.DEFAULT_MEDIA_ID, "tipo", MediaItem.DEFAULT_MEDIA_ID, "ticket", "username", "data", "Lcu/picta/beta/data/local/model/webSocket/PaymentData;", "external", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcu/picta/beta/data/local/model/webSocket/PaymentData;Ljava/lang/String;)V", "getTipo", "()Ljava/lang/String;", "getTicket", "getUsername", "getData", "()Lcu/picta/beta/data/local/model/webSocket/PaymentData;", "getExternal", "component1", "component2", "component3", "component4", "component5", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", MediaItem.DEFAULT_MEDIA_ID, "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WebSocketPaymentMessage {
    public static final int $stable = 0;
    private final PaymentData data;
    private final String external;
    private final String ticket;
    private final String tipo;
    private final String username;

    public /* synthetic */ WebSocketPaymentMessage(String str, String str2, String str3, PaymentData paymentData, String str4, int i, i61 i61Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : paymentData, (i & 16) != 0 ? null : str4);
    }

    public static /* synthetic */ WebSocketPaymentMessage copy$default(WebSocketPaymentMessage webSocketPaymentMessage, String str, String str2, String str3, PaymentData paymentData, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = webSocketPaymentMessage.tipo;
        }
        if ((i & 2) != 0) {
            str2 = webSocketPaymentMessage.ticket;
        }
        if ((i & 4) != 0) {
            str3 = webSocketPaymentMessage.username;
        }
        if ((i & 8) != 0) {
            paymentData = webSocketPaymentMessage.data;
        }
        if ((i & 16) != 0) {
            str4 = webSocketPaymentMessage.external;
        }
        String str5 = str4;
        String str6 = str3;
        return webSocketPaymentMessage.copy(str, str2, str6, paymentData, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTipo() {
        return this.tipo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTicket() {
        return this.ticket;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PaymentData getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getExternal() {
        return this.external;
    }

    public final WebSocketPaymentMessage copy(String tipo, String ticket, String username, PaymentData data, String external) {
        return new WebSocketPaymentMessage(tipo, ticket, username, data, external);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebSocketPaymentMessage)) {
            return false;
        }
        WebSocketPaymentMessage webSocketPaymentMessage = (WebSocketPaymentMessage) other;
        return qs2.H(this.tipo, webSocketPaymentMessage.tipo) && qs2.H(this.ticket, webSocketPaymentMessage.ticket) && qs2.H(this.username, webSocketPaymentMessage.username) && qs2.H(this.data, webSocketPaymentMessage.data) && qs2.H(this.external, webSocketPaymentMessage.external);
    }

    public final PaymentData getData() {
        return this.data;
    }

    public final String getExternal() {
        return this.external;
    }

    public final String getTicket() {
        return this.ticket;
    }

    public final String getTipo() {
        return this.tipo;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        String str = this.tipo;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ticket;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.username;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PaymentData paymentData = this.data;
        int iHashCode4 = (iHashCode3 + (paymentData == null ? 0 : paymentData.hashCode())) * 31;
        String str4 = this.external;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        String str = this.tipo;
        String str2 = this.ticket;
        String str3 = this.username;
        PaymentData paymentData = this.data;
        String str4 = this.external;
        StringBuilder sbO = mk3.o("WebSocketPaymentMessage(tipo=", str, ", ticket=", str2, ", username=");
        sbO.append(str3);
        sbO.append(", data=");
        sbO.append(paymentData);
        sbO.append(", external=");
        return mk3.l(sbO, str4, ")");
    }

    public WebSocketPaymentMessage(String str, String str2, String str3, PaymentData paymentData, String str4) {
        this.tipo = str;
        this.ticket = str2;
        this.username = str3;
        this.data = paymentData;
        this.external = str4;
    }

    public WebSocketPaymentMessage() {
        this(null, null, null, null, null, 31, null);
    }
}
