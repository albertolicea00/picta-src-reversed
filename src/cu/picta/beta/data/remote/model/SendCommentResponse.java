package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.qs2;
import defpackage.ri6;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b%\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003Jo\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0014\u0010*\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010-\u001a\u00020\tHÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0016\u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0016\u0010\r\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012¨\u0006."}, d2 = {"Lcu/picta/beta/data/remote/model/SendCommentResponse;", MediaItem.DEFAULT_MEDIA_ID, "cantidadRespuestas", MediaItem.DEFAULT_MEDIA_ID, "comentario", "editado", MediaItem.DEFAULT_MEDIA_ID, "eliminado", "fecha", MediaItem.DEFAULT_MEDIA_ID, "id", "publicacion", "publicado", "texto", "usuario", "<init>", "(ILjava/lang/Object;ZZLjava/lang/String;IIZLjava/lang/String;I)V", "getCantidadRespuestas", "()I", "getComentario", "()Ljava/lang/Object;", "getEditado", "()Z", "getEliminado", "getFecha", "()Ljava/lang/String;", "getId", "getPublicacion", "getPublicado", "getTexto", "getUsuario", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SendCommentResponse {
    public static final int $stable = 8;

    @dj5("cantidad_respuestas")
    private final int cantidadRespuestas;

    @dj5("comentario")
    private final Object comentario;

    @dj5("editado")
    private final boolean editado;

    @dj5("eliminado")
    private final boolean eliminado;

    @dj5("fecha")
    private final String fecha;

    @dj5("id")
    private final int id;

    @dj5("publicacion")
    private final int publicacion;

    @dj5("publicado")
    private final boolean publicado;

    @dj5("texto")
    private final String texto;

    @dj5("usuario")
    private final int usuario;

    public SendCommentResponse(int i, Object obj, boolean z, boolean z2, String str, int i2, int i3, boolean z3, String str2, int i4) {
        str.getClass();
        str2.getClass();
        this.cantidadRespuestas = i;
        this.comentario = obj;
        this.editado = z;
        this.eliminado = z2;
        this.fecha = str;
        this.id = i2;
        this.publicacion = i3;
        this.publicado = z3;
        this.texto = str2;
        this.usuario = i4;
    }

    public static /* synthetic */ SendCommentResponse copy$default(SendCommentResponse sendCommentResponse, int i, Object obj, boolean z, boolean z2, String str, int i2, int i3, boolean z3, String str2, int i4, int i5, Object obj2) {
        if ((i5 & 1) != 0) {
            i = sendCommentResponse.cantidadRespuestas;
        }
        if ((i5 & 2) != 0) {
            obj = sendCommentResponse.comentario;
        }
        if ((i5 & 4) != 0) {
            z = sendCommentResponse.editado;
        }
        if ((i5 & 8) != 0) {
            z2 = sendCommentResponse.eliminado;
        }
        if ((i5 & 16) != 0) {
            str = sendCommentResponse.fecha;
        }
        if ((i5 & 32) != 0) {
            i2 = sendCommentResponse.id;
        }
        if ((i5 & 64) != 0) {
            i3 = sendCommentResponse.publicacion;
        }
        if ((i5 & 128) != 0) {
            z3 = sendCommentResponse.publicado;
        }
        if ((i5 & 256) != 0) {
            str2 = sendCommentResponse.texto;
        }
        if ((i5 & 512) != 0) {
            i4 = sendCommentResponse.usuario;
        }
        String str3 = str2;
        int i6 = i4;
        int i7 = i3;
        boolean z4 = z3;
        String str4 = str;
        int i8 = i2;
        return sendCommentResponse.copy(i, obj, z, z2, str4, i8, i7, z4, str3, i6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCantidadRespuestas() {
        return this.cantidadRespuestas;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getUsuario() {
        return this.usuario;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getComentario() {
        return this.comentario;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getEditado() {
        return this.editado;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getEliminado() {
        return this.eliminado;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFecha() {
        return this.fecha;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getPublicacion() {
        return this.publicacion;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getPublicado() {
        return this.publicado;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTexto() {
        return this.texto;
    }

    public final SendCommentResponse copy(int cantidadRespuestas, Object comentario, boolean editado, boolean eliminado, String fecha, int id, int publicacion, boolean publicado, String texto, int usuario) {
        fecha.getClass();
        texto.getClass();
        return new SendCommentResponse(cantidadRespuestas, comentario, editado, eliminado, fecha, id, publicacion, publicado, texto, usuario);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SendCommentResponse)) {
            return false;
        }
        SendCommentResponse sendCommentResponse = (SendCommentResponse) other;
        return this.cantidadRespuestas == sendCommentResponse.cantidadRespuestas && qs2.H(this.comentario, sendCommentResponse.comentario) && this.editado == sendCommentResponse.editado && this.eliminado == sendCommentResponse.eliminado && qs2.H(this.fecha, sendCommentResponse.fecha) && this.id == sendCommentResponse.id && this.publicacion == sendCommentResponse.publicacion && this.publicado == sendCommentResponse.publicado && qs2.H(this.texto, sendCommentResponse.texto) && this.usuario == sendCommentResponse.usuario;
    }

    public final int getCantidadRespuestas() {
        return this.cantidadRespuestas;
    }

    public final Object getComentario() {
        return this.comentario;
    }

    public final boolean getEditado() {
        return this.editado;
    }

    public final boolean getEliminado() {
        return this.eliminado;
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

    public final boolean getPublicado() {
        return this.publicado;
    }

    public final String getTexto() {
        return this.texto;
    }

    public final int getUsuario() {
        return this.usuario;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.cantidadRespuestas) * 31;
        Object obj = this.comentario;
        return Integer.hashCode(this.usuario) + sn3.k(this.texto, ri6.a(dt0.d(this.publicacion, dt0.d(this.id, sn3.k(this.fecha, ri6.a(ri6.a((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31, 31, this.editado), 31, this.eliminado), 31), 31), 31), 31, this.publicado), 31);
    }

    public String toString() {
        int i = this.cantidadRespuestas;
        Object obj = this.comentario;
        boolean z = this.editado;
        boolean z2 = this.eliminado;
        String str = this.fecha;
        int i2 = this.id;
        int i3 = this.publicacion;
        boolean z3 = this.publicado;
        String str2 = this.texto;
        int i4 = this.usuario;
        StringBuilder sb = new StringBuilder("SendCommentResponse(cantidadRespuestas=");
        sb.append(i);
        sb.append(", comentario=");
        sb.append(obj);
        sb.append(", editado=");
        sb.append(z);
        sb.append(", eliminado=");
        sb.append(z2);
        sb.append(", fecha=");
        dt0.t(i2, str, ", id=", ", publicacion=", sb);
        sb.append(i3);
        sb.append(", publicado=");
        sb.append(z3);
        sb.append(", texto=");
        sb.append(str2);
        sb.append(", usuario=");
        sb.append(i4);
        sb.append(")");
        return sb.toString();
    }
}
