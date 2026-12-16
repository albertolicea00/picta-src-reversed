package cu.picta.beta.data.remote.model.plans;

import androidx.media3.common.MediaItem;
import defpackage.dt0;
import defpackage.i61;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u0018J^\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010\"J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020\fHÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018¨\u0006("}, d2 = {"Lcu/picta/beta/data/remote/model/plans/PayRequest;", MediaItem.DEFAULT_MEDIA_ID, "gateway", MediaItem.DEFAULT_MEDIA_ID, "type", "buyer", "buyer_phone", "items", MediaItem.DEFAULT_MEDIA_ID, "Lcu/picta/beta/data/remote/model/plans/Pay;", "return_url", "canal_id", MediaItem.DEFAULT_MEDIA_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;)V", "getGateway", "()Ljava/lang/String;", "getType", "getBuyer", "getBuyer_phone", "getItems", "()Ljava/util/List;", "getReturn_url", "getCanal_id", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;)Lcu/picta/beta/data/remote/model/plans/PayRequest;", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PayRequest {
    public static final int $stable = 8;
    private final String buyer;
    private final String buyer_phone;
    private final Integer canal_id;
    private final String gateway;
    private final List<Pay> items;
    private final String return_url;
    private final String type;

    public PayRequest(String str, String str2, String str3, String str4, List<Pay> list, String str5, Integer num) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        list.getClass();
        this.gateway = str;
        this.type = str2;
        this.buyer = str3;
        this.buyer_phone = str4;
        this.items = list;
        this.return_url = str5;
        this.canal_id = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PayRequest copy$default(PayRequest payRequest, String str, String str2, String str3, String str4, List list, String str5, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = payRequest.gateway;
        }
        if ((i & 2) != 0) {
            str2 = payRequest.type;
        }
        if ((i & 4) != 0) {
            str3 = payRequest.buyer;
        }
        if ((i & 8) != 0) {
            str4 = payRequest.buyer_phone;
        }
        if ((i & 16) != 0) {
            list = payRequest.items;
        }
        if ((i & 32) != 0) {
            str5 = payRequest.return_url;
        }
        if ((i & 64) != 0) {
            num = payRequest.canal_id;
        }
        String str6 = str5;
        Integer num2 = num;
        List list2 = list;
        String str7 = str3;
        return payRequest.copy(str, str2, str7, str4, list2, str6, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGateway() {
        return this.gateway;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBuyer() {
        return this.buyer;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBuyer_phone() {
        return this.buyer_phone;
    }

    public final List<Pay> component5() {
        return this.items;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getReturn_url() {
        return this.return_url;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getCanal_id() {
        return this.canal_id;
    }

    public final PayRequest copy(String gateway, String type, String buyer, String buyer_phone, List<Pay> items, String return_url, Integer canal_id) {
        gateway.getClass();
        type.getClass();
        buyer.getClass();
        buyer_phone.getClass();
        items.getClass();
        return new PayRequest(gateway, type, buyer, buyer_phone, items, return_url, canal_id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayRequest)) {
            return false;
        }
        PayRequest payRequest = (PayRequest) other;
        return qs2.H(this.gateway, payRequest.gateway) && qs2.H(this.type, payRequest.type) && qs2.H(this.buyer, payRequest.buyer) && qs2.H(this.buyer_phone, payRequest.buyer_phone) && qs2.H(this.items, payRequest.items) && qs2.H(this.return_url, payRequest.return_url) && qs2.H(this.canal_id, payRequest.canal_id);
    }

    public final String getBuyer() {
        return this.buyer;
    }

    public final String getBuyer_phone() {
        return this.buyer_phone;
    }

    public final Integer getCanal_id() {
        return this.canal_id;
    }

    public final String getGateway() {
        return this.gateway;
    }

    public final List<Pay> getItems() {
        return this.items;
    }

    public final String getReturn_url() {
        return this.return_url;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int i = sn3.i(sn3.k(this.buyer_phone, sn3.k(this.buyer, sn3.k(this.type, this.gateway.hashCode() * 31, 31), 31), 31), 31, this.items);
        String str = this.return_url;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.canal_id;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        String str = this.gateway;
        String str2 = this.type;
        String str3 = this.buyer;
        String str4 = this.buyer_phone;
        List<Pay> list = this.items;
        String str5 = this.return_url;
        Integer num = this.canal_id;
        StringBuilder sbO = mk3.o("PayRequest(gateway=", str, ", type=", str2, ", buyer=");
        dt0.x(sbO, str3, ", buyer_phone=", str4, ", items=");
        sbO.append(list);
        sbO.append(", return_url=");
        sbO.append(str5);
        sbO.append(", canal_id=");
        sbO.append(num);
        sbO.append(")");
        return sbO.toString();
    }

    public /* synthetic */ PayRequest(String str, String str2, String str3, String str4, List list, String str5, Integer num, int i, i61 i61Var) {
        this(str, str2, str3, str4, list, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : num);
    }
}
