package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.i61;
import defpackage.mk3;
import defpackage.qs2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcu/picta/beta/data/remote/model/Detalles;", MediaItem.DEFAULT_MEDIA_ID, "detalle", MediaItem.DEFAULT_MEDIA_ID, "error", "errorDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDetalle", "()Ljava/lang/String;", "getError", "getErrorDescription", "component1", "component2", "component3", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", MediaItem.DEFAULT_MEDIA_ID, "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Detalles {
    public static final int $stable = 0;

    @dj5("detalle")
    private final String detalle;

    @dj5("error")
    private final String error;

    @dj5("error_description")
    private final String errorDescription;

    public /* synthetic */ Detalles(String str, String str2, String str3, int i, i61 i61Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ Detalles copy$default(Detalles detalles, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = detalles.detalle;
        }
        if ((i & 2) != 0) {
            str2 = detalles.error;
        }
        if ((i & 4) != 0) {
            str3 = detalles.errorDescription;
        }
        return detalles.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDetalle() {
        return this.detalle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getErrorDescription() {
        return this.errorDescription;
    }

    public final Detalles copy(String detalle, String error, String errorDescription) {
        return new Detalles(detalle, error, errorDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Detalles)) {
            return false;
        }
        Detalles detalles = (Detalles) other;
        return qs2.H(this.detalle, detalles.detalle) && qs2.H(this.error, detalles.error) && qs2.H(this.errorDescription, detalles.errorDescription);
    }

    public final String getDetalle() {
        return this.detalle;
    }

    public final String getError() {
        return this.error;
    }

    public final String getErrorDescription() {
        return this.errorDescription;
    }

    public int hashCode() {
        String str = this.detalle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.error;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.errorDescription;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.detalle;
        String str2 = this.error;
        return mk3.l(mk3.o("Detalles(detalle=", str, ", error=", str2, ", errorDescription="), this.errorDescription, ")");
    }

    public Detalles(String str, String str2, String str3) {
        this.detalle = str;
        this.error = str2;
        this.errorDescription = str3;
    }

    public Detalles() {
        this(null, null, null, 7, null);
    }
}
