package cu.picta.beta.data.remote.model.suscripcion;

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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\u001e"}, d2 = {"Lcu/picta/beta/data/remote/model/suscripcion/SuscripcionResponse;", MediaItem.DEFAULT_MEDIA_ID, "canal", MediaItem.DEFAULT_MEDIA_ID, "fecha", MediaItem.DEFAULT_MEDIA_ID, "id", "recibirNotificacion", MediaItem.DEFAULT_MEDIA_ID, "usuario", "<init>", "(ILjava/lang/String;IZI)V", "getCanal", "()I", "getFecha", "()Ljava/lang/String;", "getId", "getRecibirNotificacion", "()Z", "getUsuario", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SuscripcionResponse {
    public static final int $stable = 0;
    private final int canal;
    private final String fecha;
    private final int id;

    @dj5("recibir_notificacion")
    private final boolean recibirNotificacion;
    private final int usuario;

    public SuscripcionResponse(int i, String str, int i2, boolean z, int i3) {
        str.getClass();
        this.canal = i;
        this.fecha = str;
        this.id = i2;
        this.recibirNotificacion = z;
        this.usuario = i3;
    }

    public static /* synthetic */ SuscripcionResponse copy$default(SuscripcionResponse suscripcionResponse, int i, String str, int i2, boolean z, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = suscripcionResponse.canal;
        }
        if ((i4 & 2) != 0) {
            str = suscripcionResponse.fecha;
        }
        if ((i4 & 4) != 0) {
            i2 = suscripcionResponse.id;
        }
        if ((i4 & 8) != 0) {
            z = suscripcionResponse.recibirNotificacion;
        }
        if ((i4 & 16) != 0) {
            i3 = suscripcionResponse.usuario;
        }
        int i5 = i3;
        int i6 = i2;
        return suscripcionResponse.copy(i, str, i6, z, i5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCanal() {
        return this.canal;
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
    public final boolean getRecibirNotificacion() {
        return this.recibirNotificacion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getUsuario() {
        return this.usuario;
    }

    public final SuscripcionResponse copy(int canal, String fecha, int id, boolean recibirNotificacion, int usuario) {
        fecha.getClass();
        return new SuscripcionResponse(canal, fecha, id, recibirNotificacion, usuario);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuscripcionResponse)) {
            return false;
        }
        SuscripcionResponse suscripcionResponse = (SuscripcionResponse) other;
        return this.canal == suscripcionResponse.canal && qs2.H(this.fecha, suscripcionResponse.fecha) && this.id == suscripcionResponse.id && this.recibirNotificacion == suscripcionResponse.recibirNotificacion && this.usuario == suscripcionResponse.usuario;
    }

    public final int getCanal() {
        return this.canal;
    }

    public final String getFecha() {
        return this.fecha;
    }

    public final int getId() {
        return this.id;
    }

    public final boolean getRecibirNotificacion() {
        return this.recibirNotificacion;
    }

    public final int getUsuario() {
        return this.usuario;
    }

    public int hashCode() {
        return Integer.hashCode(this.usuario) + ri6.a(dt0.d(this.id, sn3.k(this.fecha, Integer.hashCode(this.canal) * 31, 31), 31), 31, this.recibirNotificacion);
    }

    public String toString() {
        int i = this.canal;
        String str = this.fecha;
        int i2 = this.id;
        boolean z = this.recibirNotificacion;
        int i3 = this.usuario;
        StringBuilder sbM = mk3.m("SuscripcionResponse(canal=", ", fecha=", i, str, ", id=");
        sbM.append(i2);
        sbM.append(", recibirNotificacion=");
        sbM.append(z);
        sbM.append(", usuario=");
        return dt0.p(sbM, i3, ")");
    }
}
