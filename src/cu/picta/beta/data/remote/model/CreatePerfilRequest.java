package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.i61;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011J:\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcu/picta/beta/data/remote/model/CreatePerfilRequest;", MediaItem.DEFAULT_MEDIA_ID, "nombre", MediaItem.DEFAULT_MEDIA_ID, "tipo", "preferencias", "Lcu/picta/beta/data/remote/model/PerfilPreferenciasDto;", "activo", MediaItem.DEFAULT_MEDIA_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcu/picta/beta/data/remote/model/PerfilPreferenciasDto;Ljava/lang/Boolean;)V", "getNombre", "()Ljava/lang/String;", "getTipo", "getPreferencias", "()Lcu/picta/beta/data/remote/model/PerfilPreferenciasDto;", "getActivo", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcu/picta/beta/data/remote/model/PerfilPreferenciasDto;Ljava/lang/Boolean;)Lcu/picta/beta/data/remote/model/CreatePerfilRequest;", "equals", "other", "hashCode", MediaItem.DEFAULT_MEDIA_ID, "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CreatePerfilRequest {
    public static final int $stable = 8;
    private final Boolean activo;
    private final String nombre;
    private final PerfilPreferenciasDto preferencias;
    private final String tipo;

    public /* synthetic */ CreatePerfilRequest(String str, String str2, PerfilPreferenciasDto perfilPreferenciasDto, Boolean bool, int i, i61 i61Var) {
        if ((i & 4) != 0) {
            perfilPreferenciasDto = new PerfilPreferenciasDto(null, null, null, null, null, 31, null);
        }
        this(str, str2, perfilPreferenciasDto, (i & 8) != 0 ? Boolean.FALSE : bool);
    }

    public static /* synthetic */ CreatePerfilRequest copy$default(CreatePerfilRequest createPerfilRequest, String str, String str2, PerfilPreferenciasDto perfilPreferenciasDto, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createPerfilRequest.nombre;
        }
        if ((i & 2) != 0) {
            str2 = createPerfilRequest.tipo;
        }
        if ((i & 4) != 0) {
            perfilPreferenciasDto = createPerfilRequest.preferencias;
        }
        if ((i & 8) != 0) {
            bool = createPerfilRequest.activo;
        }
        return createPerfilRequest.copy(str, str2, perfilPreferenciasDto, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTipo() {
        return this.tipo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PerfilPreferenciasDto getPreferencias() {
        return this.preferencias;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getActivo() {
        return this.activo;
    }

    public final CreatePerfilRequest copy(String nombre, String tipo, PerfilPreferenciasDto preferencias, Boolean activo) {
        nombre.getClass();
        tipo.getClass();
        return new CreatePerfilRequest(nombre, tipo, preferencias, activo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreatePerfilRequest)) {
            return false;
        }
        CreatePerfilRequest createPerfilRequest = (CreatePerfilRequest) other;
        return qs2.H(this.nombre, createPerfilRequest.nombre) && qs2.H(this.tipo, createPerfilRequest.tipo) && qs2.H(this.preferencias, createPerfilRequest.preferencias) && qs2.H(this.activo, createPerfilRequest.activo);
    }

    public final Boolean getActivo() {
        return this.activo;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final PerfilPreferenciasDto getPreferencias() {
        return this.preferencias;
    }

    public final String getTipo() {
        return this.tipo;
    }

    public int hashCode() {
        int iK = sn3.k(this.tipo, this.nombre.hashCode() * 31, 31);
        PerfilPreferenciasDto perfilPreferenciasDto = this.preferencias;
        int iHashCode = (iK + (perfilPreferenciasDto == null ? 0 : perfilPreferenciasDto.hashCode())) * 31;
        Boolean bool = this.activo;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        String str = this.nombre;
        String str2 = this.tipo;
        PerfilPreferenciasDto perfilPreferenciasDto = this.preferencias;
        Boolean bool = this.activo;
        StringBuilder sbO = mk3.o("CreatePerfilRequest(nombre=", str, ", tipo=", str2, ", preferencias=");
        sbO.append(perfilPreferenciasDto);
        sbO.append(", activo=");
        sbO.append(bool);
        sbO.append(")");
        return sbO.toString();
    }

    public CreatePerfilRequest(String str, String str2, PerfilPreferenciasDto perfilPreferenciasDto, Boolean bool) {
        str.getClass();
        str2.getClass();
        this.nombre = str;
        this.tipo = str2;
        this.preferencias = perfilPreferenciasDto;
        this.activo = bool;
    }
}
