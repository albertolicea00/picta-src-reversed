package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.qs2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcu/picta/beta/data/remote/model/CanalListReproduccion;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "nombre", MediaItem.DEFAULT_MEDIA_ID, "<init>", "(ILjava/lang/String;)V", "getId", "()I", "getNombre", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CanalListReproduccion {
    public static final int $stable = 0;
    private final int id;
    private final String nombre;

    public CanalListReproduccion(int i, String str) {
        str.getClass();
        this.id = i;
        this.nombre = str;
    }

    public static /* synthetic */ CanalListReproduccion copy$default(CanalListReproduccion canalListReproduccion, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = canalListReproduccion.id;
        }
        if ((i2 & 2) != 0) {
            str = canalListReproduccion.nombre;
        }
        return canalListReproduccion.copy(i, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    public final CanalListReproduccion copy(int id, String nombre) {
        nombre.getClass();
        return new CanalListReproduccion(id, nombre);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CanalListReproduccion)) {
            return false;
        }
        CanalListReproduccion canalListReproduccion = (CanalListReproduccion) other;
        return this.id == canalListReproduccion.id && qs2.H(this.nombre, canalListReproduccion.nombre);
    }

    public final int getId() {
        return this.id;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public int hashCode() {
        return this.nombre.hashCode() + (Integer.hashCode(this.id) * 31);
    }

    public String toString() {
        return "CanalListReproduccion(id=" + this.id + ", nombre=" + this.nombre + ")";
    }
}
