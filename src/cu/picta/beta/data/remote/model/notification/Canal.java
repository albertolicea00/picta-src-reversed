package cu.picta.beta.data.remote.model.notification;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcu/picta/beta/data/remote/model/notification/Canal;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "nombre", MediaItem.DEFAULT_MEDIA_ID, "urlAvatar", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getNombre", "()Ljava/lang/String;", "getUrlAvatar", "component1", "component2", "component3", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Canal {
    public static final int $stable = 0;

    @dj5("id")
    private final int id;

    @dj5("nombre")
    private final String nombre;

    @dj5("url_avatar")
    private final String urlAvatar;

    public Canal(int i, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.id = i;
        this.nombre = str;
        this.urlAvatar = str2;
    }

    public static /* synthetic */ Canal copy$default(Canal canal, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = canal.id;
        }
        if ((i2 & 2) != 0) {
            str = canal.nombre;
        }
        if ((i2 & 4) != 0) {
            str2 = canal.urlAvatar;
        }
        return canal.copy(i, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrlAvatar() {
        return this.urlAvatar;
    }

    public final Canal copy(int id, String nombre, String urlAvatar) {
        nombre.getClass();
        urlAvatar.getClass();
        return new Canal(id, nombre, urlAvatar);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Canal)) {
            return false;
        }
        Canal canal = (Canal) other;
        return this.id == canal.id && qs2.H(this.nombre, canal.nombre) && qs2.H(this.urlAvatar, canal.urlAvatar);
    }

    public final int getId() {
        return this.id;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final String getUrlAvatar() {
        return this.urlAvatar;
    }

    public int hashCode() {
        return this.urlAvatar.hashCode() + sn3.k(this.nombre, Integer.hashCode(this.id) * 31, 31);
    }

    public String toString() {
        int i = this.id;
        String str = this.nombre;
        return mk3.l(mk3.m("Canal(id=", ", nombre=", i, str, ", urlAvatar="), this.urlAvatar, ")");
    }
}
