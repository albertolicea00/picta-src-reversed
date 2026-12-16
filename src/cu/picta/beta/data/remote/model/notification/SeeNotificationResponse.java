package cu.picta.beta.data.remote.model.notification;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010 \u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0016\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcu/picta/beta/data/remote/model/notification/SeeNotificationResponse;", MediaItem.DEFAULT_MEDIA_ID, "emisor", MediaItem.DEFAULT_MEDIA_ID, "fechaCreacion", "id", MediaItem.DEFAULT_MEDIA_ID, "identificador", "receptor", "tipo", "vista", MediaItem.DEFAULT_MEDIA_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Z)V", "getEmisor", "()Ljava/lang/String;", "getFechaCreacion", "getId", "()I", "getIdentificador", "getReceptor", "getTipo", "getVista", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SeeNotificationResponse {
    public static final int $stable = 0;

    @dj5("emisor")
    private final String emisor;

    @dj5("fecha_creacion")
    private final String fechaCreacion;

    @dj5("id")
    private final int id;

    @dj5("identificador")
    private final String identificador;

    @dj5("receptor")
    private final int receptor;

    @dj5("tipo")
    private final String tipo;

    @dj5("vista")
    private final boolean vista;

    public SeeNotificationResponse(String str, String str2, int i, String str3, int i2, String str4, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.emisor = str;
        this.fechaCreacion = str2;
        this.id = i;
        this.identificador = str3;
        this.receptor = i2;
        this.tipo = str4;
        this.vista = z;
    }

    public static /* synthetic */ SeeNotificationResponse copy$default(SeeNotificationResponse seeNotificationResponse, String str, String str2, int i, String str3, int i2, String str4, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = seeNotificationResponse.emisor;
        }
        if ((i3 & 2) != 0) {
            str2 = seeNotificationResponse.fechaCreacion;
        }
        if ((i3 & 4) != 0) {
            i = seeNotificationResponse.id;
        }
        if ((i3 & 8) != 0) {
            str3 = seeNotificationResponse.identificador;
        }
        if ((i3 & 16) != 0) {
            i2 = seeNotificationResponse.receptor;
        }
        if ((i3 & 32) != 0) {
            str4 = seeNotificationResponse.tipo;
        }
        if ((i3 & 64) != 0) {
            z = seeNotificationResponse.vista;
        }
        String str5 = str4;
        boolean z2 = z;
        int i4 = i2;
        int i5 = i;
        return seeNotificationResponse.copy(str, str2, i5, str3, i4, str5, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmisor() {
        return this.emisor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFechaCreacion() {
        return this.fechaCreacion;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIdentificador() {
        return this.identificador;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getReceptor() {
        return this.receptor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTipo() {
        return this.tipo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getVista() {
        return this.vista;
    }

    public final SeeNotificationResponse copy(String emisor, String fechaCreacion, int id, String identificador, int receptor, String tipo, boolean vista) {
        emisor.getClass();
        fechaCreacion.getClass();
        identificador.getClass();
        tipo.getClass();
        return new SeeNotificationResponse(emisor, fechaCreacion, id, identificador, receptor, tipo, vista);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeeNotificationResponse)) {
            return false;
        }
        SeeNotificationResponse seeNotificationResponse = (SeeNotificationResponse) other;
        return qs2.H(this.emisor, seeNotificationResponse.emisor) && qs2.H(this.fechaCreacion, seeNotificationResponse.fechaCreacion) && this.id == seeNotificationResponse.id && qs2.H(this.identificador, seeNotificationResponse.identificador) && this.receptor == seeNotificationResponse.receptor && qs2.H(this.tipo, seeNotificationResponse.tipo) && this.vista == seeNotificationResponse.vista;
    }

    public final String getEmisor() {
        return this.emisor;
    }

    public final String getFechaCreacion() {
        return this.fechaCreacion;
    }

    public final int getId() {
        return this.id;
    }

    public final String getIdentificador() {
        return this.identificador;
    }

    public final int getReceptor() {
        return this.receptor;
    }

    public final String getTipo() {
        return this.tipo;
    }

    public final boolean getVista() {
        return this.vista;
    }

    public int hashCode() {
        return Boolean.hashCode(this.vista) + sn3.k(this.tipo, dt0.d(this.receptor, sn3.k(this.identificador, dt0.d(this.id, sn3.k(this.fechaCreacion, this.emisor.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public String toString() {
        String str = this.emisor;
        String str2 = this.fechaCreacion;
        int i = this.id;
        String str3 = this.identificador;
        int i2 = this.receptor;
        String str4 = this.tipo;
        boolean z = this.vista;
        StringBuilder sbO = mk3.o("SeeNotificationResponse(emisor=", str, ", fechaCreacion=", str2, ", id=");
        sn3.v(i, ", identificador=", str3, ", receptor=", sbO);
        sn3.v(i2, ", tipo=", str4, ", vista=", sbO);
        sbO.append(z);
        sbO.append(")");
        return sbO.toString();
    }
}
