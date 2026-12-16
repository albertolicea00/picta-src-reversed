package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003Jw\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0014\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010-\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0016\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u0006/"}, d2 = {"Lcu/picta/beta/data/remote/model/IssueReportResponse;", MediaItem.DEFAULT_MEDIA_ID, "clientIp", MediaItem.DEFAULT_MEDIA_ID, "createdAt", "description", "id", MediaItem.DEFAULT_MEDIA_ID, "image", "issueState", "issueType", "title", "updatedAt", "user", "userAgent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getClientIp", "()Ljava/lang/String;", "getCreatedAt", "getDescription", "getId", "()I", "getImage", "getIssueState", "getIssueType", "getTitle", "getUpdatedAt", "getUser", "getUserAgent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IssueReportResponse {
    public static final int $stable = 0;

    @dj5("client_ip")
    private final String clientIp;

    @dj5("created_at")
    private final String createdAt;

    @dj5("description")
    private final String description;

    @dj5("id")
    private final int id;

    @dj5("image")
    private final String image;

    @dj5("issue_state")
    private final String issueState;

    @dj5("issue_type")
    private final String issueType;

    @dj5("title")
    private final String title;

    @dj5("updated_at")
    private final String updatedAt;

    @dj5("user")
    private final int user;

    @dj5("user_agent")
    private final String userAgent;

    public IssueReportResponse(String str, String str2, String str3, int i, String str4, String str5, String str6, String str7, String str8, int i2, String str9) {
        dt0.v(str, str2, str3, str4, str5);
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        this.clientIp = str;
        this.createdAt = str2;
        this.description = str3;
        this.id = i;
        this.image = str4;
        this.issueState = str5;
        this.issueType = str6;
        this.title = str7;
        this.updatedAt = str8;
        this.user = i2;
        this.userAgent = str9;
    }

    public static /* synthetic */ IssueReportResponse copy$default(IssueReportResponse issueReportResponse, String str, String str2, String str3, int i, String str4, String str5, String str6, String str7, String str8, int i2, String str9, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = issueReportResponse.clientIp;
        }
        if ((i3 & 2) != 0) {
            str2 = issueReportResponse.createdAt;
        }
        if ((i3 & 4) != 0) {
            str3 = issueReportResponse.description;
        }
        if ((i3 & 8) != 0) {
            i = issueReportResponse.id;
        }
        if ((i3 & 16) != 0) {
            str4 = issueReportResponse.image;
        }
        if ((i3 & 32) != 0) {
            str5 = issueReportResponse.issueState;
        }
        if ((i3 & 64) != 0) {
            str6 = issueReportResponse.issueType;
        }
        if ((i3 & 128) != 0) {
            str7 = issueReportResponse.title;
        }
        if ((i3 & 256) != 0) {
            str8 = issueReportResponse.updatedAt;
        }
        if ((i3 & 512) != 0) {
            i2 = issueReportResponse.user;
        }
        if ((i3 & 1024) != 0) {
            str9 = issueReportResponse.userAgent;
        }
        int i4 = i2;
        String str10 = str9;
        String str11 = str7;
        String str12 = str8;
        String str13 = str5;
        String str14 = str6;
        String str15 = str4;
        String str16 = str3;
        return issueReportResponse.copy(str, str2, str16, i, str15, str13, str14, str11, str12, i4, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientIp() {
        return this.clientIp;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getUserAgent() {
        return this.userAgent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIssueState() {
        return this.issueState;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIssueType() {
        return this.issueType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final IssueReportResponse copy(String clientIp, String createdAt, String description, int id, String image, String issueState, String issueType, String title, String updatedAt, int user, String userAgent) {
        dt0.v(clientIp, createdAt, description, image, issueState);
        issueType.getClass();
        title.getClass();
        updatedAt.getClass();
        userAgent.getClass();
        return new IssueReportResponse(clientIp, createdAt, description, id, image, issueState, issueType, title, updatedAt, user, userAgent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IssueReportResponse)) {
            return false;
        }
        IssueReportResponse issueReportResponse = (IssueReportResponse) other;
        return qs2.H(this.clientIp, issueReportResponse.clientIp) && qs2.H(this.createdAt, issueReportResponse.createdAt) && qs2.H(this.description, issueReportResponse.description) && this.id == issueReportResponse.id && qs2.H(this.image, issueReportResponse.image) && qs2.H(this.issueState, issueReportResponse.issueState) && qs2.H(this.issueType, issueReportResponse.issueType) && qs2.H(this.title, issueReportResponse.title) && qs2.H(this.updatedAt, issueReportResponse.updatedAt) && this.user == issueReportResponse.user && qs2.H(this.userAgent, issueReportResponse.userAgent);
    }

    public final String getClientIp() {
        return this.clientIp;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getId() {
        return this.id;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getIssueState() {
        return this.issueState;
    }

    public final String getIssueType() {
        return this.issueType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final int getUser() {
        return this.user;
    }

    public final String getUserAgent() {
        return this.userAgent;
    }

    public int hashCode() {
        return this.userAgent.hashCode() + dt0.d(this.user, sn3.k(this.updatedAt, sn3.k(this.title, sn3.k(this.issueType, sn3.k(this.issueState, sn3.k(this.image, dt0.d(this.id, sn3.k(this.description, sn3.k(this.createdAt, this.clientIp.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        String str = this.clientIp;
        String str2 = this.createdAt;
        String str3 = this.description;
        int i = this.id;
        String str4 = this.image;
        String str5 = this.issueState;
        String str6 = this.issueType;
        String str7 = this.title;
        String str8 = this.updatedAt;
        int i2 = this.user;
        String str9 = this.userAgent;
        StringBuilder sbO = mk3.o("IssueReportResponse(clientIp=", str, ", createdAt=", str2, ", description=");
        dt0.t(i, str3, ", id=", ", image=", sbO);
        dt0.x(sbO, str4, ", issueState=", str5, ", issueType=");
        dt0.x(sbO, str6, ", title=", str7, ", updatedAt=");
        dt0.t(i2, str8, ", user=", ", userAgent=", sbO);
        return mk3.l(sbO, str9, ")");
    }
}
