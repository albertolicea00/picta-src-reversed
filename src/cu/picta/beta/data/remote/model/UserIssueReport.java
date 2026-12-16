package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.i61;
import defpackage.mk3;
import defpackage.qs2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcu/picta/beta/data/remote/model/UserIssueReport;", MediaItem.DEFAULT_MEDIA_ID, "email", MediaItem.DEFAULT_MEDIA_ID, "phoneNumber", "username", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getPhoneNumber", "getUsername", "component1", "component2", "component3", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", MediaItem.DEFAULT_MEDIA_ID, "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UserIssueReport {
    public static final int $stable = 0;

    @dj5("email")
    private final String email;

    @dj5("phone_number")
    private final String phoneNumber;

    @dj5("username")
    private final String username;

    public /* synthetic */ UserIssueReport(String str, String str2, String str3, int i, i61 i61Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, str3);
    }

    public static /* synthetic */ UserIssueReport copy$default(UserIssueReport userIssueReport, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userIssueReport.email;
        }
        if ((i & 2) != 0) {
            str2 = userIssueReport.phoneNumber;
        }
        if ((i & 4) != 0) {
            str3 = userIssueReport.username;
        }
        return userIssueReport.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    public final UserIssueReport copy(String email, String phoneNumber, String username) {
        username.getClass();
        return new UserIssueReport(email, phoneNumber, username);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserIssueReport)) {
            return false;
        }
        UserIssueReport userIssueReport = (UserIssueReport) other;
        return qs2.H(this.email, userIssueReport.email) && qs2.H(this.phoneNumber, userIssueReport.phoneNumber) && qs2.H(this.username, userIssueReport.username);
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        String str = this.email;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.phoneNumber;
        return this.username.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.email;
        String str2 = this.phoneNumber;
        return mk3.l(mk3.o("UserIssueReport(email=", str, ", phoneNumber=", str2, ", username="), this.username, ")");
    }

    public UserIssueReport(String str, String str2, String str3) {
        str3.getClass();
        this.email = str;
        this.phoneNumber = str2;
        this.username = str3;
    }
}
