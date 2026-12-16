package cu.picta.beta.data.remote.model.pubRecomended;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.ri6;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcu/picta/beta/data/remote/model/pubRecomended/Live;", MediaItem.DEFAULT_MEDIA_ID, "claveEmision", MediaItem.DEFAULT_MEDIA_ID, "fechaFinalizado", "finalizado", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;ZI)V", "getClaveEmision", "()Ljava/lang/String;", "getFechaFinalizado", "getFinalizado", "()Z", "getId", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Live {
    public static final int $stable = 0;

    @dj5("clave_emision")
    private final String claveEmision;

    @dj5("fecha_finalizado")
    private final String fechaFinalizado;

    @dj5("finalizado")
    private final boolean finalizado;

    @dj5("id")
    private final int id;

    public Live(String str, String str2, boolean z, int i) {
        str.getClass();
        str2.getClass();
        this.claveEmision = str;
        this.fechaFinalizado = str2;
        this.finalizado = z;
        this.id = i;
    }

    public static /* synthetic */ Live copy$default(Live live, String str, String str2, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = live.claveEmision;
        }
        if ((i2 & 2) != 0) {
            str2 = live.fechaFinalizado;
        }
        if ((i2 & 4) != 0) {
            z = live.finalizado;
        }
        if ((i2 & 8) != 0) {
            i = live.id;
        }
        return live.copy(str, str2, z, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClaveEmision() {
        return this.claveEmision;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFechaFinalizado() {
        return this.fechaFinalizado;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getFinalizado() {
        return this.finalizado;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getId() {
        return this.id;
    }

    public final Live copy(String claveEmision, String fechaFinalizado, boolean finalizado, int id) {
        claveEmision.getClass();
        fechaFinalizado.getClass();
        return new Live(claveEmision, fechaFinalizado, finalizado, id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Live)) {
            return false;
        }
        Live live = (Live) other;
        return qs2.H(this.claveEmision, live.claveEmision) && qs2.H(this.fechaFinalizado, live.fechaFinalizado) && this.finalizado == live.finalizado && this.id == live.id;
    }

    public final String getClaveEmision() {
        return this.claveEmision;
    }

    public final String getFechaFinalizado() {
        return this.fechaFinalizado;
    }

    public final boolean getFinalizado() {
        return this.finalizado;
    }

    public final int getId() {
        return this.id;
    }

    public int hashCode() {
        return Integer.hashCode(this.id) + ri6.a(sn3.k(this.fechaFinalizado, this.claveEmision.hashCode() * 31, 31), 31, this.finalizado);
    }

    public String toString() {
        String str = this.claveEmision;
        String str2 = this.fechaFinalizado;
        boolean z = this.finalizado;
        int i = this.id;
        StringBuilder sbO = mk3.o("Live(claveEmision=", str, ", fechaFinalizado=", str2, ", finalizado=");
        sbO.append(z);
        sbO.append(", id=");
        sbO.append(i);
        sbO.append(")");
        return sbO.toString();
    }
}
