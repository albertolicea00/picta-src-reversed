package cu.picta.beta.data.remote.model.plans;

import androidx.media3.common.MediaItem;
import defpackage.mk3;
import defpackage.qs2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcu/picta/beta/data/remote/model/plans/PayTrResponse;", MediaItem.DEFAULT_MEDIA_ID, "payment", MediaItem.DEFAULT_MEDIA_ID, "qr", "Lcu/picta/beta/data/remote/model/plans/Qr;", "ticket", MediaItem.DEFAULT_MEDIA_ID, "<init>", "(ILcu/picta/beta/data/remote/model/plans/Qr;Ljava/lang/String;)V", "getPayment", "()I", "getQr", "()Lcu/picta/beta/data/remote/model/plans/Qr;", "getTicket", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PayTrResponse {
    public static final int $stable = 0;
    private final int payment;
    private final Qr qr;
    private final String ticket;

    public PayTrResponse(int i, Qr qr, String str) {
        qr.getClass();
        str.getClass();
        this.payment = i;
        this.qr = qr;
        this.ticket = str;
    }

    public static /* synthetic */ PayTrResponse copy$default(PayTrResponse payTrResponse, int i, Qr qr, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = payTrResponse.payment;
        }
        if ((i2 & 2) != 0) {
            qr = payTrResponse.qr;
        }
        if ((i2 & 4) != 0) {
            str = payTrResponse.ticket;
        }
        return payTrResponse.copy(i, qr, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPayment() {
        return this.payment;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Qr getQr() {
        return this.qr;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTicket() {
        return this.ticket;
    }

    public final PayTrResponse copy(int payment, Qr qr, String ticket) {
        qr.getClass();
        ticket.getClass();
        return new PayTrResponse(payment, qr, ticket);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayTrResponse)) {
            return false;
        }
        PayTrResponse payTrResponse = (PayTrResponse) other;
        return this.payment == payTrResponse.payment && qs2.H(this.qr, payTrResponse.qr) && qs2.H(this.ticket, payTrResponse.ticket);
    }

    public final int getPayment() {
        return this.payment;
    }

    public final Qr getQr() {
        return this.qr;
    }

    public final String getTicket() {
        return this.ticket;
    }

    public int hashCode() {
        return this.ticket.hashCode() + ((this.qr.hashCode() + (Integer.hashCode(this.payment) * 31)) * 31);
    }

    public String toString() {
        int i = this.payment;
        Qr qr = this.qr;
        String str = this.ticket;
        StringBuilder sb = new StringBuilder("PayTrResponse(payment=");
        sb.append(i);
        sb.append(", qr=");
        sb.append(qr);
        sb.append(", ticket=");
        return mk3.l(sb, str, ")");
    }
}
