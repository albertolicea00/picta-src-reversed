package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.i61;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0011HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u0089\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0003HÆ\u0001J\u0014\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00105\u001a\u00020\u0007HÖ\u0081\u0004J\n\u00106\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0016\u0010\u0010\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016¨\u00067"}, d2 = {"Lcu/picta/beta/data/remote/model/IssueReport;", MediaItem.DEFAULT_MEDIA_ID, "clientIp", MediaItem.DEFAULT_MEDIA_ID, "createdAt", "description", "id", MediaItem.DEFAULT_MEDIA_ID, "image", "interactions", MediaItem.DEFAULT_MEDIA_ID, "Lcu/picta/beta/data/remote/model/IssueInteraction;", "issueState", "issueType", "title", "updatedAt", "user", "Lcu/picta/beta/data/remote/model/UserIssueReport;", "userAgent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcu/picta/beta/data/remote/model/UserIssueReport;Ljava/lang/String;)V", "getClientIp", "()Ljava/lang/String;", "getCreatedAt", "getDescription", "getId", "()I", "getImage", "getInteractions", "()Ljava/util/List;", "getIssueState", "getIssueType", "getTitle", "getUpdatedAt", "getUser", "()Lcu/picta/beta/data/remote/model/UserIssueReport;", "getUserAgent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IssueReport {
    public static final int $stable = 8;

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

    @dj5("interactions")
    private final List<IssueInteraction> interactions;

    @dj5("issue_state")
    private final String issueState;

    @dj5("issue_type")
    private final String issueType;

    @dj5("title")
    private final String title;

    @dj5("updated_at")
    private final String updatedAt;

    @dj5("user")
    private final UserIssueReport user;

    @dj5("user_agent")
    private final String userAgent;

    public IssueReport(String str, String str2, String str3, int i, String str4, List<IssueInteraction> list, String str5, String str6, String str7, String str8, UserIssueReport userIssueReport, String str9) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        userIssueReport.getClass();
        str9.getClass();
        this.clientIp = str;
        this.createdAt = str2;
        this.description = str3;
        this.id = i;
        this.image = str4;
        this.interactions = list;
        this.issueState = str5;
        this.issueType = str6;
        this.title = str7;
        this.updatedAt = str8;
        this.user = userIssueReport;
        this.userAgent = str9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IssueReport copy$default(IssueReport issueReport, String str, String str2, String str3, int i, String str4, List list, String str5, String str6, String str7, String str8, UserIssueReport userIssueReport, String str9, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = issueReport.clientIp;
        }
        if ((i2 & 2) != 0) {
            str2 = issueReport.createdAt;
        }
        if ((i2 & 4) != 0) {
            str3 = issueReport.description;
        }
        if ((i2 & 8) != 0) {
            i = issueReport.id;
        }
        if ((i2 & 16) != 0) {
            str4 = issueReport.image;
        }
        if ((i2 & 32) != 0) {
            list = issueReport.interactions;
        }
        if ((i2 & 64) != 0) {
            str5 = issueReport.issueState;
        }
        if ((i2 & 128) != 0) {
            str6 = issueReport.issueType;
        }
        if ((i2 & 256) != 0) {
            str7 = issueReport.title;
        }
        if ((i2 & 512) != 0) {
            str8 = issueReport.updatedAt;
        }
        if ((i2 & 1024) != 0) {
            userIssueReport = issueReport.user;
        }
        if ((i2 & 2048) != 0) {
            str9 = issueReport.userAgent;
        }
        UserIssueReport userIssueReport2 = userIssueReport;
        String str10 = str9;
        String str11 = str7;
        String str12 = str8;
        String str13 = str5;
        String str14 = str6;
        String str15 = str4;
        List list2 = list;
        return issueReport.copy(str, str2, str3, i, str15, list2, str13, str14, str11, str12, userIssueReport2, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientIp() {
        return this.clientIp;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final UserIssueReport getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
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

    public final List<IssueInteraction> component6() {
        return this.interactions;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIssueState() {
        return this.issueState;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getIssueType() {
        return this.issueType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final IssueReport copy(String clientIp, String createdAt, String description, int id, String image, List<IssueInteraction> interactions, String issueState, String issueType, String title, String updatedAt, UserIssueReport user, String userAgent) {
        clientIp.getClass();
        createdAt.getClass();
        description.getClass();
        interactions.getClass();
        issueState.getClass();
        issueType.getClass();
        title.getClass();
        updatedAt.getClass();
        user.getClass();
        userAgent.getClass();
        return new IssueReport(clientIp, createdAt, description, id, image, interactions, issueState, issueType, title, updatedAt, user, userAgent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IssueReport)) {
            return false;
        }
        IssueReport issueReport = (IssueReport) other;
        return qs2.H(this.clientIp, issueReport.clientIp) && qs2.H(this.createdAt, issueReport.createdAt) && qs2.H(this.description, issueReport.description) && this.id == issueReport.id && qs2.H(this.image, issueReport.image) && qs2.H(this.interactions, issueReport.interactions) && qs2.H(this.issueState, issueReport.issueState) && qs2.H(this.issueType, issueReport.issueType) && qs2.H(this.title, issueReport.title) && qs2.H(this.updatedAt, issueReport.updatedAt) && qs2.H(this.user, issueReport.user) && qs2.H(this.userAgent, issueReport.userAgent);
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

    public final List<IssueInteraction> getInteractions() {
        return this.interactions;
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

    public final UserIssueReport getUser() {
        return this.user;
    }

    public final String getUserAgent() {
        return this.userAgent;
    }

    public int hashCode() {
        int iD = dt0.d(this.id, sn3.k(this.description, sn3.k(this.createdAt, this.clientIp.hashCode() * 31, 31), 31), 31);
        String str = this.image;
        return this.userAgent.hashCode() + ((this.user.hashCode() + sn3.k(this.updatedAt, sn3.k(this.title, sn3.k(this.issueType, sn3.k(this.issueState, sn3.i((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.interactions), 31), 31), 31), 31)) * 31);
    }

    public String toString() {
        String str = this.clientIp;
        String str2 = this.createdAt;
        String str3 = this.description;
        int i = this.id;
        String str4 = this.image;
        List<IssueInteraction> list = this.interactions;
        String str5 = this.issueState;
        String str6 = this.issueType;
        String str7 = this.title;
        String str8 = this.updatedAt;
        UserIssueReport userIssueReport = this.user;
        String str9 = this.userAgent;
        StringBuilder sbO = mk3.o("IssueReport(clientIp=", str, ", createdAt=", str2, ", description=");
        dt0.t(i, str3, ", id=", ", image=", sbO);
        sbO.append(str4);
        sbO.append(", interactions=");
        sbO.append(list);
        sbO.append(", issueState=");
        dt0.x(sbO, str5, ", issueType=", str6, ", title=");
        dt0.x(sbO, str7, ", updatedAt=", str8, ", user=");
        sbO.append(userIssueReport);
        sbO.append(", userAgent=");
        sbO.append(str9);
        sbO.append(")");
        return sbO.toString();
    }

    public /* synthetic */ IssueReport(String str, String str2, String str3, int i, String str4, List list, String str5, String str6, String str7, String str8, UserIssueReport userIssueReport, String str9, int i2, i61 i61Var) {
        this(str, str2, str3, i, (i2 & 16) != 0 ? null : str4, list, str5, str6, str7, str8, userIssueReport, str9);
    }
}
