package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.mk3;
import defpackage.qs2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcu/picta/beta/data/remote/model/Downloads;", MediaItem.DEFAULT_MEDIA_ID, "publicacion", "Lcu/picta/beta/data/remote/model/PubDownload;", "user", "Lcu/picta/beta/data/remote/model/UserDownload;", "resolution", MediaItem.DEFAULT_MEDIA_ID, "<init>", "(Lcu/picta/beta/data/remote/model/PubDownload;Lcu/picta/beta/data/remote/model/UserDownload;Ljava/lang/String;)V", "getPublicacion", "()Lcu/picta/beta/data/remote/model/PubDownload;", "getUser", "()Lcu/picta/beta/data/remote/model/UserDownload;", "getResolution", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", MediaItem.DEFAULT_MEDIA_ID, "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Downloads {
    public static final int $stable = 0;
    private final PubDownload publicacion;
    private final String resolution;
    private final UserDownload user;

    public Downloads(PubDownload pubDownload, UserDownload userDownload, String str) {
        pubDownload.getClass();
        userDownload.getClass();
        str.getClass();
        this.publicacion = pubDownload;
        this.user = userDownload;
        this.resolution = str;
    }

    public static /* synthetic */ Downloads copy$default(Downloads downloads, PubDownload pubDownload, UserDownload userDownload, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            pubDownload = downloads.publicacion;
        }
        if ((i & 2) != 0) {
            userDownload = downloads.user;
        }
        if ((i & 4) != 0) {
            str = downloads.resolution;
        }
        return downloads.copy(pubDownload, userDownload, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PubDownload getPublicacion() {
        return this.publicacion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UserDownload getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResolution() {
        return this.resolution;
    }

    public final Downloads copy(PubDownload publicacion, UserDownload user, String resolution) {
        publicacion.getClass();
        user.getClass();
        resolution.getClass();
        return new Downloads(publicacion, user, resolution);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Downloads)) {
            return false;
        }
        Downloads downloads = (Downloads) other;
        return qs2.H(this.publicacion, downloads.publicacion) && qs2.H(this.user, downloads.user) && qs2.H(this.resolution, downloads.resolution);
    }

    public final PubDownload getPublicacion() {
        return this.publicacion;
    }

    public final String getResolution() {
        return this.resolution;
    }

    public final UserDownload getUser() {
        return this.user;
    }

    public int hashCode() {
        return this.resolution.hashCode() + ((this.user.hashCode() + (this.publicacion.hashCode() * 31)) * 31);
    }

    public String toString() {
        PubDownload pubDownload = this.publicacion;
        UserDownload userDownload = this.user;
        String str = this.resolution;
        StringBuilder sb = new StringBuilder("Downloads(publicacion=");
        sb.append(pubDownload);
        sb.append(", user=");
        sb.append(userDownload);
        sb.append(", resolution=");
        return mk3.l(sb, str, ")");
    }
}
