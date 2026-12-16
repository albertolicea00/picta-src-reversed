package cu.picta.beta.data.remote.model.notification;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b(\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\nHÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u00103\u001a\u00020\u000fHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u00105\u001a\u00020\u0007HÆ\u0003J\t\u00106\u001a\u00020\u0007HÆ\u0003J\t\u00107\u001a\u00020\u0015HÆ\u0003J\u0089\u0001\u00108\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001J\u0014\u00109\u001a\u00020\u00152\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010;\u001a\u00020\nHÖ\u0081\u0004J\n\u0010<\u001a\u00020\u0007HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\u000e\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0016\u0010\u0012\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0016\u0010\u0013\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0016\u0010\u0014\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006="}, d2 = {"Lcu/picta/beta/data/remote/model/notification/Notification;", MediaItem.DEFAULT_MEDIA_ID, "api", "Lcu/picta/beta/data/remote/model/notification/Api;", "comentario", "Lcu/picta/beta/data/remote/model/notification/ComentarioNoti;", "emisor", MediaItem.DEFAULT_MEDIA_ID, "fechaCreacion", "id", MediaItem.DEFAULT_MEDIA_ID, "identificador", "publicacion", "Lcu/picta/beta/data/remote/model/notification/Publicacion;", "receptor", "Lcu/picta/beta/data/remote/model/notification/Receptor;", "solicitud", "Lcu/picta/beta/data/remote/model/notification/Solicitud;", "tiempoCreacion", "tipo", "vista", MediaItem.DEFAULT_MEDIA_ID, "<init>", "(Lcu/picta/beta/data/remote/model/notification/Api;Lcu/picta/beta/data/remote/model/notification/ComentarioNoti;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcu/picta/beta/data/remote/model/notification/Publicacion;Lcu/picta/beta/data/remote/model/notification/Receptor;Lcu/picta/beta/data/remote/model/notification/Solicitud;Ljava/lang/String;Ljava/lang/String;Z)V", "getApi", "()Lcu/picta/beta/data/remote/model/notification/Api;", "getComentario", "()Lcu/picta/beta/data/remote/model/notification/ComentarioNoti;", "getEmisor", "()Ljava/lang/String;", "getFechaCreacion", "getId", "()I", "getIdentificador", "getPublicacion", "()Lcu/picta/beta/data/remote/model/notification/Publicacion;", "getReceptor", "()Lcu/picta/beta/data/remote/model/notification/Receptor;", "getSolicitud", "()Lcu/picta/beta/data/remote/model/notification/Solicitud;", "getTiempoCreacion", "getTipo", "getVista", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Notification {
    public static final int $stable = 8;

    @dj5("api")
    private final Api api;

    @dj5("comentario")
    private final ComentarioNoti comentario;

    @dj5("emisor")
    private final String emisor;

    @dj5("fecha_creacion")
    private final String fechaCreacion;

    @dj5("id")
    private final int id;

    @dj5("identificador")
    private final String identificador;

    @dj5("publicacion")
    private final Publicacion publicacion;

    @dj5("receptor")
    private final Receptor receptor;

    @dj5("solicitud")
    private final Solicitud solicitud;

    @dj5("tiempo_creacion")
    private final String tiempoCreacion;

    @dj5("tipo")
    private final String tipo;

    @dj5("vista")
    private final boolean vista;

    public Notification(Api api, ComentarioNoti comentarioNoti, String str, String str2, int i, String str3, Publicacion publicacion, Receptor receptor, Solicitud solicitud, String str4, String str5, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        receptor.getClass();
        str4.getClass();
        str5.getClass();
        this.api = api;
        this.comentario = comentarioNoti;
        this.emisor = str;
        this.fechaCreacion = str2;
        this.id = i;
        this.identificador = str3;
        this.publicacion = publicacion;
        this.receptor = receptor;
        this.solicitud = solicitud;
        this.tiempoCreacion = str4;
        this.tipo = str5;
        this.vista = z;
    }

    public static /* synthetic */ Notification copy$default(Notification notification, Api api, ComentarioNoti comentarioNoti, String str, String str2, int i, String str3, Publicacion publicacion, Receptor receptor, Solicitud solicitud, String str4, String str5, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            api = notification.api;
        }
        if ((i2 & 2) != 0) {
            comentarioNoti = notification.comentario;
        }
        if ((i2 & 4) != 0) {
            str = notification.emisor;
        }
        if ((i2 & 8) != 0) {
            str2 = notification.fechaCreacion;
        }
        if ((i2 & 16) != 0) {
            i = notification.id;
        }
        if ((i2 & 32) != 0) {
            str3 = notification.identificador;
        }
        if ((i2 & 64) != 0) {
            publicacion = notification.publicacion;
        }
        if ((i2 & 128) != 0) {
            receptor = notification.receptor;
        }
        if ((i2 & 256) != 0) {
            solicitud = notification.solicitud;
        }
        if ((i2 & 512) != 0) {
            str4 = notification.tiempoCreacion;
        }
        if ((i2 & 1024) != 0) {
            str5 = notification.tipo;
        }
        if ((i2 & 2048) != 0) {
            z = notification.vista;
        }
        String str6 = str5;
        boolean z2 = z;
        Solicitud solicitud2 = solicitud;
        String str7 = str4;
        Publicacion publicacion2 = publicacion;
        Receptor receptor2 = receptor;
        int i3 = i;
        String str8 = str3;
        return notification.copy(api, comentarioNoti, str, str2, i3, str8, publicacion2, receptor2, solicitud2, str7, str6, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Api getApi() {
        return this.api;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTiempoCreacion() {
        return this.tiempoCreacion;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTipo() {
        return this.tipo;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getVista() {
        return this.vista;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ComentarioNoti getComentario() {
        return this.comentario;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEmisor() {
        return this.emisor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFechaCreacion() {
        return this.fechaCreacion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIdentificador() {
        return this.identificador;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Publicacion getPublicacion() {
        return this.publicacion;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Receptor getReceptor() {
        return this.receptor;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Solicitud getSolicitud() {
        return this.solicitud;
    }

    public final Notification copy(Api api, ComentarioNoti comentario, String emisor, String fechaCreacion, int id, String identificador, Publicacion publicacion, Receptor receptor, Solicitud solicitud, String tiempoCreacion, String tipo, boolean vista) {
        emisor.getClass();
        fechaCreacion.getClass();
        identificador.getClass();
        receptor.getClass();
        tiempoCreacion.getClass();
        tipo.getClass();
        return new Notification(api, comentario, emisor, fechaCreacion, id, identificador, publicacion, receptor, solicitud, tiempoCreacion, tipo, vista);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Notification)) {
            return false;
        }
        Notification notification = (Notification) other;
        return qs2.H(this.api, notification.api) && qs2.H(this.comentario, notification.comentario) && qs2.H(this.emisor, notification.emisor) && qs2.H(this.fechaCreacion, notification.fechaCreacion) && this.id == notification.id && qs2.H(this.identificador, notification.identificador) && qs2.H(this.publicacion, notification.publicacion) && qs2.H(this.receptor, notification.receptor) && qs2.H(this.solicitud, notification.solicitud) && qs2.H(this.tiempoCreacion, notification.tiempoCreacion) && qs2.H(this.tipo, notification.tipo) && this.vista == notification.vista;
    }

    public final Api getApi() {
        return this.api;
    }

    public final ComentarioNoti getComentario() {
        return this.comentario;
    }

    public final String getEmisor() {
        return this.emisor;
    }

    public final String getFechaCreacion() {
        return this.fechaCreacion;
    }

    public final int getId() {
        return this.id;
    }

    public final String getIdentificador() {
        return this.identificador;
    }

    public final Publicacion getPublicacion() {
        return this.publicacion;
    }

    public final Receptor getReceptor() {
        return this.receptor;
    }

    public final Solicitud getSolicitud() {
        return this.solicitud;
    }

    public final String getTiempoCreacion() {
        return this.tiempoCreacion;
    }

    public final String getTipo() {
        return this.tipo;
    }

    public final boolean getVista() {
        return this.vista;
    }

    public int hashCode() {
        Api api = this.api;
        int iHashCode = (api == null ? 0 : api.hashCode()) * 31;
        ComentarioNoti comentarioNoti = this.comentario;
        int iK = sn3.k(this.identificador, dt0.d(this.id, sn3.k(this.fechaCreacion, sn3.k(this.emisor, (iHashCode + (comentarioNoti == null ? 0 : comentarioNoti.hashCode())) * 31, 31), 31), 31), 31);
        Publicacion publicacion = this.publicacion;
        int iHashCode2 = (this.receptor.hashCode() + ((iK + (publicacion == null ? 0 : publicacion.hashCode())) * 31)) * 31;
        Solicitud solicitud = this.solicitud;
        return Boolean.hashCode(this.vista) + sn3.k(this.tipo, sn3.k(this.tiempoCreacion, (iHashCode2 + (solicitud != null ? solicitud.hashCode() : 0)) * 31, 31), 31);
    }

    public String toString() {
        Api api = this.api;
        ComentarioNoti comentarioNoti = this.comentario;
        String str = this.emisor;
        String str2 = this.fechaCreacion;
        int i = this.id;
        String str3 = this.identificador;
        Publicacion publicacion = this.publicacion;
        Receptor receptor = this.receptor;
        Solicitud solicitud = this.solicitud;
        String str4 = this.tiempoCreacion;
        String str5 = this.tipo;
        boolean z = this.vista;
        StringBuilder sb = new StringBuilder("Notification(api=");
        sb.append(api);
        sb.append(", comentario=");
        sb.append(comentarioNoti);
        sb.append(", emisor=");
        dt0.x(sb, str, ", fechaCreacion=", str2, ", id=");
        sn3.v(i, ", identificador=", str3, ", publicacion=", sb);
        sb.append(publicacion);
        sb.append(", receptor=");
        sb.append(receptor);
        sb.append(", solicitud=");
        sb.append(solicitud);
        sb.append(", tiempoCreacion=");
        sb.append(str4);
        sb.append(", tipo=");
        sb.append(str5);
        sb.append(", vista=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }
}
