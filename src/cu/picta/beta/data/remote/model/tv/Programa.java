package cu.picta.beta.data.remote.model.tv;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.mk3;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003Jm\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020)HÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006+"}, d2 = {"Lcu/picta/beta/data/remote/model/tv/Programa;", MediaItem.DEFAULT_MEDIA_ID, "amPm", MediaItem.DEFAULT_MEDIA_ID, "channelName", "description", "eventEndDateTime", "eventInitialDateTime", "extendedDescription", "horaInicio", "imageUrl", "title", "transmission", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAmPm", "()Ljava/lang/String;", "getChannelName", "getDescription", "getEventEndDateTime", "getEventInitialDateTime", "getExtendedDescription", "getHoraInicio", "getImageUrl", "getTitle", "getTransmission", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", MediaItem.DEFAULT_MEDIA_ID, "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Programa {
    public static final int $stable = 0;

    @dj5("amPm")
    private final String amPm;

    @dj5("channelName")
    private final String channelName;

    @dj5("description")
    private final String description;

    @dj5("eventEndDateTime")
    private final String eventEndDateTime;

    @dj5("eventInitialDateTime")
    private final String eventInitialDateTime;

    @dj5("extendedDescription")
    private final String extendedDescription;

    @dj5("horaInicio")
    private final String horaInicio;

    @dj5("image_url")
    private final String imageUrl;

    @dj5("title")
    private final String title;

    @dj5("transmission")
    private final String transmission;

    public Programa(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        dt0.v(str, str2, str3, str4, str5);
        dt0.v(str6, str7, str8, str9, str10);
        this.amPm = str;
        this.channelName = str2;
        this.description = str3;
        this.eventEndDateTime = str4;
        this.eventInitialDateTime = str5;
        this.extendedDescription = str6;
        this.horaInicio = str7;
        this.imageUrl = str8;
        this.title = str9;
        this.transmission = str10;
    }

    public static /* synthetic */ Programa copy$default(Programa programa, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, Object obj) {
        if ((i & 1) != 0) {
            str = programa.amPm;
        }
        if ((i & 2) != 0) {
            str2 = programa.channelName;
        }
        if ((i & 4) != 0) {
            str3 = programa.description;
        }
        if ((i & 8) != 0) {
            str4 = programa.eventEndDateTime;
        }
        if ((i & 16) != 0) {
            str5 = programa.eventInitialDateTime;
        }
        if ((i & 32) != 0) {
            str6 = programa.extendedDescription;
        }
        if ((i & 64) != 0) {
            str7 = programa.horaInicio;
        }
        if ((i & 128) != 0) {
            str8 = programa.imageUrl;
        }
        if ((i & 256) != 0) {
            str9 = programa.title;
        }
        if ((i & 512) != 0) {
            str10 = programa.transmission;
        }
        String str11 = str9;
        String str12 = str10;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        return programa.copy(str, str2, str3, str4, str15, str16, str13, str14, str11, str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAmPm() {
        return this.amPm;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTransmission() {
        return this.transmission;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getChannelName() {
        return this.channelName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEventEndDateTime() {
        return this.eventEndDateTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEventInitialDateTime() {
        return this.eventInitialDateTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getExtendedDescription() {
        return this.extendedDescription;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getHoraInicio() {
        return this.horaInicio;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final Programa copy(String amPm, String channelName, String description, String eventEndDateTime, String eventInitialDateTime, String extendedDescription, String horaInicio, String imageUrl, String title, String transmission) {
        dt0.v(amPm, channelName, description, eventEndDateTime, eventInitialDateTime);
        extendedDescription.getClass();
        horaInicio.getClass();
        imageUrl.getClass();
        title.getClass();
        transmission.getClass();
        return new Programa(amPm, channelName, description, eventEndDateTime, eventInitialDateTime, extendedDescription, horaInicio, imageUrl, title, transmission);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Programa)) {
            return false;
        }
        Programa programa = (Programa) other;
        return qs2.H(this.amPm, programa.amPm) && qs2.H(this.channelName, programa.channelName) && qs2.H(this.description, programa.description) && qs2.H(this.eventEndDateTime, programa.eventEndDateTime) && qs2.H(this.eventInitialDateTime, programa.eventInitialDateTime) && qs2.H(this.extendedDescription, programa.extendedDescription) && qs2.H(this.horaInicio, programa.horaInicio) && qs2.H(this.imageUrl, programa.imageUrl) && qs2.H(this.title, programa.title) && qs2.H(this.transmission, programa.transmission);
    }

    public final String getAmPm() {
        return this.amPm;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getEventEndDateTime() {
        return this.eventEndDateTime;
    }

    public final String getEventInitialDateTime() {
        return this.eventInitialDateTime;
    }

    public final String getExtendedDescription() {
        return this.extendedDescription;
    }

    public final String getHoraInicio() {
        return this.horaInicio;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTransmission() {
        return this.transmission;
    }

    public int hashCode() {
        return this.transmission.hashCode() + sn3.k(this.title, sn3.k(this.imageUrl, sn3.k(this.horaInicio, sn3.k(this.extendedDescription, sn3.k(this.eventInitialDateTime, sn3.k(this.eventEndDateTime, sn3.k(this.description, sn3.k(this.channelName, this.amPm.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        String str = this.amPm;
        String str2 = this.channelName;
        String str3 = this.description;
        String str4 = this.eventEndDateTime;
        String str5 = this.eventInitialDateTime;
        String str6 = this.extendedDescription;
        String str7 = this.horaInicio;
        String str8 = this.imageUrl;
        String str9 = this.title;
        String str10 = this.transmission;
        StringBuilder sbO = mk3.o("Programa(amPm=", str, ", channelName=", str2, ", description=");
        dt0.x(sbO, str3, ", eventEndDateTime=", str4, ", eventInitialDateTime=");
        dt0.x(sbO, str5, ", extendedDescription=", str6, ", horaInicio=");
        dt0.x(sbO, str7, ", imageUrl=", str8, ", title=");
        sbO.append(str9);
        sbO.append(", transmission=");
        sbO.append(str10);
        sbO.append(")");
        return sbO.toString();
    }
}
