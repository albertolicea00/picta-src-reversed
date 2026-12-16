package cu.picta.beta.data.remote.model.notification;

import androidx.media3.common.MediaItem;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.ri6;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003JE\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0014\u0010!\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006%"}, d2 = {"Lcu/picta/beta/data/remote/model/notification/ComentarioNoti;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "texto", MediaItem.DEFAULT_MEDIA_ID, "fecha", "publicado", MediaItem.DEFAULT_MEDIA_ID, "usuario", "Lcu/picta/beta/data/remote/model/notification/UsuarioNoti;", "publicacion", "Lcu/picta/beta/data/remote/model/notification/PublicacionNoti;", "<init>", "(ILjava/lang/String;Ljava/lang/String;ZLcu/picta/beta/data/remote/model/notification/UsuarioNoti;Lcu/picta/beta/data/remote/model/notification/PublicacionNoti;)V", "getId", "()I", "getTexto", "()Ljava/lang/String;", "getFecha", "getPublicado", "()Z", "getUsuario", "()Lcu/picta/beta/data/remote/model/notification/UsuarioNoti;", "getPublicacion", "()Lcu/picta/beta/data/remote/model/notification/PublicacionNoti;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ComentarioNoti {
    public static final int $stable = 0;
    private final String fecha;
    private final int id;
    private final PublicacionNoti publicacion;
    private final boolean publicado;
    private final String texto;
    private final UsuarioNoti usuario;

    public ComentarioNoti(int i, String str, String str2, boolean z, UsuarioNoti usuarioNoti, PublicacionNoti publicacionNoti) {
        str.getClass();
        str2.getClass();
        usuarioNoti.getClass();
        publicacionNoti.getClass();
        this.id = i;
        this.texto = str;
        this.fecha = str2;
        this.publicado = z;
        this.usuario = usuarioNoti;
        this.publicacion = publicacionNoti;
    }

    public static /* synthetic */ ComentarioNoti copy$default(ComentarioNoti comentarioNoti, int i, String str, String str2, boolean z, UsuarioNoti usuarioNoti, PublicacionNoti publicacionNoti, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = comentarioNoti.id;
        }
        if ((i2 & 2) != 0) {
            str = comentarioNoti.texto;
        }
        if ((i2 & 4) != 0) {
            str2 = comentarioNoti.fecha;
        }
        if ((i2 & 8) != 0) {
            z = comentarioNoti.publicado;
        }
        if ((i2 & 16) != 0) {
            usuarioNoti = comentarioNoti.usuario;
        }
        if ((i2 & 32) != 0) {
            publicacionNoti = comentarioNoti.publicacion;
        }
        UsuarioNoti usuarioNoti2 = usuarioNoti;
        PublicacionNoti publicacionNoti2 = publicacionNoti;
        return comentarioNoti.copy(i, str, str2, z, usuarioNoti2, publicacionNoti2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTexto() {
        return this.texto;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFecha() {
        return this.fecha;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getPublicado() {
        return this.publicado;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final UsuarioNoti getUsuario() {
        return this.usuario;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PublicacionNoti getPublicacion() {
        return this.publicacion;
    }

    public final ComentarioNoti copy(int id, String texto, String fecha, boolean publicado, UsuarioNoti usuario, PublicacionNoti publicacion) {
        texto.getClass();
        fecha.getClass();
        usuario.getClass();
        publicacion.getClass();
        return new ComentarioNoti(id, texto, fecha, publicado, usuario, publicacion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComentarioNoti)) {
            return false;
        }
        ComentarioNoti comentarioNoti = (ComentarioNoti) other;
        return this.id == comentarioNoti.id && qs2.H(this.texto, comentarioNoti.texto) && qs2.H(this.fecha, comentarioNoti.fecha) && this.publicado == comentarioNoti.publicado && qs2.H(this.usuario, comentarioNoti.usuario) && qs2.H(this.publicacion, comentarioNoti.publicacion);
    }

    public final String getFecha() {
        return this.fecha;
    }

    public final int getId() {
        return this.id;
    }

    public final PublicacionNoti getPublicacion() {
        return this.publicacion;
    }

    public final boolean getPublicado() {
        return this.publicado;
    }

    public final String getTexto() {
        return this.texto;
    }

    public final UsuarioNoti getUsuario() {
        return this.usuario;
    }

    public int hashCode() {
        return this.publicacion.hashCode() + ((this.usuario.hashCode() + ri6.a(sn3.k(this.fecha, sn3.k(this.texto, Integer.hashCode(this.id) * 31, 31), 31), 31, this.publicado)) * 31);
    }

    public String toString() {
        int i = this.id;
        String str = this.texto;
        String str2 = this.fecha;
        boolean z = this.publicado;
        UsuarioNoti usuarioNoti = this.usuario;
        PublicacionNoti publicacionNoti = this.publicacion;
        StringBuilder sbM = mk3.m("ComentarioNoti(id=", ", texto=", i, str, ", fecha=");
        sbM.append(str2);
        sbM.append(", publicado=");
        sbM.append(z);
        sbM.append(", usuario=");
        sbM.append(usuarioNoti);
        sbM.append(", publicacion=");
        sbM.append(publicacionNoti);
        sbM.append(")");
        return sbM.toString();
    }
}
