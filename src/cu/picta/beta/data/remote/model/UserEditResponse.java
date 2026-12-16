package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.ri6;
import defpackage.sn3;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b=\b\u0087\b\u0018\u00002\u00020\u0001BÏ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0005\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\r\u0012\u000e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f\u0012\u0006\u0010\u001d\u001a\u00020\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\t\u0010C\u001a\u00020\rHÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\t\u0010F\u001a\u00020\u0005HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0005HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0019HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\rHÆ\u0003J\u0011\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fHÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003Jÿ\u0001\u0010Q\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\r2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f2\b\b\u0002\u0010\u001d\u001a\u00020\u0003HÆ\u0001J\u0014\u0010R\u001a\u00020\u00052\b\u0010S\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010T\u001a\u00020\rHÖ\u0081\u0004J\n\u0010U\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010!R\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0016\u0010\u000e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010#R\u0016\u0010\u000f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0016\u0010\u0010\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010#R\u0016\u0010\u0011\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010#R\u0016\u0010\u0012\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010#R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0016\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010!R\u0016\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010!R\u0016\u0010\u0016\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010#R\u0016\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010!R\u0016\u0010\u0018\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0016\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010!R\u0016\u0010\u001b\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010-R\u001e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010*R\u0016\u0010\u001d\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010!¨\u0006V"}, d2 = {"Lcu/picta/beta/data/remote/model/UserEditResponse;", MediaItem.DEFAULT_MEDIA_ID, "avatar", MediaItem.DEFAULT_MEDIA_ID, "baja", MediaItem.DEFAULT_MEDIA_ID, "dateJoined", "email", "fechaNacimiento", "firstName", "firstSurname", "groups", MediaItem.DEFAULT_MEDIA_ID, MediaItem.DEFAULT_MEDIA_ID, "hasSubscription", "id", "isActive", "isStaff", "isSuperuser", "lastLogin", "lastName", "phoneNumber", "registrado", "secondSurname", "subscriptionPlan", "Lcu/picta/beta/data/remote/model/SubscriptionPlan;", "theme", "totalDownloads", "userPermissions", "username", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZIZZZLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcu/picta/beta/data/remote/model/SubscriptionPlan;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;)V", "getAvatar", "()Ljava/lang/String;", "getBaja", "()Z", "getDateJoined", "getEmail", "getFechaNacimiento", "getFirstName", "getFirstSurname", "getGroups", "()Ljava/util/List;", "getHasSubscription", "getId", "()I", "getLastLogin", "()Ljava/lang/Object;", "getLastName", "getPhoneNumber", "getRegistrado", "getSecondSurname", "getSubscriptionPlan", "()Lcu/picta/beta/data/remote/model/SubscriptionPlan;", "getTheme", "getTotalDownloads", "getUserPermissions", "getUsername", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UserEditResponse {
    public static final int $stable = 8;

    @dj5("avatar")
    private final String avatar;

    @dj5("baja")
    private final boolean baja;

    @dj5("date_joined")
    private final String dateJoined;

    @dj5("email")
    private final String email;

    @dj5("fecha_nacimiento")
    private final String fechaNacimiento;

    @dj5("first_name")
    private final String firstName;

    @dj5("first_surname")
    private final String firstSurname;

    @dj5("groups")
    private final List<Integer> groups;

    @dj5("has_subscription")
    private final boolean hasSubscription;

    @dj5("id")
    private final int id;

    @dj5("is_active")
    private final boolean isActive;

    @dj5("is_staff")
    private final boolean isStaff;

    @dj5("is_superuser")
    private final boolean isSuperuser;

    @dj5("last_login")
    private final Object lastLogin;

    @dj5("last_name")
    private final String lastName;

    @dj5("phone_number")
    private final String phoneNumber;

    @dj5("registrado")
    private final boolean registrado;

    @dj5("second_surname")
    private final String secondSurname;

    @dj5("subscription_plan")
    private final SubscriptionPlan subscriptionPlan;

    @dj5("theme")
    private final String theme;

    @dj5("total_downloads")
    private final int totalDownloads;

    @dj5("user_permissions")
    private final List<Object> userPermissions;

    @dj5("username")
    private final String username;

    public UserEditResponse(String str, boolean z, String str2, String str3, String str4, String str5, String str6, List<Integer> list, boolean z2, int i, boolean z3, boolean z4, boolean z5, Object obj, String str7, String str8, boolean z6, String str9, SubscriptionPlan subscriptionPlan, String str10, int i2, List<? extends Object> list2, String str11) {
        dt0.v(str, str2, str3, str4, str5);
        str6.getClass();
        list.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        subscriptionPlan.getClass();
        str10.getClass();
        list2.getClass();
        str11.getClass();
        this.avatar = str;
        this.baja = z;
        this.dateJoined = str2;
        this.email = str3;
        this.fechaNacimiento = str4;
        this.firstName = str5;
        this.firstSurname = str6;
        this.groups = list;
        this.hasSubscription = z2;
        this.id = i;
        this.isActive = z3;
        this.isStaff = z4;
        this.isSuperuser = z5;
        this.lastLogin = obj;
        this.lastName = str7;
        this.phoneNumber = str8;
        this.registrado = z6;
        this.secondSurname = str9;
        this.subscriptionPlan = subscriptionPlan;
        this.theme = str10;
        this.totalDownloads = i2;
        this.userPermissions = list2;
        this.username = str11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserEditResponse copy$default(UserEditResponse userEditResponse, String str, boolean z, String str2, String str3, String str4, String str5, String str6, List list, boolean z2, int i, boolean z3, boolean z4, boolean z5, Object obj, String str7, String str8, boolean z6, String str9, SubscriptionPlan subscriptionPlan, String str10, int i2, List list2, String str11, int i3, Object obj2) {
        String str12;
        List list3;
        String str13 = (i3 & 1) != 0 ? userEditResponse.avatar : str;
        boolean z7 = (i3 & 2) != 0 ? userEditResponse.baja : z;
        String str14 = (i3 & 4) != 0 ? userEditResponse.dateJoined : str2;
        String str15 = (i3 & 8) != 0 ? userEditResponse.email : str3;
        String str16 = (i3 & 16) != 0 ? userEditResponse.fechaNacimiento : str4;
        String str17 = (i3 & 32) != 0 ? userEditResponse.firstName : str5;
        String str18 = (i3 & 64) != 0 ? userEditResponse.firstSurname : str6;
        List list4 = (i3 & 128) != 0 ? userEditResponse.groups : list;
        boolean z8 = (i3 & 256) != 0 ? userEditResponse.hasSubscription : z2;
        int i4 = (i3 & 512) != 0 ? userEditResponse.id : i;
        boolean z9 = (i3 & 1024) != 0 ? userEditResponse.isActive : z3;
        boolean z10 = (i3 & 2048) != 0 ? userEditResponse.isStaff : z4;
        boolean z11 = (i3 & 4096) != 0 ? userEditResponse.isSuperuser : z5;
        Object obj3 = (i3 & 8192) != 0 ? userEditResponse.lastLogin : obj;
        String str19 = str13;
        String str20 = (i3 & 16384) != 0 ? userEditResponse.lastName : str7;
        String str21 = (i3 & 32768) != 0 ? userEditResponse.phoneNumber : str8;
        boolean z12 = (i3 & 65536) != 0 ? userEditResponse.registrado : z6;
        String str22 = (i3 & 131072) != 0 ? userEditResponse.secondSurname : str9;
        SubscriptionPlan subscriptionPlan2 = (i3 & 262144) != 0 ? userEditResponse.subscriptionPlan : subscriptionPlan;
        String str23 = (i3 & 524288) != 0 ? userEditResponse.theme : str10;
        int i5 = (i3 & 1048576) != 0 ? userEditResponse.totalDownloads : i2;
        List list5 = (i3 & 2097152) != 0 ? userEditResponse.userPermissions : list2;
        if ((i3 & 4194304) != 0) {
            list3 = list5;
            str12 = userEditResponse.username;
        } else {
            str12 = str11;
            list3 = list5;
        }
        return userEditResponse.copy(str19, z7, str14, str15, str16, str17, str18, list4, z8, i4, z9, z10, z11, obj3, str20, str21, z12, str22, subscriptionPlan2, str23, i5, list3, str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsStaff() {
        return this.isStaff;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsSuperuser() {
        return this.isSuperuser;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Object getLastLogin() {
        return this.lastLogin;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getRegistrado() {
        return this.registrado;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getSecondSurname() {
        return this.secondSurname;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final SubscriptionPlan getSubscriptionPlan() {
        return this.subscriptionPlan;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getBaja() {
        return this.baja;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getTheme() {
        return this.theme;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getTotalDownloads() {
        return this.totalDownloads;
    }

    public final List<Object> component22() {
        return this.userPermissions;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDateJoined() {
        return this.dateJoined;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFechaNacimiento() {
        return this.fechaNacimiento;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFirstSurname() {
        return this.firstSurname;
    }

    public final List<Integer> component8() {
        return this.groups;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getHasSubscription() {
        return this.hasSubscription;
    }

    public final UserEditResponse copy(String avatar, boolean baja, String dateJoined, String email, String fechaNacimiento, String firstName, String firstSurname, List<Integer> groups, boolean hasSubscription, int id, boolean isActive, boolean isStaff, boolean isSuperuser, Object lastLogin, String lastName, String phoneNumber, boolean registrado, String secondSurname, SubscriptionPlan subscriptionPlan, String theme, int totalDownloads, List<? extends Object> userPermissions, String username) {
        dt0.v(avatar, dateJoined, email, fechaNacimiento, firstName);
        firstSurname.getClass();
        groups.getClass();
        lastName.getClass();
        phoneNumber.getClass();
        secondSurname.getClass();
        subscriptionPlan.getClass();
        theme.getClass();
        userPermissions.getClass();
        username.getClass();
        return new UserEditResponse(avatar, baja, dateJoined, email, fechaNacimiento, firstName, firstSurname, groups, hasSubscription, id, isActive, isStaff, isSuperuser, lastLogin, lastName, phoneNumber, registrado, secondSurname, subscriptionPlan, theme, totalDownloads, userPermissions, username);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserEditResponse)) {
            return false;
        }
        UserEditResponse userEditResponse = (UserEditResponse) other;
        return qs2.H(this.avatar, userEditResponse.avatar) && this.baja == userEditResponse.baja && qs2.H(this.dateJoined, userEditResponse.dateJoined) && qs2.H(this.email, userEditResponse.email) && qs2.H(this.fechaNacimiento, userEditResponse.fechaNacimiento) && qs2.H(this.firstName, userEditResponse.firstName) && qs2.H(this.firstSurname, userEditResponse.firstSurname) && qs2.H(this.groups, userEditResponse.groups) && this.hasSubscription == userEditResponse.hasSubscription && this.id == userEditResponse.id && this.isActive == userEditResponse.isActive && this.isStaff == userEditResponse.isStaff && this.isSuperuser == userEditResponse.isSuperuser && qs2.H(this.lastLogin, userEditResponse.lastLogin) && qs2.H(this.lastName, userEditResponse.lastName) && qs2.H(this.phoneNumber, userEditResponse.phoneNumber) && this.registrado == userEditResponse.registrado && qs2.H(this.secondSurname, userEditResponse.secondSurname) && qs2.H(this.subscriptionPlan, userEditResponse.subscriptionPlan) && qs2.H(this.theme, userEditResponse.theme) && this.totalDownloads == userEditResponse.totalDownloads && qs2.H(this.userPermissions, userEditResponse.userPermissions) && qs2.H(this.username, userEditResponse.username);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final boolean getBaja() {
        return this.baja;
    }

    public final String getDateJoined() {
        return this.dateJoined;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getFechaNacimiento() {
        return this.fechaNacimiento;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getFirstSurname() {
        return this.firstSurname;
    }

    public final List<Integer> getGroups() {
        return this.groups;
    }

    public final boolean getHasSubscription() {
        return this.hasSubscription;
    }

    public final int getId() {
        return this.id;
    }

    public final Object getLastLogin() {
        return this.lastLogin;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final boolean getRegistrado() {
        return this.registrado;
    }

    public final String getSecondSurname() {
        return this.secondSurname;
    }

    public final SubscriptionPlan getSubscriptionPlan() {
        return this.subscriptionPlan;
    }

    public final String getTheme() {
        return this.theme;
    }

    public final int getTotalDownloads() {
        return this.totalDownloads;
    }

    public final List<Object> getUserPermissions() {
        return this.userPermissions;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        int iA = ri6.a(ri6.a(ri6.a(dt0.d(this.id, ri6.a(sn3.i(sn3.k(this.firstSurname, sn3.k(this.firstName, sn3.k(this.fechaNacimiento, sn3.k(this.email, sn3.k(this.dateJoined, ri6.a(this.avatar.hashCode() * 31, 31, this.baja), 31), 31), 31), 31), 31), 31, this.groups), 31, this.hasSubscription), 31), 31, this.isActive), 31, this.isStaff), 31, this.isSuperuser);
        Object obj = this.lastLogin;
        return this.username.hashCode() + sn3.i(dt0.d(this.totalDownloads, sn3.k(this.theme, (this.subscriptionPlan.hashCode() + sn3.k(this.secondSurname, ri6.a(sn3.k(this.phoneNumber, sn3.k(this.lastName, (iA + (obj == null ? 0 : obj.hashCode())) * 31, 31), 31), 31, this.registrado), 31)) * 31, 31), 31), 31, this.userPermissions);
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public final boolean isStaff() {
        return this.isStaff;
    }

    public final boolean isSuperuser() {
        return this.isSuperuser;
    }

    public String toString() {
        String str = this.avatar;
        boolean z = this.baja;
        String str2 = this.dateJoined;
        String str3 = this.email;
        String str4 = this.fechaNacimiento;
        String str5 = this.firstName;
        String str6 = this.firstSurname;
        List<Integer> list = this.groups;
        boolean z2 = this.hasSubscription;
        int i = this.id;
        boolean z3 = this.isActive;
        boolean z4 = this.isStaff;
        boolean z5 = this.isSuperuser;
        Object obj = this.lastLogin;
        String str7 = this.lastName;
        String str8 = this.phoneNumber;
        boolean z6 = this.registrado;
        String str9 = this.secondSurname;
        SubscriptionPlan subscriptionPlan = this.subscriptionPlan;
        String str10 = this.theme;
        int i2 = this.totalDownloads;
        List<Object> list2 = this.userPermissions;
        String str11 = this.username;
        StringBuilder sb = new StringBuilder("UserEditResponse(avatar=");
        sb.append(str);
        sb.append(", baja=");
        sb.append(z);
        sb.append(", dateJoined=");
        dt0.x(sb, str2, ", email=", str3, ", fechaNacimiento=");
        dt0.x(sb, str4, ", firstName=", str5, ", firstSurname=");
        sb.append(str6);
        sb.append(", groups=");
        sb.append(list);
        sb.append(", hasSubscription=");
        sb.append(z2);
        sb.append(", id=");
        sb.append(i);
        sb.append(", isActive=");
        sb.append(z3);
        sb.append(", isStaff=");
        sb.append(z4);
        sb.append(", isSuperuser=");
        sb.append(z5);
        sb.append(", lastLogin=");
        sb.append(obj);
        sb.append(", lastName=");
        dt0.x(sb, str7, ", phoneNumber=", str8, ", registrado=");
        sb.append(z6);
        sb.append(", secondSurname=");
        sb.append(str9);
        sb.append(", subscriptionPlan=");
        sb.append(subscriptionPlan);
        sb.append(", theme=");
        sb.append(str10);
        sb.append(", totalDownloads=");
        sb.append(i2);
        sb.append(", userPermissions=");
        sb.append(list2);
        sb.append(", username=");
        return mk3.l(sb, str11, ")");
    }
}
