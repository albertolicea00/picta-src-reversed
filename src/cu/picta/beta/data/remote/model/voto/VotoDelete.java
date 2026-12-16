package cu.picta.beta.data.remote.model.voto;

import androidx.media3.common.MediaItem;
import defpackage.qs2;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcu/picta/beta/data/remote/model/voto/VotoDelete;", MediaItem.DEFAULT_MEDIA_ID, "detalle", MediaItem.DEFAULT_MEDIA_ID, MediaItem.DEFAULT_MEDIA_ID, "<init>", "(Ljava/util/List;)V", "getDetalle", "()Ljava/util/List;", "component1", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", MediaItem.DEFAULT_MEDIA_ID, "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VotoDelete {
    public static final int $stable = 8;
    private final List<String> detalle;

    public VotoDelete(List<String> list) {
        list.getClass();
        this.detalle = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VotoDelete copy$default(VotoDelete votoDelete, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = votoDelete.detalle;
        }
        return votoDelete.copy(list);
    }

    public final List<String> component1() {
        return this.detalle;
    }

    public final VotoDelete copy(List<String> detalle) {
        detalle.getClass();
        return new VotoDelete(detalle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof VotoDelete) && qs2.H(this.detalle, ((VotoDelete) other).detalle);
    }

    public final List<String> getDetalle() {
        return this.detalle;
    }

    public int hashCode() {
        return this.detalle.hashCode();
    }

    public String toString() {
        return "VotoDelete(detalle=" + this.detalle + ")";
    }
}
