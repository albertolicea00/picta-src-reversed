package cu.picta.beta.data.remote.model.plans;

import androidx.media3.common.MediaItem;
import defpackage.dt0;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\n\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\nHÆ\u0003J\t\u0010$\u001a\u00020\u000eHÆ\u0003Je\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\n2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0014\u0010&\u001a\u00020\u000e2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006*"}, d2 = {"Lcu/picta/beta/data/remote/model/plans/PlansMembresia;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "nombre", MediaItem.DEFAULT_MEDIA_ID, "descripcion", "precio", "duracion", "beneficios", MediaItem.DEFAULT_MEDIA_ID, "beneficios_info", "Lcu/picta/beta/data/remote/model/plans/Beneficios;", "activo", MediaItem.DEFAULT_MEDIA_ID, "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/util/List;Z)V", "getId", "()I", "getNombre", "()Ljava/lang/String;", "getDescripcion", "getPrecio", "getDuracion", "getBeneficios", "()Ljava/util/List;", "getBeneficios_info", "getActivo", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlansMembresia {
    public static final int $stable = 8;
    private final boolean activo;
    private final List<Integer> beneficios;
    private final List<Beneficios> beneficios_info;
    private final String descripcion;
    private final int duracion;
    private final int id;
    private final String nombre;
    private final String precio;

    public PlansMembresia(int i, String str, String str2, String str3, int i2, List<Integer> list, List<Beneficios> list2, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        list2.getClass();
        this.id = i;
        this.nombre = str;
        this.descripcion = str2;
        this.precio = str3;
        this.duracion = i2;
        this.beneficios = list;
        this.beneficios_info = list2;
        this.activo = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlansMembresia copy$default(PlansMembresia plansMembresia, int i, String str, String str2, String str3, int i2, List list, List list2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = plansMembresia.id;
        }
        if ((i3 & 2) != 0) {
            str = plansMembresia.nombre;
        }
        if ((i3 & 4) != 0) {
            str2 = plansMembresia.descripcion;
        }
        if ((i3 & 8) != 0) {
            str3 = plansMembresia.precio;
        }
        if ((i3 & 16) != 0) {
            i2 = plansMembresia.duracion;
        }
        if ((i3 & 32) != 0) {
            list = plansMembresia.beneficios;
        }
        if ((i3 & 64) != 0) {
            list2 = plansMembresia.beneficios_info;
        }
        if ((i3 & 128) != 0) {
            z = plansMembresia.activo;
        }
        List list3 = list2;
        boolean z2 = z;
        int i4 = i2;
        List list4 = list;
        return plansMembresia.copy(i, str, str2, str3, i4, list4, list3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescripcion() {
        return this.descripcion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrecio() {
        return this.precio;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDuracion() {
        return this.duracion;
    }

    public final List<Integer> component6() {
        return this.beneficios;
    }

    public final List<Beneficios> component7() {
        return this.beneficios_info;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getActivo() {
        return this.activo;
    }

    public final PlansMembresia copy(int id, String nombre, String descripcion, String precio, int duracion, List<Integer> beneficios, List<Beneficios> beneficios_info, boolean activo) {
        nombre.getClass();
        descripcion.getClass();
        precio.getClass();
        beneficios.getClass();
        beneficios_info.getClass();
        return new PlansMembresia(id, nombre, descripcion, precio, duracion, beneficios, beneficios_info, activo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlansMembresia)) {
            return false;
        }
        PlansMembresia plansMembresia = (PlansMembresia) other;
        return this.id == plansMembresia.id && qs2.H(this.nombre, plansMembresia.nombre) && qs2.H(this.descripcion, plansMembresia.descripcion) && qs2.H(this.precio, plansMembresia.precio) && this.duracion == plansMembresia.duracion && qs2.H(this.beneficios, plansMembresia.beneficios) && qs2.H(this.beneficios_info, plansMembresia.beneficios_info) && this.activo == plansMembresia.activo;
    }

    public final boolean getActivo() {
        return this.activo;
    }

    public final List<Integer> getBeneficios() {
        return this.beneficios;
    }

    public final List<Beneficios> getBeneficios_info() {
        return this.beneficios_info;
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

    public final String getNombre() {
        return this.nombre;
    }

    public final String getPrecio() {
        return this.precio;
    }

    public int hashCode() {
        return Boolean.hashCode(this.activo) + sn3.i(sn3.i(dt0.d(this.duracion, sn3.k(this.precio, sn3.k(this.descripcion, sn3.k(this.nombre, Integer.hashCode(this.id) * 31, 31), 31), 31), 31), 31, this.beneficios), 31, this.beneficios_info);
    }

    public String toString() {
        int i = this.id;
        String str = this.nombre;
        String str2 = this.descripcion;
        String str3 = this.precio;
        int i2 = this.duracion;
        List<Integer> list = this.beneficios;
        List<Beneficios> list2 = this.beneficios_info;
        boolean z = this.activo;
        StringBuilder sbM = mk3.m("PlansMembresia(id=", ", nombre=", i, str, ", descripcion=");
        dt0.x(sbM, str2, ", precio=", str3, ", duracion=");
        sbM.append(i2);
        sbM.append(", beneficios=");
        sbM.append(list);
        sbM.append(", beneficios_info=");
        sbM.append(list2);
        sbM.append(", activo=");
        sbM.append(z);
        sbM.append(")");
        return sbM.toString();
    }
}
