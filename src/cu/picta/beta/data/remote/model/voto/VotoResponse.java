package cu.picta.beta.data.remote.model.voto;

import androidx.media3.common.MediaItem;
import defpackage.dt0;
import defpackage.qs2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcu/picta/beta/data/remote/model/voto/VotoResponse;", MediaItem.DEFAULT_MEDIA_ID, "fecha", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "publicacion", "usuario", "valor", MediaItem.DEFAULT_MEDIA_ID, "<init>", "(Ljava/lang/String;IIIZ)V", "getFecha", "()Ljava/lang/String;", "getId", "()I", "getPublicacion", "getUsuario", "getValor", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VotoResponse {
    public static final int $stable = 0;
    private final String fecha;
    private final int id;
    private final int publicacion;
    private final int usuario;
    private final boolean valor;

    public VotoResponse(String str, int i, int i2, int i3, boolean z) {
        str.getClass();
        this.fecha = str;
        this.id = i;
        this.publicacion = i2;
        this.usuario = i3;
        this.valor = z;
    }

    public static /* synthetic */ VotoResponse copy$default(VotoResponse votoResponse, String str, int i, int i2, int i3, boolean z, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = votoResponse.fecha;
        }
        if ((i4 & 2) != 0) {
            i = votoResponse.id;
        }
        if ((i4 & 4) != 0) {
            i2 = votoResponse.publicacion;
        }
        if ((i4 & 8) != 0) {
            i3 = votoResponse.usuario;
        }
        if ((i4 & 16) != 0) {
            z = votoResponse.valor;
        }
        boolean z2 = z;
        int i5 = i2;
        return votoResponse.copy(str, i, i5, i3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFecha() {
        return this.fecha;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPublicacion() {
        return this.publicacion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getUsuario() {
        return this.usuario;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getValor() {
        return this.valor;
    }

    public final VotoResponse copy(String fecha, int id, int publicacion, int usuario, boolean valor) {
        fecha.getClass();
        return new VotoResponse(fecha, id, publicacion, usuario, valor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VotoResponse)) {
            return false;
        }
        VotoResponse votoResponse = (VotoResponse) other;
        return qs2.H(this.fecha, votoResponse.fecha) && this.id == votoResponse.id && this.publicacion == votoResponse.publicacion && this.usuario == votoResponse.usuario && this.valor == votoResponse.valor;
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

    public final boolean getValor() {
        return this.valor;
    }

    public int hashCode() {
        return Boolean.hashCode(this.valor) + dt0.d(this.usuario, dt0.d(this.publicacion, dt0.d(this.id, this.fecha.hashCode() * 31, 31), 31), 31);
    }

    public String toString() {
        String str = this.fecha;
        int i = this.id;
        int i2 = this.publicacion;
        int i3 = this.usuario;
        boolean z = this.valor;
        StringBuilder sb = new StringBuilder("VotoResponse(fecha=");
        sb.append(str);
        sb.append(", id=");
        sb.append(i);
        sb.append(", publicacion=");
        dt0.w(sb, i2, ", usuario=", i3, ", valor=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }
}
