package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.i61;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.ri6;
import defpackage.sn3;
import defpackage.yp1;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bA\b\u0087\b\u0018\u00002\u00020\u0001Bë\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0017\u0012\u0006\u0010\u001d\u001a\u00020\u0005\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020\u001a\u0012\u0006\u0010!\u001a\u00020\"\u0012\u0010\b\u0002\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0017¢\u0006\u0004\b%\u0010&J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0005HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010J\u001a\u00020\bHÆ\u0003J\t\u0010K\u001a\u00020\u0005HÆ\u0003J\t\u0010L\u001a\u00020\u0005HÆ\u0003J\t\u0010M\u001a\u00020\u0005HÆ\u0003J\t\u0010N\u001a\u00020\u0005HÆ\u0003J\t\u0010O\u001a\u00020\u0005HÆ\u0003J\t\u0010P\u001a\u00020\u0005HÆ\u0003J\t\u0010Q\u001a\u00020\u0005HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0005HÆ\u0003J\u0011\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017HÆ\u0003J\t\u0010Y\u001a\u00020\u001aHÆ\u0003J\u000f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0017HÆ\u0003J\t\u0010[\u001a\u00020\u0005HÆ\u0003J\t\u0010\\\u001a\u00020\u001fHÆ\u0003J\t\u0010]\u001a\u00020\u001aHÆ\u0003J\t\u0010^\u001a\u00020\"HÆ\u0003J\u0011\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0017HÆ\u0003J\u009b\u0002\u0010`\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00052\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00172\b\b\u0002\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u001a2\b\b\u0002\u0010!\u001a\u00020\"2\u0010\b\u0002\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0017HÆ\u0001J\u0014\u0010a\u001a\u00020\u001a2\b\u0010b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010c\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010d\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010*R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010*R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010*R\u0016\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010*R\u0016\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010*R\u0016\u0010\u000e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010*R\u0016\u0010\u000f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010*R\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010(R\u0016\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010(R\u0016\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010(R\u0016\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010(R\u0016\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010(R\u0016\u0010\u0015\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010*R\u001e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00178\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0017¢\u0006\b\n\u0000\u001a\u0004\b?\u0010<R\u0011\u0010\u001d\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b@\u0010*R\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0011\u0010 \u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bC\u0010>R\u0011\u0010!\u001a\u00020\"¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u001e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u00178\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010<¨\u0006e"}, d2 = {"Lcu/picta/beta/data/remote/model/Publicacion;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "nombre", MediaItem.DEFAULT_MEDIA_ID, "descripcion", "canal", "Lcu/picta/beta/data/remote/model/CanalPublicacion;", "descarga", "slugUrl", "urlImagen", "fechaPublicado", "duracion", "urlManifiesto", "urlSubtitulo", "cantidadVisitas", "cantidadReproducciones", "cantidadComentarios", "cantidadMeGusta", "cantidadNoMeGusta", "tiempoCreacion", "listaReproduccionCanal", MediaItem.DEFAULT_MEDIA_ID, "Lcu/picta/beta/data/remote/model/ListaReproduccion;", "descargable", MediaItem.DEFAULT_MEDIA_ID, "precios", "Lcu/picta/beta/data/remote/model/Precios;", "tipo", "categoria", "Lcu/picta/beta/data/remote/model/Categoria;", "only_subs", "usuario", "Lcu/picta/beta/data/remote/model/UserPublicacion;", "plans", "Lcu/picta/beta/data/remote/model/PlanVideo;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcu/picta/beta/data/remote/model/CanalPublicacion;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIILjava/lang/String;Ljava/util/List;ZLjava/util/List;Ljava/lang/String;Lcu/picta/beta/data/remote/model/Categoria;ZLcu/picta/beta/data/remote/model/UserPublicacion;Ljava/util/List;)V", "getId", "()I", "getNombre", "()Ljava/lang/String;", "getDescripcion", "getCanal", "()Lcu/picta/beta/data/remote/model/CanalPublicacion;", "getDescarga", "getSlugUrl", "getUrlImagen", "getFechaPublicado", "getDuracion", "getUrlManifiesto", "getUrlSubtitulo", "getCantidadVisitas", "getCantidadReproducciones", "getCantidadComentarios", "getCantidadMeGusta", "getCantidadNoMeGusta", "getTiempoCreacion", "getListaReproduccionCanal", "()Ljava/util/List;", "getDescargable", "()Z", "getPrecios", "getTipo", "getCategoria", "()Lcu/picta/beta/data/remote/model/Categoria;", "getOnly_subs", "getUsuario", "()Lcu/picta/beta/data/remote/model/UserPublicacion;", "getPlans", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Publicacion {
    public static final int $stable = 8;
    private final CanalPublicacion canal;

    @dj5("cantidad_comentarios")
    private final int cantidadComentarios;

    @dj5("cantidad_me_gusta")
    private final int cantidadMeGusta;

    @dj5("cantidad_no_me_gusta")
    private final int cantidadNoMeGusta;

    @dj5("cantidad_reproducciones")
    private final int cantidadReproducciones;

    @dj5("cantidad_visitas")
    private final int cantidadVisitas;
    private final Categoria categoria;
    private final String descarga;
    private final boolean descargable;
    private final String descripcion;

    @dj5("duracion")
    private final String duracion;

    @dj5("fecha_publicado")
    private final String fechaPublicado;
    private final int id;

    @dj5("lista_reproduccion_canal")
    private final List<ListaReproduccion> listaReproduccionCanal;
    private final String nombre;
    private final boolean only_subs;

    @dj5("planes")
    private final List<PlanVideo> plans;
    private final List<Precios> precios;

    @dj5("slug_url")
    private final String slugUrl;

    @dj5("tiempo_creacion")
    private final String tiempoCreacion;
    private final String tipo;

    @dj5("url_imagen")
    private final String urlImagen;

    @dj5("url_manifiesto")
    private final String urlManifiesto;

    @dj5("url_subtitulo")
    private final String urlSubtitulo;
    private final UserPublicacion usuario;

    public Publicacion(int i, String str, String str2, CanalPublicacion canalPublicacion, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i2, int i3, int i4, int i5, int i6, String str10, List<ListaReproduccion> list, boolean z, List<Precios> list2, String str11, Categoria categoria, boolean z2, UserPublicacion userPublicacion, List<PlanVideo> list3) {
        str.getClass();
        canalPublicacion.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        dt0.v(str6, str7, str8, str9, str10);
        list.getClass();
        list2.getClass();
        str11.getClass();
        categoria.getClass();
        userPublicacion.getClass();
        list3.getClass();
        this.id = i;
        this.nombre = str;
        this.descripcion = str2;
        this.canal = canalPublicacion;
        this.descarga = str3;
        this.slugUrl = str4;
        this.urlImagen = str5;
        this.fechaPublicado = str6;
        this.duracion = str7;
        this.urlManifiesto = str8;
        this.urlSubtitulo = str9;
        this.cantidadVisitas = i2;
        this.cantidadReproducciones = i3;
        this.cantidadComentarios = i4;
        this.cantidadMeGusta = i5;
        this.cantidadNoMeGusta = i6;
        this.tiempoCreacion = str10;
        this.listaReproduccionCanal = list;
        this.descargable = z;
        this.precios = list2;
        this.tipo = str11;
        this.categoria = categoria;
        this.only_subs = z2;
        this.usuario = userPublicacion;
        this.plans = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Publicacion copy$default(Publicacion publicacion, int i, String str, String str2, CanalPublicacion canalPublicacion, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i2, int i3, int i4, int i5, int i6, String str10, List list, boolean z, List list2, String str11, Categoria categoria, boolean z2, UserPublicacion userPublicacion, List list3, int i7, Object obj) {
        List list4;
        UserPublicacion userPublicacion2;
        int i8 = (i7 & 1) != 0 ? publicacion.id : i;
        String str12 = (i7 & 2) != 0 ? publicacion.nombre : str;
        String str13 = (i7 & 4) != 0 ? publicacion.descripcion : str2;
        CanalPublicacion canalPublicacion2 = (i7 & 8) != 0 ? publicacion.canal : canalPublicacion;
        String str14 = (i7 & 16) != 0 ? publicacion.descarga : str3;
        String str15 = (i7 & 32) != 0 ? publicacion.slugUrl : str4;
        String str16 = (i7 & 64) != 0 ? publicacion.urlImagen : str5;
        String str17 = (i7 & 128) != 0 ? publicacion.fechaPublicado : str6;
        String str18 = (i7 & 256) != 0 ? publicacion.duracion : str7;
        String str19 = (i7 & 512) != 0 ? publicacion.urlManifiesto : str8;
        String str20 = (i7 & 1024) != 0 ? publicacion.urlSubtitulo : str9;
        int i9 = (i7 & 2048) != 0 ? publicacion.cantidadVisitas : i2;
        int i10 = (i7 & 4096) != 0 ? publicacion.cantidadReproducciones : i3;
        int i11 = (i7 & 8192) != 0 ? publicacion.cantidadComentarios : i4;
        int i12 = i8;
        int i13 = (i7 & 16384) != 0 ? publicacion.cantidadMeGusta : i5;
        int i14 = (i7 & 32768) != 0 ? publicacion.cantidadNoMeGusta : i6;
        String str21 = (i7 & 65536) != 0 ? publicacion.tiempoCreacion : str10;
        List list5 = (i7 & 131072) != 0 ? publicacion.listaReproduccionCanal : list;
        boolean z3 = (i7 & 262144) != 0 ? publicacion.descargable : z;
        List list6 = (i7 & 524288) != 0 ? publicacion.precios : list2;
        String str22 = (i7 & 1048576) != 0 ? publicacion.tipo : str11;
        Categoria categoria2 = (i7 & 2097152) != 0 ? publicacion.categoria : categoria;
        boolean z4 = (i7 & 4194304) != 0 ? publicacion.only_subs : z2;
        UserPublicacion userPublicacion3 = (i7 & 8388608) != 0 ? publicacion.usuario : userPublicacion;
        if ((i7 & 16777216) != 0) {
            userPublicacion2 = userPublicacion3;
            list4 = publicacion.plans;
        } else {
            list4 = list3;
            userPublicacion2 = userPublicacion3;
        }
        return publicacion.copy(i12, str12, str13, canalPublicacion2, str14, str15, str16, str17, str18, str19, str20, i9, i10, i11, i13, i14, str21, list5, z3, list6, str22, categoria2, z4, userPublicacion2, list4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getUrlManifiesto() {
        return this.urlManifiesto;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getUrlSubtitulo() {
        return this.urlSubtitulo;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getCantidadVisitas() {
        return this.cantidadVisitas;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getCantidadReproducciones() {
        return this.cantidadReproducciones;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getCantidadComentarios() {
        return this.cantidadComentarios;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getCantidadMeGusta() {
        return this.cantidadMeGusta;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getCantidadNoMeGusta() {
        return this.cantidadNoMeGusta;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getTiempoCreacion() {
        return this.tiempoCreacion;
    }

    public final List<ListaReproduccion> component18() {
        return this.listaReproduccionCanal;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getDescargable() {
        return this.descargable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    public final List<Precios> component20() {
        return this.precios;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getTipo() {
        return this.tipo;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Categoria getCategoria() {
        return this.categoria;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final boolean getOnly_subs() {
        return this.only_subs;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final UserPublicacion getUsuario() {
        return this.usuario;
    }

    public final List<PlanVideo> component25() {
        return this.plans;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescripcion() {
        return this.descripcion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CanalPublicacion getCanal() {
        return this.canal;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDescarga() {
        return this.descarga;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSlugUrl() {
        return this.slugUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUrlImagen() {
        return this.urlImagen;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFechaPublicado() {
        return this.fechaPublicado;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDuracion() {
        return this.duracion;
    }

    public final Publicacion copy(int id, String nombre, String descripcion, CanalPublicacion canal, String descarga, String slugUrl, String urlImagen, String fechaPublicado, String duracion, String urlManifiesto, String urlSubtitulo, int cantidadVisitas, int cantidadReproducciones, int cantidadComentarios, int cantidadMeGusta, int cantidadNoMeGusta, String tiempoCreacion, List<ListaReproduccion> listaReproduccionCanal, boolean descargable, List<Precios> precios, String tipo, Categoria categoria, boolean only_subs, UserPublicacion usuario, List<PlanVideo> plans) {
        nombre.getClass();
        canal.getClass();
        descarga.getClass();
        slugUrl.getClass();
        urlImagen.getClass();
        dt0.v(fechaPublicado, duracion, urlManifiesto, urlSubtitulo, tiempoCreacion);
        listaReproduccionCanal.getClass();
        precios.getClass();
        tipo.getClass();
        categoria.getClass();
        usuario.getClass();
        plans.getClass();
        return new Publicacion(id, nombre, descripcion, canal, descarga, slugUrl, urlImagen, fechaPublicado, duracion, urlManifiesto, urlSubtitulo, cantidadVisitas, cantidadReproducciones, cantidadComentarios, cantidadMeGusta, cantidadNoMeGusta, tiempoCreacion, listaReproduccionCanal, descargable, precios, tipo, categoria, only_subs, usuario, plans);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Publicacion)) {
            return false;
        }
        Publicacion publicacion = (Publicacion) other;
        return this.id == publicacion.id && qs2.H(this.nombre, publicacion.nombre) && qs2.H(this.descripcion, publicacion.descripcion) && qs2.H(this.canal, publicacion.canal) && qs2.H(this.descarga, publicacion.descarga) && qs2.H(this.slugUrl, publicacion.slugUrl) && qs2.H(this.urlImagen, publicacion.urlImagen) && qs2.H(this.fechaPublicado, publicacion.fechaPublicado) && qs2.H(this.duracion, publicacion.duracion) && qs2.H(this.urlManifiesto, publicacion.urlManifiesto) && qs2.H(this.urlSubtitulo, publicacion.urlSubtitulo) && this.cantidadVisitas == publicacion.cantidadVisitas && this.cantidadReproducciones == publicacion.cantidadReproducciones && this.cantidadComentarios == publicacion.cantidadComentarios && this.cantidadMeGusta == publicacion.cantidadMeGusta && this.cantidadNoMeGusta == publicacion.cantidadNoMeGusta && qs2.H(this.tiempoCreacion, publicacion.tiempoCreacion) && qs2.H(this.listaReproduccionCanal, publicacion.listaReproduccionCanal) && this.descargable == publicacion.descargable && qs2.H(this.precios, publicacion.precios) && qs2.H(this.tipo, publicacion.tipo) && qs2.H(this.categoria, publicacion.categoria) && this.only_subs == publicacion.only_subs && qs2.H(this.usuario, publicacion.usuario) && qs2.H(this.plans, publicacion.plans);
    }

    public final CanalPublicacion getCanal() {
        return this.canal;
    }

    public final int getCantidadComentarios() {
        return this.cantidadComentarios;
    }

    public final int getCantidadMeGusta() {
        return this.cantidadMeGusta;
    }

    public final int getCantidadNoMeGusta() {
        return this.cantidadNoMeGusta;
    }

    public final int getCantidadReproducciones() {
        return this.cantidadReproducciones;
    }

    public final int getCantidadVisitas() {
        return this.cantidadVisitas;
    }

    public final Categoria getCategoria() {
        return this.categoria;
    }

    public final String getDescarga() {
        return this.descarga;
    }

    public final boolean getDescargable() {
        return this.descargable;
    }

    public final String getDescripcion() {
        return this.descripcion;
    }

    public final String getDuracion() {
        return this.duracion;
    }

    public final String getFechaPublicado() {
        return this.fechaPublicado;
    }

    public final int getId() {
        return this.id;
    }

    public final List<ListaReproduccion> getListaReproduccionCanal() {
        return this.listaReproduccionCanal;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final boolean getOnly_subs() {
        return this.only_subs;
    }

    public final List<PlanVideo> getPlans() {
        return this.plans;
    }

    public final List<Precios> getPrecios() {
        return this.precios;
    }

    public final String getSlugUrl() {
        return this.slugUrl;
    }

    public final String getTiempoCreacion() {
        return this.tiempoCreacion;
    }

    public final String getTipo() {
        return this.tipo;
    }

    public final String getUrlImagen() {
        return this.urlImagen;
    }

    public final String getUrlManifiesto() {
        return this.urlManifiesto;
    }

    public final String getUrlSubtitulo() {
        return this.urlSubtitulo;
    }

    public final UserPublicacion getUsuario() {
        return this.usuario;
    }

    public int hashCode() {
        int iK = sn3.k(this.nombre, Integer.hashCode(this.id) * 31, 31);
        String str = this.descripcion;
        return this.plans.hashCode() + ((this.usuario.hashCode() + ri6.a((this.categoria.hashCode() + sn3.k(this.tipo, sn3.i(ri6.a(sn3.i(sn3.k(this.tiempoCreacion, dt0.d(this.cantidadNoMeGusta, dt0.d(this.cantidadMeGusta, dt0.d(this.cantidadComentarios, dt0.d(this.cantidadReproducciones, dt0.d(this.cantidadVisitas, sn3.k(this.urlSubtitulo, sn3.k(this.urlManifiesto, sn3.k(this.duracion, sn3.k(this.fechaPublicado, sn3.k(this.urlImagen, sn3.k(this.slugUrl, sn3.k(this.descarga, (this.canal.hashCode() + ((iK + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31, this.listaReproduccionCanal), 31, this.descargable), 31, this.precios), 31)) * 31, 31, this.only_subs)) * 31);
    }

    public String toString() {
        int i = this.id;
        String str = this.nombre;
        String str2 = this.descripcion;
        CanalPublicacion canalPublicacion = this.canal;
        String str3 = this.descarga;
        String str4 = this.slugUrl;
        String str5 = this.urlImagen;
        String str6 = this.fechaPublicado;
        String str7 = this.duracion;
        String str8 = this.urlManifiesto;
        String str9 = this.urlSubtitulo;
        int i2 = this.cantidadVisitas;
        int i3 = this.cantidadReproducciones;
        int i4 = this.cantidadComentarios;
        int i5 = this.cantidadMeGusta;
        int i6 = this.cantidadNoMeGusta;
        String str10 = this.tiempoCreacion;
        List<ListaReproduccion> list = this.listaReproduccionCanal;
        boolean z = this.descargable;
        List<Precios> list2 = this.precios;
        String str11 = this.tipo;
        Categoria categoria = this.categoria;
        boolean z2 = this.only_subs;
        UserPublicacion userPublicacion = this.usuario;
        List<PlanVideo> list3 = this.plans;
        StringBuilder sbM = mk3.m("Publicacion(id=", ", nombre=", i, str, ", descripcion=");
        sbM.append(str2);
        sbM.append(", canal=");
        sbM.append(canalPublicacion);
        sbM.append(", descarga=");
        dt0.x(sbM, str3, ", slugUrl=", str4, ", urlImagen=");
        dt0.x(sbM, str5, ", fechaPublicado=", str6, ", duracion=");
        dt0.x(sbM, str7, ", urlManifiesto=", str8, ", urlSubtitulo=");
        dt0.t(i2, str9, ", cantidadVisitas=", ", cantidadReproducciones=", sbM);
        dt0.w(sbM, i3, ", cantidadComentarios=", i4, ", cantidadMeGusta=");
        dt0.w(sbM, i5, ", cantidadNoMeGusta=", i6, ", tiempoCreacion=");
        sbM.append(str10);
        sbM.append(", listaReproduccionCanal=");
        sbM.append(list);
        sbM.append(", descargable=");
        sbM.append(z);
        sbM.append(", precios=");
        sbM.append(list2);
        sbM.append(", tipo=");
        sbM.append(str11);
        sbM.append(", categoria=");
        sbM.append(categoria);
        sbM.append(", only_subs=");
        sbM.append(z2);
        sbM.append(", usuario=");
        sbM.append(userPublicacion);
        sbM.append(", plans=");
        sbM.append(list3);
        sbM.append(")");
        return sbM.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Publicacion(int i, String str, String str2, CanalPublicacion canalPublicacion, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i2, int i3, int i4, int i5, int i6, String str10, List list, boolean z, List list2, String str11, Categoria categoria, boolean z2, UserPublicacion userPublicacion, List list3, int i7, i61 i61Var) {
        int i8 = i7 & 131072;
        yp1 yp1Var = yp1.k;
        this(i, str, str2, canalPublicacion, str3, str4, str5, str6, str7, str8, str9, i2, i3, i4, i5, i6, str10, i8 != 0 ? yp1Var : list, z, list2, str11, categoria, z2, userPublicacion, (i7 & 16777216) != 0 ? yp1Var : list3);
    }
}
