package cu.picta.beta.data.remote.model.update;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.qs2;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcu/picta/beta/data/remote/model/update/UpdateRequest;", MediaItem.DEFAULT_MEDIA_ID, "apps", MediaItem.DEFAULT_MEDIA_ID, "Lcu/picta/beta/data/remote/model/update/App;", "sdk", MediaItem.DEFAULT_MEDIA_ID, "<init>", "(Ljava/util/List;I)V", "getApps", "()Ljava/util/List;", "getSdk", "()I", "component1", "component2", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", MediaItem.DEFAULT_MEDIA_ID, "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UpdateRequest {
    public static final int $stable = 8;

    @dj5("apps")
    private final List<App> apps;

    @dj5("sdk")
    private final int sdk;

    public UpdateRequest(List<App> list, int i) {
        list.getClass();
        this.apps = list;
        this.sdk = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpdateRequest copy$default(UpdateRequest updateRequest, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = updateRequest.apps;
        }
        if ((i2 & 2) != 0) {
            i = updateRequest.sdk;
        }
        return updateRequest.copy(list, i);
    }

    public final List<App> component1() {
        return this.apps;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSdk() {
        return this.sdk;
    }

    public final UpdateRequest copy(List<App> apps, int sdk) {
        apps.getClass();
        return new UpdateRequest(apps, sdk);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateRequest)) {
            return false;
        }
        UpdateRequest updateRequest = (UpdateRequest) other;
        return qs2.H(this.apps, updateRequest.apps) && this.sdk == updateRequest.sdk;
    }

    public final List<App> getApps() {
        return this.apps;
    }

    public final int getSdk() {
        return this.sdk;
    }

    public int hashCode() {
        return Integer.hashCode(this.sdk) + (this.apps.hashCode() * 31);
    }

    public String toString() {
        return "UpdateRequest(apps=" + this.apps + ", sdk=" + this.sdk + ")";
    }
}
