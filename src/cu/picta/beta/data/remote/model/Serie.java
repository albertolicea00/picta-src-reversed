package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.i61;
import defpackage.qs2;
import defpackage.sn3;
import defpackage.yp1;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u0010-\u001a\u00020\u0010HÆ\u0003J\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\rHÆ\u0003J\u0087\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\rHÆ\u0001J\u0014\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00103\u001a\u00020\u0005HÖ\u0081\u0004J\n\u00104\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 ¨\u00065"}, d2 = {"Lcu/picta/beta/data/remote/model/Serie;", MediaItem.DEFAULT_MEDIA_ID, "nombre", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "year", "numberOfChapters", "numberOfSeasons", "country", "secondaryImage", "synopsis", "genero", MediaItem.DEFAULT_MEDIA_ID, "Lcu/picta/beta/data/remote/model/Genero;", "canal", "Lcu/picta/beta/data/remote/model/CanalPublicacion;", "reparto", "Lcu/picta/beta/data/remote/model/RepartoItem;", "<init>", "(Ljava/lang/String;ILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcu/picta/beta/data/remote/model/CanalPublicacion;Ljava/util/List;)V", "getNombre", "()Ljava/lang/String;", "getId", "()I", "getYear", "getNumberOfChapters", "getNumberOfSeasons", "getCountry", "getSecondaryImage", "getSynopsis", "getGenero", "()Ljava/util/List;", "getCanal", "()Lcu/picta/beta/data/remote/model/CanalPublicacion;", "getReparto", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Serie {
    public static final int $stable = 8;
    private final CanalPublicacion canal;

    @dj5("pais")
    private final String country;
    private final List<Genero> genero;

    @dj5("pelser_id")
    private final int id;
    private final String nombre;

    @dj5("cantidad_capitulos")
    private final int numberOfChapters;

    @dj5("cantidad_temporadas")
    private final int numberOfSeasons;
    private final List<RepartoItem> reparto;

    @dj5("imagen_secundaria")
    private final String secondaryImage;

    @dj5("sinopsis")
    private final String synopsis;

    @dj5("ano")
    private final String year;

    public Serie(String str, int i, String str2, int i2, int i3, String str3, String str4, String str5, List<Genero> list, CanalPublicacion canalPublicacion, List<RepartoItem> list2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        list.getClass();
        canalPublicacion.getClass();
        this.nombre = str;
        this.id = i;
        this.year = str2;
        this.numberOfChapters = i2;
        this.numberOfSeasons = i3;
        this.country = str3;
        this.secondaryImage = str4;
        this.synopsis = str5;
        this.genero = list;
        this.canal = canalPublicacion;
        this.reparto = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Serie copy$default(Serie serie, String str, int i, String str2, int i2, int i3, String str3, String str4, String str5, List list, CanalPublicacion canalPublicacion, List list2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = serie.nombre;
        }
        if ((i4 & 2) != 0) {
            i = serie.id;
        }
        if ((i4 & 4) != 0) {
            str2 = serie.year;
        }
        if ((i4 & 8) != 0) {
            i2 = serie.numberOfChapters;
        }
        if ((i4 & 16) != 0) {
            i3 = serie.numberOfSeasons;
        }
        if ((i4 & 32) != 0) {
            str3 = serie.country;
        }
        if ((i4 & 64) != 0) {
            str4 = serie.secondaryImage;
        }
        if ((i4 & 128) != 0) {
            str5 = serie.synopsis;
        }
        if ((i4 & 256) != 0) {
            list = serie.genero;
        }
        if ((i4 & 512) != 0) {
            canalPublicacion = serie.canal;
        }
        if ((i4 & 1024) != 0) {
            list2 = serie.reparto;
        }
        CanalPublicacion canalPublicacion2 = canalPublicacion;
        List list3 = list2;
        String str6 = str5;
        List list4 = list;
        String str7 = str3;
        String str8 = str4;
        int i5 = i3;
        String str9 = str2;
        return serie.copy(str, i, str9, i2, i5, str7, str8, str6, list4, canalPublicacion2, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final CanalPublicacion getCanal() {
        return this.canal;
    }

    public final List<RepartoItem> component11() {
        return this.reparto;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getYear() {
        return this.year;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getNumberOfChapters() {
        return this.numberOfChapters;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getNumberOfSeasons() {
        return this.numberOfSeasons;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSecondaryImage() {
        return this.secondaryImage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSynopsis() {
        return this.synopsis;
    }

    public final List<Genero> component9() {
        return this.genero;
    }

    public final Serie copy(String nombre, int id, String year, int numberOfChapters, int numberOfSeasons, String country, String secondaryImage, String synopsis, List<Genero> genero, CanalPublicacion canal, List<RepartoItem> reparto) {
        nombre.getClass();
        year.getClass();
        country.getClass();
        secondaryImage.getClass();
        genero.getClass();
        canal.getClass();
        return new Serie(nombre, id, year, numberOfChapters, numberOfSeasons, country, secondaryImage, synopsis, genero, canal, reparto);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Serie)) {
            return false;
        }
        Serie serie = (Serie) other;
        return qs2.H(this.nombre, serie.nombre) && this.id == serie.id && qs2.H(this.year, serie.year) && this.numberOfChapters == serie.numberOfChapters && this.numberOfSeasons == serie.numberOfSeasons && qs2.H(this.country, serie.country) && qs2.H(this.secondaryImage, serie.secondaryImage) && qs2.H(this.synopsis, serie.synopsis) && qs2.H(this.genero, serie.genero) && qs2.H(this.canal, serie.canal) && qs2.H(this.reparto, serie.reparto);
    }

    public final CanalPublicacion getCanal() {
        return this.canal;
    }

    public final String getCountry() {
        return this.country;
    }

    public final List<Genero> getGenero() {
        return this.genero;
    }

    public final int getId() {
        return this.id;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final int getNumberOfChapters() {
        return this.numberOfChapters;
    }

    public final int getNumberOfSeasons() {
        return this.numberOfSeasons;
    }

    public final List<RepartoItem> getReparto() {
        return this.reparto;
    }

    public final String getSecondaryImage() {
        return this.secondaryImage;
    }

    public final String getSynopsis() {
        return this.synopsis;
    }

    public final String getYear() {
        return this.year;
    }

    public int hashCode() {
        int iK = sn3.k(this.secondaryImage, sn3.k(this.country, dt0.d(this.numberOfSeasons, dt0.d(this.numberOfChapters, sn3.k(this.year, dt0.d(this.id, this.nombre.hashCode() * 31, 31), 31), 31), 31), 31), 31);
        String str = this.synopsis;
        int iHashCode = (this.canal.hashCode() + sn3.i((iK + (str == null ? 0 : str.hashCode())) * 31, 31, this.genero)) * 31;
        List<RepartoItem> list = this.reparto;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str = this.nombre;
        int i = this.id;
        String str2 = this.year;
        int i2 = this.numberOfChapters;
        int i3 = this.numberOfSeasons;
        String str3 = this.country;
        String str4 = this.secondaryImage;
        String str5 = this.synopsis;
        List<Genero> list = this.genero;
        CanalPublicacion canalPublicacion = this.canal;
        List<RepartoItem> list2 = this.reparto;
        StringBuilder sb = new StringBuilder("Serie(nombre=");
        sb.append(str);
        sb.append(", id=");
        sb.append(i);
        sb.append(", year=");
        dt0.t(i2, str2, ", numberOfChapters=", ", numberOfSeasons=", sb);
        sn3.v(i3, ", country=", str3, ", secondaryImage=", sb);
        dt0.x(sb, str4, ", synopsis=", str5, ", genero=");
        sb.append(list);
        sb.append(", canal=");
        sb.append(canalPublicacion);
        sb.append(", reparto=");
        sb.append(list2);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ Serie(String str, int i, String str2, int i2, int i3, String str3, String str4, String str5, List list, CanalPublicacion canalPublicacion, List list2, int i4, i61 i61Var) {
        this(str, i, str2, i2, i3, str3, str4, str5, list, canalPublicacion, (i4 & 1024) != 0 ? yp1.k : list2);
    }
}
