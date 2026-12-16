package cu.picta.beta.data.remote.model.auth;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.i61;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcu/picta/beta/data/remote/model/auth/AuthResponse;", MediaItem.DEFAULT_MEDIA_ID, "accessToken", MediaItem.DEFAULT_MEDIA_ID, "tokenType", "expiresIn", MediaItem.DEFAULT_MEDIA_ID, "refreshToken", "username", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getTokenType", "getExpiresIn", "()I", "getRefreshToken", "getUsername", "component1", "component2", "component3", "component4", "component5", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AuthResponse {
    public static final int $stable = 0;

    @dj5("access_token")
    private final String accessToken;

    @dj5("expires_in")
    private final int expiresIn;

    @dj5("refresh_token")
    private final String refreshToken;

    @dj5("token_type")
    private final String tokenType;
    private final String username;

    public AuthResponse(String str, String str2, int i, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.accessToken = str;
        this.tokenType = str2;
        this.expiresIn = i;
        this.refreshToken = str3;
        this.username = str4;
    }

    public static /* synthetic */ AuthResponse copy$default(AuthResponse authResponse, String str, String str2, int i, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = authResponse.accessToken;
        }
        if ((i2 & 2) != 0) {
            str2 = authResponse.tokenType;
        }
        if ((i2 & 4) != 0) {
            i = authResponse.expiresIn;
        }
        if ((i2 & 8) != 0) {
            str3 = authResponse.refreshToken;
        }
        if ((i2 & 16) != 0) {
            str4 = authResponse.username;
        }
        String str5 = str4;
        int i3 = i;
        return authResponse.copy(str, str2, i3, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTokenType() {
        return this.tokenType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getExpiresIn() {
        return this.expiresIn;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    public final AuthResponse copy(String accessToken, String tokenType, int expiresIn, String refreshToken, String username) {
        accessToken.getClass();
        tokenType.getClass();
        refreshToken.getClass();
        return new AuthResponse(accessToken, tokenType, expiresIn, refreshToken, username);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthResponse)) {
            return false;
        }
        AuthResponse authResponse = (AuthResponse) other;
        return qs2.H(this.accessToken, authResponse.accessToken) && qs2.H(this.tokenType, authResponse.tokenType) && this.expiresIn == authResponse.expiresIn && qs2.H(this.refreshToken, authResponse.refreshToken) && qs2.H(this.username, authResponse.username);
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final int getExpiresIn() {
        return this.expiresIn;
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final String getTokenType() {
        return this.tokenType;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        int iK = sn3.k(this.refreshToken, dt0.d(this.expiresIn, sn3.k(this.tokenType, this.accessToken.hashCode() * 31, 31), 31), 31);
        String str = this.username;
        return iK + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.accessToken;
        String str2 = this.tokenType;
        int i = this.expiresIn;
        String str3 = this.refreshToken;
        String str4 = this.username;
        StringBuilder sbO = mk3.o("AuthResponse(accessToken=", str, ", tokenType=", str2, ", expiresIn=");
        sn3.v(i, ", refreshToken=", str3, ", username=", sbO);
        return mk3.l(sbO, str4, ")");
    }

    public /* synthetic */ AuthResponse(String str, String str2, int i, String str3, String str4, int i2, i61 i61Var) {
        this(str, str2, i, str3, (i2 & 16) != 0 ? null : str4);
    }
}
