package cu.picta.beta.data.remote.model.notification;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0007HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0016\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006\""}, d2 = {"Lcu/picta/beta/data/remote/model/notification/Publicacion;", MediaItem.DEFAULT_MEDIA_ID, "canal", "Lcu/picta/beta/data/remote/model/notification/Canal;", "id", MediaItem.DEFAULT_MEDIA_ID, "nombre", MediaItem.DEFAULT_MEDIA_ID, "slugUrl", "tiempoPublicada", "urlImagen", "<init>", "(Lcu/picta/beta/data/remote/model/notification/Canal;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCanal", "()Lcu/picta/beta/data/remote/model/notification/Canal;", "getId", "()I", "getNombre", "()Ljava/lang/String;", "getSlugUrl", "getTiempoPublicada", "getUrlImagen", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Publicacion {
    public static final int $stable = 0;

    @dj5("canal")
    private final Canal canal;

    @dj5("id")
    private final int id;

    @dj5("nombre")
    private final String nombre;

    @dj5("slug_url")
    private final String slugUrl;

    @dj5("tiempo_publicada")
    private final String tiempoPublicada;

    @dj5("url_imagen")
    private final String urlImagen;

    public Publicacion(Canal canal, int i, String str, String str2, String str3, String str4) {
        canal.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.canal = canal;
        this.id = i;
        this.nombre = str;
        this.slugUrl = str2;
        this.tiempoPublicada = str3;
        this.urlImagen = str4;
    }

    public static /* synthetic */ Publicacion copy$default(Publicacion publicacion, Canal canal, int i, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            canal = publicacion.canal;
        }
        if ((i2 & 2) != 0) {
            i = publicacion.id;
        }
        if ((i2 & 4) != 0) {
            str = publicacion.nombre;
        }
        if ((i2 & 8) != 0) {
            str2 = publicacion.slugUrl;
        }
        if ((i2 & 16) != 0) {
            str3 = publicacion.tiempoPublicada;
        }
        if ((i2 & 32) != 0) {
            str4 = publicacion.urlImagen;
        }
        String str5 = str3;
        String str6 = str4;
        return publicacion.copy(canal, i, str, str2, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Canal getCanal() {
        return this.canal;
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
    public final String getSlugUrl() {
        return this.slugUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTiempoPublicada() {
        return this.tiempoPublicada;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUrlImagen() {
        return this.urlImagen;
    }

    public final Publicacion copy(Canal canal, int id, String nombre, String slugUrl, String tiempoPublicada, String urlImagen) {
        canal.getClass();
        nombre.getClass();
        slugUrl.getClass();
        tiempoPublicada.getClass();
        urlImagen.getClass();
        return new Publicacion(canal, id, nombre, slugUrl, tiempoPublicada, urlImagen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Publicacion)) {
            return false;
        }
        Publicacion publicacion = (Publicacion) other;
        return qs2.H(this.canal, publicacion.canal) && this.id == publicacion.id && qs2.H(this.nombre, publicacion.nombre) && qs2.H(this.slugUrl, publicacion.slugUrl) && qs2.H(this.tiempoPublicada, publicacion.tiempoPublicada) && qs2.H(this.urlImagen, publicacion.urlImagen);
    }

    public final Canal getCanal() {
        return this.canal;
    }

    public final int getId() {
        return this.id;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final String getSlugUrl() {
        return this.slugUrl;
    }

    public final String getTiempoPublicada() {
        return this.tiempoPublicada;
    }

    public final String getUrlImagen() {
        return this.urlImagen;
    }

    public int hashCode() {
        return this.urlImagen.hashCode() + sn3.k(this.tiempoPublicada, sn3.k(this.slugUrl, sn3.k(this.nombre, dt0.d(this.id, this.canal.hashCode() * 31, 31), 31), 31), 31);
    }

    public String toString() {
        Canal canal = this.canal;
        int i = this.id;
        String str = this.nombre;
        String str2 = this.slugUrl;
        String str3 = this.tiempoPublicada;
        String str4 = this.urlImagen;
        StringBuilder sb = new StringBuilder("Publicacion(canal=");
        sb.append(canal);
        sb.append(", id=");
        sb.append(i);
        sb.append(", nombre=");
        dt0.x(sb, str, ", slugUrl=", str2, ", tiempoPublicada=");
        sb.append(str3);
        sb.append(", urlImagen=");
        sb.append(str4);
        sb.append(")");
        return sb.toString();
    }
}
