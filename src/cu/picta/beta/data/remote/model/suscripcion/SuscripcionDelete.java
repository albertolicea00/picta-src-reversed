package cu.picta.beta.data.remote.model.suscripcion;

import androidx.media3.common.MediaItem;
import defpackage.qs2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0014\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcu/picta/beta/data/remote/model/suscripcion/SuscripcionDelete;", MediaItem.DEFAULT_MEDIA_ID, "detalle", "<init>", "(Ljava/lang/Object;)V", "getDetalle", "()Ljava/lang/Object;", "component1", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", MediaItem.DEFAULT_MEDIA_ID, "toString", MediaItem.DEFAULT_MEDIA_ID, "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SuscripcionDelete {
    public static final int $stable = 8;
    private final Object detalle;

    public SuscripcionDelete(Object obj) {
        this.detalle = obj;
    }

    public static /* synthetic */ SuscripcionDelete copy$default(SuscripcionDelete suscripcionDelete, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = suscripcionDelete.detalle;
        }
        return suscripcionDelete.copy(obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Object getDetalle() {
        return this.detalle;
    }

    public final SuscripcionDelete copy(Object detalle) {
        return new SuscripcionDelete(detalle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SuscripcionDelete) && qs2.H(this.detalle, ((SuscripcionDelete) other).detalle);
    }

    public final Object getDetalle() {
        return this.detalle;
    }

    public int hashCode() {
        Object obj = this.detalle;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "SuscripcionDelete(detalle=" + this.detalle + ")";
    }
}
