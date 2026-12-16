package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.i61;
import defpackage.qs2;
import defpackage.sn3;
import defpackage.yp1;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003JY\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0004HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001d"}, d2 = {"Lcu/picta/beta/data/remote/model/PerfilPreferenciasDto;", MediaItem.DEFAULT_MEDIA_ID, "preferenciaGeneros", MediaItem.DEFAULT_MEDIA_ID, MediaItem.DEFAULT_MEDIA_ID, "preferenciaCanal", "preferenciaInterprete", "preferenciaActor", "preferenciaDirector", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getPreferenciaGeneros", "()Ljava/util/List;", "getPreferenciaCanal", "getPreferenciaInterprete", "getPreferenciaActor", "getPreferenciaDirector", "component1", "component2", "component3", "component4", "component5", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", MediaItem.DEFAULT_MEDIA_ID, "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PerfilPreferenciasDto {
    public static final int $stable = 8;

    @dj5("prefencia_actor")
    private final List<String> preferenciaActor;

    @dj5("prefencia_canal")
    private final List<String> preferenciaCanal;

    @dj5("prefencia_director")
    private final List<String> preferenciaDirector;

    @dj5("preferencia_generos")
    private final List<String> preferenciaGeneros;

    @dj5("prefencia_interprete")
    private final List<String> preferenciaInterprete;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PerfilPreferenciasDto(List list, List list2, List list3, List list4, List list5, int i, i61 i61Var) {
        int i2 = i & 1;
        yp1 yp1Var = yp1.k;
        this(i2 != 0 ? yp1Var : list, (i & 2) != 0 ? yp1Var : list2, (i & 4) != 0 ? yp1Var : list3, (i & 8) != 0 ? yp1Var : list4, (i & 16) != 0 ? yp1Var : list5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PerfilPreferenciasDto copy$default(PerfilPreferenciasDto perfilPreferenciasDto, List list, List list2, List list3, List list4, List list5, int i, Object obj) {
        if ((i & 1) != 0) {
            list = perfilPreferenciasDto.preferenciaGeneros;
        }
        if ((i & 2) != 0) {
            list2 = perfilPreferenciasDto.preferenciaCanal;
        }
        if ((i & 4) != 0) {
            list3 = perfilPreferenciasDto.preferenciaInterprete;
        }
        if ((i & 8) != 0) {
            list4 = perfilPreferenciasDto.preferenciaActor;
        }
        if ((i & 16) != 0) {
            list5 = perfilPreferenciasDto.preferenciaDirector;
        }
        List list6 = list5;
        List list7 = list3;
        return perfilPreferenciasDto.copy(list, list2, list7, list4, list6);
    }

    public final List<String> component1() {
        return this.preferenciaGeneros;
    }

    public final List<String> component2() {
        return this.preferenciaCanal;
    }

    public final List<String> component3() {
        return this.preferenciaInterprete;
    }

    public final List<String> component4() {
        return this.preferenciaActor;
    }

    public final List<String> component5() {
        return this.preferenciaDirector;
    }

    public final PerfilPreferenciasDto copy(List<String> preferenciaGeneros, List<String> preferenciaCanal, List<String> preferenciaInterprete, List<String> preferenciaActor, List<String> preferenciaDirector) {
        preferenciaGeneros.getClass();
        preferenciaCanal.getClass();
        preferenciaInterprete.getClass();
        preferenciaActor.getClass();
        preferenciaDirector.getClass();
        return new PerfilPreferenciasDto(preferenciaGeneros, preferenciaCanal, preferenciaInterprete, preferenciaActor, preferenciaDirector);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerfilPreferenciasDto)) {
            return false;
        }
        PerfilPreferenciasDto perfilPreferenciasDto = (PerfilPreferenciasDto) other;
        return qs2.H(this.preferenciaGeneros, perfilPreferenciasDto.preferenciaGeneros) && qs2.H(this.preferenciaCanal, perfilPreferenciasDto.preferenciaCanal) && qs2.H(this.preferenciaInterprete, perfilPreferenciasDto.preferenciaInterprete) && qs2.H(this.preferenciaActor, perfilPreferenciasDto.preferenciaActor) && qs2.H(this.preferenciaDirector, perfilPreferenciasDto.preferenciaDirector);
    }

    public final List<String> getPreferenciaActor() {
        return this.preferenciaActor;
    }

    public final List<String> getPreferenciaCanal() {
        return this.preferenciaCanal;
    }

    public final List<String> getPreferenciaDirector() {
        return this.preferenciaDirector;
    }

    public final List<String> getPreferenciaGeneros() {
        return this.preferenciaGeneros;
    }

    public final List<String> getPreferenciaInterprete() {
        return this.preferenciaInterprete;
    }

    public int hashCode() {
        return this.preferenciaDirector.hashCode() + sn3.i(sn3.i(sn3.i(this.preferenciaGeneros.hashCode() * 31, 31, this.preferenciaCanal), 31, this.preferenciaInterprete), 31, this.preferenciaActor);
    }

    public String toString() {
        return "PerfilPreferenciasDto(preferenciaGeneros=" + this.preferenciaGeneros + ", preferenciaCanal=" + this.preferenciaCanal + ", preferenciaInterprete=" + this.preferenciaInterprete + ", preferenciaActor=" + this.preferenciaActor + ", preferenciaDirector=" + this.preferenciaDirector + ")";
    }

    public PerfilPreferenciasDto(List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        list5.getClass();
        this.preferenciaGeneros = list;
        this.preferenciaCanal = list2;
        this.preferenciaInterprete = list3;
        this.preferenciaActor = list4;
        this.preferenciaDirector = list5;
    }

    public PerfilPreferenciasDto() {
        this(null, null, null, null, null, 31, null);
    }
}
