package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.i61;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.ri6;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b2\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\tHÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010/\u001a\u00020\tHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00101\u001a\u00020\tHÆ\u0003J\t\u00102\u001a\u00020\tHÆ\u0003J\t\u00103\u001a\u00020\tHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J¤\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u00106J\u0014\u00107\u001a\u00020\t2\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00109\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010:\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0016\u0010\r\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0016\u0010\u000f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0016\u0010\u0010\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0016\u0010\u0011\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u001cR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018¨\u0006;"}, d2 = {"Lcu/picta/beta/data/remote/model/ActivatePerfilResponse;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "nombre", MediaItem.DEFAULT_MEDIA_ID, "tipo", "clasificacion", "activo", MediaItem.DEFAULT_MEDIA_ID, "activeOnDevice", "lastActive", "usuario", "puedeEliminar", "fechaCreacion", "usuarioActivo", "usuarioDeBaja", "isActive", "detail", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZZLjava/lang/String;)V", "getId", "()I", "getNombre", "()Ljava/lang/String;", "getTipo", "getClasificacion", "getActivo", "()Z", "getActiveOnDevice", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLastActive", "getUsuario", "getPuedeEliminar", "getFechaCreacion", "getUsuarioActivo", "getUsuarioDeBaja", "getDetail", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZZLjava/lang/String;)Lcu/picta/beta/data/remote/model/ActivatePerfilResponse;", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ActivatePerfilResponse {
    public static final int $stable = 0;

    @dj5("active_on_device")
    private final Integer activeOnDevice;
    private final boolean activo;
    private final String clasificacion;
    private final String detail;

    @dj5("fecha_creacion")
    private final String fechaCreacion;
    private final int id;

    @dj5("is_active")
    private final boolean isActive;

    @dj5("last_active")
    private final String lastActive;
    private final String nombre;

    @dj5("puede_eliminar")
    private final boolean puedeEliminar;
    private final String tipo;
    private final String usuario;

    @dj5("usuario_activo")
    private final boolean usuarioActivo;

    @dj5("usuario_de_baja")
    private final boolean usuarioDeBaja;

    public /* synthetic */ ActivatePerfilResponse(int i, String str, String str2, String str3, boolean z, Integer num, String str4, String str5, boolean z2, String str6, boolean z3, boolean z4, boolean z5, String str7, int i2, i61 i61Var) {
        this(i, str, str2, str3, z, (i2 & 32) != 0 ? null : num, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? null : str5, (i2 & 256) != 0 ? true : z2, (i2 & 512) != 0 ? null : str6, (i2 & 1024) != 0 ? true : z3, (i2 & 2048) != 0 ? false : z4, (i2 & 4096) != 0 ? true : z5, (i2 & 8192) != 0 ? null : str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getFechaCreacion() {
        return this.fechaCreacion;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getUsuarioActivo() {
        return this.usuarioActivo;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getUsuarioDeBaja() {
        return this.usuarioDeBaja;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTipo() {
        return this.tipo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getClasificacion() {
        return this.clasificacion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getActivo() {
        return this.activo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getActiveOnDevice() {
        return this.activeOnDevice;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLastActive() {
        return this.lastActive;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUsuario() {
        return this.usuario;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getPuedeEliminar() {
        return this.puedeEliminar;
    }

    public final ActivatePerfilResponse copy(int id, String nombre, String tipo, String clasificacion, boolean activo, Integer activeOnDevice, String lastActive, String usuario, boolean puedeEliminar, String fechaCreacion, boolean usuarioActivo, boolean usuarioDeBaja, boolean isActive, String detail) {
        nombre.getClass();
        tipo.getClass();
        clasificacion.getClass();
        return new ActivatePerfilResponse(id, nombre, tipo, clasificacion, activo, activeOnDevice, lastActive, usuario, puedeEliminar, fechaCreacion, usuarioActivo, usuarioDeBaja, isActive, detail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivatePerfilResponse)) {
            return false;
        }
        ActivatePerfilResponse activatePerfilResponse = (ActivatePerfilResponse) other;
        return this.id == activatePerfilResponse.id && qs2.H(this.nombre, activatePerfilResponse.nombre) && qs2.H(this.tipo, activatePerfilResponse.tipo) && qs2.H(this.clasificacion, activatePerfilResponse.clasificacion) && this.activo == activatePerfilResponse.activo && qs2.H(this.activeOnDevice, activatePerfilResponse.activeOnDevice) && qs2.H(this.lastActive, activatePerfilResponse.lastActive) && qs2.H(this.usuario, activatePerfilResponse.usuario) && this.puedeEliminar == activatePerfilResponse.puedeEliminar && qs2.H(this.fechaCreacion, activatePerfilResponse.fechaCreacion) && this.usuarioActivo == activatePerfilResponse.usuarioActivo && this.usuarioDeBaja == activatePerfilResponse.usuarioDeBaja && this.isActive == activatePerfilResponse.isActive && qs2.H(this.detail, activatePerfilResponse.detail);
    }

    public final Integer getActiveOnDevice() {
        return this.activeOnDevice;
    }

    public final boolean getActivo() {
        return this.activo;
    }

    public final String getClasificacion() {
        return this.clasificacion;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final String getFechaCreacion() {
        return this.fechaCreacion;
    }

    public final int getId() {
        return this.id;
    }

    public final String getLastActive() {
        return this.lastActive;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final boolean getPuedeEliminar() {
        return this.puedeEliminar;
    }

    public final String getTipo() {
        return this.tipo;
    }

    public final String getUsuario() {
        return this.usuario;
    }

    public final boolean getUsuarioActivo() {
        return this.usuarioActivo;
    }

    public final boolean getUsuarioDeBaja() {
        return this.usuarioDeBaja;
    }

    public int hashCode() {
        int iA = ri6.a(sn3.k(this.clasificacion, sn3.k(this.tipo, sn3.k(this.nombre, Integer.hashCode(this.id) * 31, 31), 31), 31), 31, this.activo);
        Integer num = this.activeOnDevice;
        int iHashCode = (iA + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.lastActive;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.usuario;
        int iA2 = ri6.a((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.puedeEliminar);
        String str3 = this.fechaCreacion;
        int iA3 = ri6.a(ri6.a(ri6.a((iA2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.usuarioActivo), 31, this.usuarioDeBaja), 31, this.isActive);
        String str4 = this.detail;
        return iA3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public String toString() {
        int i = this.id;
        String str = this.nombre;
        String str2 = this.tipo;
        String str3 = this.clasificacion;
        boolean z = this.activo;
        Integer num = this.activeOnDevice;
        String str4 = this.lastActive;
        String str5 = this.usuario;
        boolean z2 = this.puedeEliminar;
        String str6 = this.fechaCreacion;
        boolean z3 = this.usuarioActivo;
        boolean z4 = this.usuarioDeBaja;
        boolean z5 = this.isActive;
        String str7 = this.detail;
        StringBuilder sbM = mk3.m("ActivatePerfilResponse(id=", ", nombre=", i, str, ", tipo=");
        dt0.x(sbM, str2, ", clasificacion=", str3, ", activo=");
        sbM.append(z);
        sbM.append(", activeOnDevice=");
        sbM.append(num);
        sbM.append(", lastActive=");
        dt0.x(sbM, str4, ", usuario=", str5, ", puedeEliminar=");
        sbM.append(z2);
        sbM.append(", fechaCreacion=");
        sbM.append(str6);
        sbM.append(", usuarioActivo=");
        sbM.append(z3);
        sbM.append(", usuarioDeBaja=");
        sbM.append(z4);
        sbM.append(", isActive=");
        sbM.append(z5);
        sbM.append(", detail=");
        sbM.append(str7);
        sbM.append(")");
        return sbM.toString();
    }

    public ActivatePerfilResponse(int i, String str, String str2, String str3, boolean z, Integer num, String str4, String str5, boolean z2, String str6, boolean z3, boolean z4, boolean z5, String str7) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.id = i;
        this.nombre = str;
        this.tipo = str2;
        this.clasificacion = str3;
        this.activo = z;
        this.activeOnDevice = num;
        this.lastActive = str4;
        this.usuario = str5;
        this.puedeEliminar = z2;
        this.fechaCreacion = str6;
        this.usuarioActivo = z3;
        this.usuarioDeBaja = z4;
        this.isActive = z5;
        this.detail = str7;
    }
}
