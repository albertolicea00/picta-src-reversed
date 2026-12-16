package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcu/picta/beta/data/remote/model/VisitaResponse;", MediaItem.DEFAULT_MEDIA_ID, "direccionIp", MediaItem.DEFAULT_MEDIA_ID, "fecha", "id", MediaItem.DEFAULT_MEDIA_ID, "publicacion", "usuario", "<init>", "(Ljava/lang/String;Ljava/lang/String;III)V", "getDireccionIp", "()Ljava/lang/String;", "getFecha", "getId", "()I", "getPublicacion", "getUsuario", "component1", "component2", "component3", "component4", "component5", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VisitaResponse {
    public static final int $stable = 0;

    @dj5("direccion_ip")
    private final String direccionIp;

    @dj5("fecha")
    private final String fecha;

    @dj5("id")
    private final int id;

    @dj5("publicacion")
    private final int publicacion;

    @dj5("usuario")
    private final int usuario;

    public VisitaResponse(String str, String str2, int i, int i2, int i3) {
        str.getClass();
        str2.getClass();
        this.direccionIp = str;
        this.fecha = str2;
        this.id = i;
        this.publicacion = i2;
        this.usuario = i3;
    }

    public static /* synthetic */ VisitaResponse copy$default(VisitaResponse visitaResponse, String str, String str2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = visitaResponse.direccionIp;
        }
        if ((i4 & 2) != 0) {
            str2 = visitaResponse.fecha;
        }
        if ((i4 & 4) != 0) {
            i = visitaResponse.id;
        }
        if ((i4 & 8) != 0) {
            i2 = visitaResponse.publicacion;
        }
        if ((i4 & 16) != 0) {
            i3 = visitaResponse.usuario;
        }
        int i5 = i3;
        int i6 = i;
        return visitaResponse.copy(str, str2, i6, i2, i5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDireccionIp() {
        return this.direccionIp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFecha() {
        return this.fecha;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPublicacion() {
        return this.publicacion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getUsuario() {
        return this.usuario;
    }

    public final VisitaResponse copy(String direccionIp, String fecha, int id, int publicacion, int usuario) {
        direccionIp.getClass();
        fecha.getClass();
        return new VisitaResponse(direccionIp, fecha, id, publicacion, usuario);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VisitaResponse)) {
            return false;
        }
        VisitaResponse visitaResponse = (VisitaResponse) other;
        return qs2.H(this.direccionIp, visitaResponse.direccionIp) && qs2.H(this.fecha, visitaResponse.fecha) && this.id == visitaResponse.id && this.publicacion == visitaResponse.publicacion && this.usuario == visitaResponse.usuario;
    }

    public final String getDireccionIp() {
        return this.direccionIp;
    }

    public final String getFecha() {
        return this.fecha;
    }

    public final int getId() {
        return this.id;
    }

    public final int getPublicacion() {
        return this.publicacion;
    }

    public final int getUsuario() {
        return this.usuario;
    }

    public int hashCode() {
        return Integer.hashCode(this.usuario) + dt0.d(this.publicacion, dt0.d(this.id, sn3.k(this.fecha, this.direccionIp.hashCode() * 31, 31), 31), 31);
    }

    public String toString() {
        String str = this.direccionIp;
        String str2 = this.fecha;
        int i = this.id;
        int i2 = this.publicacion;
        int i3 = this.usuario;
        StringBuilder sbO = mk3.o("VisitaResponse(direccionIp=", str, ", fecha=", str2, ", id=");
        dt0.w(sbO, i, ", publicacion=", i2, ", usuario=");
        return dt0.p(sbO, i3, ")");
    }
}
