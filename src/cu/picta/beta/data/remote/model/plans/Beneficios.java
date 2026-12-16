package cu.picta.beta.data.remote.model.plans;

import androidx.media3.common.MediaItem;
import defpackage.dt0;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcu/picta/beta/data/remote/model/plans/Beneficios;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "nombre", MediaItem.DEFAULT_MEDIA_ID, "valor", "precio", "estado", MediaItem.DEFAULT_MEDIA_ID, "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()I", "getNombre", "()Ljava/lang/String;", "getValor", "getPrecio", "getEstado", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Beneficios {
    public static final int $stable = 0;
    private final boolean estado;
    private final int id;
    private final String nombre;
    private final String precio;
    private final String valor;

    public Beneficios(int i, String str, String str2, String str3, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.id = i;
        this.nombre = str;
        this.valor = str2;
        this.precio = str3;
        this.estado = z;
    }

    public static /* synthetic */ Beneficios copy$default(Beneficios beneficios, int i, String str, String str2, String str3, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = beneficios.id;
        }
        if ((i2 & 2) != 0) {
            str = beneficios.nombre;
        }
        if ((i2 & 4) != 0) {
            str2 = beneficios.valor;
        }
        if ((i2 & 8) != 0) {
            str3 = beneficios.precio;
        }
        if ((i2 & 16) != 0) {
            z = beneficios.estado;
        }
        boolean z2 = z;
        String str4 = str2;
        return beneficios.copy(i, str, str4, str3, z2);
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
    public final String getValor() {
        return this.valor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrecio() {
        return this.precio;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getEstado() {
        return this.estado;
    }

    public final Beneficios copy(int id, String nombre, String valor, String precio, boolean estado) {
        nombre.getClass();
        valor.getClass();
        precio.getClass();
        return new Beneficios(id, nombre, valor, precio, estado);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Beneficios)) {
            return false;
        }
        Beneficios beneficios = (Beneficios) other;
        return this.id == beneficios.id && qs2.H(this.nombre, beneficios.nombre) && qs2.H(this.valor, beneficios.valor) && qs2.H(this.precio, beneficios.precio) && this.estado == beneficios.estado;
    }

    public final boolean getEstado() {
        return this.estado;
    }

    public final int getId() {
        return this.id;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final String getPrecio() {
        return this.precio;
    }

    public final String getValor() {
        return this.valor;
    }

    public int hashCode() {
        return Boolean.hashCode(this.estado) + sn3.k(this.precio, sn3.k(this.valor, sn3.k(this.nombre, Integer.hashCode(this.id) * 31, 31), 31), 31);
    }

    public String toString() {
        int i = this.id;
        String str = this.nombre;
        String str2 = this.valor;
        String str3 = this.precio;
        boolean z = this.estado;
        StringBuilder sbM = mk3.m("Beneficios(id=", ", nombre=", i, str, ", valor=");
        dt0.x(sbM, str2, ", precio=", str3, ", estado=");
        sbM.append(z);
        sbM.append(")");
        return sbM.toString();
    }
}
