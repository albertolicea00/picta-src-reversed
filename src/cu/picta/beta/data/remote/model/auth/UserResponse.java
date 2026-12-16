package cu.picta.beta.data.remote.model.auth;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.i61;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.ri6;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u000fHÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010%J\u000b\u00107\u001a\u0004\u0018\u00010\u0013HÆ\u0003J¤\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0002\u00109J\u0014\u0010:\u001a\u00020\u000f2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010<\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010=\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0016\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0016\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0016\u0010\u000e\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010&\u001a\u0004\b'\u0010%R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006>"}, d2 = {"Lcu/picta/beta/data/remote/model/auth/UserResponse;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "username", MediaItem.DEFAULT_MEDIA_ID, "email", "avatar", "codeUser", "dateJoined", "phone", "birthDate", "firstName", "lastName", "hasSubscription", MediaItem.DEFAULT_MEDIA_ID, "totalDownloads", "remainingDays", "subscriptionPlan", "Lcu/picta/beta/data/remote/model/auth/SubscriptionPlan;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/Integer;Lcu/picta/beta/data/remote/model/auth/SubscriptionPlan;)V", "getId", "()I", "getUsername", "()Ljava/lang/String;", "getEmail", "getAvatar", "getCodeUser", "getDateJoined", "getPhone", "getBirthDate", "getFirstName", "getLastName", "getHasSubscription", "()Z", "getTotalDownloads", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRemainingDays", "getSubscriptionPlan", "()Lcu/picta/beta/data/remote/model/auth/SubscriptionPlan;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/Integer;Lcu/picta/beta/data/remote/model/auth/SubscriptionPlan;)Lcu/picta/beta/data/remote/model/auth/UserResponse;", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UserResponse {
    public static final int $stable = 8;
    private final String avatar;

    @dj5("fecha_nacimiento")
    private final String birthDate;

    @dj5("code")
    private final String codeUser;

    @dj5("date_joined")
    private final String dateJoined;
    private final String email;

    @dj5("first_name")
    private final String firstName;

    @dj5("has_subscription")
    private final boolean hasSubscription;
    private final int id;

    @dj5("last_name")
    private final String lastName;

    @dj5("phone_number")
    private final String phone;

    @dj5("dias_restantes")
    private final Integer remainingDays;

    @dj5("subscription_plan")
    private final SubscriptionPlan subscriptionPlan;

    @dj5("total_downloads")
    private final Integer totalDownloads;
    private final String username;

    public /* synthetic */ UserResponse(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, Integer num, Integer num2, SubscriptionPlan subscriptionPlan, int i2, i61 i61Var) {
        this(i, str, (i2 & 4) != 0 ? null : str2, str3, str4, str5, (i2 & 64) != 0 ? null : str6, str7, str8, str9, z, num, num2, subscriptionPlan);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getHasSubscription() {
        return this.hasSubscription;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getTotalDownloads() {
        return this.totalDownloads;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getRemainingDays() {
        return this.remainingDays;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final SubscriptionPlan getSubscriptionPlan() {
        return this.subscriptionPlan;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCodeUser() {
        return this.codeUser;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDateJoined() {
        return this.dateJoined;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBirthDate() {
        return this.birthDate;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    public final UserResponse copy(int id, String username, String email, String avatar, String codeUser, String dateJoined, String phone, String birthDate, String firstName, String lastName, boolean hasSubscription, Integer totalDownloads, Integer remainingDays, SubscriptionPlan subscriptionPlan) {
        dt0.v(username, avatar, codeUser, dateJoined, birthDate);
        firstName.getClass();
        lastName.getClass();
        return new UserResponse(id, username, email, avatar, codeUser, dateJoined, phone, birthDate, firstName, lastName, hasSubscription, totalDownloads, remainingDays, subscriptionPlan);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserResponse)) {
            return false;
        }
        UserResponse userResponse = (UserResponse) other;
        return this.id == userResponse.id && qs2.H(this.username, userResponse.username) && qs2.H(this.email, userResponse.email) && qs2.H(this.avatar, userResponse.avatar) && qs2.H(this.codeUser, userResponse.codeUser) && qs2.H(this.dateJoined, userResponse.dateJoined) && qs2.H(this.phone, userResponse.phone) && qs2.H(this.birthDate, userResponse.birthDate) && qs2.H(this.firstName, userResponse.firstName) && qs2.H(this.lastName, userResponse.lastName) && this.hasSubscription == userResponse.hasSubscription && qs2.H(this.totalDownloads, userResponse.totalDownloads) && qs2.H(this.remainingDays, userResponse.remainingDays) && qs2.H(this.subscriptionPlan, userResponse.subscriptionPlan);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getBirthDate() {
        return this.birthDate;
    }

    public final String getCodeUser() {
        return this.codeUser;
    }

    public final String getDateJoined() {
        return this.dateJoined;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final boolean getHasSubscription() {
        return this.hasSubscription;
    }

    public final int getId() {
        return this.id;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final Integer getRemainingDays() {
        return this.remainingDays;
    }

    public final SubscriptionPlan getSubscriptionPlan() {
        return this.subscriptionPlan;
    }

    public final Integer getTotalDownloads() {
        return this.totalDownloads;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        int iK = sn3.k(this.username, Integer.hashCode(this.id) * 31, 31);
        String str = this.email;
        int iK2 = sn3.k(this.dateJoined, sn3.k(this.codeUser, sn3.k(this.avatar, (iK + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31);
        String str2 = this.phone;
        int iA = ri6.a(sn3.k(this.lastName, sn3.k(this.firstName, sn3.k(this.birthDate, (iK2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31), 31), 31, this.hasSubscription);
        Integer num = this.totalDownloads;
        int iHashCode = (iA + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.remainingDays;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        SubscriptionPlan subscriptionPlan = this.subscriptionPlan;
        return iHashCode2 + (subscriptionPlan != null ? subscriptionPlan.hashCode() : 0);
    }

    public String toString() {
        int i = this.id;
        String str = this.username;
        String str2 = this.email;
        String str3 = this.avatar;
        String str4 = this.codeUser;
        String str5 = this.dateJoined;
        String str6 = this.phone;
        String str7 = this.birthDate;
        String str8 = this.firstName;
        String str9 = this.lastName;
        boolean z = this.hasSubscription;
        Integer num = this.totalDownloads;
        Integer num2 = this.remainingDays;
        SubscriptionPlan subscriptionPlan = this.subscriptionPlan;
        StringBuilder sbM = mk3.m("UserResponse(id=", ", username=", i, str, ", email=");
        dt0.x(sbM, str2, ", avatar=", str3, ", codeUser=");
        dt0.x(sbM, str4, ", dateJoined=", str5, ", phone=");
        dt0.x(sbM, str6, ", birthDate=", str7, ", firstName=");
        dt0.x(sbM, str8, ", lastName=", str9, ", hasSubscription=");
        sbM.append(z);
        sbM.append(", totalDownloads=");
        sbM.append(num);
        sbM.append(", remainingDays=");
        sbM.append(num2);
        sbM.append(", subscriptionPlan=");
        sbM.append(subscriptionPlan);
        sbM.append(")");
        return sbM.toString();
    }

    public UserResponse(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, Integer num, Integer num2, SubscriptionPlan subscriptionPlan) {
        dt0.v(str, str3, str4, str5, str7);
        str8.getClass();
        str9.getClass();
        this.id = i;
        this.username = str;
        this.email = str2;
        this.avatar = str3;
        this.codeUser = str4;
        this.dateJoined = str5;
        this.phone = str6;
        this.birthDate = str7;
        this.firstName = str8;
        this.lastName = str9;
        this.hasSubscription = z;
        this.totalDownloads = num;
        this.remainingDays = num2;
        this.subscriptionPlan = subscriptionPlan;
    }
}
