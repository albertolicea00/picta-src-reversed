package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcu/picta/beta/data/remote/model/ActiveOnDevice;", MediaItem.DEFAULT_MEDIA_ID, "user", MediaItem.DEFAULT_MEDIA_ID, "deviceType", "uaString", "lastUsed", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUser", "()Ljava/lang/String;", "getDeviceType", "getUaString", "getLastUsed", "component1", "component2", "component3", "component4", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", MediaItem.DEFAULT_MEDIA_ID, "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ActiveOnDevice {
    public static final int $stable = 0;

    @dj5("device_type")
    private final String deviceType;

    @dj5("last_used")
    private final String lastUsed;

    @dj5("ua_string")
    private final String uaString;
    private final String user;

    public ActiveOnDevice(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.user = str;
        this.deviceType = str2;
        this.uaString = str3;
        this.lastUsed = str4;
    }

    public static /* synthetic */ ActiveOnDevice copy$default(ActiveOnDevice activeOnDevice, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = activeOnDevice.user;
        }
        if ((i & 2) != 0) {
            str2 = activeOnDevice.deviceType;
        }
        if ((i & 4) != 0) {
            str3 = activeOnDevice.uaString;
        }
        if ((i & 8) != 0) {
            str4 = activeOnDevice.lastUsed;
        }
        return activeOnDevice.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceType() {
        return this.deviceType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUaString() {
        return this.uaString;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLastUsed() {
        return this.lastUsed;
    }

    public final ActiveOnDevice copy(String user, String deviceType, String uaString, String lastUsed) {
        user.getClass();
        deviceType.getClass();
        uaString.getClass();
        lastUsed.getClass();
        return new ActiveOnDevice(user, deviceType, uaString, lastUsed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActiveOnDevice)) {
            return false;
        }
        ActiveOnDevice activeOnDevice = (ActiveOnDevice) other;
        return qs2.H(this.user, activeOnDevice.user) && qs2.H(this.deviceType, activeOnDevice.deviceType) && qs2.H(this.uaString, activeOnDevice.uaString) && qs2.H(this.lastUsed, activeOnDevice.lastUsed);
    }

    public final String getDeviceType() {
        return this.deviceType;
    }

    public final String getLastUsed() {
        return this.lastUsed;
    }

    public final String getUaString() {
        return this.uaString;
    }

    public final String getUser() {
        return this.user;
    }

    public int hashCode() {
        return this.lastUsed.hashCode() + sn3.k(this.uaString, sn3.k(this.deviceType, this.user.hashCode() * 31, 31), 31);
    }

    public String toString() {
        String str = this.user;
        String str2 = this.deviceType;
        String str3 = this.uaString;
        String str4 = this.lastUsed;
        StringBuilder sbO = mk3.o("ActiveOnDevice(user=", str, ", deviceType=", str2, ", uaString=");
        sbO.append(str3);
        sbO.append(", lastUsed=");
        sbO.append(str4);
        sbO.append(")");
        return sbO.toString();
    }
}
