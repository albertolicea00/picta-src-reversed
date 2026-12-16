package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.qs2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcu/picta/beta/data/remote/model/IsMember;", MediaItem.DEFAULT_MEDIA_ID, "isMember", MediaItem.DEFAULT_MEDIA_ID, "username", MediaItem.DEFAULT_MEDIA_ID, "<init>", "(ZLjava/lang/String;)V", "()Z", "getUsername", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", MediaItem.DEFAULT_MEDIA_ID, "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IsMember {
    public static final int $stable = 0;

    @dj5("is_member")
    private final boolean isMember;

    @dj5("username")
    private final String username;

    public IsMember(boolean z, String str) {
        str.getClass();
        this.isMember = z;
        this.username = str;
    }

    public static /* synthetic */ IsMember copy$default(IsMember isMember, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = isMember.isMember;
        }
        if ((i & 2) != 0) {
            str = isMember.username;
        }
        return isMember.copy(z, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsMember() {
        return this.isMember;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    public final IsMember copy(boolean isMember, String username) {
        username.getClass();
        return new IsMember(isMember, username);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IsMember)) {
            return false;
        }
        IsMember isMember = (IsMember) other;
        return this.isMember == isMember.isMember && qs2.H(this.username, isMember.username);
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return this.username.hashCode() + (Boolean.hashCode(this.isMember) * 31);
    }

    public final boolean isMember() {
        return this.isMember;
    }

    public String toString() {
        return "IsMember(isMember=" + this.isMember + ", username=" + this.username + ")";
    }
}
