package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.i61;
import defpackage.qs2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003JA\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcu/picta/beta/data/remote/model/Categoria;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "tipologia", "Lcu/picta/beta/data/remote/model/Tipologia;", "live", "Lcu/picta/beta/data/remote/model/Live;", "pelicula", "Lcu/picta/beta/data/remote/model/Pelicula;", "capitulo", "Lcu/picta/beta/data/remote/model/Capitulo;", "<init>", "(ILcu/picta/beta/data/remote/model/Tipologia;Lcu/picta/beta/data/remote/model/Live;Lcu/picta/beta/data/remote/model/Pelicula;Lcu/picta/beta/data/remote/model/Capitulo;)V", "getId", "()I", "getTipologia", "()Lcu/picta/beta/data/remote/model/Tipologia;", "getLive", "()Lcu/picta/beta/data/remote/model/Live;", "getPelicula", "()Lcu/picta/beta/data/remote/model/Pelicula;", "getCapitulo", "()Lcu/picta/beta/data/remote/model/Capitulo;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", MediaItem.DEFAULT_MEDIA_ID, "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Categoria {
    public static final int $stable = 0;
    private final Capitulo capitulo;
    private final int id;
    private final Live live;
    private final Pelicula pelicula;
    private final Tipologia tipologia;

    public Categoria(int i, Tipologia tipologia, Live live, Pelicula pelicula, Capitulo capitulo) {
        tipologia.getClass();
        this.id = i;
        this.tipologia = tipologia;
        this.live = live;
        this.pelicula = pelicula;
        this.capitulo = capitulo;
    }

    public static /* synthetic */ Categoria copy$default(Categoria categoria, int i, Tipologia tipologia, Live live, Pelicula pelicula, Capitulo capitulo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = categoria.id;
        }
        if ((i2 & 2) != 0) {
            tipologia = categoria.tipologia;
        }
        if ((i2 & 4) != 0) {
            live = categoria.live;
        }
        if ((i2 & 8) != 0) {
            pelicula = categoria.pelicula;
        }
        if ((i2 & 16) != 0) {
            capitulo = categoria.capitulo;
        }
        Capitulo capitulo2 = capitulo;
        Live live2 = live;
        return categoria.copy(i, tipologia, live2, pelicula, capitulo2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Tipologia getTipologia() {
        return this.tipologia;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Live getLive() {
        return this.live;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Pelicula getPelicula() {
        return this.pelicula;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Capitulo getCapitulo() {
        return this.capitulo;
    }

    public final Categoria copy(int id, Tipologia tipologia, Live live, Pelicula pelicula, Capitulo capitulo) {
        tipologia.getClass();
        return new Categoria(id, tipologia, live, pelicula, capitulo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Categoria)) {
            return false;
        }
        Categoria categoria = (Categoria) other;
        return this.id == categoria.id && qs2.H(this.tipologia, categoria.tipologia) && qs2.H(this.live, categoria.live) && qs2.H(this.pelicula, categoria.pelicula) && qs2.H(this.capitulo, categoria.capitulo);
    }

    public final Capitulo getCapitulo() {
        return this.capitulo;
    }

    public final int getId() {
        return this.id;
    }

    public final Live getLive() {
        return this.live;
    }

    public final Pelicula getPelicula() {
        return this.pelicula;
    }

    public final Tipologia getTipologia() {
        return this.tipologia;
    }

    public int hashCode() {
        int iHashCode = (this.tipologia.hashCode() + (Integer.hashCode(this.id) * 31)) * 31;
        Live live = this.live;
        int iHashCode2 = (iHashCode + (live == null ? 0 : live.hashCode())) * 31;
        Pelicula pelicula = this.pelicula;
        int iHashCode3 = (iHashCode2 + (pelicula == null ? 0 : pelicula.hashCode())) * 31;
        Capitulo capitulo = this.capitulo;
        return iHashCode3 + (capitulo != null ? capitulo.hashCode() : 0);
    }

    public String toString() {
        return "Categoria(id=" + this.id + ", tipologia=" + this.tipologia + ", live=" + this.live + ", pelicula=" + this.pelicula + ", capitulo=" + this.capitulo + ")";
    }

    public /* synthetic */ Categoria(int i, Tipologia tipologia, Live live, Pelicula pelicula, Capitulo capitulo, int i2, i61 i61Var) {
        this(i, tipologia, (i2 & 4) != 0 ? null : live, pelicula, capitulo);
    }
}
