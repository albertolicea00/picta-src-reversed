package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dt0;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.ri6;
import defpackage.sn3;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b(\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\fHÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J}\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u0007HÆ\u0001J\u0014\u00103\u001a\u00020\f2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00105\u001a\u00020\tHÖ\u0081\u0004J\n\u00106\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0011\u0010\u0011\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0011\u0010\u0013\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001b¨\u00067"}, d2 = {"Lcu/picta/beta/data/remote/model/ListPublicacion;", MediaItem.DEFAULT_MEDIA_ID, "canal", "Lcu/picta/beta/data/remote/model/CanalListReproduccion;", "categoria", "Lcu/picta/beta/data/remote/model/Tipologia;", "duracion", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "nombre", "only_subs", MediaItem.DEFAULT_MEDIA_ID, "precios", MediaItem.DEFAULT_MEDIA_ID, "Lcu/picta/beta/data/remote/model/Precios;", "slug_url", "url_imagen", "url_manifiesto", "tipo", "<init>", "(Lcu/picta/beta/data/remote/model/CanalListReproduccion;Lcu/picta/beta/data/remote/model/Tipologia;Ljava/lang/String;ILjava/lang/String;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCanal", "()Lcu/picta/beta/data/remote/model/CanalListReproduccion;", "getCategoria", "()Lcu/picta/beta/data/remote/model/Tipologia;", "getDuracion", "()Ljava/lang/String;", "getId", "()I", "getNombre", "getOnly_subs", "()Z", "getPrecios", "()Ljava/util/List;", "getSlug_url", "getUrl_imagen", "getUrl_manifiesto", "getTipo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ListPublicacion {
    public static final int $stable = 8;
    private final CanalListReproduccion canal;
    private final Tipologia categoria;
    private final String duracion;
    private final int id;
    private final String nombre;
    private final boolean only_subs;
    private final List<Precios> precios;
    private final String slug_url;
    private final String tipo;
    private final String url_imagen;
    private final String url_manifiesto;

    public ListPublicacion(CanalListReproduccion canalListReproduccion, Tipologia tipologia, String str, int i, String str2, boolean z, List<Precios> list, String str3, String str4, String str5, String str6) {
        canalListReproduccion.getClass();
        tipologia.getClass();
        str.getClass();
        str2.getClass();
        list.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        this.canal = canalListReproduccion;
        this.categoria = tipologia;
        this.duracion = str;
        this.id = i;
        this.nombre = str2;
        this.only_subs = z;
        this.precios = list;
        this.slug_url = str3;
        this.url_imagen = str4;
        this.url_manifiesto = str5;
        this.tipo = str6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ListPublicacion copy$default(ListPublicacion listPublicacion, CanalListReproduccion canalListReproduccion, Tipologia tipologia, String str, int i, String str2, boolean z, List list, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            canalListReproduccion = listPublicacion.canal;
        }
        if ((i2 & 2) != 0) {
            tipologia = listPublicacion.categoria;
        }
        if ((i2 & 4) != 0) {
            str = listPublicacion.duracion;
        }
        if ((i2 & 8) != 0) {
            i = listPublicacion.id;
        }
        if ((i2 & 16) != 0) {
            str2 = listPublicacion.nombre;
        }
        if ((i2 & 32) != 0) {
            z = listPublicacion.only_subs;
        }
        if ((i2 & 64) != 0) {
            list = listPublicacion.precios;
        }
        if ((i2 & 128) != 0) {
            str3 = listPublicacion.slug_url;
        }
        if ((i2 & 256) != 0) {
            str4 = listPublicacion.url_imagen;
        }
        if ((i2 & 512) != 0) {
            str5 = listPublicacion.url_manifiesto;
        }
        if ((i2 & 1024) != 0) {
            str6 = listPublicacion.tipo;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str3;
        String str10 = str4;
        boolean z2 = z;
        List list2 = list;
        String str11 = str2;
        String str12 = str;
        return listPublicacion.copy(canalListReproduccion, tipologia, str12, i, str11, z2, list2, str9, str10, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CanalListReproduccion getCanal() {
        return this.canal;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getUrl_manifiesto() {
        return this.url_manifiesto;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTipo() {
        return this.tipo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Tipologia getCategoria() {
        return this.categoria;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDuracion() {
        return this.duracion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getOnly_subs() {
        return this.only_subs;
    }

    public final List<Precios> component7() {
        return this.precios;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSlug_url() {
        return this.slug_url;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getUrl_imagen() {
        return this.url_imagen;
    }

    public final ListPublicacion copy(CanalListReproduccion canal, Tipologia categoria, String duracion, int id, String nombre, boolean only_subs, List<Precios> precios, String slug_url, String url_imagen, String url_manifiesto, String tipo) {
        canal.getClass();
        categoria.getClass();
        duracion.getClass();
        nombre.getClass();
        precios.getClass();
        slug_url.getClass();
        url_imagen.getClass();
        url_manifiesto.getClass();
        tipo.getClass();
        return new ListPublicacion(canal, categoria, duracion, id, nombre, only_subs, precios, slug_url, url_imagen, url_manifiesto, tipo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListPublicacion)) {
            return false;
        }
        ListPublicacion listPublicacion = (ListPublicacion) other;
        return qs2.H(this.canal, listPublicacion.canal) && qs2.H(this.categoria, listPublicacion.categoria) && qs2.H(this.duracion, listPublicacion.duracion) && this.id == listPublicacion.id && qs2.H(this.nombre, listPublicacion.nombre) && this.only_subs == listPublicacion.only_subs && qs2.H(this.precios, listPublicacion.precios) && qs2.H(this.slug_url, listPublicacion.slug_url) && qs2.H(this.url_imagen, listPublicacion.url_imagen) && qs2.H(this.url_manifiesto, listPublicacion.url_manifiesto) && qs2.H(this.tipo, listPublicacion.tipo);
    }

    public final CanalListReproduccion getCanal() {
        return this.canal;
    }

    public final Tipologia getCategoria() {
        return this.categoria;
    }

    public final String getDuracion() {
        return this.duracion;
    }

    public final int getId() {
        return this.id;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final boolean getOnly_subs() {
        return this.only_subs;
    }

    public final List<Precios> getPrecios() {
        return this.precios;
    }

    public final String getSlug_url() {
        return this.slug_url;
    }

    public final String getTipo() {
        return this.tipo;
    }

    public final String getUrl_imagen() {
        return this.url_imagen;
    }

    public final String getUrl_manifiesto() {
        return this.url_manifiesto;
    }

    public int hashCode() {
        return this.tipo.hashCode() + sn3.k(this.url_manifiesto, sn3.k(this.url_imagen, sn3.k(this.slug_url, sn3.i(ri6.a(sn3.k(this.nombre, dt0.d(this.id, sn3.k(this.duracion, (this.categoria.hashCode() + (this.canal.hashCode() * 31)) * 31, 31), 31), 31), 31, this.only_subs), 31, this.precios), 31), 31), 31);
    }

    public String toString() {
        CanalListReproduccion canalListReproduccion = this.canal;
        Tipologia tipologia = this.categoria;
        String str = this.duracion;
        int i = this.id;
        String str2 = this.nombre;
        boolean z = this.only_subs;
        List<Precios> list = this.precios;
        String str3 = this.slug_url;
        String str4 = this.url_imagen;
        String str5 = this.url_manifiesto;
        String str6 = this.tipo;
        StringBuilder sb = new StringBuilder("ListPublicacion(canal=");
        sb.append(canalListReproduccion);
        sb.append(", categoria=");
        sb.append(tipologia);
        sb.append(", duracion=");
        dt0.t(i, str, ", id=", ", nombre=", sb);
        sb.append(str2);
        sb.append(", only_subs=");
        sb.append(z);
        sb.append(", precios=");
        sb.append(list);
        sb.append(", slug_url=");
        sb.append(str3);
        sb.append(", url_imagen=");
        dt0.x(sb, str4, ", url_manifiesto=", str5, ", tipo=");
        return mk3.l(sb, str6, ")");
    }
}
