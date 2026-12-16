package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.dt0;
import defpackage.mk3;
import defpackage.qs2;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003Jc\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcu/picta/beta/data/remote/model/IceStatsDto;", MediaItem.DEFAULT_MEDIA_ID, "admin", MediaItem.DEFAULT_MEDIA_ID, "host", "location", "serverId", "serverStart", "serverStartIso8601", "sources", MediaItem.DEFAULT_MEDIA_ID, "Lcu/picta/beta/data/remote/model/IcecastSourceDto;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getAdmin", "()Ljava/lang/String;", "getHost", "getLocation", "getServerId", "getServerStart", "getServerStartIso8601", "getSources", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", MediaItem.DEFAULT_MEDIA_ID, "toString", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IceStatsDto {
    public static final int $stable = 8;

    @dj5("admin")
    private final String admin;

    @dj5("host")
    private final String host;

    @dj5("location")
    private final String location;

    @dj5("server_id")
    private final String serverId;

    @dj5("server_start")
    private final String serverStart;

    @dj5("server_start_iso8601")
    private final String serverStartIso8601;

    @dj5("source")
    private final List<IcecastSourceDto> sources;

    public IceStatsDto(String str, String str2, String str3, String str4, String str5, String str6, List<IcecastSourceDto> list) {
        this.admin = str;
        this.host = str2;
        this.location = str3;
        this.serverId = str4;
        this.serverStart = str5;
        this.serverStartIso8601 = str6;
        this.sources = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IceStatsDto copy$default(IceStatsDto iceStatsDto, String str, String str2, String str3, String str4, String str5, String str6, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = iceStatsDto.admin;
        }
        if ((i & 2) != 0) {
            str2 = iceStatsDto.host;
        }
        if ((i & 4) != 0) {
            str3 = iceStatsDto.location;
        }
        if ((i & 8) != 0) {
            str4 = iceStatsDto.serverId;
        }
        if ((i & 16) != 0) {
            str5 = iceStatsDto.serverStart;
        }
        if ((i & 32) != 0) {
            str6 = iceStatsDto.serverStartIso8601;
        }
        if ((i & 64) != 0) {
            list = iceStatsDto.sources;
        }
        String str7 = str6;
        List list2 = list;
        String str8 = str5;
        String str9 = str3;
        return iceStatsDto.copy(str, str2, str9, str4, str8, str7, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAdmin() {
        return this.admin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getServerId() {
        return this.serverId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getServerStart() {
        return this.serverStart;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getServerStartIso8601() {
        return this.serverStartIso8601;
    }

    public final List<IcecastSourceDto> component7() {
        return this.sources;
    }

    public final IceStatsDto copy(String admin, String host, String location, String serverId, String serverStart, String serverStartIso8601, List<IcecastSourceDto> sources) {
        return new IceStatsDto(admin, host, location, serverId, serverStart, serverStartIso8601, sources);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IceStatsDto)) {
            return false;
        }
        IceStatsDto iceStatsDto = (IceStatsDto) other;
        return qs2.H(this.admin, iceStatsDto.admin) && qs2.H(this.host, iceStatsDto.host) && qs2.H(this.location, iceStatsDto.location) && qs2.H(this.serverId, iceStatsDto.serverId) && qs2.H(this.serverStart, iceStatsDto.serverStart) && qs2.H(this.serverStartIso8601, iceStatsDto.serverStartIso8601) && qs2.H(this.sources, iceStatsDto.sources);
    }

    public final String getAdmin() {
        return this.admin;
    }

    public final String getHost() {
        return this.host;
    }

    public final String getLocation() {
        return this.location;
    }

    public final String getServerId() {
        return this.serverId;
    }

    public final String getServerStart() {
        return this.serverStart;
    }

    public final String getServerStartIso8601() {
        return this.serverStartIso8601;
    }

    public final List<IcecastSourceDto> getSources() {
        return this.sources;
    }

    public int hashCode() {
        String str = this.admin;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.host;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.location;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.serverId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.serverStart;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.serverStartIso8601;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<IcecastSourceDto> list = this.sources;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str = this.admin;
        String str2 = this.host;
        String str3 = this.location;
        String str4 = this.serverId;
        String str5 = this.serverStart;
        String str6 = this.serverStartIso8601;
        List<IcecastSourceDto> list = this.sources;
        StringBuilder sbO = mk3.o("IceStatsDto(admin=", str, ", host=", str2, ", location=");
        dt0.x(sbO, str3, ", serverId=", str4, ", serverStart=");
        dt0.x(sbO, str5, ", serverStartIso8601=", str6, ", sources=");
        sbO.append(list);
        sbO.append(")");
        return sbO.toString();
    }
}
