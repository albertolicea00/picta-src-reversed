package cu.picta.beta.data.remote.model.plans;

import androidx.media3.common.MediaItem;
import defpackage.mk3;
import defpackage.qs2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcu/picta/beta/data/remote/model/plans/PayEzResponse;", MediaItem.DEFAULT_MEDIA_ID, "payment_url", MediaItem.DEFAULT_MEDIA_ID, "code", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPayment_url", "()Ljava/lang/String;", "getCode", "component1", "component2", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", MediaItem.DEFAULT_MEDIA_ID, "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PayEzResponse {
    public static final int $stable = 0;
    private final String code;
    private final String payment_url;

    public PayEzResponse(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.payment_url = str;
        this.code = str2;
    }

    public static /* synthetic */ PayEzResponse copy$default(PayEzResponse payEzResponse, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = payEzResponse.payment_url;
        }
        if ((i & 2) != 0) {
            str2 = payEzResponse.code;
        }
        return payEzResponse.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPayment_url() {
        return this.payment_url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    public final PayEzResponse copy(String payment_url, String code) {
        payment_url.getClass();
        code.getClass();
        return new PayEzResponse(payment_url, code);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayEzResponse)) {
            return false;
        }
        PayEzResponse payEzResponse = (PayEzResponse) other;
        return qs2.H(this.payment_url, payEzResponse.payment_url) && qs2.H(this.code, payEzResponse.code);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getPayment_url() {
        return this.payment_url;
    }

    public int hashCode() {
        return this.code.hashCode() + (this.payment_url.hashCode() * 31);
    }

    public String toString() {
        return mk3.j("PayEzResponse(payment_url=", this.payment_url, ", code=", this.code, ")");
    }
}
