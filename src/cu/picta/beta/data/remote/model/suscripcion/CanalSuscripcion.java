package cu.picta.beta.data.remote.model.suscripcion;

import androidx.media3.common.MediaItem;
import defpackage.dt0;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, d2 = {"Lcu/picta/beta/data/remote/model/suscripcion/CanalSuscripcion;", MediaItem.DEFAULT_MEDIA_ID, "alias", MediaItem.DEFAULT_MEDIA_ID, "nombre", "id", MediaItem.DEFAULT_MEDIA_ID, "slug_url", "cantidad_suscripciones", "url_avatar", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)V", "getAlias", "()Ljava/lang/String;", "getNombre", "getId", "()I", "getSlug_url", "getCantidad_suscripciones", "getUrl_avatar", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CanalSuscripcion {
    public static final int $stable = 0;
    private final String alias;
    private final int cantidad_suscripciones;
    private final int id;
    private final String nombre;
    private final String slug_url;
    private final String url_avatar;

    public CanalSuscripcion(String str, String str2, int i, String str3, int i2, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.alias = str;
        this.nombre = str2;
        this.id = i;
        this.slug_url = str3;
        this.cantidad_suscripciones = i2;
        this.url_avatar = str4;
    }

    public static /* synthetic */ CanalSuscripcion copy$default(CanalSuscripcion canalSuscripcion, String str, String str2, int i, String str3, int i2, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = canalSuscripcion.alias;
        }
        if ((i3 & 2) != 0) {
            str2 = canalSuscripcion.nombre;
        }
        if ((i3 & 4) != 0) {
            i = canalSuscripcion.id;
        }
        if ((i3 & 8) != 0) {
            str3 = canalSuscripcion.slug_url;
        }
        if ((i3 & 16) != 0) {
            i2 = canalSuscripcion.cantidad_suscripciones;
        }
        if ((i3 & 32) != 0) {
            str4 = canalSuscripcion.url_avatar;
        }
        int i4 = i2;
        String str5 = str4;
        return canalSuscripcion.copy(str, str2, i, str3, i4, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAlias() {
        return this.alias;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSlug_url() {
        return this.slug_url;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getCantidad_suscripciones() {
        return this.cantidad_suscripciones;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUrl_avatar() {
        return this.url_avatar;
    }

    public final CanalSuscripcion copy(String alias, String nombre, int id, String slug_url, int cantidad_suscripciones, String url_avatar) {
        alias.getClass();
        nombre.getClass();
        slug_url.getClass();
        url_avatar.getClass();
        return new CanalSuscripcion(alias, nombre, id, slug_url, cantidad_suscripciones, url_avatar);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CanalSuscripcion)) {
            return false;
        }
        CanalSuscripcion canalSuscripcion = (CanalSuscripcion) other;
        return qs2.H(this.alias, canalSuscripcion.alias) && qs2.H(this.nombre, canalSuscripcion.nombre) && this.id == canalSuscripcion.id && qs2.H(this.slug_url, canalSuscripcion.slug_url) && this.cantidad_suscripciones == canalSuscripcion.cantidad_suscripciones && qs2.H(this.url_avatar, canalSuscripcion.url_avatar);
    }

    public final String getAlias() {
        return this.alias;
    }

    public final int getCantidad_suscripciones() {
        return this.cantidad_suscripciones;
    }

    public final int getId() {
        return this.id;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final String getSlug_url() {
        return this.slug_url;
    }

    public final String getUrl_avatar() {
        return this.url_avatar;
    }

    public int hashCode() {
        return this.url_avatar.hashCode() + dt0.d(this.cantidad_suscripciones, sn3.k(this.slug_url, dt0.d(this.id, sn3.k(this.nombre, this.alias.hashCode() * 31, 31), 31), 31), 31);
    }

    public String toString() {
        String str = this.alias;
        String str2 = this.nombre;
        int i = this.id;
        String str3 = this.slug_url;
        int i2 = this.cantidad_suscripciones;
        String str4 = this.url_avatar;
        StringBuilder sbO = mk3.o("CanalSuscripcion(alias=", str, ", nombre=", str2, ", id=");
        sn3.v(i, ", slug_url=", str3, ", cantidad_suscripciones=", sbO);
        sbO.append(i2);
        sbO.append(", url_avatar=");
        sbO.append(str4);
        sbO.append(")");
        return sbO.toString();
    }
}
