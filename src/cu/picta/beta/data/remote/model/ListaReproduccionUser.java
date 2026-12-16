package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import cu.picta.beta.data.remote.model.plans.User;
import defpackage.dt0;
import defpackage.qs2;
import defpackage.sn3;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\rHÆ\u0003JU\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lcu/picta/beta/data/remote/model/ListaReproduccionUser;", MediaItem.DEFAULT_MEDIA_ID, "fecha", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "nombre", "posicion", "publicacion", MediaItem.DEFAULT_MEDIA_ID, "Lcu/picta/beta/data/remote/model/ListPublicacion;", "tipo", "usuario", "Lcu/picta/beta/data/remote/model/plans/User;", "<init>", "(Ljava/lang/String;ILjava/lang/String;ILjava/util/List;Ljava/lang/String;Lcu/picta/beta/data/remote/model/plans/User;)V", "getFecha", "()Ljava/lang/String;", "getId", "()I", "getNombre", "getPosicion", "getPublicacion", "()Ljava/util/List;", "getTipo", "getUsuario", "()Lcu/picta/beta/data/remote/model/plans/User;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ListaReproduccionUser {
    public static final int $stable = 8;
    private final String fecha;
    private final int id;
    private final String nombre;
    private final int posicion;
    private final List<ListPublicacion> publicacion;
    private final String tipo;
    private final User usuario;

    public ListaReproduccionUser(String str, int i, String str2, int i2, List<ListPublicacion> list, String str3, User user) {
        str.getClass();
        str2.getClass();
        list.getClass();
        str3.getClass();
        user.getClass();
        this.fecha = str;
        this.id = i;
        this.nombre = str2;
        this.posicion = i2;
        this.publicacion = list;
        this.tipo = str3;
        this.usuario = user;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ListaReproduccionUser copy$default(ListaReproduccionUser listaReproduccionUser, String str, int i, String str2, int i2, List list, String str3, User user, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = listaReproduccionUser.fecha;
        }
        if ((i3 & 2) != 0) {
            i = listaReproduccionUser.id;
        }
        if ((i3 & 4) != 0) {
            str2 = listaReproduccionUser.nombre;
        }
        if ((i3 & 8) != 0) {
            i2 = listaReproduccionUser.posicion;
        }
        if ((i3 & 16) != 0) {
            list = listaReproduccionUser.publicacion;
        }
        if ((i3 & 32) != 0) {
            str3 = listaReproduccionUser.tipo;
        }
        if ((i3 & 64) != 0) {
            user = listaReproduccionUser.usuario;
        }
        String str4 = str3;
        User user2 = user;
        List list2 = list;
        String str5 = str2;
        return listaReproduccionUser.copy(str, i, str5, i2, list2, str4, user2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFecha() {
        return this.fecha;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPosicion() {
        return this.posicion;
    }

    public final List<ListPublicacion> component5() {
        return this.publicacion;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTipo() {
        return this.tipo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final User getUsuario() {
        return this.usuario;
    }

    public final ListaReproduccionUser copy(String fecha, int id, String nombre, int posicion, List<ListPublicacion> publicacion, String tipo, User usuario) {
        fecha.getClass();
        nombre.getClass();
        publicacion.getClass();
        tipo.getClass();
        usuario.getClass();
        return new ListaReproduccionUser(fecha, id, nombre, posicion, publicacion, tipo, usuario);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListaReproduccionUser)) {
            return false;
        }
        ListaReproduccionUser listaReproduccionUser = (ListaReproduccionUser) other;
        return qs2.H(this.fecha, listaReproduccionUser.fecha) && this.id == listaReproduccionUser.id && qs2.H(this.nombre, listaReproduccionUser.nombre) && this.posicion == listaReproduccionUser.posicion && qs2.H(this.publicacion, listaReproduccionUser.publicacion) && qs2.H(this.tipo, listaReproduccionUser.tipo) && qs2.H(this.usuario, listaReproduccionUser.usuario);
    }

    public final String getFecha() {
        return this.fecha;
    }

    public final int getId() {
        return this.id;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final int getPosicion() {
        return this.posicion;
    }

    public final List<ListPublicacion> getPublicacion() {
        return this.publicacion;
    }

    public final String getTipo() {
        return this.tipo;
    }

    public final User getUsuario() {
        return this.usuario;
    }

    public int hashCode() {
        return this.usuario.hashCode() + sn3.k(this.tipo, sn3.i(dt0.d(this.posicion, sn3.k(this.nombre, dt0.d(this.id, this.fecha.hashCode() * 31, 31), 31), 31), 31, this.publicacion), 31);
    }

    public String toString() {
        String str = this.fecha;
        int i = this.id;
        String str2 = this.nombre;
        int i2 = this.posicion;
        List<ListPublicacion> list = this.publicacion;
        String str3 = this.tipo;
        User user = this.usuario;
        StringBuilder sb = new StringBuilder("ListaReproduccionUser(fecha=");
        sb.append(str);
        sb.append(", id=");
        sb.append(i);
        sb.append(", nombre=");
        dt0.t(i2, str2, ", posicion=", ", publicacion=", sb);
        sb.append(list);
        sb.append(", tipo=");
        sb.append(str3);
        sb.append(", usuario=");
        sb.append(user);
        sb.append(")");
        return sb.toString();
    }
}
