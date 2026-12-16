package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.i61;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcu/picta/beta/data/remote/model/ActivatePerfilRequest;", MediaItem.DEFAULT_MEDIA_ID, "activo", MediaItem.DEFAULT_MEDIA_ID, "<init>", "(Z)V", "getActivo", "()Z", "component1", "copy", "equals", "other", "hashCode", MediaItem.DEFAULT_MEDIA_ID, "toString", MediaItem.DEFAULT_MEDIA_ID, "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ActivatePerfilRequest {
    public static final int $stable = 0;
    private final boolean activo;

    public /* synthetic */ ActivatePerfilRequest(boolean z, int i, i61 i61Var) {
        this((i & 1) != 0 ? true : z);
    }

    public static /* synthetic */ ActivatePerfilRequest copy$default(ActivatePerfilRequest activatePerfilRequest, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = activatePerfilRequest.activo;
        }
        return activatePerfilRequest.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getActivo() {
        return this.activo;
    }

    public final ActivatePerfilRequest copy(boolean activo) {
        return new ActivatePerfilRequest(activo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ActivatePerfilRequest) && this.activo == ((ActivatePerfilRequest) other).activo;
    }

    public final boolean getActivo() {
        return this.activo;
    }

    public int hashCode() {
        return Boolean.hashCode(this.activo);
    }

    public String toString() {
        return "ActivatePerfilRequest(activo=" + this.activo + ")";
    }

    public ActivatePerfilRequest(boolean z) {
        this.activo = z;
    }

    public ActivatePerfilRequest() {
        this(false, 1, null);
    }
}
