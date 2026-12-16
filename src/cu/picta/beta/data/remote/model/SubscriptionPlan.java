package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.qs2;
import defpackage.ri6;
import defpackage.sn3;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b,\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\nHÆ\u0003J\t\u0010,\u001a\u00020\nHÆ\u0003J\t\u0010-\u001a\u00020\u0006HÆ\u0003J\t\u0010.\u001a\u00020\nHÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\nHÆ\u0003J\u008d\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\nHÆ\u0001J\u0014\u00102\u001a\u00020\u00032\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00104\u001a\u00020\u0006HÖ\u0081\u0004J\n\u00105\u001a\u00020\nHÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0016\u0010\r\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0016\u0010\u000e\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0016\u0010\u000f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0016\u0010\u0010\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0016\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0016\u0010\u0012\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001b¨\u00066"}, d2 = {"Lcu/picta/beta/data/remote/model/SubscriptionPlan;", MediaItem.DEFAULT_MEDIA_ID, "activo", MediaItem.DEFAULT_MEDIA_ID, "beneficios", MediaItem.DEFAULT_MEDIA_ID, MediaItem.DEFAULT_MEDIA_ID, "beneficiosInfo", "Lcu/picta/beta/data/remote/model/BeneficiosInfo;", "descripcion", MediaItem.DEFAULT_MEDIA_ID, "duracion", "estado", "fechaActualizacion", "fechaCreacion", "id", "nombre", "pago", "precio", "<init>", "(ZLjava/util/List;Ljava/util/List;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;)V", "getActivo", "()Z", "getBeneficios", "()Ljava/util/List;", "getBeneficiosInfo", "getDescripcion", "()Ljava/lang/String;", "getDuracion", "()I", "getEstado", "getFechaActualizacion", "getFechaCreacion", "getId", "getNombre", "getPago", "getPrecio", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubscriptionPlan {
    public static final int $stable = 8;

    @dj5("activo")
    private final boolean activo;

    @dj5("beneficios")
    private final List<Integer> beneficios;

    @dj5("beneficios_info")
    private final List<BeneficiosInfo> beneficiosInfo;

    @dj5("descripcion")
    private final String descripcion;

    @dj5("duracion")
    private final int duracion;

    @dj5("estado")
    private final boolean estado;

    @dj5("fecha_actualizacion")
    private final String fechaActualizacion;

    @dj5("fecha_creacion")
    private final String fechaCreacion;

    @dj5("id")
    private final int id;

    @dj5("nombre")
    private final String nombre;

    @dj5("pago")
    private final boolean pago;

    @dj5("precio")
    private final String precio;

    public SubscriptionPlan(boolean z, List<Integer> list, List<BeneficiosInfo> list2, String str, int i, boolean z2, String str2, String str3, int i2, String str4, boolean z3, String str5) {
        list.getClass();
        list2.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.activo = z;
        this.beneficios = list;
        this.beneficiosInfo = list2;
        this.descripcion = str;
        this.duracion = i;
        this.estado = z2;
        this.fechaActualizacion = str2;
        this.fechaCreacion = str3;
        this.id = i2;
        this.nombre = str4;
        this.pago = z3;
        this.precio = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubscriptionPlan copy$default(SubscriptionPlan subscriptionPlan, boolean z, List list, List list2, String str, int i, boolean z2, String str2, String str3, int i2, String str4, boolean z3, String str5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = subscriptionPlan.activo;
        }
        if ((i3 & 2) != 0) {
            list = subscriptionPlan.beneficios;
        }
        if ((i3 & 4) != 0) {
            list2 = subscriptionPlan.beneficiosInfo;
        }
        if ((i3 & 8) != 0) {
            str = subscriptionPlan.descripcion;
        }
        if ((i3 & 16) != 0) {
            i = subscriptionPlan.duracion;
        }
        if ((i3 & 32) != 0) {
            z2 = subscriptionPlan.estado;
        }
        if ((i3 & 64) != 0) {
            str2 = subscriptionPlan.fechaActualizacion;
        }
        if ((i3 & 128) != 0) {
            str3 = subscriptionPlan.fechaCreacion;
        }
        if ((i3 & 256) != 0) {
            i2 = subscriptionPlan.id;
        }
        if ((i3 & 512) != 0) {
            str4 = subscriptionPlan.nombre;
        }
        if ((i3 & 1024) != 0) {
            z3 = subscriptionPlan.pago;
        }
        if ((i3 & 2048) != 0) {
            str5 = subscriptionPlan.precio;
        }
        boolean z4 = z3;
        String str6 = str5;
        int i4 = i2;
        String str7 = str4;
        String str8 = str2;
        String str9 = str3;
        int i5 = i;
        boolean z5 = z2;
        return subscriptionPlan.copy(z, list, list2, str, i5, z5, str8, str9, i4, str7, z4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getActivo() {
        return this.activo;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getPago() {
        return this.pago;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPrecio() {
        return this.precio;
    }

    public final List<Integer> component2() {
        return this.beneficios;
    }

    public final List<BeneficiosInfo> component3() {
        return this.beneficiosInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescripcion() {
        return this.descripcion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDuracion() {
        return this.duracion;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getEstado() {
        return this.estado;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFechaActualizacion() {
        return this.fechaActualizacion;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFechaCreacion() {
        return this.fechaCreacion;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getId() {
        return this.id;
    }

    public final SubscriptionPlan copy(boolean activo, List<Integer> beneficios, List<BeneficiosInfo> beneficiosInfo, String descripcion, int duracion, boolean estado, String fechaActualizacion, String fechaCreacion, int id, String nombre, boolean pago, String precio) {
        beneficios.getClass();
        beneficiosInfo.getClass();
        descripcion.getClass();
        fechaActualizacion.getClass();
        fechaCreacion.getClass();
        nombre.getClass();
        precio.getClass();
        return new SubscriptionPlan(activo, beneficios, beneficiosInfo, descripcion, duracion, estado, fechaActualizacion, fechaCreacion, id, nombre, pago, precio);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionPlan)) {
            return false;
        }
        SubscriptionPlan subscriptionPlan = (SubscriptionPlan) other;
        return this.activo == subscriptionPlan.activo && qs2.H(this.beneficios, subscriptionPlan.beneficios) && qs2.H(this.beneficiosInfo, subscriptionPlan.beneficiosInfo) && qs2.H(this.descripcion, subscriptionPlan.descripcion) && this.duracion == subscriptionPlan.duracion && this.estado == subscriptionPlan.estado && qs2.H(this.fechaActualizacion, subscriptionPlan.fechaActualizacion) && qs2.H(this.fechaCreacion, subscriptionPlan.fechaCreacion) && this.id == subscriptionPlan.id && qs2.H(this.nombre, subscriptionPlan.nombre) && this.pago == subscriptionPlan.pago && qs2.H(this.precio, subscriptionPlan.precio);
    }

    public final boolean getActivo() {
        return this.activo;
    }

    public final List<Integer> getBeneficios() {
        return this.beneficios;
    }

    public final List<BeneficiosInfo> getBeneficiosInfo() {
        return this.beneficiosInfo;
    }

    public final String getDescripcion() {
        return this.descripcion;
    }

    public final int getDuracion() {
        return this.duracion;
    }

    public final boolean getEstado() {
        return this.estado;
    }

    public final String getFechaActualizacion() {
        return this.fechaActualizacion;
    }

    public final String getFechaCreacion() {
        return this.fechaCreacion;
    }

    public final int getId() {
        return this.id;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final boolean getPago() {
        return this.pago;
    }

    public final String getPrecio() {
        return this.precio;
    }

    public int hashCode() {
        return this.precio.hashCode() + ri6.a(sn3.k(this.nombre, dt0.d(this.id, sn3.k(this.fechaCreacion, sn3.k(this.fechaActualizacion, ri6.a(dt0.d(this.duracion, sn3.k(this.descripcion, sn3.i(sn3.i(Boolean.hashCode(this.activo) * 31, 31, this.beneficios), 31, this.beneficiosInfo), 31), 31), 31, this.estado), 31), 31), 31), 31), 31, this.pago);
    }

    public String toString() {
        boolean z = this.activo;
        List<Integer> list = this.beneficios;
        List<BeneficiosInfo> list2 = this.beneficiosInfo;
        String str = this.descripcion;
        int i = this.duracion;
        boolean z2 = this.estado;
        String str2 = this.fechaActualizacion;
        String str3 = this.fechaCreacion;
        int i2 = this.id;
        String str4 = this.nombre;
        boolean z3 = this.pago;
        String str5 = this.precio;
        StringBuilder sb = new StringBuilder("SubscriptionPlan(activo=");
        sb.append(z);
        sb.append(", beneficios=");
        sb.append(list);
        sb.append(", beneficiosInfo=");
        sb.append(list2);
        sb.append(", descripcion=");
        sb.append(str);
        sb.append(", duracion=");
        sb.append(i);
        sb.append(", estado=");
        sb.append(z2);
        sb.append(", fechaActualizacion=");
        dt0.x(sb, str2, ", fechaCreacion=", str3, ", id=");
        sn3.v(i2, ", nombre=", str4, ", pago=", sb);
        sb.append(z3);
        sb.append(", precio=");
        sb.append(str5);
        sb.append(")");
        return sb.toString();
    }
}
