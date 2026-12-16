package cu.picta.beta.data.remote.model;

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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JS\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006#"}, d2 = {"Lcu/picta/beta/data/remote/model/IssueInteraction;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "createdAt", MediaItem.DEFAULT_MEDIA_ID, "image", "issue", "message", "updatedAt", "userId", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V", "getId", "()I", "getCreatedAt", "()Ljava/lang/String;", "getImage", "getIssue", "getMessage", "getUpdatedAt", "getUserId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IssueInteraction {
    public static final int $stable = 0;

    @dj5("created_at")
    private final String createdAt;

    @dj5("id")
    private final int id;

    @dj5("image")
    private final String image;

    @dj5("issue")
    private final int issue;

    @dj5("message")
    private final String message;

    @dj5("updated_at")
    private final String updatedAt;

    @dj5("user")
    private final int userId;

    public IssueInteraction(int i, String str, String str2, int i2, String str3, String str4, int i3) {
        str.getClass();
        str4.getClass();
        this.id = i;
        this.createdAt = str;
        this.image = str2;
        this.issue = i2;
        this.message = str3;
        this.updatedAt = str4;
        this.userId = i3;
    }

    public static /* synthetic */ IssueInteraction copy$default(IssueInteraction issueInteraction, int i, String str, String str2, int i2, String str3, String str4, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = issueInteraction.id;
        }
        if ((i4 & 2) != 0) {
            str = issueInteraction.createdAt;
        }
        if ((i4 & 4) != 0) {
            str2 = issueInteraction.image;
        }
        if ((i4 & 8) != 0) {
            i2 = issueInteraction.issue;
        }
        if ((i4 & 16) != 0) {
            str3 = issueInteraction.message;
        }
        if ((i4 & 32) != 0) {
            str4 = issueInteraction.updatedAt;
        }
        if ((i4 & 64) != 0) {
            i3 = issueInteraction.userId;
        }
        String str5 = str4;
        int i5 = i3;
        String str6 = str3;
        String str7 = str2;
        return issueInteraction.copy(i, str, str7, i2, str6, str5, i5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getIssue() {
        return this.issue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getUserId() {
        return this.userId;
    }

    public final IssueInteraction copy(int id, String createdAt, String image, int issue, String message, String updatedAt, int userId) {
        createdAt.getClass();
        updatedAt.getClass();
        return new IssueInteraction(id, createdAt, image, issue, message, updatedAt, userId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IssueInteraction)) {
            return false;
        }
        IssueInteraction issueInteraction = (IssueInteraction) other;
        return this.id == issueInteraction.id && qs2.H(this.createdAt, issueInteraction.createdAt) && qs2.H(this.image, issueInteraction.image) && this.issue == issueInteraction.issue && qs2.H(this.message, issueInteraction.message) && qs2.H(this.updatedAt, issueInteraction.updatedAt) && this.userId == issueInteraction.userId;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final int getId() {
        return this.id;
    }

    public final String getImage() {
        return this.image;
    }

    public final int getIssue() {
        return this.issue;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final int getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int iK = sn3.k(this.createdAt, Integer.hashCode(this.id) * 31, 31);
        String str = this.image;
        int iD = dt0.d(this.issue, (iK + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.message;
        return Integer.hashCode(this.userId) + sn3.k(this.updatedAt, (iD + (str2 != null ? str2.hashCode() : 0)) * 31, 31);
    }

    public String toString() {
        int i = this.id;
        String str = this.createdAt;
        String str2 = this.image;
        int i2 = this.issue;
        String str3 = this.message;
        String str4 = this.updatedAt;
        int i3 = this.userId;
        StringBuilder sbM = mk3.m("IssueInteraction(id=", ", createdAt=", i, str, ", image=");
        dt0.t(i2, str2, ", issue=", ", message=", sbM);
        dt0.x(sbM, str3, ", updatedAt=", str4, ", userId=");
        return dt0.p(sbM, i3, ")");
    }

    public /* synthetic */ IssueInteraction(int i, String str, String str2, int i2, String str3, String str4, int i3, int i4, i61 i61Var) {
        this(i, str, (i4 & 4) != 0 ? null : str2, i2, (i4 & 16) != 0 ? null : str3, str4, i3);
    }
}
