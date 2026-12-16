package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.ri6;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003Jc\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\tHÆ\u0001J\u0014\u0010(\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u000e\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018¨\u0006,"}, d2 = {"Lcu/picta/beta/data/remote/model/CanalPlan;", MediaItem.DEFAULT_MEDIA_ID, "alias", MediaItem.DEFAULT_MEDIA_ID, "descripcion", "duracion", MediaItem.DEFAULT_MEDIA_ID, "id", "internacional", MediaItem.DEFAULT_MEDIA_ID, "moneda", "nombre", "precio", MediaItem.DEFAULT_MEDIA_ID, "visible", "<init>", "(Ljava/lang/String;Ljava/lang/String;IIZLjava/lang/String;Ljava/lang/String;DZ)V", "getAlias", "()Ljava/lang/String;", "getDescripcion", "getDuracion", "()I", "getId", "getInternacional", "()Z", "getMoneda", "getNombre", "getPrecio", "()D", "getVisible", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CanalPlan {
    public static final int $stable = 0;

    @dj5("alias")
    private final String alias;

    @dj5("descripcion")
    private final String descripcion;

    @dj5("duracion")
    private final int duracion;

    @dj5("id")
    private final int id;

    @dj5("internacional")
    private final boolean internacional;

    @dj5("moneda")
    private final String moneda;

    @dj5("nombre")
    private final String nombre;

    @dj5("precio")
    private final double precio;

    @dj5("visible")
    private final boolean visible;

    public CanalPlan(String str, String str2, int i, int i2, boolean z, String str3, String str4, double d, boolean z2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.alias = str;
        this.descripcion = str2;
        this.duracion = i;
        this.id = i2;
        this.internacional = z;
        this.moneda = str3;
        this.nombre = str4;
        this.precio = d;
        this.visible = z2;
    }

    public static /* synthetic */ CanalPlan copy$default(CanalPlan canalPlan, String str, String str2, int i, int i2, boolean z, String str3, String str4, double d, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = canalPlan.alias;
        }
        if ((i3 & 2) != 0) {
            str2 = canalPlan.descripcion;
        }
        if ((i3 & 4) != 0) {
            i = canalPlan.duracion;
        }
        if ((i3 & 8) != 0) {
            i2 = canalPlan.id;
        }
        if ((i3 & 16) != 0) {
            z = canalPlan.internacional;
        }
        if ((i3 & 32) != 0) {
            str3 = canalPlan.moneda;
        }
        if ((i3 & 64) != 0) {
            str4 = canalPlan.nombre;
        }
        if ((i3 & 128) != 0) {
            d = canalPlan.precio;
        }
        if ((i3 & 256) != 0) {
            z2 = canalPlan.visible;
        }
        boolean z3 = z2;
        double d2 = d;
        String str5 = str3;
        String str6 = str4;
        boolean z4 = z;
        int i4 = i;
        return canalPlan.copy(str, str2, i4, i2, z4, str5, str6, d2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAlias() {
        return this.alias;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescripcion() {
        return this.descripcion;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDuracion() {
        return this.duracion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getInternacional() {
        return this.internacional;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMoneda() {
        return this.moneda;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getPrecio() {
        return this.precio;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getVisible() {
        return this.visible;
    }

    public final CanalPlan copy(String alias, String descripcion, int duracion, int id, boolean internacional, String moneda, String nombre, double precio, boolean visible) {
        alias.getClass();
        descripcion.getClass();
        moneda.getClass();
        nombre.getClass();
        return new CanalPlan(alias, descripcion, duracion, id, internacional, moneda, nombre, precio, visible);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CanalPlan)) {
            return false;
        }
        CanalPlan canalPlan = (CanalPlan) other;
        return qs2.H(this.alias, canalPlan.alias) && qs2.H(this.descripcion, canalPlan.descripcion) && this.duracion == canalPlan.duracion && this.id == canalPlan.id && this.internacional == canalPlan.internacional && qs2.H(this.moneda, canalPlan.moneda) && qs2.H(this.nombre, canalPlan.nombre) && Double.compare(this.precio, canalPlan.precio) == 0 && this.visible == canalPlan.visible;
    }

    public final String getAlias() {
        return this.alias;
    }

    public final String getDescripcion() {
        return this.descripcion;
    }

    public final int getDuracion() {
        return this.duracion;
    }

    public final int getId() {
        return this.id;
    }

    public final boolean getInternacional() {
        return this.internacional;
    }

    public final String getMoneda() {
        return this.moneda;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final double getPrecio() {
        return this.precio;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public int hashCode() {
        return Boolean.hashCode(this.visible) + ((Double.hashCode(this.precio) + sn3.k(this.nombre, sn3.k(this.moneda, ri6.a(dt0.d(this.id, dt0.d(this.duracion, sn3.k(this.descripcion, this.alias.hashCode() * 31, 31), 31), 31), 31, this.internacional), 31), 31)) * 31);
    }

    public String toString() {
        String str = this.alias;
        String str2 = this.descripcion;
        int i = this.duracion;
        int i2 = this.id;
        boolean z = this.internacional;
        String str3 = this.moneda;
        String str4 = this.nombre;
        double d = this.precio;
        boolean z2 = this.visible;
        StringBuilder sbO = mk3.o("CanalPlan(alias=", str, ", descripcion=", str2, ", duracion=");
        dt0.w(sbO, i, ", id=", i2, ", internacional=");
        sbO.append(z);
        sbO.append(", moneda=");
        sbO.append(str3);
        sbO.append(", nombre=");
        sbO.append(str4);
        sbO.append(", precio=");
        sbO.append(d);
        sbO.append(", visible=");
        sbO.append(z2);
        sbO.append(")");
        return sbO.toString();
    }
}
