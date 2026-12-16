package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.i61;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J.\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcu/picta/beta/data/remote/model/Tipologia;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "nombre", MediaItem.DEFAULT_MEDIA_ID, "modelo", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNombre", "()Ljava/lang/String;", "getModelo", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcu/picta/beta/data/remote/model/Tipologia;", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Tipologia {
    public static final int $stable = 0;
    private final Integer id;
    private final String modelo;
    private final String nombre;

    public Tipologia(Integer num, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.id = num;
        this.nombre = str;
        this.modelo = str2;
    }

    public static /* synthetic */ Tipologia copy$default(Tipologia tipologia, Integer num, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = tipologia.id;
        }
        if ((i & 2) != 0) {
            str = tipologia.nombre;
        }
        if ((i & 4) != 0) {
            str2 = tipologia.modelo;
        }
        return tipologia.copy(num, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getModelo() {
        return this.modelo;
    }

    public final Tipologia copy(Integer id, String nombre, String modelo) {
        nombre.getClass();
        modelo.getClass();
        return new Tipologia(id, nombre, modelo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Tipologia)) {
            return false;
        }
        Tipologia tipologia = (Tipologia) other;
        return qs2.H(this.id, tipologia.id) && qs2.H(this.nombre, tipologia.nombre) && qs2.H(this.modelo, tipologia.modelo);
    }

    public final Integer getId() {
        return this.id;
    }

    public final String getModelo() {
        return this.modelo;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public int hashCode() {
        Integer num = this.id;
        return this.modelo.hashCode() + sn3.k(this.nombre, (num == null ? 0 : num.hashCode()) * 31, 31);
    }

    public String toString() {
        Integer num = this.id;
        String str = this.nombre;
        String str2 = this.modelo;
        StringBuilder sb = new StringBuilder("Tipologia(id=");
        sb.append(num);
        sb.append(", nombre=");
        sb.append(str);
        sb.append(", modelo=");
        return mk3.l(sb, str2, ")");
    }

    public /* synthetic */ Tipologia(Integer num, String str, String str2, int i, i61 i61Var) {
        this((i & 1) != 0 ? null : num, str, str2);
    }
}
