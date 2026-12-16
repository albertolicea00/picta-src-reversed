package cu.picta.beta.data.remote.model.pubRecomended;

import androidx.media3.common.MediaItem;
import cu.picta.beta.data.remote.model.Precios;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\ba\b\u0087\b\u0018\u00002\u00020\u0001BÅ\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0012\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0012\u0012\u0006\u0010\u001b\u001a\u00020\u0007\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e\u0012\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001e\u0012\u0006\u0010!\u001a\u00020\u0012\u0012\u0006\u0010\"\u001a\u00020\u0012\u0012\u0006\u0010#\u001a\u00020$\u0012\u0006\u0010%\u001a\u00020\u0003\u0012\u0006\u0010&\u001a\u00020\u0003\u0012\u0006\u0010'\u001a\u00020\u0003\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010)\u001a\u00020\u0003\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010,\u001a\u00020\u0003\u0012\u0006\u0010-\u001a\u00020\u0003¢\u0006\u0004\b.\u0010/J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u0003HÆ\u0003J\t\u0010^\u001a\u00020\u0007HÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\t\u0010`\u001a\u00020\u0007HÆ\u0003J\t\u0010a\u001a\u00020\u0007HÆ\u0003J\t\u0010b\u001a\u00020\u0007HÆ\u0003J\t\u0010c\u001a\u00020\u0007HÆ\u0003J\t\u0010d\u001a\u00020\u0007HÆ\u0003J\t\u0010e\u001a\u00020\u0007HÆ\u0003J\t\u0010f\u001a\u00020\u0010HÆ\u0003J\t\u0010g\u001a\u00020\u0012HÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0012HÆ\u0003J\t\u0010j\u001a\u00020\u0003HÆ\u0003J\t\u0010k\u001a\u00020\u0003HÆ\u0003J\t\u0010l\u001a\u00020\u0012HÆ\u0003J\t\u0010m\u001a\u00020\u0003HÆ\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003J\t\u0010o\u001a\u00020\u0012HÆ\u0003J\t\u0010p\u001a\u00020\u0007HÆ\u0003J\t\u0010q\u001a\u00020\u0003HÆ\u0003J\u000f\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00030\u001eHÆ\u0003J\u0011\u0010s\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001eHÆ\u0003J\t\u0010t\u001a\u00020\u0012HÆ\u0003J\t\u0010u\u001a\u00020\u0012HÆ\u0003J\t\u0010v\u001a\u00020$HÆ\u0003J\t\u0010w\u001a\u00020\u0003HÆ\u0003J\t\u0010x\u001a\u00020\u0003HÆ\u0003J\t\u0010y\u001a\u00020\u0003HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010{\u001a\u00020\u0003HÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010~\u001a\u00020\u0003HÆ\u0003J\t\u0010\u007f\u001a\u00020\u0003HÆ\u0003J\u0090\u0003\u0010\u0080\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00122\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00122\b\b\u0002\u0010\u001b\u001a\u00020\u00072\b\b\u0002\u0010\u001c\u001a\u00020\u00032\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001e2\b\b\u0002\u0010!\u001a\u00020\u00122\b\b\u0002\u0010\"\u001a\u00020\u00122\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\u00032\b\b\u0002\u0010'\u001a\u00020\u00032\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010)\u001a\u00020\u00032\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010,\u001a\u00020\u00032\b\b\u0002\u0010-\u001a\u00020\u0003HÆ\u0001J\u0016\u0010\u0081\u0001\u001a\u00020\u00122\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\u000b\u0010\u0083\u0001\u001a\u00020\u0007HÖ\u0081\u0004J\u000b\u0010\u0084\u0001\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00101R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00101R\u0016\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00105R\u0016\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00105R\u0016\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u00105R\u0016\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u00105R\u0016\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u00105R\u0016\u0010\u000e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u00105R\u0016\u0010\u000f\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0016\u0010\u0011\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0016\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u00101R\u0016\u0010\u0014\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010@R\u0016\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u00101R\u0016\u0010\u0016\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u00101R\u0016\u0010\u0017\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010@R\u0016\u0010\u0018\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u00101R\u0016\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u00101R\u0016\u0010\u001a\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010@R\u0016\u0010\u001b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u00105R\u0016\u0010\u001c\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u00101R\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010LR\u0016\u0010!\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u0010@R\u0016\u0010\"\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010@R\u0016\u0010#\u001a\u00020$8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0016\u0010%\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u00101R\u0016\u0010&\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u00101R\u0016\u0010'\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bT\u00101R\u0018\u0010(\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bU\u00101R\u0016\u0010)\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u00101R\u0018\u0010*\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u00101R\u0018\u0010+\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u00101R\u0016\u0010,\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u00101R\u0016\u0010-\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bZ\u00101¨\u0006\u0085\u0001"}, d2 = {"Lcu/picta/beta/data/remote/model/pubRecomended/PublicacionRecomendadaItem;", MediaItem.DEFAULT_MEDIA_ID, "canal", MediaItem.DEFAULT_MEDIA_ID, "canalAlias", "canalAvatar", "canalId", MediaItem.DEFAULT_MEDIA_ID, "canalSlugUrl", "cantidadComentarios", "cantidadDescargas", "cantidadMeGusta", "cantidadNoMeGusta", "cantidadReproducciones", "cantidadVisitas", "categoria", "Lcu/picta/beta/data/remote/model/pubRecomended/Categoria;", "convertido", MediaItem.DEFAULT_MEDIA_ID, "descarga", "descargable", "descripcion", "duracion", "eliminado", "fechaCreacion", "fechaPublicado", "hd", "id", "nombre", "palabraClave", MediaItem.DEFAULT_MEDIA_ID, "precios", "Lcu/picta/beta/data/remote/model/Precios;", "premium", "publicado", "score", MediaItem.DEFAULT_MEDIA_ID, "slugUrl", "tiempoCreacion", "tipo", "urlDescarga", "urlImagen", "urlManifiesto", "urlSubtitulo", "usuario", "usuarioUsername", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IIIIIILcu/picta/beta/data/remote/model/pubRecomended/Categoria;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZILjava/lang/String;Ljava/util/List;Ljava/util/List;ZZDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCanal", "()Ljava/lang/String;", "getCanalAlias", "getCanalAvatar", "getCanalId", "()I", "getCanalSlugUrl", "getCantidadComentarios", "getCantidadDescargas", "getCantidadMeGusta", "getCantidadNoMeGusta", "getCantidadReproducciones", "getCantidadVisitas", "getCategoria", "()Lcu/picta/beta/data/remote/model/pubRecomended/Categoria;", "getConvertido", "()Z", "getDescarga", "getDescargable", "getDescripcion", "getDuracion", "getEliminado", "getFechaCreacion", "getFechaPublicado", "getHd", "getId", "getNombre", "getPalabraClave", "()Ljava/util/List;", "getPrecios", "getPremium", "getPublicado", "getScore", "()D", "getSlugUrl", "getTiempoCreacion", "getTipo", "getUrlDescarga", "getUrlImagen", "getUrlManifiesto", "getUrlSubtitulo", "getUsuario", "getUsuarioUsername", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PublicacionRecomendadaItem {
    public static final int $stable = 8;

    @dj5("canal")
    private final String canal;

    @dj5("canal_alias")
    private final String canalAlias;

    @dj5("canal_avatar")
    private final String canalAvatar;

    @dj5("canal_id")
    private final int canalId;

    @dj5("canal_slug_url")
    private final String canalSlugUrl;

    @dj5("cantidad_comentarios")
    private final int cantidadComentarios;

    @dj5("cantidad_descargas")
    private final int cantidadDescargas;

    @dj5("cantidad_me_gusta")
    private final int cantidadMeGusta;

    @dj5("cantidad_no_me_gusta")
    private final int cantidadNoMeGusta;

    @dj5("cantidad_reproducciones")
    private final int cantidadReproducciones;

    @dj5("cantidad_visitas")
    private final int cantidadVisitas;

    @dj5("categoria")
    private final Categoria categoria;

    @dj5("convertido")
    private final boolean convertido;

    @dj5("descarga")
    private final String descarga;

    @dj5("descargable")
    private final boolean descargable;

    @dj5("descripcion")
    private final String descripcion;

    @dj5("duracion")
    private final String duracion;

    @dj5("eliminado")
    private final boolean eliminado;

    @dj5("fecha_creacion")
    private final String fechaCreacion;

    @dj5("fecha_publicado")
    private final String fechaPublicado;

    @dj5("hd")
    private final boolean hd;

    @dj5("id")
    private final int id;

    @dj5("nombre")
    private final String nombre;

    @dj5("palabra_clave")
    private final List<String> palabraClave;

    @dj5("precios")
    private final List<Precios> precios;

    @dj5("premium")
    private final boolean premium;

    @dj5("publicado")
    private final boolean publicado;

    @dj5("score")
    private final double score;

    @dj5("slug_url")
    private final String slugUrl;

    @dj5("tiempo_creacion")
    private final String tiempoCreacion;

    @dj5("tipo")
    private final String tipo;

    @dj5("url_descarga")
    private final String urlDescarga;

    @dj5("url_imagen")
    private final String urlImagen;

    @dj5("url_manifiesto")
    private final String urlManifiesto;

    @dj5("url_subtitulo")
    private final String urlSubtitulo;

    @dj5("usuario")
    private final String usuario;

    @dj5("usuario_username")
    private final String usuarioUsername;

    public PublicacionRecomendadaItem(String str, String str2, String str3, int i, String str4, int i2, int i3, int i4, int i5, int i6, int i7, Categoria categoria, boolean z, String str5, boolean z2, String str6, String str7, boolean z3, String str8, String str9, boolean z4, int i8, String str10, List<String> list, List<Precios> list2, boolean z5, boolean z6, double d, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        categoria.getClass();
        dt0.v(str5, str6, str7, str8, str9);
        str10.getClass();
        list.getClass();
        str11.getClass();
        str12.getClass();
        str13.getClass();
        str15.getClass();
        str18.getClass();
        str19.getClass();
        this.canal = str;
        this.canalAlias = str2;
        this.canalAvatar = str3;
        this.canalId = i;
        this.canalSlugUrl = str4;
        this.cantidadComentarios = i2;
        this.cantidadDescargas = i3;
        this.cantidadMeGusta = i4;
        this.cantidadNoMeGusta = i5;
        this.cantidadReproducciones = i6;
        this.cantidadVisitas = i7;
        this.categoria = categoria;
        this.convertido = z;
        this.descarga = str5;
        this.descargable = z2;
        this.descripcion = str6;
        this.duracion = str7;
        this.eliminado = z3;
        this.fechaCreacion = str8;
        this.fechaPublicado = str9;
        this.hd = z4;
        this.id = i8;
        this.nombre = str10;
        this.palabraClave = list;
        this.precios = list2;
        this.premium = z5;
        this.publicado = z6;
        this.score = d;
        this.slugUrl = str11;
        this.tiempoCreacion = str12;
        this.tipo = str13;
        this.urlDescarga = str14;
        this.urlImagen = str15;
        this.urlManifiesto = str16;
        this.urlSubtitulo = str17;
        this.usuario = str18;
        this.usuarioUsername = str19;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PublicacionRecomendadaItem copy$default(PublicacionRecomendadaItem publicacionRecomendadaItem, String str, String str2, String str3, int i, String str4, int i2, int i3, int i4, int i5, int i6, int i7, Categoria categoria, boolean z, String str5, boolean z2, String str6, String str7, boolean z3, String str8, String str9, boolean z4, int i8, String str10, List list, List list2, boolean z5, boolean z6, double d, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, int i9, int i10, Object obj) {
        String str20;
        String str21;
        String str22 = (i9 & 1) != 0 ? publicacionRecomendadaItem.canal : str;
        String str23 = (i9 & 2) != 0 ? publicacionRecomendadaItem.canalAlias : str2;
        String str24 = (i9 & 4) != 0 ? publicacionRecomendadaItem.canalAvatar : str3;
        int i11 = (i9 & 8) != 0 ? publicacionRecomendadaItem.canalId : i;
        String str25 = (i9 & 16) != 0 ? publicacionRecomendadaItem.canalSlugUrl : str4;
        int i12 = (i9 & 32) != 0 ? publicacionRecomendadaItem.cantidadComentarios : i2;
        int i13 = (i9 & 64) != 0 ? publicacionRecomendadaItem.cantidadDescargas : i3;
        int i14 = (i9 & 128) != 0 ? publicacionRecomendadaItem.cantidadMeGusta : i4;
        int i15 = (i9 & 256) != 0 ? publicacionRecomendadaItem.cantidadNoMeGusta : i5;
        int i16 = (i9 & 512) != 0 ? publicacionRecomendadaItem.cantidadReproducciones : i6;
        int i17 = (i9 & 1024) != 0 ? publicacionRecomendadaItem.cantidadVisitas : i7;
        Categoria categoria2 = (i9 & 2048) != 0 ? publicacionRecomendadaItem.categoria : categoria;
        boolean z7 = (i9 & 4096) != 0 ? publicacionRecomendadaItem.convertido : z;
        String str26 = (i9 & 8192) != 0 ? publicacionRecomendadaItem.descarga : str5;
        String str27 = str22;
        boolean z8 = (i9 & 16384) != 0 ? publicacionRecomendadaItem.descargable : z2;
        String str28 = (i9 & 32768) != 0 ? publicacionRecomendadaItem.descripcion : str6;
        String str29 = (i9 & 65536) != 0 ? publicacionRecomendadaItem.duracion : str7;
        boolean z9 = (i9 & 131072) != 0 ? publicacionRecomendadaItem.eliminado : z3;
        String str30 = (i9 & 262144) != 0 ? publicacionRecomendadaItem.fechaCreacion : str8;
        String str31 = (i9 & 524288) != 0 ? publicacionRecomendadaItem.fechaPublicado : str9;
        boolean z10 = (i9 & 1048576) != 0 ? publicacionRecomendadaItem.hd : z4;
        int i18 = (i9 & 2097152) != 0 ? publicacionRecomendadaItem.id : i8;
        String str32 = (i9 & 4194304) != 0 ? publicacionRecomendadaItem.nombre : str10;
        List list3 = (i9 & 8388608) != 0 ? publicacionRecomendadaItem.palabraClave : list;
        List list4 = (i9 & 16777216) != 0 ? publicacionRecomendadaItem.precios : list2;
        boolean z11 = (i9 & 33554432) != 0 ? publicacionRecomendadaItem.premium : z5;
        boolean z12 = (i9 & 67108864) != 0 ? publicacionRecomendadaItem.publicado : z6;
        boolean z13 = z8;
        double d2 = (i9 & 134217728) != 0 ? publicacionRecomendadaItem.score : d;
        String str33 = (i9 & 268435456) != 0 ? publicacionRecomendadaItem.slugUrl : str11;
        String str34 = (i9 & 536870912) != 0 ? publicacionRecomendadaItem.tiempoCreacion : str12;
        String str35 = str33;
        String str36 = (i9 & 1073741824) != 0 ? publicacionRecomendadaItem.tipo : str13;
        String str37 = (i9 & Integer.MIN_VALUE) != 0 ? publicacionRecomendadaItem.urlDescarga : str14;
        String str38 = (i10 & 1) != 0 ? publicacionRecomendadaItem.urlImagen : str15;
        String str39 = (i10 & 2) != 0 ? publicacionRecomendadaItem.urlManifiesto : str16;
        String str40 = (i10 & 4) != 0 ? publicacionRecomendadaItem.urlSubtitulo : str17;
        String str41 = (i10 & 8) != 0 ? publicacionRecomendadaItem.usuario : str18;
        if ((i10 & 16) != 0) {
            str21 = str41;
            str20 = publicacionRecomendadaItem.usuarioUsername;
        } else {
            str20 = str19;
            str21 = str41;
        }
        return publicacionRecomendadaItem.copy(str27, str23, str24, i11, str25, i12, i13, i14, i15, i16, i17, categoria2, z7, str26, z13, str28, str29, z9, str30, str31, z10, i18, str32, list3, list4, z11, z12, d2, str35, str34, str36, str37, str38, str39, str40, str21, str20);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCanal() {
        return this.canal;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getCantidadReproducciones() {
        return this.cantidadReproducciones;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getCantidadVisitas() {
        return this.cantidadVisitas;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Categoria getCategoria() {
        return this.categoria;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getConvertido() {
        return this.convertido;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getDescarga() {
        return this.descarga;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getDescargable() {
        return this.descargable;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getDescripcion() {
        return this.descripcion;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getDuracion() {
        return this.duracion;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getEliminado() {
        return this.eliminado;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getFechaCreacion() {
        return this.fechaCreacion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCanalAlias() {
        return this.canalAlias;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getFechaPublicado() {
        return this.fechaPublicado;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getHd() {
        return this.hd;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    public final List<String> component24() {
        return this.palabraClave;
    }

    public final List<Precios> component25() {
        return this.precios;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final boolean getPremium() {
        return this.premium;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final boolean getPublicado() {
        return this.publicado;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final double getScore() {
        return this.score;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getSlugUrl() {
        return this.slugUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCanalAvatar() {
        return this.canalAvatar;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getTiempoCreacion() {
        return this.tiempoCreacion;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getTipo() {
        return this.tipo;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getUrlDescarga() {
        return this.urlDescarga;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getUrlImagen() {
        return this.urlImagen;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getUrlManifiesto() {
        return this.urlManifiesto;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getUrlSubtitulo() {
        return this.urlSubtitulo;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final String getUsuario() {
        return this.usuario;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final String getUsuarioUsername() {
        return this.usuarioUsername;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCanalId() {
        return this.canalId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCanalSlugUrl() {
        return this.canalSlugUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getCantidadComentarios() {
        return this.cantidadComentarios;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getCantidadDescargas() {
        return this.cantidadDescargas;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getCantidadMeGusta() {
        return this.cantidadMeGusta;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getCantidadNoMeGusta() {
        return this.cantidadNoMeGusta;
    }

    public final PublicacionRecomendadaItem copy(String canal, String canalAlias, String canalAvatar, int canalId, String canalSlugUrl, int cantidadComentarios, int cantidadDescargas, int cantidadMeGusta, int cantidadNoMeGusta, int cantidadReproducciones, int cantidadVisitas, Categoria categoria, boolean convertido, String descarga, boolean descargable, String descripcion, String duracion, boolean eliminado, String fechaCreacion, String fechaPublicado, boolean hd, int id, String nombre, List<String> palabraClave, List<Precios> precios, boolean premium, boolean publicado, double score, String slugUrl, String tiempoCreacion, String tipo, String urlDescarga, String urlImagen, String urlManifiesto, String urlSubtitulo, String usuario, String usuarioUsername) {
        canal.getClass();
        canalAlias.getClass();
        canalAvatar.getClass();
        canalSlugUrl.getClass();
        categoria.getClass();
        dt0.v(descarga, descripcion, duracion, fechaCreacion, fechaPublicado);
        nombre.getClass();
        palabraClave.getClass();
        slugUrl.getClass();
        tiempoCreacion.getClass();
        tipo.getClass();
        urlImagen.getClass();
        usuario.getClass();
        usuarioUsername.getClass();
        return new PublicacionRecomendadaItem(canal, canalAlias, canalAvatar, canalId, canalSlugUrl, cantidadComentarios, cantidadDescargas, cantidadMeGusta, cantidadNoMeGusta, cantidadReproducciones, cantidadVisitas, categoria, convertido, descarga, descargable, descripcion, duracion, eliminado, fechaCreacion, fechaPublicado, hd, id, nombre, palabraClave, precios, premium, publicado, score, slugUrl, tiempoCreacion, tipo, urlDescarga, urlImagen, urlManifiesto, urlSubtitulo, usuario, usuarioUsername);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PublicacionRecomendadaItem)) {
            return false;
        }
        PublicacionRecomendadaItem publicacionRecomendadaItem = (PublicacionRecomendadaItem) other;
        return qs2.H(this.canal, publicacionRecomendadaItem.canal) && qs2.H(this.canalAlias, publicacionRecomendadaItem.canalAlias) && qs2.H(this.canalAvatar, publicacionRecomendadaItem.canalAvatar) && this.canalId == publicacionRecomendadaItem.canalId && qs2.H(this.canalSlugUrl, publicacionRecomendadaItem.canalSlugUrl) && this.cantidadComentarios == publicacionRecomendadaItem.cantidadComentarios && this.cantidadDescargas == publicacionRecomendadaItem.cantidadDescargas && this.cantidadMeGusta == publicacionRecomendadaItem.cantidadMeGusta && this.cantidadNoMeGusta == publicacionRecomendadaItem.cantidadNoMeGusta && this.cantidadReproducciones == publicacionRecomendadaItem.cantidadReproducciones && this.cantidadVisitas == publicacionRecomendadaItem.cantidadVisitas && qs2.H(this.categoria, publicacionRecomendadaItem.categoria) && this.convertido == publicacionRecomendadaItem.convertido && qs2.H(this.descarga, publicacionRecomendadaItem.descarga) && this.descargable == publicacionRecomendadaItem.descargable && qs2.H(this.descripcion, publicacionRecomendadaItem.descripcion) && qs2.H(this.duracion, publicacionRecomendadaItem.duracion) && this.eliminado == publicacionRecomendadaItem.eliminado && qs2.H(this.fechaCreacion, publicacionRecomendadaItem.fechaCreacion) && qs2.H(this.fechaPublicado, publicacionRecomendadaItem.fechaPublicado) && this.hd == publicacionRecomendadaItem.hd && this.id == publicacionRecomendadaItem.id && qs2.H(this.nombre, publicacionRecomendadaItem.nombre) && qs2.H(this.palabraClave, publicacionRecomendadaItem.palabraClave) && qs2.H(this.precios, publicacionRecomendadaItem.precios) && this.premium == publicacionRecomendadaItem.premium && this.publicado == publicacionRecomendadaItem.publicado && Double.compare(this.score, publicacionRecomendadaItem.score) == 0 && qs2.H(this.slugUrl, publicacionRecomendadaItem.slugUrl) && qs2.H(this.tiempoCreacion, publicacionRecomendadaItem.tiempoCreacion) && qs2.H(this.tipo, publicacionRecomendadaItem.tipo) && qs2.H(this.urlDescarga, publicacionRecomendadaItem.urlDescarga) && qs2.H(this.urlImagen, publicacionRecomendadaItem.urlImagen) && qs2.H(this.urlManifiesto, publicacionRecomendadaItem.urlManifiesto) && qs2.H(this.urlSubtitulo, publicacionRecomendadaItem.urlSubtitulo) && qs2.H(this.usuario, publicacionRecomendadaItem.usuario) && qs2.H(this.usuarioUsername, publicacionRecomendadaItem.usuarioUsername);
    }

    public final String getCanal() {
        return this.canal;
    }

    public final String getCanalAlias() {
        return this.canalAlias;
    }

    public final String getCanalAvatar() {
        return this.canalAvatar;
    }

    public final int getCanalId() {
        return this.canalId;
    }

    public final String getCanalSlugUrl() {
        return this.canalSlugUrl;
    }

    public final int getCantidadComentarios() {
        return this.cantidadComentarios;
    }

    public final int getCantidadDescargas() {
        return this.cantidadDescargas;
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

    public final boolean getConvertido() {
        return this.convertido;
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

    public final boolean getEliminado() {
        return this.eliminado;
    }

    public final String getFechaCreacion() {
        return this.fechaCreacion;
    }

    public final String getFechaPublicado() {
        return this.fechaPublicado;
    }

    public final boolean getHd() {
        return this.hd;
    }

    public final int getId() {
        return this.id;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final List<String> getPalabraClave() {
        return this.palabraClave;
    }

    public final List<Precios> getPrecios() {
        return this.precios;
    }

    public final boolean getPremium() {
        return this.premium;
    }

    public final boolean getPublicado() {
        return this.publicado;
    }

    public final double getScore() {
        return this.score;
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

    public final String getUrlDescarga() {
        return this.urlDescarga;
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

    public final String getUsuario() {
        return this.usuario;
    }

    public final String getUsuarioUsername() {
        return this.usuarioUsername;
    }

    public int hashCode() {
        int i = sn3.i(sn3.k(this.nombre, dt0.d(this.id, ri6.a(sn3.k(this.fechaPublicado, sn3.k(this.fechaCreacion, ri6.a(sn3.k(this.duracion, sn3.k(this.descripcion, ri6.a(sn3.k(this.descarga, ri6.a((this.categoria.hashCode() + dt0.d(this.cantidadVisitas, dt0.d(this.cantidadReproducciones, dt0.d(this.cantidadNoMeGusta, dt0.d(this.cantidadMeGusta, dt0.d(this.cantidadDescargas, dt0.d(this.cantidadComentarios, sn3.k(this.canalSlugUrl, dt0.d(this.canalId, sn3.k(this.canalAvatar, sn3.k(this.canalAlias, this.canal.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31, 31, this.convertido), 31), 31, this.descargable), 31), 31), 31, this.eliminado), 31), 31), 31, this.hd), 31), 31), 31, this.palabraClave);
        List<Precios> list = this.precios;
        int iK = sn3.k(this.tipo, sn3.k(this.tiempoCreacion, sn3.k(this.slugUrl, (Double.hashCode(this.score) + ri6.a(ri6.a((i + (list == null ? 0 : list.hashCode())) * 31, 31, this.premium), 31, this.publicado)) * 31, 31), 31), 31);
        String str = this.urlDescarga;
        int iK2 = sn3.k(this.urlImagen, (iK + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.urlManifiesto;
        int iHashCode = (iK2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.urlSubtitulo;
        return this.usuarioUsername.hashCode() + sn3.k(this.usuario, (iHashCode + (str3 != null ? str3.hashCode() : 0)) * 31, 31);
    }

    public String toString() {
        String str = this.canal;
        String str2 = this.canalAlias;
        String str3 = this.canalAvatar;
        int i = this.canalId;
        String str4 = this.canalSlugUrl;
        int i2 = this.cantidadComentarios;
        int i3 = this.cantidadDescargas;
        int i4 = this.cantidadMeGusta;
        int i5 = this.cantidadNoMeGusta;
        int i6 = this.cantidadReproducciones;
        int i7 = this.cantidadVisitas;
        Categoria categoria = this.categoria;
        boolean z = this.convertido;
        String str5 = this.descarga;
        boolean z2 = this.descargable;
        String str6 = this.descripcion;
        String str7 = this.duracion;
        boolean z3 = this.eliminado;
        String str8 = this.fechaCreacion;
        String str9 = this.fechaPublicado;
        boolean z4 = this.hd;
        int i8 = this.id;
        String str10 = this.nombre;
        List<String> list = this.palabraClave;
        List<Precios> list2 = this.precios;
        boolean z5 = this.premium;
        boolean z6 = this.publicado;
        double d = this.score;
        String str11 = this.slugUrl;
        String str12 = this.tiempoCreacion;
        String str13 = this.tipo;
        String str14 = this.urlDescarga;
        String str15 = this.urlImagen;
        String str16 = this.urlManifiesto;
        String str17 = this.urlSubtitulo;
        String str18 = this.usuario;
        String str19 = this.usuarioUsername;
        StringBuilder sbO = mk3.o("PublicacionRecomendadaItem(canal=", str, ", canalAlias=", str2, ", canalAvatar=");
        dt0.t(i, str3, ", canalId=", ", canalSlugUrl=", sbO);
        dt0.t(i2, str4, ", cantidadComentarios=", ", cantidadDescargas=", sbO);
        dt0.w(sbO, i3, ", cantidadMeGusta=", i4, ", cantidadNoMeGusta=");
        dt0.w(sbO, i5, ", cantidadReproducciones=", i6, ", cantidadVisitas=");
        sbO.append(i7);
        sbO.append(", categoria=");
        sbO.append(categoria);
        sbO.append(", convertido=");
        sbO.append(z);
        sbO.append(", descarga=");
        sbO.append(str5);
        sbO.append(", descargable=");
        sbO.append(z2);
        sbO.append(", descripcion=");
        sbO.append(str6);
        sbO.append(", duracion=");
        sbO.append(str7);
        sbO.append(", eliminado=");
        sbO.append(z3);
        sbO.append(", fechaCreacion=");
        dt0.x(sbO, str8, ", fechaPublicado=", str9, ", hd=");
        sbO.append(z4);
        sbO.append(", id=");
        sbO.append(i8);
        sbO.append(", nombre=");
        sbO.append(str10);
        sbO.append(", palabraClave=");
        sbO.append(list);
        sbO.append(", precios=");
        sbO.append(list2);
        sbO.append(", premium=");
        sbO.append(z5);
        sbO.append(", publicado=");
        sbO.append(z6);
        sbO.append(", score=");
        sbO.append(d);
        dt0.x(sbO, ", slugUrl=", str11, ", tiempoCreacion=", str12);
        dt0.x(sbO, ", tipo=", str13, ", urlDescarga=", str14);
        dt0.x(sbO, ", urlImagen=", str15, ", urlManifiesto=", str16);
        dt0.x(sbO, ", urlSubtitulo=", str17, ", usuario=", str18);
        sbO.append(", usuarioUsername=");
        sbO.append(str19);
        sbO.append(")");
        return sbO.toString();
    }

    public /* synthetic */ PublicacionRecomendadaItem(String str, String str2, String str3, int i, String str4, int i2, int i3, int i4, int i5, int i6, int i7, Categoria categoria, boolean z, String str5, boolean z2, String str6, String str7, boolean z3, String str8, String str9, boolean z4, int i8, String str10, List list, List list2, boolean z5, boolean z6, double d, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, int i9, int i10, i61 i61Var) {
        this(str, str2, str3, i, str4, i2, i3, i4, i5, i6, i7, categoria, z, str5, z2, str6, str7, z3, str8, str9, z4, i8, str10, list, (i9 & 16777216) != 0 ? yp1.k : list2, z5, z6, d, str11, str12, str13, str14, str15, str16, str17, str18, str19);
    }
}
