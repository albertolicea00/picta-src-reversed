package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.qs2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcu/picta/beta/data/remote/model/ReproduccionResponse;", MediaItem.DEFAULT_MEDIA_ID, "fecha", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "publicacion", "usuario", "<init>", "(Ljava/lang/String;III)V", "getFecha", "()Ljava/lang/String;", "getId", "()I", "getPublicacion", "getUsuario", "component1", "component2", "component3", "component4", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReproduccionResponse {
    public static final int $stable = 0;

    @dj5("fecha")
    private final String fecha;

    @dj5("id")
    private final int id;

    @dj5("publicacion")
    private final int publicacion;

    @dj5("usuario")
    private final int usuario;

    public ReproduccionResponse(String str, int i, int i2, int i3) {
        str.getClass();
        this.fecha = str;
        this.id = i;
        this.publicacion = i2;
        this.usuario = i3;
    }

    public static /* synthetic */ ReproduccionResponse copy$default(ReproduccionResponse reproduccionResponse, String str, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = reproduccionResponse.fecha;
        }
        if ((i4 & 2) != 0) {
            i = reproduccionResponse.id;
        }
        if ((i4 & 4) != 0) {
            i2 = reproduccionResponse.publicacion;
        }
        if ((i4 & 8) != 0) {
            i3 = reproduccionResponse.usuario;
        }
        return reproduccionResponse.copy(str, i, i2, i3);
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

    public final ReproduccionResponse copy(String fecha, int id, int publicacion, int usuario) {
        fecha.getClass();
        return new ReproduccionResponse(fecha, id, publicacion, usuario);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReproduccionResponse)) {
            return false;
        }
        ReproduccionResponse reproduccionResponse = (ReproduccionResponse) other;
        return qs2.H(this.fecha, reproduccionResponse.fecha) && this.id == reproduccionResponse.id && this.publicacion == reproduccionResponse.publicacion && this.usuario == reproduccionResponse.usuario;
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
        return Integer.hashCode(this.usuario) + dt0.d(this.publicacion, dt0.d(this.id, this.fecha.hashCode() * 31, 31), 31);
    }

    public String toString() {
        return "ReproduccionResponse(fecha=" + this.fecha + ", id=" + this.id + ", publicacion=" + this.publicacion + ", usuario=" + this.usuario + ")";
    }
}
