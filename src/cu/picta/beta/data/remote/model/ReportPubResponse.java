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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0001HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003JU\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014¨\u0006&"}, d2 = {"Lcu/picta/beta/data/remote/model/ReportPubResponse;", MediaItem.DEFAULT_MEDIA_ID, "estado", MediaItem.DEFAULT_MEDIA_ID, "evidencia", "fecha", "id", MediaItem.DEFAULT_MEDIA_ID, "publicacion", "tipoDenuncia", MediaItem.DEFAULT_MEDIA_ID, "usuario", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;IILjava/util/List;I)V", "getEstado", "()Ljava/lang/String;", "getEvidencia", "()Ljava/lang/Object;", "getFecha", "getId", "()I", "getPublicacion", "getTipoDenuncia", "()Ljava/util/List;", "getUsuario", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReportPubResponse {
    public static final int $stable = 8;

    @dj5("estado")
    private final String estado;

    @dj5("evidencia")
    private final Object evidencia;

    @dj5("fecha")
    private final String fecha;

    @dj5("id")
    private final int id;

    @dj5("publicacion")
    private final int publicacion;

    @dj5("tipo_denuncia")
    private final List<Integer> tipoDenuncia;

    @dj5("usuario")
    private final int usuario;

    public ReportPubResponse(String str, Object obj, String str2, int i, int i2, List<Integer> list, int i3) {
        str.getClass();
        obj.getClass();
        str2.getClass();
        list.getClass();
        this.estado = str;
        this.evidencia = obj;
        this.fecha = str2;
        this.id = i;
        this.publicacion = i2;
        this.tipoDenuncia = list;
        this.usuario = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReportPubResponse copy$default(ReportPubResponse reportPubResponse, String str, Object obj, String str2, int i, int i2, List list, int i3, int i4, Object obj2) {
        if ((i4 & 1) != 0) {
            str = reportPubResponse.estado;
        }
        if ((i4 & 2) != 0) {
            obj = reportPubResponse.evidencia;
        }
        if ((i4 & 4) != 0) {
            str2 = reportPubResponse.fecha;
        }
        if ((i4 & 8) != 0) {
            i = reportPubResponse.id;
        }
        if ((i4 & 16) != 0) {
            i2 = reportPubResponse.publicacion;
        }
        if ((i4 & 32) != 0) {
            list = reportPubResponse.tipoDenuncia;
        }
        if ((i4 & 64) != 0) {
            i3 = reportPubResponse.usuario;
        }
        List list2 = list;
        int i5 = i3;
        int i6 = i2;
        String str3 = str2;
        return reportPubResponse.copy(str, obj, str3, i, i6, list2, i5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEstado() {
        return this.estado;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getEvidencia() {
        return this.evidencia;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFecha() {
        return this.fecha;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getPublicacion() {
        return this.publicacion;
    }

    public final List<Integer> component6() {
        return this.tipoDenuncia;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getUsuario() {
        return this.usuario;
    }

    public final ReportPubResponse copy(String estado, Object evidencia, String fecha, int id, int publicacion, List<Integer> tipoDenuncia, int usuario) {
        estado.getClass();
        evidencia.getClass();
        fecha.getClass();
        tipoDenuncia.getClass();
        return new ReportPubResponse(estado, evidencia, fecha, id, publicacion, tipoDenuncia, usuario);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportPubResponse)) {
            return false;
        }
        ReportPubResponse reportPubResponse = (ReportPubResponse) other;
        return qs2.H(this.estado, reportPubResponse.estado) && qs2.H(this.evidencia, reportPubResponse.evidencia) && qs2.H(this.fecha, reportPubResponse.fecha) && this.id == reportPubResponse.id && this.publicacion == reportPubResponse.publicacion && qs2.H(this.tipoDenuncia, reportPubResponse.tipoDenuncia) && this.usuario == reportPubResponse.usuario;
    }

    public final String getEstado() {
        return this.estado;
    }

    public final Object getEvidencia() {
        return this.evidencia;
    }

    public final String getFecha() {
        return this.fecha;
    }

    public final int getId() {
        return this.id;
    }

    public final int getPublicacion() {
        return this.publicacion;
    }

    public final List<Integer> getTipoDenuncia() {
        return this.tipoDenuncia;
    }

    public final int getUsuario() {
        return this.usuario;
    }

    public int hashCode() {
        return Integer.hashCode(this.usuario) + sn3.i(dt0.d(this.publicacion, dt0.d(this.id, sn3.k(this.fecha, (this.evidencia.hashCode() + (this.estado.hashCode() * 31)) * 31, 31), 31), 31), 31, this.tipoDenuncia);
    }

    public String toString() {
        String str = this.estado;
        Object obj = this.evidencia;
        String str2 = this.fecha;
        int i = this.id;
        int i2 = this.publicacion;
        List<Integer> list = this.tipoDenuncia;
        int i3 = this.usuario;
        StringBuilder sb = new StringBuilder("ReportPubResponse(estado=");
        sb.append(str);
        sb.append(", evidencia=");
        sb.append(obj);
        sb.append(", fecha=");
        dt0.t(i, str2, ", id=", ", publicacion=", sb);
        sb.append(i2);
        sb.append(", tipoDenuncia=");
        sb.append(list);
        sb.append(", usuario=");
        return dt0.p(sb, i3, ")");
    }
}
