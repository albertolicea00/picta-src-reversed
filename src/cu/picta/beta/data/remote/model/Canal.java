package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.i61;
import defpackage.qs2;
import defpackage.ri6;
import defpackage.sn3;
import defpackage.xi0;
import defpackage.yp1;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b>\b\u0087\b\u0018\u00002\u00020\u0001BË\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\u0012\b\u0002\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\r\u0012\u0012\b\u0002\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\r¢\u0006\u0004\b\u001a\u0010\u001bJ\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\t\u0010F\u001a\u00020\u0005HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u0013\u0010H\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\rHÂ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J\t\u0010J\u001a\u00020\u0010HÆ\u0003J\t\u0010K\u001a\u00020\u0012HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u0013\u0010P\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\rHÂ\u0003J\u0013\u0010Q\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\rHÆ\u0003Jí\u0001\u0010R\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\r2\u0012\b\u0002\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\rHÆ\u0001J\u0014\u0010S\u001a\u00020\u00102\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010U\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010V\u001a\u00020\u0003HÖ\u0081\u0004R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\r8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0016\u0010\u000f\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\u0011\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\r8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R \u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0011\u0010*\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b+\u0010)R\u0011\u0010,\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b-\u0010)R\u0011\u0010.\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b/\u0010)R\u0011\u00100\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b1\u0010)R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u00030\r8F¢\u0006\u0006\u001a\u0004\b3\u0010&R\u0011\u00104\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b5\u0010)R\u0011\u00106\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b7\u0010)R\u0011\u00108\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b9\u0010)R\u0011\u0010:\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b;\u0010)R\u0019\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\r8F¢\u0006\u0006\u001a\u0004\b=\u0010&R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00190\r8F¢\u0006\u0006\u001a\u0004\b?\u0010&¨\u0006W"}, d2 = {"Lcu/picta/beta/data/remote/model/Canal;", MediaItem.DEFAULT_MEDIA_ID, "aliasRaw", MediaItem.DEFAULT_MEDIA_ID, "cantidadSuscripciones", MediaItem.DEFAULT_MEDIA_ID, "cantidadSuscripcionesPlanes", "descripcionRaw", "fechaCreacionRaw", "fechaPublicadoRaw", "id", "nombreRaw", "palabraClaveRaw", MediaItem.DEFAULT_MEDIA_ID, "prioridad", "publicado", MediaItem.DEFAULT_MEDIA_ID, "score", MediaItem.DEFAULT_MEDIA_ID, "slugUrlRaw", "tipoRaw", "urlAvatarRaw", "urlImagenRaw", "bannersRaw", "planes", "Lcu/picta/beta/data/remote/model/CanalPlan;", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;IZDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getCantidadSuscripciones", "()I", "getCantidadSuscripcionesPlanes", "getId", "getPrioridad", "getPublicado", "()Z", "getScore", "()D", "getPlanes", "()Ljava/util/List;", "alias", "getAlias", "()Ljava/lang/String;", "descripcion", "getDescripcion", "fechaCreacion", "getFechaCreacion", "fechaPublicado", "getFechaPublicado", "nombre", "getNombre", "palabraClave", "getPalabraClave", "slugUrl", "getSlugUrl", "tipo", "getTipo", "urlAvatar", "getUrlAvatar", "urlImagen", "getUrlImagen", "banners", "getBanners", "planesFiltered", "getPlanesFiltered", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Canal {
    public static final int $stable = 8;

    @dj5("alias")
    private final String aliasRaw;

    @dj5("banners")
    private final List<String> bannersRaw;

    @dj5("cantidad_suscripciones")
    private final int cantidadSuscripciones;

    @dj5("cantidad_suscripciones_planes")
    private final int cantidadSuscripcionesPlanes;

    @dj5("descripcion")
    private final String descripcionRaw;

    @dj5("fecha_creacion")
    private final String fechaCreacionRaw;

    @dj5("fecha_publicado")
    private final String fechaPublicadoRaw;

    @dj5("id")
    private final int id;

    @dj5("nombre")
    private final String nombreRaw;

    @dj5("palabraClave")
    private final List<String> palabraClaveRaw;

    @dj5("planes")
    private final List<CanalPlan> planes;

    @dj5("prioridad")
    private final int prioridad;

    @dj5("publicado")
    private final boolean publicado;

    @dj5("score")
    private final double score;

    @dj5("slug_url")
    private final String slugUrlRaw;

    @dj5("tipo")
    private final String tipoRaw;

    @dj5("url_avatar")
    private final String urlAvatarRaw;

    @dj5("url_imagen")
    private final String urlImagenRaw;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Canal(String str, int i, int i2, String str2, String str3, String str4, int i3, String str5, List list, int i4, boolean z, double d, String str6, String str7, String str8, String str9, List list2, List list3, int i5, i61 i61Var) {
        int i6 = i5 & 65536;
        yp1 yp1Var = yp1.k;
        this(str, i, i2, str2, str3, str4, i3, str5, list, i4, z, d, str6, str7, str8, str9, i6 != 0 ? yp1Var : list2, (i5 & 131072) != 0 ? yp1Var : list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getAliasRaw() {
        return this.aliasRaw;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    private final String getSlugUrlRaw() {
        return this.slugUrlRaw;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    private final String getTipoRaw() {
        return this.tipoRaw;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    private final String getUrlAvatarRaw() {
        return this.urlAvatarRaw;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    private final String getUrlImagenRaw() {
        return this.urlImagenRaw;
    }

    private final List<String> component17() {
        return this.bannersRaw;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final String getDescripcionRaw() {
        return this.descripcionRaw;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final String getFechaCreacionRaw() {
        return this.fechaCreacionRaw;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    private final String getFechaPublicadoRaw() {
        return this.fechaPublicadoRaw;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    private final String getNombreRaw() {
        return this.nombreRaw;
    }

    private final List<String> component9() {
        return this.palabraClaveRaw;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Canal copy$default(Canal canal, String str, int i, int i2, String str2, String str3, String str4, int i3, String str5, List list, int i4, boolean z, double d, String str6, String str7, String str8, String str9, List list2, List list3, int i5, Object obj) {
        List list4;
        List list5;
        String str10 = (i5 & 1) != 0 ? canal.aliasRaw : str;
        int i6 = (i5 & 2) != 0 ? canal.cantidadSuscripciones : i;
        int i7 = (i5 & 4) != 0 ? canal.cantidadSuscripcionesPlanes : i2;
        String str11 = (i5 & 8) != 0 ? canal.descripcionRaw : str2;
        String str12 = (i5 & 16) != 0 ? canal.fechaCreacionRaw : str3;
        String str13 = (i5 & 32) != 0 ? canal.fechaPublicadoRaw : str4;
        int i8 = (i5 & 64) != 0 ? canal.id : i3;
        String str14 = (i5 & 128) != 0 ? canal.nombreRaw : str5;
        List list6 = (i5 & 256) != 0 ? canal.palabraClaveRaw : list;
        int i9 = (i5 & 512) != 0 ? canal.prioridad : i4;
        boolean z2 = (i5 & 1024) != 0 ? canal.publicado : z;
        double d2 = (i5 & 2048) != 0 ? canal.score : d;
        String str15 = (i5 & 4096) != 0 ? canal.slugUrlRaw : str6;
        String str16 = str10;
        String str17 = (i5 & 8192) != 0 ? canal.tipoRaw : str7;
        String str18 = (i5 & 16384) != 0 ? canal.urlAvatarRaw : str8;
        String str19 = (i5 & 32768) != 0 ? canal.urlImagenRaw : str9;
        List list7 = (i5 & 65536) != 0 ? canal.bannersRaw : list2;
        if ((i5 & 131072) != 0) {
            list5 = list7;
            list4 = canal.planes;
        } else {
            list4 = list3;
            list5 = list7;
        }
        return canal.copy(str16, i6, i7, str11, str12, str13, i8, str14, list6, i9, z2, d2, str15, str17, str18, str19, list5, list4);
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getPrioridad() {
        return this.prioridad;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getPublicado() {
        return this.publicado;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final double getScore() {
        return this.score;
    }

    public final List<CanalPlan> component18() {
        return this.planes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCantidadSuscripciones() {
        return this.cantidadSuscripciones;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCantidadSuscripcionesPlanes() {
        return this.cantidadSuscripcionesPlanes;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getId() {
        return this.id;
    }

    public final Canal copy(String aliasRaw, int cantidadSuscripciones, int cantidadSuscripcionesPlanes, String descripcionRaw, String fechaCreacionRaw, String fechaPublicadoRaw, int id, String nombreRaw, List<String> palabraClaveRaw, int prioridad, boolean publicado, double score, String slugUrlRaw, String tipoRaw, String urlAvatarRaw, String urlImagenRaw, List<String> bannersRaw, List<CanalPlan> planes) {
        return new Canal(aliasRaw, cantidadSuscripciones, cantidadSuscripcionesPlanes, descripcionRaw, fechaCreacionRaw, fechaPublicadoRaw, id, nombreRaw, palabraClaveRaw, prioridad, publicado, score, slugUrlRaw, tipoRaw, urlAvatarRaw, urlImagenRaw, bannersRaw, planes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Canal)) {
            return false;
        }
        Canal canal = (Canal) other;
        return qs2.H(this.aliasRaw, canal.aliasRaw) && this.cantidadSuscripciones == canal.cantidadSuscripciones && this.cantidadSuscripcionesPlanes == canal.cantidadSuscripcionesPlanes && qs2.H(this.descripcionRaw, canal.descripcionRaw) && qs2.H(this.fechaCreacionRaw, canal.fechaCreacionRaw) && qs2.H(this.fechaPublicadoRaw, canal.fechaPublicadoRaw) && this.id == canal.id && qs2.H(this.nombreRaw, canal.nombreRaw) && qs2.H(this.palabraClaveRaw, canal.palabraClaveRaw) && this.prioridad == canal.prioridad && this.publicado == canal.publicado && Double.compare(this.score, canal.score) == 0 && qs2.H(this.slugUrlRaw, canal.slugUrlRaw) && qs2.H(this.tipoRaw, canal.tipoRaw) && qs2.H(this.urlAvatarRaw, canal.urlAvatarRaw) && qs2.H(this.urlImagenRaw, canal.urlImagenRaw) && qs2.H(this.bannersRaw, canal.bannersRaw) && qs2.H(this.planes, canal.planes);
    }

    public final String getAlias() {
        String str = this.aliasRaw;
        return str == null ? MediaItem.DEFAULT_MEDIA_ID : str;
    }

    public final List<String> getBanners() {
        List<String> list = this.bannersRaw;
        return list == null ? yp1.k : list;
    }

    public final int getCantidadSuscripciones() {
        return this.cantidadSuscripciones;
    }

    public final int getCantidadSuscripcionesPlanes() {
        return this.cantidadSuscripcionesPlanes;
    }

    public final String getDescripcion() {
        String str = this.descripcionRaw;
        return str == null ? MediaItem.DEFAULT_MEDIA_ID : str;
    }

    public final String getFechaCreacion() {
        String str = this.fechaCreacionRaw;
        return str == null ? MediaItem.DEFAULT_MEDIA_ID : str;
    }

    public final String getFechaPublicado() {
        String str = this.fechaPublicadoRaw;
        return str == null ? MediaItem.DEFAULT_MEDIA_ID : str;
    }

    public final int getId() {
        return this.id;
    }

    public final String getNombre() {
        String str = this.nombreRaw;
        return str == null ? MediaItem.DEFAULT_MEDIA_ID : str;
    }

    public final List<String> getPalabraClave() {
        List list = this.palabraClaveRaw;
        if (list == null) {
            list = yp1.k;
        }
        return xi0.J0(list);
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

    public final int getPrioridad() {
        return this.prioridad;
    }

    public final boolean getPublicado() {
        return this.publicado;
    }

    public final double getScore() {
        return this.score;
    }

    public final String getSlugUrl() {
        String str = this.slugUrlRaw;
        return str == null ? MediaItem.DEFAULT_MEDIA_ID : str;
    }

    public final String getTipo() {
        String str = this.tipoRaw;
        return str == null ? MediaItem.DEFAULT_MEDIA_ID : str;
    }

    public final String getUrlAvatar() {
        String str = this.urlAvatarRaw;
        return str == null ? MediaItem.DEFAULT_MEDIA_ID : str;
    }

    public final String getUrlImagen() {
        String str = this.urlImagenRaw;
        return str == null ? MediaItem.DEFAULT_MEDIA_ID : str;
    }

    public int hashCode() {
        String str = this.aliasRaw;
        int iD = dt0.d(this.cantidadSuscripcionesPlanes, dt0.d(this.cantidadSuscripciones, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
        String str2 = this.descripcionRaw;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fechaCreacionRaw;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.fechaPublicadoRaw;
        int iD2 = dt0.d(this.id, (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.nombreRaw;
        int iHashCode3 = (iD2 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list = this.palabraClaveRaw;
        int iHashCode4 = (Double.hashCode(this.score) + ri6.a(dt0.d(this.prioridad, (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31, 31), 31, this.publicado)) * 31;
        String str6 = this.slugUrlRaw;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.tipoRaw;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.urlAvatarRaw;
        int iHashCode7 = (iHashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.urlImagenRaw;
        int iHashCode8 = (iHashCode7 + (str9 == null ? 0 : str9.hashCode())) * 31;
        List<String> list2 = this.bannersRaw;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<CanalPlan> list3 = this.planes;
        return iHashCode9 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        String str = this.aliasRaw;
        int i = this.cantidadSuscripciones;
        int i2 = this.cantidadSuscripcionesPlanes;
        String str2 = this.descripcionRaw;
        String str3 = this.fechaCreacionRaw;
        String str4 = this.fechaPublicadoRaw;
        int i3 = this.id;
        String str5 = this.nombreRaw;
        List<String> list = this.palabraClaveRaw;
        int i4 = this.prioridad;
        boolean z = this.publicado;
        double d = this.score;
        String str6 = this.slugUrlRaw;
        String str7 = this.tipoRaw;
        String str8 = this.urlAvatarRaw;
        String str9 = this.urlImagenRaw;
        List<String> list2 = this.bannersRaw;
        List<CanalPlan> list3 = this.planes;
        StringBuilder sb = new StringBuilder("Canal(aliasRaw=");
        sb.append(str);
        sb.append(", cantidadSuscripciones=");
        sb.append(i);
        sb.append(", cantidadSuscripcionesPlanes=");
        sn3.v(i2, ", descripcionRaw=", str2, ", fechaCreacionRaw=", sb);
        dt0.x(sb, str3, ", fechaPublicadoRaw=", str4, ", id=");
        sn3.v(i3, ", nombreRaw=", str5, ", palabraClaveRaw=", sb);
        sb.append(list);
        sb.append(", prioridad=");
        sb.append(i4);
        sb.append(", publicado=");
        sb.append(z);
        sb.append(", score=");
        sb.append(d);
        dt0.x(sb, ", slugUrlRaw=", str6, ", tipoRaw=", str7);
        dt0.x(sb, ", urlAvatarRaw=", str8, ", urlImagenRaw=", str9);
        sb.append(", bannersRaw=");
        sb.append(list2);
        sb.append(", planes=");
        sb.append(list3);
        sb.append(")");
        return sb.toString();
    }

    public Canal(String str, int i, int i2, String str2, String str3, String str4, int i3, String str5, List<String> list, int i4, boolean z, double d, String str6, String str7, String str8, String str9, List<String> list2, List<CanalPlan> list3) {
        this.aliasRaw = str;
        this.cantidadSuscripciones = i;
        this.cantidadSuscripcionesPlanes = i2;
        this.descripcionRaw = str2;
        this.fechaCreacionRaw = str3;
        this.fechaPublicadoRaw = str4;
        this.id = i3;
        this.nombreRaw = str5;
        this.palabraClaveRaw = list;
        this.prioridad = i4;
        this.publicado = z;
        this.score = d;
        this.slugUrlRaw = str6;
        this.tipoRaw = str7;
        this.urlAvatarRaw = str8;
        this.urlImagenRaw = str9;
        this.bannersRaw = list2;
        this.planes = list3;
    }
}
