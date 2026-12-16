package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dt0;
import defpackage.mk3;
import defpackage.qs2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lcu/picta/beta/data/remote/model/Pelicula;", MediaItem.DEFAULT_MEDIA_ID, "pais", MediaItem.DEFAULT_MEDIA_ID, "ano", MediaItem.DEFAULT_MEDIA_ID, "imagen_secundaria", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPais", "()Ljava/lang/String;", "getAno", "()I", "getImagen_secundaria", "component1", "component2", "component3", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Pelicula {
    public static final int $stable = 0;
    private final int ano;
    private final String imagen_secundaria;
    private final String pais;

    public Pelicula(String str, int i, String str2) {
        str.getClass();
        str2.getClass();
        this.pais = str;
        this.ano = i;
        this.imagen_secundaria = str2;
    }

    public static /* synthetic */ Pelicula copy$default(Pelicula pelicula, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pelicula.pais;
        }
        if ((i2 & 2) != 0) {
            i = pelicula.ano;
        }
        if ((i2 & 4) != 0) {
            str2 = pelicula.imagen_secundaria;
        }
        return pelicula.copy(str, i, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPais() {
        return this.pais;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAno() {
        return this.ano;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImagen_secundaria() {
        return this.imagen_secundaria;
    }

    public final Pelicula copy(String pais, int ano, String imagen_secundaria) {
        pais.getClass();
        imagen_secundaria.getClass();
        return new Pelicula(pais, ano, imagen_secundaria);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Pelicula)) {
            return false;
        }
        Pelicula pelicula = (Pelicula) other;
        return qs2.H(this.pais, pelicula.pais) && this.ano == pelicula.ano && qs2.H(this.imagen_secundaria, pelicula.imagen_secundaria);
    }

    public final int getAno() {
        return this.ano;
    }

    public final String getImagen_secundaria() {
        return this.imagen_secundaria;
    }

    public final String getPais() {
        return this.pais;
    }

    public int hashCode() {
        return this.imagen_secundaria.hashCode() + dt0.d(this.ano, this.pais.hashCode() * 31, 31);
    }

    public String toString() {
        String str = this.pais;
        int i = this.ano;
        String str2 = this.imagen_secundaria;
        StringBuilder sb = new StringBuilder("Pelicula(pais=");
        sb.append(str);
        sb.append(", ano=");
        sb.append(i);
        sb.append(", imagen_secundaria=");
        return mk3.l(sb, str2, ")");
    }
}
