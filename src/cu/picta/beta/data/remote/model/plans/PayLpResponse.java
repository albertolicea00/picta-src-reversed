package cu.picta.beta.data.remote.model.plans;

import androidx.media3.common.MediaItem;
import defpackage.dt0;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcu/picta/beta/data/remote/model/plans/PayLpResponse;", MediaItem.DEFAULT_MEDIA_ID, "code", MediaItem.DEFAULT_MEDIA_ID, "payment", MediaItem.DEFAULT_MEDIA_ID, "payment_url", "payment_url_lite", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getPayment", "()I", "getPayment_url", "getPayment_url_lite", "component1", "component2", "component3", "component4", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PayLpResponse {
    public static final int $stable = 0;
    private final String code;
    private final int payment;
    private final String payment_url;
    private final String payment_url_lite;

    public PayLpResponse(String str, int i, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.code = str;
        this.payment = i;
        this.payment_url = str2;
        this.payment_url_lite = str3;
    }

    public static /* synthetic */ PayLpResponse copy$default(PayLpResponse payLpResponse, String str, int i, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = payLpResponse.code;
        }
        if ((i2 & 2) != 0) {
            i = payLpResponse.payment;
        }
        if ((i2 & 4) != 0) {
            str2 = payLpResponse.payment_url;
        }
        if ((i2 & 8) != 0) {
            str3 = payLpResponse.payment_url_lite;
        }
        return payLpResponse.copy(str, i, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPayment() {
        return this.payment;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPayment_url() {
        return this.payment_url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPayment_url_lite() {
        return this.payment_url_lite;
    }

    public final PayLpResponse copy(String code, int payment, String payment_url, String payment_url_lite) {
        code.getClass();
        payment_url.getClass();
        payment_url_lite.getClass();
        return new PayLpResponse(code, payment, payment_url, payment_url_lite);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayLpResponse)) {
            return false;
        }
        PayLpResponse payLpResponse = (PayLpResponse) other;
        return qs2.H(this.code, payLpResponse.code) && this.payment == payLpResponse.payment && qs2.H(this.payment_url, payLpResponse.payment_url) && qs2.H(this.payment_url_lite, payLpResponse.payment_url_lite);
    }

    public final String getCode() {
        return this.code;
    }

    public final int getPayment() {
        return this.payment;
    }

    public final String getPayment_url() {
        return this.payment_url;
    }

    public final String getPayment_url_lite() {
        return this.payment_url_lite;
    }

    public int hashCode() {
        return this.payment_url_lite.hashCode() + sn3.k(this.payment_url, dt0.d(this.payment, this.code.hashCode() * 31, 31), 31);
    }

    public String toString() {
        return "PayLpResponse(code=" + this.code + ", payment=" + this.payment + ", payment_url=" + this.payment_url + ", payment_url_lite=" + this.payment_url_lite + ")";
    }
}
