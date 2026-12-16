package cu.picta.beta.data.remote.model.tv;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcu/picta/beta/data/remote/model/tv/Programacion;", MediaItem.DEFAULT_MEDIA_ID, "dia", MediaItem.DEFAULT_MEDIA_ID, "fecha", "programas", MediaItem.DEFAULT_MEDIA_ID, "Lcu/picta/beta/data/remote/model/tv/Programa;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getDia", "()Ljava/lang/String;", "getFecha", "getProgramas", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", MediaItem.DEFAULT_MEDIA_ID, "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Programacion {
    public static final int $stable = 8;

    @dj5("dia")
    private final String dia;

    @dj5("fecha")
    private final String fecha;

    @dj5("programas")
    private final List<Programa> programas;

    public Programacion(String str, String str2, List<Programa> list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.dia = str;
        this.fecha = str2;
        this.programas = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Programacion copy$default(Programacion programacion, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = programacion.dia;
        }
        if ((i & 2) != 0) {
            str2 = programacion.fecha;
        }
        if ((i & 4) != 0) {
            list = programacion.programas;
        }
        return programacion.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDia() {
        return this.dia;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFecha() {
        return this.fecha;
    }

    public final List<Programa> component3() {
        return this.programas;
    }

    public final Programacion copy(String dia, String fecha, List<Programa> programas) {
        dia.getClass();
        fecha.getClass();
        programas.getClass();
        return new Programacion(dia, fecha, programas);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Programacion)) {
            return false;
        }
        Programacion programacion = (Programacion) other;
        return qs2.H(this.dia, programacion.dia) && qs2.H(this.fecha, programacion.fecha) && qs2.H(this.programas, programacion.programas);
    }

    public final String getDia() {
        return this.dia;
    }

    public final String getFecha() {
        return this.fecha;
    }

    public final List<Programa> getProgramas() {
        return this.programas;
    }

    public int hashCode() {
        return this.programas.hashCode() + sn3.k(this.fecha, this.dia.hashCode() * 31, 31);
    }

    public String toString() {
        String str = this.dia;
        String str2 = this.fecha;
        List<Programa> list = this.programas;
        StringBuilder sbO = mk3.o("Programacion(dia=", str, ", fecha=", str2, ", programas=");
        sbO.append(list);
        sbO.append(")");
        return sbO.toString();
    }
}
