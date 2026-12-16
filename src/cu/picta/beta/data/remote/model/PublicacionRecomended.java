package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dt0;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\u0095\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0005HÆ\u0001J\u0014\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00104\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016¨\u00065"}, d2 = {"Lcu/picta/beta/data/remote/model/PublicacionRecomended;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "nombre", MediaItem.DEFAULT_MEDIA_ID, "url_imagen", "descripcion", "url_manifiesto", "url_descarga", "url_subtitulo", "duracion", "slug_url", "cantidad_visitas", "canal", "fecha_publicado", "tiempo_creacion", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getNombre", "()Ljava/lang/String;", "getUrl_imagen", "getDescripcion", "getUrl_manifiesto", "getUrl_descarga", "getUrl_subtitulo", "getDuracion", "getSlug_url", "getCantidad_visitas", "getCanal", "getFecha_publicado", "getTiempo_creacion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PublicacionRecomended {
    public static final int $stable = 0;
    private final String canal;
    private final int cantidad_visitas;
    private final String descripcion;
    private final String duracion;
    private final String fecha_publicado;
    private final int id;
    private final String nombre;
    private final String slug_url;
    private final String tiempo_creacion;
    private final String url_descarga;
    private final String url_imagen;
    private final String url_manifiesto;
    private final String url_subtitulo;

    public PublicacionRecomended(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, String str9, String str10, String str11) {
        dt0.v(str, str7, str8, str9, str10);
        str11.getClass();
        this.id = i;
        this.nombre = str;
        this.url_imagen = str2;
        this.descripcion = str3;
        this.url_manifiesto = str4;
        this.url_descarga = str5;
        this.url_subtitulo = str6;
        this.duracion = str7;
        this.slug_url = str8;
        this.cantidad_visitas = i2;
        this.canal = str9;
        this.fecha_publicado = str10;
        this.tiempo_creacion = str11;
    }

    public static /* synthetic */ PublicacionRecomended copy$default(PublicacionRecomended publicacionRecomended, int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, String str9, String str10, String str11, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = publicacionRecomended.id;
        }
        return publicacionRecomended.copy(i, (i3 & 2) != 0 ? publicacionRecomended.nombre : str, (i3 & 4) != 0 ? publicacionRecomended.url_imagen : str2, (i3 & 8) != 0 ? publicacionRecomended.descripcion : str3, (i3 & 16) != 0 ? publicacionRecomended.url_manifiesto : str4, (i3 & 32) != 0 ? publicacionRecomended.url_descarga : str5, (i3 & 64) != 0 ? publicacionRecomended.url_subtitulo : str6, (i3 & 128) != 0 ? publicacionRecomended.duracion : str7, (i3 & 256) != 0 ? publicacionRecomended.slug_url : str8, (i3 & 512) != 0 ? publicacionRecomended.cantidad_visitas : i2, (i3 & 1024) != 0 ? publicacionRecomended.canal : str9, (i3 & 2048) != 0 ? publicacionRecomended.fecha_publicado : str10, (i3 & 4096) != 0 ? publicacionRecomended.tiempo_creacion : str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getCantidad_visitas() {
        return this.cantidad_visitas;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCanal() {
        return this.canal;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getFecha_publicado() {
        return this.fecha_publicado;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getTiempo_creacion() {
        return this.tiempo_creacion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl_imagen() {
        return this.url_imagen;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescripcion() {
        return this.descripcion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUrl_manifiesto() {
        return this.url_manifiesto;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUrl_descarga() {
        return this.url_descarga;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUrl_subtitulo() {
        return this.url_subtitulo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDuracion() {
        return this.duracion;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSlug_url() {
        return this.slug_url;
    }

    public final PublicacionRecomended copy(int id, String nombre, String url_imagen, String descripcion, String url_manifiesto, String url_descarga, String url_subtitulo, String duracion, String slug_url, int cantidad_visitas, String canal, String fecha_publicado, String tiempo_creacion) {
        dt0.v(nombre, duracion, slug_url, canal, fecha_publicado);
        tiempo_creacion.getClass();
        return new PublicacionRecomended(id, nombre, url_imagen, descripcion, url_manifiesto, url_descarga, url_subtitulo, duracion, slug_url, cantidad_visitas, canal, fecha_publicado, tiempo_creacion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PublicacionRecomended)) {
            return false;
        }
        PublicacionRecomended publicacionRecomended = (PublicacionRecomended) other;
        return this.id == publicacionRecomended.id && qs2.H(this.nombre, publicacionRecomended.nombre) && qs2.H(this.url_imagen, publicacionRecomended.url_imagen) && qs2.H(this.descripcion, publicacionRecomended.descripcion) && qs2.H(this.url_manifiesto, publicacionRecomended.url_manifiesto) && qs2.H(this.url_descarga, publicacionRecomended.url_descarga) && qs2.H(this.url_subtitulo, publicacionRecomended.url_subtitulo) && qs2.H(this.duracion, publicacionRecomended.duracion) && qs2.H(this.slug_url, publicacionRecomended.slug_url) && this.cantidad_visitas == publicacionRecomended.cantidad_visitas && qs2.H(this.canal, publicacionRecomended.canal) && qs2.H(this.fecha_publicado, publicacionRecomended.fecha_publicado) && qs2.H(this.tiempo_creacion, publicacionRecomended.tiempo_creacion);
    }

    public final String getCanal() {
        return this.canal;
    }

    public final int getCantidad_visitas() {
        return this.cantidad_visitas;
    }

    public final String getDescripcion() {
        return this.descripcion;
    }

    public final String getDuracion() {
        return this.duracion;
    }

    public final String getFecha_publicado() {
        return this.fecha_publicado;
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

    public final String getTiempo_creacion() {
        return this.tiempo_creacion;
    }

    public final String getUrl_descarga() {
        return this.url_descarga;
    }

    public final String getUrl_imagen() {
        return this.url_imagen;
    }

    public final String getUrl_manifiesto() {
        return this.url_manifiesto;
    }

    public final String getUrl_subtitulo() {
        return this.url_subtitulo;
    }

    public int hashCode() {
        int iK = sn3.k(this.nombre, Integer.hashCode(this.id) * 31, 31);
        String str = this.url_imagen;
        int iHashCode = (iK + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.descripcion;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.url_manifiesto;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.url_descarga;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.url_subtitulo;
        return this.tiempo_creacion.hashCode() + sn3.k(this.fecha_publicado, sn3.k(this.canal, dt0.d(this.cantidad_visitas, sn3.k(this.slug_url, sn3.k(this.duracion, (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31, 31), 31), 31), 31), 31);
    }

    public String toString() {
        int i = this.id;
        String str = this.nombre;
        String str2 = this.url_imagen;
        String str3 = this.descripcion;
        String str4 = this.url_manifiesto;
        String str5 = this.url_descarga;
        String str6 = this.url_subtitulo;
        String str7 = this.duracion;
        String str8 = this.slug_url;
        int i2 = this.cantidad_visitas;
        String str9 = this.canal;
        String str10 = this.fecha_publicado;
        String str11 = this.tiempo_creacion;
        StringBuilder sbM = mk3.m("PublicacionRecomended(id=", ", nombre=", i, str, ", url_imagen=");
        dt0.x(sbM, str2, ", descripcion=", str3, ", url_manifiesto=");
        dt0.x(sbM, str4, ", url_descarga=", str5, ", url_subtitulo=");
        dt0.x(sbM, str6, ", duracion=", str7, ", slug_url=");
        dt0.t(i2, str8, ", cantidad_visitas=", ", canal=", sbM);
        dt0.x(sbM, str9, ", fecha_publicado=", str10, ", tiempo_creacion=");
        return mk3.l(sbM, str11, ")");
    }
}
