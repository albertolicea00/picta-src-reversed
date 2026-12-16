package cu.picta.beta.data.remote.model.suscripcion;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.ri6;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\""}, d2 = {"Lcu/picta/beta/data/remote/model/suscripcion/Suscripcion;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "fecha", MediaItem.DEFAULT_MEDIA_ID, "recibirNotificacion", MediaItem.DEFAULT_MEDIA_ID, "canal", "Lcu/picta/beta/data/remote/model/suscripcion/CanalSuscripcion;", "usuario", "Lcu/picta/beta/data/remote/model/suscripcion/UsuarioSuscripcion;", "<init>", "(ILjava/lang/String;ZLcu/picta/beta/data/remote/model/suscripcion/CanalSuscripcion;Lcu/picta/beta/data/remote/model/suscripcion/UsuarioSuscripcion;)V", "getId", "()I", "getFecha", "()Ljava/lang/String;", "getRecibirNotificacion", "()Z", "getCanal", "()Lcu/picta/beta/data/remote/model/suscripcion/CanalSuscripcion;", "getUsuario", "()Lcu/picta/beta/data/remote/model/suscripcion/UsuarioSuscripcion;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Suscripcion {
    public static final int $stable = 0;
    private final CanalSuscripcion canal;
    private final String fecha;
    private final int id;

    @dj5("recibir_notificacion")
    private final boolean recibirNotificacion;
    private final UsuarioSuscripcion usuario;

    public Suscripcion(int i, String str, boolean z, CanalSuscripcion canalSuscripcion, UsuarioSuscripcion usuarioSuscripcion) {
        str.getClass();
        canalSuscripcion.getClass();
        usuarioSuscripcion.getClass();
        this.id = i;
        this.fecha = str;
        this.recibirNotificacion = z;
        this.canal = canalSuscripcion;
        this.usuario = usuarioSuscripcion;
    }

    public static /* synthetic */ Suscripcion copy$default(Suscripcion suscripcion, int i, String str, boolean z, CanalSuscripcion canalSuscripcion, UsuarioSuscripcion usuarioSuscripcion, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = suscripcion.id;
        }
        if ((i2 & 2) != 0) {
            str = suscripcion.fecha;
        }
        if ((i2 & 4) != 0) {
            z = suscripcion.recibirNotificacion;
        }
        if ((i2 & 8) != 0) {
            canalSuscripcion = suscripcion.canal;
        }
        if ((i2 & 16) != 0) {
            usuarioSuscripcion = suscripcion.usuario;
        }
        UsuarioSuscripcion usuarioSuscripcion2 = usuarioSuscripcion;
        boolean z2 = z;
        return suscripcion.copy(i, str, z2, canalSuscripcion, usuarioSuscripcion2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFecha() {
        return this.fecha;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getRecibirNotificacion() {
        return this.recibirNotificacion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CanalSuscripcion getCanal() {
        return this.canal;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final UsuarioSuscripcion getUsuario() {
        return this.usuario;
    }

    public final Suscripcion copy(int id, String fecha, boolean recibirNotificacion, CanalSuscripcion canal, UsuarioSuscripcion usuario) {
        fecha.getClass();
        canal.getClass();
        usuario.getClass();
        return new Suscripcion(id, fecha, recibirNotificacion, canal, usuario);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Suscripcion)) {
            return false;
        }
        Suscripcion suscripcion = (Suscripcion) other;
        return this.id == suscripcion.id && qs2.H(this.fecha, suscripcion.fecha) && this.recibirNotificacion == suscripcion.recibirNotificacion && qs2.H(this.canal, suscripcion.canal) && qs2.H(this.usuario, suscripcion.usuario);
    }

    public final CanalSuscripcion getCanal() {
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

    public final UsuarioSuscripcion getUsuario() {
        return this.usuario;
    }

    public int hashCode() {
        return this.usuario.hashCode() + ((this.canal.hashCode() + ri6.a(sn3.k(this.fecha, Integer.hashCode(this.id) * 31, 31), 31, this.recibirNotificacion)) * 31);
    }

    public String toString() {
        int i = this.id;
        String str = this.fecha;
        boolean z = this.recibirNotificacion;
        CanalSuscripcion canalSuscripcion = this.canal;
        UsuarioSuscripcion usuarioSuscripcion = this.usuario;
        StringBuilder sbM = mk3.m("Suscripcion(id=", ", fecha=", i, str, ", recibirNotificacion=");
        sbM.append(z);
        sbM.append(", canal=");
        sbM.append(canalSuscripcion);
        sbM.append(", usuario=");
        sbM.append(usuarioSuscripcion);
        sbM.append(")");
        return sbM.toString();
    }
}
