package cu.picta.beta.data.remote.model.tv;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.qs2;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcu/picta/beta/data/remote/model/tv/TvApiResponse;", MediaItem.DEFAULT_MEDIA_ID, "canal", "Lcu/picta/beta/data/remote/model/tv/Canal;", "programacion", MediaItem.DEFAULT_MEDIA_ID, "Lcu/picta/beta/data/remote/model/tv/Programacion;", "<init>", "(Lcu/picta/beta/data/remote/model/tv/Canal;Ljava/util/List;)V", "getCanal", "()Lcu/picta/beta/data/remote/model/tv/Canal;", "getProgramacion", "()Ljava/util/List;", "component1", "component2", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", MediaItem.DEFAULT_MEDIA_ID, "toString", MediaItem.DEFAULT_MEDIA_ID, "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TvApiResponse {
    public static final int $stable = 8;

    @dj5("canal")
    private final Canal canal;

    @dj5("programacion")
    private final List<Programacion> programacion;

    public TvApiResponse(Canal canal, List<Programacion> list) {
        canal.getClass();
        list.getClass();
        this.canal = canal;
        this.programacion = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TvApiResponse copy$default(TvApiResponse tvApiResponse, Canal canal, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            canal = tvApiResponse.canal;
        }
        if ((i & 2) != 0) {
            list = tvApiResponse.programacion;
        }
        return tvApiResponse.copy(canal, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Canal getCanal() {
        return this.canal;
    }

    public final List<Programacion> component2() {
        return this.programacion;
    }

    public final TvApiResponse copy(Canal canal, List<Programacion> programacion) {
        canal.getClass();
        programacion.getClass();
        return new TvApiResponse(canal, programacion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TvApiResponse)) {
            return false;
        }
        TvApiResponse tvApiResponse = (TvApiResponse) other;
        return qs2.H(this.canal, tvApiResponse.canal) && qs2.H(this.programacion, tvApiResponse.programacion);
    }

    public final Canal getCanal() {
        return this.canal;
    }

    public final List<Programacion> getProgramacion() {
        return this.programacion;
    }

    public int hashCode() {
        return this.programacion.hashCode() + (this.canal.hashCode() * 31);
    }

    public String toString() {
        return "TvApiResponse(canal=" + this.canal + ", programacion=" + this.programacion + ")";
    }
}
