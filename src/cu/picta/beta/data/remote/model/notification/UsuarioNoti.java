package cu.picta.beta.data.remote.model.notification;

import androidx.media3.common.MediaItem;
import defpackage.mk3;
import defpackage.qs2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcu/picta/beta/data/remote/model/notification/UsuarioNoti;", MediaItem.DEFAULT_MEDIA_ID, "avatar", MediaItem.DEFAULT_MEDIA_ID, "username", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAvatar", "()Ljava/lang/String;", "getUsername", "component1", "component2", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", MediaItem.DEFAULT_MEDIA_ID, "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UsuarioNoti {
    public static final int $stable = 0;
    private final String avatar;
    private final String username;

    public UsuarioNoti(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.avatar = str;
        this.username = str2;
    }

    public static /* synthetic */ UsuarioNoti copy$default(UsuarioNoti usuarioNoti, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = usuarioNoti.avatar;
        }
        if ((i & 2) != 0) {
            str2 = usuarioNoti.username;
        }
        return usuarioNoti.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    public final UsuarioNoti copy(String avatar, String username) {
        avatar.getClass();
        username.getClass();
        return new UsuarioNoti(avatar, username);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsuarioNoti)) {
            return false;
        }
        UsuarioNoti usuarioNoti = (UsuarioNoti) other;
        return qs2.H(this.avatar, usuarioNoti.avatar) && qs2.H(this.username, usuarioNoti.username);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return this.username.hashCode() + (this.avatar.hashCode() * 31);
    }

    public String toString() {
        return mk3.j("UsuarioNoti(avatar=", this.avatar, ", username=", this.username, ")");
    }
}
