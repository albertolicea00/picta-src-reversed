package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dt0;
import defpackage.qs2;
import defpackage.sn3;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\rHÆ\u0003Ji\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\rHÆ\u0001J\u0014\u0010)\u001a\u00020\u00032\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010+\u001a\u00020\rHÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001c¨\u0006-"}, d2 = {"Lcu/picta/beta/data/remote/model/Seccion;", MediaItem.DEFAULT_MEDIA_ID, "activo", MediaItem.DEFAULT_MEDIA_ID, "estilo", MediaItem.DEFAULT_MEDIA_ID, "fecha", "fecha_fin", "fecha_ini", "filtros", MediaItem.DEFAULT_MEDIA_ID, "Lcu/picta/beta/data/remote/model/FiltroSeccion;", "id", MediaItem.DEFAULT_MEDIA_ID, "nombre", "prioridad", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;I)V", "getActivo", "()Z", "getEstilo", "()Ljava/lang/String;", "getFecha", "getFecha_fin", "getFecha_ini", "getFiltros", "()Ljava/util/List;", "getId", "()I", "getNombre", "getPrioridad", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Seccion {
    public static final int $stable = 8;
    private final boolean activo;
    private final String estilo;
    private final String fecha;
    private final String fecha_fin;
    private final String fecha_ini;
    private final List<FiltroSeccion> filtros;
    private final int id;
    private final String nombre;
    private final int prioridad;

    public Seccion(boolean z, String str, String str2, String str3, String str4, List<FiltroSeccion> list, int i, String str5, int i2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        list.getClass();
        str5.getClass();
        this.activo = z;
        this.estilo = str;
        this.fecha = str2;
        this.fecha_fin = str3;
        this.fecha_ini = str4;
        this.filtros = list;
        this.id = i;
        this.nombre = str5;
        this.prioridad = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Seccion copy$default(Seccion seccion, boolean z, String str, String str2, String str3, String str4, List list, int i, String str5, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = seccion.activo;
        }
        if ((i3 & 2) != 0) {
            str = seccion.estilo;
        }
        if ((i3 & 4) != 0) {
            str2 = seccion.fecha;
        }
        if ((i3 & 8) != 0) {
            str3 = seccion.fecha_fin;
        }
        if ((i3 & 16) != 0) {
            str4 = seccion.fecha_ini;
        }
        if ((i3 & 32) != 0) {
            list = seccion.filtros;
        }
        if ((i3 & 64) != 0) {
            i = seccion.id;
        }
        if ((i3 & 128) != 0) {
            str5 = seccion.nombre;
        }
        if ((i3 & 256) != 0) {
            i2 = seccion.prioridad;
        }
        String str6 = str5;
        int i4 = i2;
        List list2 = list;
        int i5 = i;
        String str7 = str4;
        String str8 = str2;
        return seccion.copy(z, str, str8, str3, str7, list2, i5, str6, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getActivo() {
        return this.activo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEstilo() {
        return this.estilo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFecha() {
        return this.fecha;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFecha_fin() {
        return this.fecha_fin;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFecha_ini() {
        return this.fecha_ini;
    }

    public final List<FiltroSeccion> component6() {
        return this.filtros;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getPrioridad() {
        return this.prioridad;
    }

    public final Seccion copy(boolean activo, String estilo, String fecha, String fecha_fin, String fecha_ini, List<FiltroSeccion> filtros, int id, String nombre, int prioridad) {
        estilo.getClass();
        fecha.getClass();
        fecha_fin.getClass();
        fecha_ini.getClass();
        filtros.getClass();
        nombre.getClass();
        return new Seccion(activo, estilo, fecha, fecha_fin, fecha_ini, filtros, id, nombre, prioridad);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Seccion)) {
            return false;
        }
        Seccion seccion = (Seccion) other;
        return this.activo == seccion.activo && qs2.H(this.estilo, seccion.estilo) && qs2.H(this.fecha, seccion.fecha) && qs2.H(this.fecha_fin, seccion.fecha_fin) && qs2.H(this.fecha_ini, seccion.fecha_ini) && qs2.H(this.filtros, seccion.filtros) && this.id == seccion.id && qs2.H(this.nombre, seccion.nombre) && this.prioridad == seccion.prioridad;
    }

    public final boolean getActivo() {
        return this.activo;
    }

    public final String getEstilo() {
        return this.estilo;
    }

    public final String getFecha() {
        return this.fecha;
    }

    public final String getFecha_fin() {
        return this.fecha_fin;
    }

    public final String getFecha_ini() {
        return this.fecha_ini;
    }

    public final List<FiltroSeccion> getFiltros() {
        return this.filtros;
    }

    public final int getId() {
        return this.id;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final int getPrioridad() {
        return this.prioridad;
    }

    public int hashCode() {
        return Integer.hashCode(this.prioridad) + sn3.k(this.nombre, dt0.d(this.id, sn3.i(sn3.k(this.fecha_ini, sn3.k(this.fecha_fin, sn3.k(this.fecha, sn3.k(this.estilo, Boolean.hashCode(this.activo) * 31, 31), 31), 31), 31), 31, this.filtros), 31), 31);
    }

    public String toString() {
        boolean z = this.activo;
        String str = this.estilo;
        String str2 = this.fecha;
        String str3 = this.fecha_fin;
        String str4 = this.fecha_ini;
        List<FiltroSeccion> list = this.filtros;
        int i = this.id;
        String str5 = this.nombre;
        int i2 = this.prioridad;
        StringBuilder sb = new StringBuilder("Seccion(activo=");
        sb.append(z);
        sb.append(", estilo=");
        sb.append(str);
        sb.append(", fecha=");
        dt0.x(sb, str2, ", fecha_fin=", str3, ", fecha_ini=");
        sb.append(str4);
        sb.append(", filtros=");
        sb.append(list);
        sb.append(", id=");
        sn3.v(i, ", nombre=", str5, ", prioridad=", sb);
        return dt0.p(sb, i2, ")");
    }
}
