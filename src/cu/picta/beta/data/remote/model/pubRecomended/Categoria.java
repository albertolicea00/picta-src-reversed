package cu.picta.beta.data.remote.model.pubRecomended;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.qs2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcu/picta/beta/data/remote/model/pubRecomended/Categoria;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "live", "Lcu/picta/beta/data/remote/model/pubRecomended/Live;", "tipologia", "Lcu/picta/beta/data/remote/model/pubRecomended/Tipologia;", "<init>", "(ILcu/picta/beta/data/remote/model/pubRecomended/Live;Lcu/picta/beta/data/remote/model/pubRecomended/Tipologia;)V", "getId", "()I", "getLive", "()Lcu/picta/beta/data/remote/model/pubRecomended/Live;", "getTipologia", "()Lcu/picta/beta/data/remote/model/pubRecomended/Tipologia;", "component1", "component2", "component3", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", MediaItem.DEFAULT_MEDIA_ID, "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Categoria {
    public static final int $stable = 0;

    @dj5("id")
    private final int id;

    @dj5("live")
    private final Live live;

    @dj5("tipologia")
    private final Tipologia tipologia;

    public Categoria(int i, Live live, Tipologia tipologia) {
        tipologia.getClass();
        this.id = i;
        this.live = live;
        this.tipologia = tipologia;
    }

    public static /* synthetic */ Categoria copy$default(Categoria categoria, int i, Live live, Tipologia tipologia, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = categoria.id;
        }
        if ((i2 & 2) != 0) {
            live = categoria.live;
        }
        if ((i2 & 4) != 0) {
            tipologia = categoria.tipologia;
        }
        return categoria.copy(i, live, tipologia);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Live getLive() {
        return this.live;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Tipologia getTipologia() {
        return this.tipologia;
    }

    public final Categoria copy(int id, Live live, Tipologia tipologia) {
        tipologia.getClass();
        return new Categoria(id, live, tipologia);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Categoria)) {
            return false;
        }
        Categoria categoria = (Categoria) other;
        return this.id == categoria.id && qs2.H(this.live, categoria.live) && qs2.H(this.tipologia, categoria.tipologia);
    }

    public final int getId() {
        return this.id;
    }

    public final Live getLive() {
        return this.live;
    }

    public final Tipologia getTipologia() {
        return this.tipologia;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        Live live = this.live;
        return this.tipologia.hashCode() + ((iHashCode + (live == null ? 0 : live.hashCode())) * 31);
    }

    public String toString() {
        return "Categoria(id=" + this.id + ", live=" + this.live + ", tipologia=" + this.tipologia + ")";
    }
}
