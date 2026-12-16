package cu.picta.beta.data.remote.model.update;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.qs2;
import defpackage.ri6;
import defpackage.sn3;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b2\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\u0006\u0010\u0014\u001a\u00020\u0006\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\t\u0010/\u001a\u00020\bHÆ\u0003J\t\u00100\u001a\u00020\u0006HÆ\u0003J\t\u00101\u001a\u00020\u000bHÆ\u0003J\t\u00102\u001a\u00020\u0006HÆ\u0003J\t\u00103\u001a\u00020\u0006HÆ\u0003J\t\u00104\u001a\u00020\u000fHÆ\u0003J\t\u00105\u001a\u00020\u000fHÆ\u0003J\t\u00106\u001a\u00020\bHÆ\u0003J\t\u00107\u001a\u00020\u0006HÆ\u0003J\t\u00108\u001a\u00020\u0006HÆ\u0003J\t\u00109\u001a\u00020\u0006HÆ\u0003J\t\u0010:\u001a\u00020\u0006HÆ\u0003J\t\u0010;\u001a\u00020\u000bHÆ\u0003J¥\u0001\u0010<\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u000bHÆ\u0001J\u0014\u0010=\u001a\u00020\u000b2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010?\u001a\u00020\bHÖ\u0081\u0004J\n\u0010@\u001a\u00020\u0006HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0016\u0010\r\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0016\u0010\u000e\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0016\u0010\u0011\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001eR\u0016\u0010\u0012\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0016\u0010\u0013\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0016\u0010\u0014\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001cR\u0016\u0010\u0015\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001cR\u0016\u0010\u0016\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010!¨\u0006A"}, d2 = {"Lcu/picta/beta/data/remote/model/update/UpdateResponseItem;", MediaItem.DEFAULT_MEDIA_ID, "categories", MediaItem.DEFAULT_MEDIA_ID, "Lcu/picta/beta/data/remote/model/update/Category;", "description", MediaItem.DEFAULT_MEDIA_ID, "downloadCount", MediaItem.DEFAULT_MEDIA_ID, "icon", "inPayed", MediaItem.DEFAULT_MEDIA_ID, "name", "packageName", "price", MediaItem.DEFAULT_MEDIA_ID, "rating", "saleCount", "sha256", "size", "type", "version", "withDb", "<init>", "(Ljava/util/List;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;DDILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getCategories", "()Ljava/util/List;", "getDescription", "()Ljava/lang/String;", "getDownloadCount", "()I", "getIcon", "getInPayed", "()Z", "getName", "getPackageName", "getPrice", "()D", "getRating", "getSaleCount", "getSha256", "getSize", "getType", "getVersion", "getWithDb", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UpdateResponseItem {
    public static final int $stable = 8;

    @dj5("categories")
    private final List<Category> categories;

    @dj5("description")
    private final String description;

    @dj5("download_count")
    private final int downloadCount;

    @dj5("icon")
    private final String icon;

    @dj5("in_payed")
    private final boolean inPayed;

    @dj5("name")
    private final String name;

    @dj5("package_name")
    private final String packageName;

    @dj5("price")
    private final double price;

    @dj5("rating")
    private final double rating;

    @dj5("sale_count")
    private final int saleCount;

    @dj5("sha256")
    private final String sha256;

    @dj5("size")
    private final String size;

    @dj5("type")
    private final String type;

    @dj5("version")
    private final String version;

    @dj5("with_db")
    private final boolean withDb;

    public UpdateResponseItem(List<Category> list, String str, int i, String str2, boolean z, String str3, String str4, double d, double d2, int i2, String str5, String str6, String str7, String str8, boolean z2) {
        list.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        this.categories = list;
        this.description = str;
        this.downloadCount = i;
        this.icon = str2;
        this.inPayed = z;
        this.name = str3;
        this.packageName = str4;
        this.price = d;
        this.rating = d2;
        this.saleCount = i2;
        this.sha256 = str5;
        this.size = str6;
        this.type = str7;
        this.version = str8;
        this.withDb = z2;
    }

    public final List<Category> component1() {
        return this.categories;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getSaleCount() {
        return this.saleCount;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSha256() {
        return this.sha256;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getWithDb() {
        return this.withDb;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDownloadCount() {
        return this.downloadCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getInPayed() {
        return this.inPayed;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getRating() {
        return this.rating;
    }

    public final UpdateResponseItem copy(List<Category> categories, String description, int downloadCount, String icon, boolean inPayed, String name, String packageName, double price, double rating, int saleCount, String sha256, String size, String type, String version, boolean withDb) {
        categories.getClass();
        description.getClass();
        icon.getClass();
        name.getClass();
        packageName.getClass();
        sha256.getClass();
        size.getClass();
        type.getClass();
        version.getClass();
        return new UpdateResponseItem(categories, description, downloadCount, icon, inPayed, name, packageName, price, rating, saleCount, sha256, size, type, version, withDb);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateResponseItem)) {
            return false;
        }
        UpdateResponseItem updateResponseItem = (UpdateResponseItem) other;
        return qs2.H(this.categories, updateResponseItem.categories) && qs2.H(this.description, updateResponseItem.description) && this.downloadCount == updateResponseItem.downloadCount && qs2.H(this.icon, updateResponseItem.icon) && this.inPayed == updateResponseItem.inPayed && qs2.H(this.name, updateResponseItem.name) && qs2.H(this.packageName, updateResponseItem.packageName) && Double.compare(this.price, updateResponseItem.price) == 0 && Double.compare(this.rating, updateResponseItem.rating) == 0 && this.saleCount == updateResponseItem.saleCount && qs2.H(this.sha256, updateResponseItem.sha256) && qs2.H(this.size, updateResponseItem.size) && qs2.H(this.type, updateResponseItem.type) && qs2.H(this.version, updateResponseItem.version) && this.withDb == updateResponseItem.withDb;
    }

    public final List<Category> getCategories() {
        return this.categories;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getDownloadCount() {
        return this.downloadCount;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final boolean getInPayed() {
        return this.inPayed;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final double getPrice() {
        return this.price;
    }

    public final double getRating() {
        return this.rating;
    }

    public final int getSaleCount() {
        return this.saleCount;
    }

    public final String getSha256() {
        return this.sha256;
    }

    public final String getSize() {
        return this.size;
    }

    public final String getType() {
        return this.type;
    }

    public final String getVersion() {
        return this.version;
    }

    public final boolean getWithDb() {
        return this.withDb;
    }

    public int hashCode() {
        return Boolean.hashCode(this.withDb) + sn3.k(this.version, sn3.k(this.type, sn3.k(this.size, sn3.k(this.sha256, dt0.d(this.saleCount, (Double.hashCode(this.rating) + ((Double.hashCode(this.price) + sn3.k(this.packageName, sn3.k(this.name, ri6.a(sn3.k(this.icon, dt0.d(this.downloadCount, sn3.k(this.description, this.categories.hashCode() * 31, 31), 31), 31), 31, this.inPayed), 31), 31)) * 31)) * 31, 31), 31), 31), 31), 31);
    }

    public String toString() {
        List<Category> list = this.categories;
        String str = this.description;
        int i = this.downloadCount;
        String str2 = this.icon;
        boolean z = this.inPayed;
        String str3 = this.name;
        String str4 = this.packageName;
        double d = this.price;
        double d2 = this.rating;
        int i2 = this.saleCount;
        String str5 = this.sha256;
        String str6 = this.size;
        String str7 = this.type;
        String str8 = this.version;
        boolean z2 = this.withDb;
        StringBuilder sb = new StringBuilder("UpdateResponseItem(categories=");
        sb.append(list);
        sb.append(", description=");
        sb.append(str);
        sb.append(", downloadCount=");
        sn3.v(i, ", icon=", str2, ", inPayed=", sb);
        sb.append(z);
        sb.append(", name=");
        sb.append(str3);
        sb.append(", packageName=");
        sb.append(str4);
        sb.append(", price=");
        sb.append(d);
        sb.append(", rating=");
        sb.append(d2);
        sb.append(", saleCount=");
        sn3.v(i2, ", sha256=", str5, ", size=", sb);
        dt0.x(sb, str6, ", type=", str7, ", version=");
        sb.append(str8);
        sb.append(", withDb=");
        sb.append(z2);
        sb.append(")");
        return sb.toString();
    }
}
