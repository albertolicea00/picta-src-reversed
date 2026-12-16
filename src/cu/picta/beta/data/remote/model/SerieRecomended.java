package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.qs2;
import defpackage.sn3;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003Jf\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001¢\u0006\u0002\u0010&J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006,"}, d2 = {"Lcu/picta/beta/data/remote/model/SerieRecomended;", MediaItem.DEFAULT_MEDIA_ID, "nombre", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "year", "numberOfChapters", "numberOfSeasons", "country", "secondaryImage", "genero", MediaItem.DEFAULT_MEDIA_ID, "Lcu/picta/beta/data/remote/model/Genero;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getNombre", "()Ljava/lang/String;", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getYear", "getNumberOfChapters", "()I", "getNumberOfSeasons", "getCountry", "getSecondaryImage", "getGenero", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcu/picta/beta/data/remote/model/SerieRecomended;", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SerieRecomended {
    public static final int $stable = 8;

    @dj5("pais")
    private final String country;
    private final List<Genero> genero;
    private final Integer id;
    private final String nombre;

    @dj5("cantidad_capitulos")
    private final int numberOfChapters;

    @dj5("cantidad_temporadas")
    private final int numberOfSeasons;

    @dj5("imagen_secundaria")
    private final String secondaryImage;

    @dj5("ano")
    private final String year;

    public SerieRecomended(String str, Integer num, String str2, int i, int i2, String str3, String str4, List<Genero> list) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        list.getClass();
        this.nombre = str;
        this.id = num;
        this.year = str2;
        this.numberOfChapters = i;
        this.numberOfSeasons = i2;
        this.country = str3;
        this.secondaryImage = str4;
        this.genero = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SerieRecomended copy$default(SerieRecomended serieRecomended, String str, Integer num, String str2, int i, int i2, String str3, String str4, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = serieRecomended.nombre;
        }
        if ((i3 & 2) != 0) {
            num = serieRecomended.id;
        }
        if ((i3 & 4) != 0) {
            str2 = serieRecomended.year;
        }
        if ((i3 & 8) != 0) {
            i = serieRecomended.numberOfChapters;
        }
        if ((i3 & 16) != 0) {
            i2 = serieRecomended.numberOfSeasons;
        }
        if ((i3 & 32) != 0) {
            str3 = serieRecomended.country;
        }
        if ((i3 & 64) != 0) {
            str4 = serieRecomended.secondaryImage;
        }
        if ((i3 & 128) != 0) {
            list = serieRecomended.genero;
        }
        String str5 = str4;
        List list2 = list;
        int i4 = i2;
        String str6 = str3;
        return serieRecomended.copy(str, num, str2, i, i4, str6, str5, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getId() {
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

    public final List<Genero> component8() {
        return this.genero;
    }

    public final SerieRecomended copy(String nombre, Integer id, String year, int numberOfChapters, int numberOfSeasons, String country, String secondaryImage, List<Genero> genero) {
        nombre.getClass();
        year.getClass();
        country.getClass();
        secondaryImage.getClass();
        genero.getClass();
        return new SerieRecomended(nombre, id, year, numberOfChapters, numberOfSeasons, country, secondaryImage, genero);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SerieRecomended)) {
            return false;
        }
        SerieRecomended serieRecomended = (SerieRecomended) other;
        return qs2.H(this.nombre, serieRecomended.nombre) && qs2.H(this.id, serieRecomended.id) && qs2.H(this.year, serieRecomended.year) && this.numberOfChapters == serieRecomended.numberOfChapters && this.numberOfSeasons == serieRecomended.numberOfSeasons && qs2.H(this.country, serieRecomended.country) && qs2.H(this.secondaryImage, serieRecomended.secondaryImage) && qs2.H(this.genero, serieRecomended.genero);
    }

    public final String getCountry() {
        return this.country;
    }

    public final List<Genero> getGenero() {
        return this.genero;
    }

    public final Integer getId() {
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

    public final String getSecondaryImage() {
        return this.secondaryImage;
    }

    public final String getYear() {
        return this.year;
    }

    public int hashCode() {
        int iHashCode = this.nombre.hashCode() * 31;
        Integer num = this.id;
        return this.genero.hashCode() + sn3.k(this.secondaryImage, sn3.k(this.country, dt0.d(this.numberOfSeasons, dt0.d(this.numberOfChapters, sn3.k(this.year, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31), 31), 31), 31), 31);
    }

    public String toString() {
        String str = this.nombre;
        Integer num = this.id;
        String str2 = this.year;
        int i = this.numberOfChapters;
        int i2 = this.numberOfSeasons;
        String str3 = this.country;
        String str4 = this.secondaryImage;
        List<Genero> list = this.genero;
        StringBuilder sb = new StringBuilder("SerieRecomended(nombre=");
        sb.append(str);
        sb.append(", id=");
        sb.append(num);
        sb.append(", year=");
        dt0.t(i, str2, ", numberOfChapters=", ", numberOfSeasons=", sb);
        sn3.v(i2, ", country=", str3, ", secondaryImage=", sb);
        sb.append(str4);
        sb.append(", genero=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }
}
