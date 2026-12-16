package cu.picta.beta.data.remote.model.plans;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003Jw\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0014\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010/\u001a\u00020\bHÖ\u0081\u0004J\n\u00100\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013¨\u00061"}, d2 = {"Lcu/picta/beta/data/remote/model/plans/PaymentItemPub;", MediaItem.DEFAULT_MEDIA_ID, "code", MediaItem.DEFAULT_MEDIA_ID, "date", "description", "externalId", "id", MediaItem.DEFAULT_MEDIA_ID, "name", "price", "priceType", "seller", "Lcu/picta/beta/data/remote/model/plans/Seller;", "tax", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcu/picta/beta/data/remote/model/plans/Seller;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getDate", "getDescription", "getExternalId", "getId", "()I", "getName", "getPrice", "getPriceType", "getSeller", "()Lcu/picta/beta/data/remote/model/plans/Seller;", "getTax", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PaymentItemPub {
    public static final int $stable = 0;

    @dj5("code")
    private final String code;

    @dj5("date")
    private final String date;

    @dj5("description")
    private final String description;

    @dj5("external_id")
    private final String externalId;

    @dj5("id")
    private final int id;

    @dj5("name")
    private final String name;

    @dj5("price")
    private final String price;

    @dj5("price_type")
    private final String priceType;

    @dj5("seller")
    private final Seller seller;

    @dj5("tax")
    private final String tax;

    @dj5("type")
    private final String type;

    public PaymentItemPub(String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, Seller seller, String str8, String str9) {
        dt0.v(str, str2, str3, str4, str5);
        str6.getClass();
        str7.getClass();
        seller.getClass();
        str8.getClass();
        str9.getClass();
        this.code = str;
        this.date = str2;
        this.description = str3;
        this.externalId = str4;
        this.id = i;
        this.name = str5;
        this.price = str6;
        this.priceType = str7;
        this.seller = seller;
        this.tax = str8;
        this.type = str9;
    }

    public static /* synthetic */ PaymentItemPub copy$default(PaymentItemPub paymentItemPub, String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, Seller seller, String str8, String str9, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = paymentItemPub.code;
        }
        if ((i2 & 2) != 0) {
            str2 = paymentItemPub.date;
        }
        if ((i2 & 4) != 0) {
            str3 = paymentItemPub.description;
        }
        if ((i2 & 8) != 0) {
            str4 = paymentItemPub.externalId;
        }
        if ((i2 & 16) != 0) {
            i = paymentItemPub.id;
        }
        if ((i2 & 32) != 0) {
            str5 = paymentItemPub.name;
        }
        if ((i2 & 64) != 0) {
            str6 = paymentItemPub.price;
        }
        if ((i2 & 128) != 0) {
            str7 = paymentItemPub.priceType;
        }
        if ((i2 & 256) != 0) {
            seller = paymentItemPub.seller;
        }
        if ((i2 & 512) != 0) {
            str8 = paymentItemPub.tax;
        }
        if ((i2 & 1024) != 0) {
            str9 = paymentItemPub.type;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str7;
        Seller seller2 = seller;
        String str13 = str5;
        String str14 = str6;
        int i3 = i;
        String str15 = str3;
        return paymentItemPub.copy(str, str2, str15, str4, i3, str13, str14, str12, seller2, str10, str11);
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
    public final String getExternalId() {
        return this.externalId;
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
    public final String getPriceType() {
        return this.priceType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Seller getSeller() {
        return this.seller;
    }

    public final PaymentItemPub copy(String code, String date, String description, String externalId, int id, String name, String price, String priceType, Seller seller, String tax, String type) {
        dt0.v(code, date, description, externalId, name);
        price.getClass();
        priceType.getClass();
        seller.getClass();
        tax.getClass();
        type.getClass();
        return new PaymentItemPub(code, date, description, externalId, id, name, price, priceType, seller, tax, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentItemPub)) {
            return false;
        }
        PaymentItemPub paymentItemPub = (PaymentItemPub) other;
        return qs2.H(this.code, paymentItemPub.code) && qs2.H(this.date, paymentItemPub.date) && qs2.H(this.description, paymentItemPub.description) && qs2.H(this.externalId, paymentItemPub.externalId) && this.id == paymentItemPub.id && qs2.H(this.name, paymentItemPub.name) && qs2.H(this.price, paymentItemPub.price) && qs2.H(this.priceType, paymentItemPub.priceType) && qs2.H(this.seller, paymentItemPub.seller) && qs2.H(this.tax, paymentItemPub.tax) && qs2.H(this.type, paymentItemPub.type);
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

    public final String getExternalId() {
        return this.externalId;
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

    public final String getPriceType() {
        return this.priceType;
    }

    public final Seller getSeller() {
        return this.seller;
    }

    public final String getTax() {
        return this.tax;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return this.type.hashCode() + sn3.k(this.tax, (this.seller.hashCode() + sn3.k(this.priceType, sn3.k(this.price, sn3.k(this.name, dt0.d(this.id, sn3.k(this.externalId, sn3.k(this.description, sn3.k(this.date, this.code.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31)) * 31, 31);
    }

    public String toString() {
        String str = this.code;
        String str2 = this.date;
        String str3 = this.description;
        String str4 = this.externalId;
        int i = this.id;
        String str5 = this.name;
        String str6 = this.price;
        String str7 = this.priceType;
        Seller seller = this.seller;
        String str8 = this.tax;
        String str9 = this.type;
        StringBuilder sbO = mk3.o("PaymentItemPub(code=", str, ", date=", str2, ", description=");
        dt0.x(sbO, str3, ", externalId=", str4, ", id=");
        sn3.v(i, ", name=", str5, ", price=", sbO);
        dt0.x(sbO, str6, ", priceType=", str7, ", seller=");
        sbO.append(seller);
        sbO.append(", tax=");
        sbO.append(str8);
        sbO.append(", type=");
        return mk3.l(sbO, str9, ")");
    }
}
