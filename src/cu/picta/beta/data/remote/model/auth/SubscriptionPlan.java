package cu.picta.beta.data.remote.model.auth;

import androidx.media3.common.MediaItem;
import defpackage.dt0;
import defpackage.qs2;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcu/picta/beta/data/remote/model/auth/SubscriptionPlan;", MediaItem.DEFAULT_MEDIA_ID, "nombre", MediaItem.DEFAULT_MEDIA_ID, "duracion", MediaItem.DEFAULT_MEDIA_ID, "beneficios", MediaItem.DEFAULT_MEDIA_ID, "Lcu/picta/beta/data/remote/model/auth/UserBeneficios;", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "getNombre", "()Ljava/lang/String;", "getDuracion", "()I", "getBeneficios", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubscriptionPlan {
    public static final int $stable = 8;
    private final List<UserBeneficios> beneficios;
    private final int duracion;
    private final String nombre;

    public SubscriptionPlan(String str, int i, List<UserBeneficios> list) {
        str.getClass();
        list.getClass();
        this.nombre = str;
        this.duracion = i;
        this.beneficios = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubscriptionPlan copy$default(SubscriptionPlan subscriptionPlan, String str, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = subscriptionPlan.nombre;
        }
        if ((i2 & 2) != 0) {
            i = subscriptionPlan.duracion;
        }
        if ((i2 & 4) != 0) {
            list = subscriptionPlan.beneficios;
        }
        return subscriptionPlan.copy(str, i, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDuracion() {
        return this.duracion;
    }

    public final List<UserBeneficios> component3() {
        return this.beneficios;
    }

    public final SubscriptionPlan copy(String nombre, int duracion, List<UserBeneficios> beneficios) {
        nombre.getClass();
        beneficios.getClass();
        return new SubscriptionPlan(nombre, duracion, beneficios);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionPlan)) {
            return false;
        }
        SubscriptionPlan subscriptionPlan = (SubscriptionPlan) other;
        return qs2.H(this.nombre, subscriptionPlan.nombre) && this.duracion == subscriptionPlan.duracion && qs2.H(this.beneficios, subscriptionPlan.beneficios);
    }

    public final List<UserBeneficios> getBeneficios() {
        return this.beneficios;
    }

    public final int getDuracion() {
        return this.duracion;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public int hashCode() {
        return this.beneficios.hashCode() + dt0.d(this.duracion, this.nombre.hashCode() * 31, 31);
    }

    public String toString() {
        return "SubscriptionPlan(nombre=" + this.nombre + ", duracion=" + this.duracion + ", beneficios=" + this.beneficios + ")";
    }
}
