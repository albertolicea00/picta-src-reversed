package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dt0;
import defpackage.mk3;
import defpackage.qs2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcu/picta/beta/data/remote/model/Temporada;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "nombre", MediaItem.DEFAULT_MEDIA_ID, "numero", "cantidad_capitulos", "<init>", "(ILjava/lang/String;II)V", "getId", "()I", "getNombre", "()Ljava/lang/String;", "getNumero", "getCantidad_capitulos", "component1", "component2", "component3", "component4", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Temporada {
    public static final int $stable = 0;
    private final int cantidad_capitulos;
    private final int id;
    private final String nombre;
    private final int numero;

    public Temporada(int i, String str, int i2, int i3) {
        this.id = i;
        this.nombre = str;
        this.numero = i2;
        this.cantidad_capitulos = i3;
    }

    public static /* synthetic */ Temporada copy$default(Temporada temporada, int i, String str, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = temporada.id;
        }
        if ((i4 & 2) != 0) {
            str = temporada.nombre;
        }
        if ((i4 & 4) != 0) {
            i2 = temporada.numero;
        }
        if ((i4 & 8) != 0) {
            i3 = temporada.cantidad_capitulos;
        }
        return temporada.copy(i, str, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getNumero() {
        return this.numero;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCantidad_capitulos() {
        return this.cantidad_capitulos;
    }

    public final Temporada copy(int id, String nombre, int numero, int cantidad_capitulos) {
        return new Temporada(id, nombre, numero, cantidad_capitulos);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Temporada)) {
            return false;
        }
        Temporada temporada = (Temporada) other;
        return this.id == temporada.id && qs2.H(this.nombre, temporada.nombre) && this.numero == temporada.numero && this.cantidad_capitulos == temporada.cantidad_capitulos;
    }

    public final int getCantidad_capitulos() {
        return this.cantidad_capitulos;
    }

    public final int getId() {
        return this.id;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final int getNumero() {
        return this.numero;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        String str = this.nombre;
        return Integer.hashCode(this.cantidad_capitulos) + dt0.d(this.numero, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public String toString() {
        int i = this.id;
        String str = this.nombre;
        int i2 = this.numero;
        int i3 = this.cantidad_capitulos;
        StringBuilder sbM = mk3.m("Temporada(id=", ", nombre=", i, str, ", numero=");
        sbM.append(i2);
        sbM.append(", cantidad_capitulos=");
        sbM.append(i3);
        sbM.append(")");
        return sbM.toString();
    }
}
