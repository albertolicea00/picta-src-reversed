package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcu/picta/beta/data/remote/model/Capitulo;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "numero", "<init>", "(II)V", "getId", "()I", "getNumero", "component1", "component2", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", MediaItem.DEFAULT_MEDIA_ID, "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Capitulo {
    public static final int $stable = 0;
    private final int id;
    private final int numero;

    public Capitulo(int i, int i2) {
        this.id = i;
        this.numero = i2;
    }

    public static /* synthetic */ Capitulo copy$default(Capitulo capitulo, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = capitulo.id;
        }
        if ((i3 & 2) != 0) {
            i2 = capitulo.numero;
        }
        return capitulo.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getNumero() {
        return this.numero;
    }

    public final Capitulo copy(int id, int numero) {
        return new Capitulo(id, numero);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Capitulo)) {
            return false;
        }
        Capitulo capitulo = (Capitulo) other;
        return this.id == capitulo.id && this.numero == capitulo.numero;
    }

    public final int getId() {
        return this.id;
    }

    public final int getNumero() {
        return this.numero;
    }

    public int hashCode() {
        return Integer.hashCode(this.numero) + (Integer.hashCode(this.id) * 31);
    }

    public String toString() {
        return "Capitulo(id=" + this.id + ", numero=" + this.numero + ")";
    }
}
