package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dt0;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003Ji\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u0005HÆ\u0001J\u0014\u0010)\u001a\u00020\u00032\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010+\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015¨\u0006-"}, d2 = {"Lcu/picta/beta/data/remote/model/ListaReproduccionCanal;", MediaItem.DEFAULT_MEDIA_ID, "descarga", MediaItem.DEFAULT_MEDIA_ID, "fecha_creacion", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "nombre", "precio", "publicaciones", MediaItem.DEFAULT_MEDIA_ID, "Lcu/picta/beta/data/remote/model/ListaReproduccionPublicacion;", "tiempo_creacion", "tipo", "url_imagen", "<init>", "(ZLjava/lang/String;ILjava/lang/String;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDescarga", "()Z", "getFecha_creacion", "()Ljava/lang/String;", "getId", "()I", "getNombre", "getPrecio", "getPublicaciones", "()Ljava/util/List;", "getTiempo_creacion", "getTipo", "getUrl_imagen", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ListaReproduccionCanal {
    public static final int $stable = 8;
    private final boolean descarga;
    private final String fecha_creacion;
    private final int id;
    private final String nombre;
    private final int precio;
    private final List<ListaReproduccionPublicacion> publicaciones;
    private final String tiempo_creacion;
    private final String tipo;
    private final String url_imagen;

    public ListaReproduccionCanal(boolean z, String str, int i, String str2, int i2, List<ListaReproduccionPublicacion> list, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        list.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.descarga = z;
        this.fecha_creacion = str;
        this.id = i;
        this.nombre = str2;
        this.precio = i2;
        this.publicaciones = list;
        this.tiempo_creacion = str3;
        this.tipo = str4;
        this.url_imagen = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ListaReproduccionCanal copy$default(ListaReproduccionCanal listaReproduccionCanal, boolean z, String str, int i, String str2, int i2, List list, String str3, String str4, String str5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = listaReproduccionCanal.descarga;
        }
        if ((i3 & 2) != 0) {
            str = listaReproduccionCanal.fecha_creacion;
        }
        if ((i3 & 4) != 0) {
            i = listaReproduccionCanal.id;
        }
        if ((i3 & 8) != 0) {
            str2 = listaReproduccionCanal.nombre;
        }
        if ((i3 & 16) != 0) {
            i2 = listaReproduccionCanal.precio;
        }
        if ((i3 & 32) != 0) {
            list = listaReproduccionCanal.publicaciones;
        }
        if ((i3 & 64) != 0) {
            str3 = listaReproduccionCanal.tiempo_creacion;
        }
        if ((i3 & 128) != 0) {
            str4 = listaReproduccionCanal.tipo;
        }
        if ((i3 & 256) != 0) {
            str5 = listaReproduccionCanal.url_imagen;
        }
        String str6 = str4;
        String str7 = str5;
        List list2 = list;
        String str8 = str3;
        int i4 = i2;
        int i5 = i;
        return listaReproduccionCanal.copy(z, str, i5, str2, i4, list2, str8, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getDescarga() {
        return this.descarga;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFecha_creacion() {
        return this.fecha_creacion;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getPrecio() {
        return this.precio;
    }

    public final List<ListaReproduccionPublicacion> component6() {
        return this.publicaciones;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTiempo_creacion() {
        return this.tiempo_creacion;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTipo() {
        return this.tipo;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getUrl_imagen() {
        return this.url_imagen;
    }

    public final ListaReproduccionCanal copy(boolean descarga, String fecha_creacion, int id, String nombre, int precio, List<ListaReproduccionPublicacion> publicaciones, String tiempo_creacion, String tipo, String url_imagen) {
        fecha_creacion.getClass();
        nombre.getClass();
        publicaciones.getClass();
        tiempo_creacion.getClass();
        tipo.getClass();
        url_imagen.getClass();
        return new ListaReproduccionCanal(descarga, fecha_creacion, id, nombre, precio, publicaciones, tiempo_creacion, tipo, url_imagen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListaReproduccionCanal)) {
            return false;
        }
        ListaReproduccionCanal listaReproduccionCanal = (ListaReproduccionCanal) other;
        return this.descarga == listaReproduccionCanal.descarga && qs2.H(this.fecha_creacion, listaReproduccionCanal.fecha_creacion) && this.id == listaReproduccionCanal.id && qs2.H(this.nombre, listaReproduccionCanal.nombre) && this.precio == listaReproduccionCanal.precio && qs2.H(this.publicaciones, listaReproduccionCanal.publicaciones) && qs2.H(this.tiempo_creacion, listaReproduccionCanal.tiempo_creacion) && qs2.H(this.tipo, listaReproduccionCanal.tipo) && qs2.H(this.url_imagen, listaReproduccionCanal.url_imagen);
    }

    public final boolean getDescarga() {
        return this.descarga;
    }

    public final String getFecha_creacion() {
        return this.fecha_creacion;
    }

    public final int getId() {
        return this.id;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final int getPrecio() {
        return this.precio;
    }

    public final List<ListaReproduccionPublicacion> getPublicaciones() {
        return this.publicaciones;
    }

    public final String getTiempo_creacion() {
        return this.tiempo_creacion;
    }

    public final String getTipo() {
        return this.tipo;
    }

    public final String getUrl_imagen() {
        return this.url_imagen;
    }

    public int hashCode() {
        return this.url_imagen.hashCode() + sn3.k(this.tipo, sn3.k(this.tiempo_creacion, sn3.i(dt0.d(this.precio, sn3.k(this.nombre, dt0.d(this.id, sn3.k(this.fecha_creacion, Boolean.hashCode(this.descarga) * 31, 31), 31), 31), 31), 31, this.publicaciones), 31), 31);
    }

    public String toString() {
        boolean z = this.descarga;
        String str = this.fecha_creacion;
        int i = this.id;
        String str2 = this.nombre;
        int i2 = this.precio;
        List<ListaReproduccionPublicacion> list = this.publicaciones;
        String str3 = this.tiempo_creacion;
        String str4 = this.tipo;
        String str5 = this.url_imagen;
        StringBuilder sb = new StringBuilder("ListaReproduccionCanal(descarga=");
        sb.append(z);
        sb.append(", fecha_creacion=");
        sb.append(str);
        sb.append(", id=");
        sn3.v(i, ", nombre=", str2, ", precio=", sb);
        sb.append(i2);
        sb.append(", publicaciones=");
        sb.append(list);
        sb.append(", tiempo_creacion=");
        dt0.x(sb, str3, ", tipo=", str4, ", url_imagen=");
        return mk3.l(sb, str5, ")");
    }
}
