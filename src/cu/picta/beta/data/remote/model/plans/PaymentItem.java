package cu.picta.beta.data.remote.model.plans;

import androidx.media3.common.MediaItem;
import defpackage.dt0;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003Jy\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0014\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010-\u001a\u00020\bHÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u0006/"}, d2 = {"Lcu/picta/beta/data/remote/model/plans/PaymentItem;", MediaItem.DEFAULT_MEDIA_ID, "code", MediaItem.DEFAULT_MEDIA_ID, "date", "description", "external_id", "id", MediaItem.DEFAULT_MEDIA_ID, "name", "price", "price_type", "seller", "tax", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getDate", "getDescription", "getExternal_id", "getId", "()I", "getName", "getPrice", "getPrice_type", "getSeller", "getTax", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PaymentItem {
    public static final int $stable = 0;
    private final String code;
    private final String date;
    private final String description;
    private final String external_id;
    private final int id;
    private final String name;
    private final String price;
    private final String price_type;
    private final String seller;
    private final String tax;
    private final String type;

    public PaymentItem(String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, String str8, String str9, String str10) {
        dt0.v(str, str2, str3, str4, str5);
        str6.getClass();
        str7.getClass();
        str9.getClass();
        str10.getClass();
        this.code = str;
        this.date = str2;
        this.description = str3;
        this.external_id = str4;
        this.id = i;
        this.name = str5;
        this.price = str6;
        this.price_type = str7;
        this.seller = str8;
        this.tax = str9;
        this.type = str10;
    }

    public static /* synthetic */ PaymentItem copy$default(PaymentItem paymentItem, String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, String str8, String str9, String str10, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = paymentItem.code;
        }
        if ((i2 & 2) != 0) {
            str2 = paymentItem.date;
        }
        if ((i2 & 4) != 0) {
            str3 = paymentItem.description;
        }
        if ((i2 & 8) != 0) {
            str4 = paymentItem.external_id;
        }
        if ((i2 & 16) != 0) {
            i = paymentItem.id;
        }
        if ((i2 & 32) != 0) {
            str5 = paymentItem.name;
        }
        if ((i2 & 64) != 0) {
            str6 = paymentItem.price;
        }
        if ((i2 & 128) != 0) {
            str7 = paymentItem.price_type;
        }
        if ((i2 & 256) != 0) {
            str8 = paymentItem.seller;
        }
        if ((i2 & 512) != 0) {
            str9 = paymentItem.tax;
        }
        if ((i2 & 1024) != 0) {
            str10 = paymentItem.type;
        }
        String str11 = str9;
        String str12 = str10;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        int i3 = i;
        String str17 = str3;
        return paymentItem.copy(str, str2, str17, str4, i3, str15, str16, str13, str14, str11, str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTax() {
        return this.tax;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExternal_id() {
        return this.external_id;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPrice_type() {
        return this.price_type;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSeller() {
        return this.seller;
    }

    public final PaymentItem copy(String code, String date, String description, String external_id, int id, String name, String price, String price_type, String seller, String tax, String type) {
        dt0.v(code, date, description, external_id, name);
        price.getClass();
        price_type.getClass();
        tax.getClass();
        type.getClass();
        return new PaymentItem(code, date, description, external_id, id, name, price, price_type, seller, tax, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentItem)) {
            return false;
        }
        PaymentItem paymentItem = (PaymentItem) other;
        return qs2.H(this.code, paymentItem.code) && qs2.H(this.date, paymentItem.date) && qs2.H(this.description, paymentItem.description) && qs2.H(this.external_id, paymentItem.external_id) && this.id == paymentItem.id && qs2.H(this.name, paymentItem.name) && qs2.H(this.price, paymentItem.price) && qs2.H(this.price_type, paymentItem.price_type) && qs2.H(this.seller, paymentItem.seller) && qs2.H(this.tax, paymentItem.tax) && qs2.H(this.type, paymentItem.type);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDate() {
        return this.date;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getExternal_id() {
        return this.external_id;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getPrice_type() {
        return this.price_type;
    }

    public final String getSeller() {
        return this.seller;
    }

    public final String getTax() {
        return this.tax;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iK = sn3.k(this.price_type, sn3.k(this.price, sn3.k(this.name, dt0.d(this.id, sn3.k(this.external_id, sn3.k(this.description, sn3.k(this.date, this.code.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31);
        String str = this.seller;
        return this.type.hashCode() + sn3.k(this.tax, (iK + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public String toString() {
        String str = this.code;
        String str2 = this.date;
        String str3 = this.description;
        String str4 = this.external_id;
        int i = this.id;
        String str5 = this.name;
        String str6 = this.price;
        String str7 = this.price_type;
        String str8 = this.seller;
        String str9 = this.tax;
        String str10 = this.type;
        StringBuilder sbO = mk3.o("PaymentItem(code=", str, ", date=", str2, ", description=");
        dt0.x(sbO, str3, ", external_id=", str4, ", id=");
        sn3.v(i, ", name=", str5, ", price=", sbO);
        dt0.x(sbO, str6, ", price_type=", str7, ", seller=");
        dt0.x(sbO, str8, ", tax=", str9, ", type=");
        return mk3.l(sbO, str10, ")");
    }
}
