package cu.picta.beta.data.remote.model.auth;

import androidx.media3.common.MediaItem;
import defpackage.dt0;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.ri6;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u000b\u0012\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u000bHÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u008f\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0014\u00102\u001a\u00020\u000b2\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00104\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00105\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u00066"}, d2 = {"Lcu/picta/beta/data/remote/model/auth/RegisterResponse;", MediaItem.DEFAULT_MEDIA_ID, "id", MediaItem.DEFAULT_MEDIA_ID, "avatar", MediaItem.DEFAULT_MEDIA_ID, "phone_number", "email", "username", "date_joined", "registrado", MediaItem.DEFAULT_MEDIA_ID, "first_surname", "second_surname", "baja", "fecha_nacimiento", "has_subscription", "total_downloads", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZI)V", "getId", "()I", "getAvatar", "()Ljava/lang/String;", "getPhone_number", "getEmail", "getUsername", "getDate_joined", "getRegistrado", "()Z", "getFirst_surname", "getSecond_surname", "getBaja", "getFecha_nacimiento", "getHas_subscription", "getTotal_downloads", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RegisterResponse {
    public static final int $stable = 0;
    private final String avatar;
    private final boolean baja;
    private final String date_joined;
    private final String email;
    private final String fecha_nacimiento;
    private final String first_surname;
    private final boolean has_subscription;
    private final int id;
    private final String phone_number;
    private final boolean registrado;
    private final String second_surname;
    private final int total_downloads;
    private final String username;

    public RegisterResponse(int i, String str, String str2, String str3, String str4, String str5, boolean z, String str6, String str7, boolean z2, String str8, boolean z3, int i2) {
        dt0.v(str2, str4, str5, str6, str7);
        str8.getClass();
        this.id = i;
        this.avatar = str;
        this.phone_number = str2;
        this.email = str3;
        this.username = str4;
        this.date_joined = str5;
        this.registrado = z;
        this.first_surname = str6;
        this.second_surname = str7;
        this.baja = z2;
        this.fecha_nacimiento = str8;
        this.has_subscription = z3;
        this.total_downloads = i2;
    }

    public static /* synthetic */ RegisterResponse copy$default(RegisterResponse registerResponse, int i, String str, String str2, String str3, String str4, String str5, boolean z, String str6, String str7, boolean z2, String str8, boolean z3, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = registerResponse.id;
        }
        return registerResponse.copy(i, (i3 & 2) != 0 ? registerResponse.avatar : str, (i3 & 4) != 0 ? registerResponse.phone_number : str2, (i3 & 8) != 0 ? registerResponse.email : str3, (i3 & 16) != 0 ? registerResponse.username : str4, (i3 & 32) != 0 ? registerResponse.date_joined : str5, (i3 & 64) != 0 ? registerResponse.registrado : z, (i3 & 128) != 0 ? registerResponse.first_surname : str6, (i3 & 256) != 0 ? registerResponse.second_surname : str7, (i3 & 512) != 0 ? registerResponse.baja : z2, (i3 & 1024) != 0 ? registerResponse.fecha_nacimiento : str8, (i3 & 2048) != 0 ? registerResponse.has_subscription : z3, (i3 & 4096) != 0 ? registerResponse.total_downloads : i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getBaja() {
        return this.baja;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getFecha_nacimiento() {
        return this.fecha_nacimiento;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getHas_subscription() {
        return this.has_subscription;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getTotal_downloads() {
        return this.total_downloads;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPhone_number() {
        return this.phone_number;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDate_joined() {
        return this.date_joined;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getRegistrado() {
        return this.registrado;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFirst_surname() {
        return this.first_surname;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSecond_surname() {
        return this.second_surname;
    }

    public final RegisterResponse copy(int id, String avatar, String phone_number, String email, String username, String date_joined, boolean registrado, String first_surname, String second_surname, boolean baja, String fecha_nacimiento, boolean has_subscription, int total_downloads) {
        dt0.v(phone_number, username, date_joined, first_surname, second_surname);
        fecha_nacimiento.getClass();
        return new RegisterResponse(id, avatar, phone_number, email, username, date_joined, registrado, first_surname, second_surname, baja, fecha_nacimiento, has_subscription, total_downloads);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegisterResponse)) {
            return false;
        }
        RegisterResponse registerResponse = (RegisterResponse) other;
        return this.id == registerResponse.id && qs2.H(this.avatar, registerResponse.avatar) && qs2.H(this.phone_number, registerResponse.phone_number) && qs2.H(this.email, registerResponse.email) && qs2.H(this.username, registerResponse.username) && qs2.H(this.date_joined, registerResponse.date_joined) && this.registrado == registerResponse.registrado && qs2.H(this.first_surname, registerResponse.first_surname) && qs2.H(this.second_surname, registerResponse.second_surname) && this.baja == registerResponse.baja && qs2.H(this.fecha_nacimiento, registerResponse.fecha_nacimiento) && this.has_subscription == registerResponse.has_subscription && this.total_downloads == registerResponse.total_downloads;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final boolean getBaja() {
        return this.baja;
    }

    public final String getDate_joined() {
        return this.date_joined;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getFecha_nacimiento() {
        return this.fecha_nacimiento;
    }

    public final String getFirst_surname() {
        return this.first_surname;
    }

    public final boolean getHas_subscription() {
        return this.has_subscription;
    }

    public final int getId() {
        return this.id;
    }

    public final String getPhone_number() {
        return this.phone_number;
    }

    public final boolean getRegistrado() {
        return this.registrado;
    }

    public final String getSecond_surname() {
        return this.second_surname;
    }

    public final int getTotal_downloads() {
        return this.total_downloads;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        String str = this.avatar;
        int iK = sn3.k(this.phone_number, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.email;
        return Integer.hashCode(this.total_downloads) + ri6.a(sn3.k(this.fecha_nacimiento, ri6.a(sn3.k(this.second_surname, sn3.k(this.first_surname, ri6.a(sn3.k(this.date_joined, sn3.k(this.username, (iK + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31), 31, this.registrado), 31), 31), 31, this.baja), 31), 31, this.has_subscription);
    }

    public String toString() {
        int i = this.id;
        String str = this.avatar;
        String str2 = this.phone_number;
        String str3 = this.email;
        String str4 = this.username;
        String str5 = this.date_joined;
        boolean z = this.registrado;
        String str6 = this.first_surname;
        String str7 = this.second_surname;
        boolean z2 = this.baja;
        String str8 = this.fecha_nacimiento;
        boolean z3 = this.has_subscription;
        int i2 = this.total_downloads;
        StringBuilder sbM = mk3.m("RegisterResponse(id=", ", avatar=", i, str, ", phone_number=");
        dt0.x(sbM, str2, ", email=", str3, ", username=");
        dt0.x(sbM, str4, ", date_joined=", str5, ", registrado=");
        sbM.append(z);
        sbM.append(", first_surname=");
        sbM.append(str6);
        sbM.append(", second_surname=");
        sbM.append(str7);
        sbM.append(", baja=");
        sbM.append(z2);
        sbM.append(", fecha_nacimiento=");
        sbM.append(str8);
        sbM.append(", has_subscription=");
        sbM.append(z3);
        sbM.append(", total_downloads=");
        return dt0.p(sbM, i2, ")");
    }
}
