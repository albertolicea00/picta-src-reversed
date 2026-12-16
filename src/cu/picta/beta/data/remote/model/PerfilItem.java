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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J_\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013¨\u0006)"}, d2 = {"Lcu/picta/beta/data/remote/model/PerfilItem;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "nombre", MediaItem.DEFAULT_MEDIA_ID, "tipo", "clasificacion", "activo", MediaItem.DEFAULT_MEDIA_ID, "activeOnDevice", "Lcu/picta/beta/data/remote/model/ActiveOnDevice;", "lastActive", "fechaCreacion", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcu/picta/beta/data/remote/model/ActiveOnDevice;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getNombre", "()Ljava/lang/String;", "getTipo", "getClasificacion", "getActivo", "()Z", "getActiveOnDevice", "()Lcu/picta/beta/data/remote/model/ActiveOnDevice;", "getLastActive", "getFechaCreacion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PerfilItem {
    public static final int $stable = 0;

    @dj5("active_on_device")
    private final ActiveOnDevice activeOnDevice;
    private final boolean activo;
    private final String clasificacion;

    @dj5("fecha_creacion")
    private final String fechaCreacion;
    private final int id;

    @dj5("last_active")
    private final String lastActive;
    private final String nombre;
    private final String tipo;

    public PerfilItem(int i, String str, String str2, String str3, boolean z, ActiveOnDevice activeOnDevice, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.id = i;
        this.nombre = str;
        this.tipo = str2;
        this.clasificacion = str3;
        this.activo = z;
        this.activeOnDevice = activeOnDevice;
        this.lastActive = str4;
        this.fechaCreacion = str5;
    }

    public static /* synthetic */ PerfilItem copy$default(PerfilItem perfilItem, int i, String str, String str2, String str3, boolean z, ActiveOnDevice activeOnDevice, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = perfilItem.id;
        }
        if ((i2 & 2) != 0) {
            str = perfilItem.nombre;
        }
        if ((i2 & 4) != 0) {
            str2 = perfilItem.tipo;
        }
        if ((i2 & 8) != 0) {
            str3 = perfilItem.clasificacion;
        }
        if ((i2 & 16) != 0) {
            z = perfilItem.activo;
        }
        if ((i2 & 32) != 0) {
            activeOnDevice = perfilItem.activeOnDevice;
        }
        if ((i2 & 64) != 0) {
            str4 = perfilItem.lastActive;
        }
        if ((i2 & 128) != 0) {
            str5 = perfilItem.fechaCreacion;
        }
        String str6 = str4;
        String str7 = str5;
        boolean z2 = z;
        ActiveOnDevice activeOnDevice2 = activeOnDevice;
        return perfilItem.copy(i, str, str2, str3, z2, activeOnDevice2, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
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
    public final ActiveOnDevice getActiveOnDevice() {
        return this.activeOnDevice;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLastActive() {
        return this.lastActive;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFechaCreacion() {
        return this.fechaCreacion;
    }

    public final PerfilItem copy(int id, String nombre, String tipo, String clasificacion, boolean activo, ActiveOnDevice activeOnDevice, String lastActive, String fechaCreacion) {
        nombre.getClass();
        tipo.getClass();
        clasificacion.getClass();
        return new PerfilItem(id, nombre, tipo, clasificacion, activo, activeOnDevice, lastActive, fechaCreacion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerfilItem)) {
            return false;
        }
        PerfilItem perfilItem = (PerfilItem) other;
        return this.id == perfilItem.id && qs2.H(this.nombre, perfilItem.nombre) && qs2.H(this.tipo, perfilItem.tipo) && qs2.H(this.clasificacion, perfilItem.clasificacion) && this.activo == perfilItem.activo && qs2.H(this.activeOnDevice, perfilItem.activeOnDevice) && qs2.H(this.lastActive, perfilItem.lastActive) && qs2.H(this.fechaCreacion, perfilItem.fechaCreacion);
    }

    public final ActiveOnDevice getActiveOnDevice() {
        return this.activeOnDevice;
    }

    public final boolean getActivo() {
        return this.activo;
    }

    public final String getClasificacion() {
        return this.clasificacion;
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

    public final String getTipo() {
        return this.tipo;
    }

    public int hashCode() {
        int iA = ri6.a(sn3.k(this.clasificacion, sn3.k(this.tipo, sn3.k(this.nombre, Integer.hashCode(this.id) * 31, 31), 31), 31), 31, this.activo);
        ActiveOnDevice activeOnDevice = this.activeOnDevice;
        int iHashCode = (iA + (activeOnDevice == null ? 0 : activeOnDevice.hashCode())) * 31;
        String str = this.lastActive;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.fechaCreacion;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        int i = this.id;
        String str = this.nombre;
        String str2 = this.tipo;
        String str3 = this.clasificacion;
        boolean z = this.activo;
        ActiveOnDevice activeOnDevice = this.activeOnDevice;
        String str4 = this.lastActive;
        String str5 = this.fechaCreacion;
        StringBuilder sbM = mk3.m("PerfilItem(id=", ", nombre=", i, str, ", tipo=");
        dt0.x(sbM, str2, ", clasificacion=", str3, ", activo=");
        sbM.append(z);
        sbM.append(", activeOnDevice=");
        sbM.append(activeOnDevice);
        sbM.append(", lastActive=");
        sbM.append(str4);
        sbM.append(", fechaCreacion=");
        sbM.append(str5);
        sbM.append(")");
        return sbM.toString();
    }

    public /* synthetic */ PerfilItem(int i, String str, String str2, String str3, boolean z, ActiveOnDevice activeOnDevice, String str4, String str5, int i2, i61 i61Var) {
        this(i, str, str2, str3, z, (i2 & 32) != 0 ? null : activeOnDevice, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? null : str5);
    }
}
