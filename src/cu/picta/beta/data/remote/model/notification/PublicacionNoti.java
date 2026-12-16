package cu.picta.beta.data.remote.model.notification;

import androidx.media3.common.MediaItem;
import defpackage.mk3;
import defpackage.qs2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcu/picta/beta/data/remote/model/notification/PublicacionNoti;", MediaItem.DEFAULT_MEDIA_ID, "nombre", MediaItem.DEFAULT_MEDIA_ID, "slug_url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getNombre", "()Ljava/lang/String;", "getSlug_url", "component1", "component2", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", MediaItem.DEFAULT_MEDIA_ID, "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PublicacionNoti {
    public static final int $stable = 0;
    private final String nombre;
    private final String slug_url;

    public PublicacionNoti(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.nombre = str;
        this.slug_url = str2;
    }

    public static /* synthetic */ PublicacionNoti copy$default(PublicacionNoti publicacionNoti, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = publicacionNoti.nombre;
        }
        if ((i & 2) != 0) {
            str2 = publicacionNoti.slug_url;
        }
        return publicacionNoti.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSlug_url() {
        return this.slug_url;
    }

    public final PublicacionNoti copy(String nombre, String slug_url) {
        nombre.getClass();
        slug_url.getClass();
        return new PublicacionNoti(nombre, slug_url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PublicacionNoti)) {
            return false;
        }
        PublicacionNoti publicacionNoti = (PublicacionNoti) other;
        return qs2.H(this.nombre, publicacionNoti.nombre) && qs2.H(this.slug_url, publicacionNoti.slug_url);
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final String getSlug_url() {
        return this.slug_url;
    }

    public int hashCode() {
        return this.slug_url.hashCode() + (this.nombre.hashCode() * 31);
    }

    public String toString() {
        return mk3.j("PublicacionNoti(nombre=", this.nombre, ", slug_url=", this.slug_url, ")");
    }
}
