package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.i61;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import defpackage.xi0;
import defpackage.yp1;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0012\b\u0002\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\fHÆ\u0003J\u0013\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000eHÆ\u0003Jm\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0012\b\u0002\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000eHÆ\u0001J\u0014\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010/\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR \u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8F¢\u0006\u0006\u001a\u0004\b \u0010\u001e¨\u00060"}, d2 = {"Lcu/picta/beta/data/remote/model/CanalPublicacion;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "alias", MediaItem.DEFAULT_MEDIA_ID, "cantidadSuscripciones", "nombre", "slugUrl", "urlAvatar", "usuarioId", "usuario", "Lcu/picta/beta/data/remote/model/UserCanalPublicacion;", "planes", MediaItem.DEFAULT_MEDIA_ID, "Lcu/picta/beta/data/remote/model/CanalPlan;", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcu/picta/beta/data/remote/model/UserCanalPublicacion;Ljava/util/List;)V", "getId", "()I", "getAlias", "()Ljava/lang/String;", "getCantidadSuscripciones", "getNombre", "getSlugUrl", "getUrlAvatar", "getUsuarioId", "getUsuario", "()Lcu/picta/beta/data/remote/model/UserCanalPublicacion;", "getPlanes", "()Ljava/util/List;", "planesFiltered", "getPlanesFiltered", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CanalPublicacion {
    public static final int $stable = 8;
    private final String alias;

    @dj5("cantidad_suscripciones")
    private final int cantidadSuscripciones;
    private final int id;
    private final String nombre;

    @dj5("planes")
    private final List<CanalPlan> planes;

    @dj5("slug_url")
    private final String slugUrl;

    @dj5("url_avatar")
    private final String urlAvatar;
    private final UserCanalPublicacion usuario;

    @dj5("usuario_id")
    private final int usuarioId;

    public CanalPublicacion(int i, String str, int i2, String str2, String str3, String str4, int i3, UserCanalPublicacion userCanalPublicacion, List<CanalPlan> list) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        userCanalPublicacion.getClass();
        this.id = i;
        this.alias = str;
        this.cantidadSuscripciones = i2;
        this.nombre = str2;
        this.slugUrl = str3;
        this.urlAvatar = str4;
        this.usuarioId = i3;
        this.usuario = userCanalPublicacion;
        this.planes = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CanalPublicacion copy$default(CanalPublicacion canalPublicacion, int i, String str, int i2, String str2, String str3, String str4, int i3, UserCanalPublicacion userCanalPublicacion, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = canalPublicacion.id;
        }
        if ((i4 & 2) != 0) {
            str = canalPublicacion.alias;
        }
        if ((i4 & 4) != 0) {
            i2 = canalPublicacion.cantidadSuscripciones;
        }
        if ((i4 & 8) != 0) {
            str2 = canalPublicacion.nombre;
        }
        if ((i4 & 16) != 0) {
            str3 = canalPublicacion.slugUrl;
        }
        if ((i4 & 32) != 0) {
            str4 = canalPublicacion.urlAvatar;
        }
        if ((i4 & 64) != 0) {
            i3 = canalPublicacion.usuarioId;
        }
        if ((i4 & 128) != 0) {
            userCanalPublicacion = canalPublicacion.usuario;
        }
        if ((i4 & 256) != 0) {
            list = canalPublicacion.planes;
        }
        UserCanalPublicacion userCanalPublicacion2 = userCanalPublicacion;
        List list2 = list;
        String str5 = str4;
        int i5 = i3;
        String str6 = str3;
        int i6 = i2;
        return canalPublicacion.copy(i, str, i6, str2, str6, str5, i5, userCanalPublicacion2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAlias() {
        return this.alias;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCantidadSuscripciones() {
        return this.cantidadSuscripciones;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSlugUrl() {
        return this.slugUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUrlAvatar() {
        return this.urlAvatar;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getUsuarioId() {
        return this.usuarioId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final UserCanalPublicacion getUsuario() {
        return this.usuario;
    }

    public final List<CanalPlan> component9() {
        return this.planes;
    }

    public final CanalPublicacion copy(int id, String alias, int cantidadSuscripciones, String nombre, String slugUrl, String urlAvatar, int usuarioId, UserCanalPublicacion usuario, List<CanalPlan> planes) {
        alias.getClass();
        nombre.getClass();
        slugUrl.getClass();
        urlAvatar.getClass();
        usuario.getClass();
        return new CanalPublicacion(id, alias, cantidadSuscripciones, nombre, slugUrl, urlAvatar, usuarioId, usuario, planes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CanalPublicacion)) {
            return false;
        }
        CanalPublicacion canalPublicacion = (CanalPublicacion) other;
        return this.id == canalPublicacion.id && qs2.H(this.alias, canalPublicacion.alias) && this.cantidadSuscripciones == canalPublicacion.cantidadSuscripciones && qs2.H(this.nombre, canalPublicacion.nombre) && qs2.H(this.slugUrl, canalPublicacion.slugUrl) && qs2.H(this.urlAvatar, canalPublicacion.urlAvatar) && this.usuarioId == canalPublicacion.usuarioId && qs2.H(this.usuario, canalPublicacion.usuario) && qs2.H(this.planes, canalPublicacion.planes);
    }

    public final String getAlias() {
        return this.alias;
    }

    public final int getCantidadSuscripciones() {
        return this.cantidadSuscripciones;
    }

    public final int getId() {
        return this.id;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final List<CanalPlan> getPlanes() {
        return this.planes;
    }

    public final List<CanalPlan> getPlanesFiltered() {
        List list = this.planes;
        if (list == null) {
            list = yp1.k;
        }
        return xi0.J0(list);
    }

    public final String getSlugUrl() {
        return this.slugUrl;
    }

    public final String getUrlAvatar() {
        return this.urlAvatar;
    }

    public final UserCanalPublicacion getUsuario() {
        return this.usuario;
    }

    public final int getUsuarioId() {
        return this.usuarioId;
    }

    public int hashCode() {
        int iHashCode = (this.usuario.hashCode() + dt0.d(this.usuarioId, sn3.k(this.urlAvatar, sn3.k(this.slugUrl, sn3.k(this.nombre, dt0.d(this.cantidadSuscripciones, sn3.k(this.alias, Integer.hashCode(this.id) * 31, 31), 31), 31), 31), 31), 31)) * 31;
        List<CanalPlan> list = this.planes;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        int i = this.id;
        String str = this.alias;
        int i2 = this.cantidadSuscripciones;
        String str2 = this.nombre;
        String str3 = this.slugUrl;
        String str4 = this.urlAvatar;
        int i3 = this.usuarioId;
        UserCanalPublicacion userCanalPublicacion = this.usuario;
        List<CanalPlan> list = this.planes;
        StringBuilder sbM = mk3.m("CanalPublicacion(id=", ", alias=", i, str, ", cantidadSuscripciones=");
        sn3.v(i2, ", nombre=", str2, ", slugUrl=", sbM);
        dt0.x(sbM, str3, ", urlAvatar=", str4, ", usuarioId=");
        sbM.append(i3);
        sbM.append(", usuario=");
        sbM.append(userCanalPublicacion);
        sbM.append(", planes=");
        sbM.append(list);
        sbM.append(")");
        return sbM.toString();
    }

    public /* synthetic */ CanalPublicacion(int i, String str, int i2, String str2, String str3, String str4, int i3, UserCanalPublicacion userCanalPublicacion, List list, int i4, i61 i61Var) {
        this(i, str, i2, str2, str3, str4, i3, userCanalPublicacion, (i4 & 256) != 0 ? yp1.k : list);
    }
}
