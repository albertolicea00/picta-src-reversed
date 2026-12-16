package cu.picta.beta.data.remote.model.voto;

import androidx.media3.common.MediaItem;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcu/picta/beta/data/remote/model/voto/Voto;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "fecha", MediaItem.DEFAULT_MEDIA_ID, "valor", MediaItem.DEFAULT_MEDIA_ID, "<init>", "(ILjava/lang/String;Z)V", "getId", "()I", "getFecha", "()Ljava/lang/String;", "getValor", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Voto {
    public static final int $stable = 0;
    private final String fecha;
    private final int id;
    private final boolean valor;

    public Voto(int i, String str, boolean z) {
        str.getClass();
        this.id = i;
        this.fecha = str;
        this.valor = z;
    }

    public static /* synthetic */ Voto copy$default(Voto voto, int i, String str, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = voto.id;
        }
        if ((i2 & 2) != 0) {
            str = voto.fecha;
        }
        if ((i2 & 4) != 0) {
            z = voto.valor;
        }
        return voto.copy(i, str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFecha() {
        return this.fecha;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getValor() {
        return this.valor;
    }

    public final Voto copy(int id, String fecha, boolean valor) {
        fecha.getClass();
        return new Voto(id, fecha, valor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Voto)) {
            return false;
        }
        Voto voto = (Voto) other;
        return this.id == voto.id && qs2.H(this.fecha, voto.fecha) && this.valor == voto.valor;
    }

    public final String getFecha() {
        return this.fecha;
    }

    public final int getId() {
        return this.id;
    }

    public final boolean getValor() {
        return this.valor;
    }

    public int hashCode() {
        return Boolean.hashCode(this.valor) + sn3.k(this.fecha, Integer.hashCode(this.id) * 31, 31);
    }

    public String toString() {
        int i = this.id;
        String str = this.fecha;
        boolean z = this.valor;
        StringBuilder sbM = mk3.m("Voto(id=", ", fecha=", i, str, ", valor=");
        sbM.append(z);
        sbM.append(")");
        return sbM.toString();
    }
}
