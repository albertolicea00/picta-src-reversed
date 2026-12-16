package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.i61;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.ri6;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcu/picta/beta/data/remote/model/Live;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "finalizado", MediaItem.DEFAULT_MEDIA_ID, "fecha_finalizado", MediaItem.DEFAULT_MEDIA_ID, "<init>", "(IZLjava/lang/String;)V", "getId", "()I", "getFinalizado", "()Z", "getFecha_finalizado", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Live {
    public static final int $stable = 0;
    private final String fecha_finalizado;
    private final boolean finalizado;
    private final int id;

    public Live(int i, boolean z, String str) {
        this.id = i;
        this.finalizado = z;
        this.fecha_finalizado = str;
    }

    public static /* synthetic */ Live copy$default(Live live, int i, boolean z, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = live.id;
        }
        if ((i2 & 2) != 0) {
            z = live.finalizado;
        }
        if ((i2 & 4) != 0) {
            str = live.fecha_finalizado;
        }
        return live.copy(i, z, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getFinalizado() {
        return this.finalizado;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFecha_finalizado() {
        return this.fecha_finalizado;
    }

    public final Live copy(int id, boolean finalizado, String fecha_finalizado) {
        return new Live(id, finalizado, fecha_finalizado);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Live)) {
            return false;
        }
        Live live = (Live) other;
        return this.id == live.id && this.finalizado == live.finalizado && qs2.H(this.fecha_finalizado, live.fecha_finalizado);
    }

    public final String getFecha_finalizado() {
        return this.fecha_finalizado;
    }

    public final boolean getFinalizado() {
        return this.finalizado;
    }

    public final int getId() {
        return this.id;
    }

    public int hashCode() {
        int iA = ri6.a(Integer.hashCode(this.id) * 31, 31, this.finalizado);
        String str = this.fecha_finalizado;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        int i = this.id;
        boolean z = this.finalizado;
        String str = this.fecha_finalizado;
        StringBuilder sb = new StringBuilder("Live(id=");
        sb.append(i);
        sb.append(", finalizado=");
        sb.append(z);
        sb.append(", fecha_finalizado=");
        return mk3.l(sb, str, ")");
    }

    public /* synthetic */ Live(int i, boolean z, String str, int i2, i61 i61Var) {
        this(i, z, (i2 & 4) != 0 ? null : str);
    }
}
