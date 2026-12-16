package cu.picta.beta.data.local.model.webSocket;

import androidx.media3.common.MediaItem;
import defpackage.i61;
import defpackage.mk3;
import defpackage.qs2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcu/picta/beta/data/local/model/webSocket/PaymentData;", MediaItem.DEFAULT_MEDIA_ID, "transaction_uuid", MediaItem.DEFAULT_MEDIA_ID, "status_denom", "error", "payment_id", MediaItem.DEFAULT_MEDIA_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getTransaction_uuid", "()Ljava/lang/String;", "getStatus_denom", "getError", "getPayment_id", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcu/picta/beta/data/local/model/webSocket/PaymentData;", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PaymentData {
    public static final int $stable = 0;
    private final String error;
    private final Integer payment_id;
    private final String status_denom;
    private final String transaction_uuid;

    public /* synthetic */ PaymentData(String str, String str2, String str3, Integer num, int i, i61 i61Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : num);
    }

    public static /* synthetic */ PaymentData copy$default(PaymentData paymentData, String str, String str2, String str3, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paymentData.transaction_uuid;
        }
        if ((i & 2) != 0) {
            str2 = paymentData.status_denom;
        }
        if ((i & 4) != 0) {
            str3 = paymentData.error;
        }
        if ((i & 8) != 0) {
            num = paymentData.payment_id;
        }
        return paymentData.copy(str, str2, str3, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTransaction_uuid() {
        return this.transaction_uuid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus_denom() {
        return this.status_denom;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getPayment_id() {
        return this.payment_id;
    }

    public final PaymentData copy(String transaction_uuid, String status_denom, String error, Integer payment_id) {
        return new PaymentData(transaction_uuid, status_denom, error, payment_id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentData)) {
            return false;
        }
        PaymentData paymentData = (PaymentData) other;
        return qs2.H(this.transaction_uuid, paymentData.transaction_uuid) && qs2.H(this.status_denom, paymentData.status_denom) && qs2.H(this.error, paymentData.error) && qs2.H(this.payment_id, paymentData.payment_id);
    }

    public final String getError() {
        return this.error;
    }

    public final Integer getPayment_id() {
        return this.payment_id;
    }

    public final String getStatus_denom() {
        return this.status_denom;
    }

    public final String getTransaction_uuid() {
        return this.transaction_uuid;
    }

    public int hashCode() {
        String str = this.transaction_uuid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.status_denom;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.error;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.payment_id;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        String str = this.transaction_uuid;
        String str2 = this.status_denom;
        String str3 = this.error;
        Integer num = this.payment_id;
        StringBuilder sbO = mk3.o("PaymentData(transaction_uuid=", str, ", status_denom=", str2, ", error=");
        sbO.append(str3);
        sbO.append(", payment_id=");
        sbO.append(num);
        sbO.append(")");
        return sbO.toString();
    }

    public PaymentData(String str, String str2, String str3, Integer num) {
        this.transaction_uuid = str;
        this.status_denom = str2;
        this.error = str3;
        this.payment_id = num;
    }

    public PaymentData() {
        this(null, null, null, null, 15, null);
    }
}
