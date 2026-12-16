package cu.picta.beta.data.remote.model.tv;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006 "}, d2 = {"Lcu/picta/beta/data/remote/model/tv/Canal;", MediaItem.DEFAULT_MEDIA_ID, "createdAt", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "idEprog", "titulo", "updatedAt", "visitas", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getCreatedAt", "()Ljava/lang/String;", "getId", "()I", "getIdEprog", "getTitulo", "getUpdatedAt", "getVisitas", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Canal {
    public static final int $stable = 0;

    @dj5("created_at")
    private final String createdAt;

    @dj5("id")
    private final int id;

    @dj5("idEprog")
    private final String idEprog;

    @dj5("titulo")
    private final String titulo;

    @dj5("updated_at")
    private final String updatedAt;

    @dj5("visitas")
    private final int visitas;

    public Canal(String str, int i, String str2, String str3, String str4, int i2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.createdAt = str;
        this.id = i;
        this.idEprog = str2;
        this.titulo = str3;
        this.updatedAt = str4;
        this.visitas = i2;
    }

    public static /* synthetic */ Canal copy$default(Canal canal, String str, int i, String str2, String str3, String str4, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = canal.createdAt;
        }
        if ((i3 & 2) != 0) {
            i = canal.id;
        }
        if ((i3 & 4) != 0) {
            str2 = canal.idEprog;
        }
        if ((i3 & 8) != 0) {
            str3 = canal.titulo;
        }
        if ((i3 & 16) != 0) {
            str4 = canal.updatedAt;
        }
        if ((i3 & 32) != 0) {
            i2 = canal.visitas;
        }
        String str5 = str4;
        int i4 = i2;
        return canal.copy(str, i, str2, str3, str5, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIdEprog() {
        return this.idEprog;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitulo() {
        return this.titulo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getVisitas() {
        return this.visitas;
    }

    public final Canal copy(String createdAt, int id, String idEprog, String titulo, String updatedAt, int visitas) {
        createdAt.getClass();
        idEprog.getClass();
        titulo.getClass();
        updatedAt.getClass();
        return new Canal(createdAt, id, idEprog, titulo, updatedAt, visitas);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Canal)) {
            return false;
        }
        Canal canal = (Canal) other;
        return qs2.H(this.createdAt, canal.createdAt) && this.id == canal.id && qs2.H(this.idEprog, canal.idEprog) && qs2.H(this.titulo, canal.titulo) && qs2.H(this.updatedAt, canal.updatedAt) && this.visitas == canal.visitas;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final int getId() {
        return this.id;
    }

    public final String getIdEprog() {
        return this.idEprog;
    }

    public final String getTitulo() {
        return this.titulo;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final int getVisitas() {
        return this.visitas;
    }

    public int hashCode() {
        return Integer.hashCode(this.visitas) + sn3.k(this.updatedAt, sn3.k(this.titulo, sn3.k(this.idEprog, dt0.d(this.id, this.createdAt.hashCode() * 31, 31), 31), 31), 31);
    }

    public String toString() {
        String str = this.createdAt;
        int i = this.id;
        String str2 = this.idEprog;
        String str3 = this.titulo;
        String str4 = this.updatedAt;
        int i2 = this.visitas;
        StringBuilder sb = new StringBuilder("Canal(createdAt=");
        sb.append(str);
        sb.append(", id=");
        sb.append(i);
        sb.append(", idEprog=");
        dt0.x(sb, str2, ", titulo=", str3, ", updatedAt=");
        sb.append(str4);
        sb.append(", visitas=");
        sb.append(i2);
        sb.append(")");
        return sb.toString();
    }
}
