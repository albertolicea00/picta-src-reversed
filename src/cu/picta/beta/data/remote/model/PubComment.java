package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcu/picta/beta/data/remote/model/PubComment;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "nombre", MediaItem.DEFAULT_MEDIA_ID, "slug_url", "canal", "Lcu/picta/beta/data/remote/model/CanalPubComment;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcu/picta/beta/data/remote/model/CanalPubComment;)V", "getId", "()I", "getNombre", "()Ljava/lang/String;", "getSlug_url", "getCanal", "()Lcu/picta/beta/data/remote/model/CanalPubComment;", "component1", "component2", "component3", "component4", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PubComment {
    public static final int $stable = 8;
    private final CanalPubComment canal;
    private final int id;
    private final String nombre;
    private final String slug_url;

    public PubComment(int i, String str, String str2, CanalPubComment canalPubComment) {
        str.getClass();
        str2.getClass();
        canalPubComment.getClass();
        this.id = i;
        this.nombre = str;
        this.slug_url = str2;
        this.canal = canalPubComment;
    }

    public static /* synthetic */ PubComment copy$default(PubComment pubComment, int i, String str, String str2, CanalPubComment canalPubComment, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = pubComment.id;
        }
        if ((i2 & 2) != 0) {
            str = pubComment.nombre;
        }
        if ((i2 & 4) != 0) {
            str2 = pubComment.slug_url;
        }
        if ((i2 & 8) != 0) {
            canalPubComment = pubComment.canal;
        }
        return pubComment.copy(i, str, str2, canalPubComment);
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
    public final String getSlug_url() {
        return this.slug_url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CanalPubComment getCanal() {
        return this.canal;
    }

    public final PubComment copy(int id, String nombre, String slug_url, CanalPubComment canal) {
        nombre.getClass();
        slug_url.getClass();
        canal.getClass();
        return new PubComment(id, nombre, slug_url, canal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PubComment)) {
            return false;
        }
        PubComment pubComment = (PubComment) other;
        return this.id == pubComment.id && qs2.H(this.nombre, pubComment.nombre) && qs2.H(this.slug_url, pubComment.slug_url) && qs2.H(this.canal, pubComment.canal);
    }

    public final CanalPubComment getCanal() {
        return this.canal;
    }

    public final int getId() {
        return this.id;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final String getSlug_url() {
        return this.slug_url;
    }

    public int hashCode() {
        return this.canal.hashCode() + sn3.k(this.slug_url, sn3.k(this.nombre, Integer.hashCode(this.id) * 31, 31), 31);
    }

    public String toString() {
        int i = this.id;
        String str = this.nombre;
        String str2 = this.slug_url;
        CanalPubComment canalPubComment = this.canal;
        StringBuilder sbM = mk3.m("PubComment(id=", ", nombre=", i, str, ", slug_url=");
        sbM.append(str2);
        sbM.append(", canal=");
        sbM.append(canalPubComment);
        sbM.append(")");
        return sbM.toString();
    }
}
