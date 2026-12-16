package cu.picta.beta.data.remote.model.auth;

import androidx.media3.common.MediaItem;
import defpackage.dt0;
import defpackage.i61;
import defpackage.mk3;
import defpackage.qs2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J[\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcu/picta/beta/data/remote/model/auth/EditUserRequest;", MediaItem.DEFAULT_MEDIA_ID, "avatar", MediaItem.DEFAULT_MEDIA_ID, "first_name", "last_name", "fecha_nacimiento", "phone_number", "email", "country_code", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAvatar", "()Ljava/lang/String;", "getFirst_name", "getLast_name", "getFecha_nacimiento", "getPhone_number", "getEmail", "getCountry_code", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", MediaItem.DEFAULT_MEDIA_ID, "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EditUserRequest {
    public static final int $stable = 0;
    private final String avatar;
    private final String country_code;
    private final String email;
    private final String fecha_nacimiento;
    private final String first_name;
    private final String last_name;
    private final String phone_number;

    public /* synthetic */ EditUserRequest(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, i61 i61Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? "+53" : str7);
    }

    public static /* synthetic */ EditUserRequest copy$default(EditUserRequest editUserRequest, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = editUserRequest.avatar;
        }
        if ((i & 2) != 0) {
            str2 = editUserRequest.first_name;
        }
        if ((i & 4) != 0) {
            str3 = editUserRequest.last_name;
        }
        if ((i & 8) != 0) {
            str4 = editUserRequest.fecha_nacimiento;
        }
        if ((i & 16) != 0) {
            str5 = editUserRequest.phone_number;
        }
        if ((i & 32) != 0) {
            str6 = editUserRequest.email;
        }
        if ((i & 64) != 0) {
            str7 = editUserRequest.country_code;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return editUserRequest.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFirst_name() {
        return this.first_name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLast_name() {
        return this.last_name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFecha_nacimiento() {
        return this.fecha_nacimiento;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPhone_number() {
        return this.phone_number;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCountry_code() {
        return this.country_code;
    }

    public final EditUserRequest copy(String avatar, String first_name, String last_name, String fecha_nacimiento, String phone_number, String email, String country_code) {
        country_code.getClass();
        return new EditUserRequest(avatar, first_name, last_name, fecha_nacimiento, phone_number, email, country_code);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditUserRequest)) {
            return false;
        }
        EditUserRequest editUserRequest = (EditUserRequest) other;
        return qs2.H(this.avatar, editUserRequest.avatar) && qs2.H(this.first_name, editUserRequest.first_name) && qs2.H(this.last_name, editUserRequest.last_name) && qs2.H(this.fecha_nacimiento, editUserRequest.fecha_nacimiento) && qs2.H(this.phone_number, editUserRequest.phone_number) && qs2.H(this.email, editUserRequest.email) && qs2.H(this.country_code, editUserRequest.country_code);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getCountry_code() {
        return this.country_code;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getFecha_nacimiento() {
        return this.fecha_nacimiento;
    }

    public final String getFirst_name() {
        return this.first_name;
    }

    public final String getLast_name() {
        return this.last_name;
    }

    public final String getPhone_number() {
        return this.phone_number;
    }

    public int hashCode() {
        String str = this.avatar;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.first_name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.last_name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.fecha_nacimiento;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.phone_number;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.email;
        return this.country_code.hashCode() + ((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.avatar;
        String str2 = this.first_name;
        String str3 = this.last_name;
        String str4 = this.fecha_nacimiento;
        String str5 = this.phone_number;
        String str6 = this.email;
        String str7 = this.country_code;
        StringBuilder sbO = mk3.o("EditUserRequest(avatar=", str, ", first_name=", str2, ", last_name=");
        dt0.x(sbO, str3, ", fecha_nacimiento=", str4, ", phone_number=");
        dt0.x(sbO, str5, ", email=", str6, ", country_code=");
        return mk3.l(sbO, str7, ")");
    }

    public EditUserRequest(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        str7.getClass();
        this.avatar = str;
        this.first_name = str2;
        this.last_name = str3;
        this.fecha_nacimiento = str4;
        this.phone_number = str5;
        this.email = str6;
        this.country_code = str7;
    }

    public EditUserRequest() {
        this(null, null, null, null, null, null, null, 127, null);
    }
}
