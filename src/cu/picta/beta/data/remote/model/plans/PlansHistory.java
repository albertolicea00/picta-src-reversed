package cu.picta.beta.data.remote.model.plans;

import androidx.media3.common.MediaItem;
import defpackage.dt0;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcu/picta/beta/data/remote/model/plans/PlansHistory;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "estado", MediaItem.DEFAULT_MEDIA_ID, "fecha_fin", "fecha_inicio", "plan", "Lcu/picta/beta/data/remote/model/plans/PlansMembresia;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcu/picta/beta/data/remote/model/plans/PlansMembresia;)V", "getId", "()I", "getEstado", "()Ljava/lang/String;", "getFecha_fin", "getFecha_inicio", "getPlan", "()Lcu/picta/beta/data/remote/model/plans/PlansMembresia;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlansHistory {
    public static final int $stable = 8;
    private final String estado;
    private final String fecha_fin;
    private final String fecha_inicio;
    private final int id;
    private final PlansMembresia plan;

    public PlansHistory(int i, String str, String str2, String str3, PlansMembresia plansMembresia) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.id = i;
        this.estado = str;
        this.fecha_fin = str2;
        this.fecha_inicio = str3;
        this.plan = plansMembresia;
    }

    public static /* synthetic */ PlansHistory copy$default(PlansHistory plansHistory, int i, String str, String str2, String str3, PlansMembresia plansMembresia, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = plansHistory.id;
        }
        if ((i2 & 2) != 0) {
            str = plansHistory.estado;
        }
        if ((i2 & 4) != 0) {
            str2 = plansHistory.fecha_fin;
        }
        if ((i2 & 8) != 0) {
            str3 = plansHistory.fecha_inicio;
        }
        if ((i2 & 16) != 0) {
            plansMembresia = plansHistory.plan;
        }
        PlansMembresia plansMembresia2 = plansMembresia;
        String str4 = str2;
        return plansHistory.copy(i, str, str4, str3, plansMembresia2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEstado() {
        return this.estado;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFecha_fin() {
        return this.fecha_fin;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFecha_inicio() {
        return this.fecha_inicio;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PlansMembresia getPlan() {
        return this.plan;
    }

    public final PlansHistory copy(int id, String estado, String fecha_fin, String fecha_inicio, PlansMembresia plan) {
        estado.getClass();
        fecha_fin.getClass();
        fecha_inicio.getClass();
        return new PlansHistory(id, estado, fecha_fin, fecha_inicio, plan);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlansHistory)) {
            return false;
        }
        PlansHistory plansHistory = (PlansHistory) other;
        return this.id == plansHistory.id && qs2.H(this.estado, plansHistory.estado) && qs2.H(this.fecha_fin, plansHistory.fecha_fin) && qs2.H(this.fecha_inicio, plansHistory.fecha_inicio) && qs2.H(this.plan, plansHistory.plan);
    }

    public final String getEstado() {
        return this.estado;
    }

    public final String getFecha_fin() {
        return this.fecha_fin;
    }

    public final String getFecha_inicio() {
        return this.fecha_inicio;
    }

    public final int getId() {
        return this.id;
    }

    public final PlansMembresia getPlan() {
        return this.plan;
    }

    public int hashCode() {
        int iK = sn3.k(this.fecha_inicio, sn3.k(this.fecha_fin, sn3.k(this.estado, Integer.hashCode(this.id) * 31, 31), 31), 31);
        PlansMembresia plansMembresia = this.plan;
        return iK + (plansMembresia == null ? 0 : plansMembresia.hashCode());
    }

    public String toString() {
        int i = this.id;
        String str = this.estado;
        String str2 = this.fecha_fin;
        String str3 = this.fecha_inicio;
        PlansMembresia plansMembresia = this.plan;
        StringBuilder sbM = mk3.m("PlansHistory(id=", ", estado=", i, str, ", fecha_fin=");
        dt0.x(sbM, str2, ", fecha_inicio=", str3, ", plan=");
        sbM.append(plansMembresia);
        sbM.append(")");
        return sbM.toString();
    }
}
