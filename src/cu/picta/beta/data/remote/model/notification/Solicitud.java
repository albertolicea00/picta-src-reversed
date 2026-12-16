package cu.picta.beta.data.remote.model.notification;

import androidx.media3.common.MediaItem;
import defpackage.dt0;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0001HÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0001HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcu/picta/beta/data/remote/model/notification/Solicitud;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "tipo", MediaItem.DEFAULT_MEDIA_ID, "estado", "fecha", "data", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getId", "()I", "getTipo", "()Ljava/lang/String;", "getEstado", "getFecha", "getData", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Solicitud {
    public static final int $stable = 8;
    private final Object data;
    private final String estado;
    private final String fecha;
    private final int id;
    private final String tipo;

    public Solicitud(int i, String str, String str2, String str3, Object obj) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        obj.getClass();
        this.id = i;
        this.tipo = str;
        this.estado = str2;
        this.fecha = str3;
        this.data = obj;
    }

    public static /* synthetic */ Solicitud copy$default(Solicitud solicitud, int i, String str, String str2, String str3, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = solicitud.id;
        }
        if ((i2 & 2) != 0) {
            str = solicitud.tipo;
        }
        if ((i2 & 4) != 0) {
            str2 = solicitud.estado;
        }
        if ((i2 & 8) != 0) {
            str3 = solicitud.fecha;
        }
        if ((i2 & 16) != 0) {
            obj = solicitud.data;
        }
        Object obj3 = obj;
        String str4 = str2;
        return solicitud.copy(i, str, str4, str3, obj3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTipo() {
        return this.tipo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEstado() {
        return this.estado;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFecha() {
        return this.fecha;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Object getData() {
        return this.data;
    }

    public final Solicitud copy(int id, String tipo, String estado, String fecha, Object data) {
        tipo.getClass();
        estado.getClass();
        fecha.getClass();
        data.getClass();
        return new Solicitud(id, tipo, estado, fecha, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Solicitud)) {
            return false;
        }
        Solicitud solicitud = (Solicitud) other;
        return this.id == solicitud.id && qs2.H(this.tipo, solicitud.tipo) && qs2.H(this.estado, solicitud.estado) && qs2.H(this.fecha, solicitud.fecha) && qs2.H(this.data, solicitud.data);
    }

    public final Object getData() {
        return this.data;
    }

    public final String getEstado() {
        return this.estado;
    }

    public final String getFecha() {
        return this.fecha;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTipo() {
        return this.tipo;
    }

    public int hashCode() {
        return this.data.hashCode() + sn3.k(this.fecha, sn3.k(this.estado, sn3.k(this.tipo, Integer.hashCode(this.id) * 31, 31), 31), 31);
    }

    public String toString() {
        int i = this.id;
        String str = this.tipo;
        String str2 = this.estado;
        String str3 = this.fecha;
        Object obj = this.data;
        StringBuilder sbM = mk3.m("Solicitud(id=", ", tipo=", i, str, ", estado=");
        dt0.x(sbM, str2, ", fecha=", str3, ", data=");
        sbM.append(obj);
        sbM.append(")");
        return sbM.toString();
    }
}
