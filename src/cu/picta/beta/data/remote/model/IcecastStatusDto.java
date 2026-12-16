package cu.picta.beta.data.remote.model;

import androidx.media3.common.MediaItem;
import defpackage.dj5;
import defpackage.qs2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcu/picta/beta/data/remote/model/IcecastStatusDto;", MediaItem.DEFAULT_MEDIA_ID, "iceStats", "Lcu/picta/beta/data/remote/model/IceStatsDto;", "<init>", "(Lcu/picta/beta/data/remote/model/IceStatsDto;)V", "getIceStats", "()Lcu/picta/beta/data/remote/model/IceStatsDto;", "component1", "copy", "equals", MediaItem.DEFAULT_MEDIA_ID, "other", "hashCode", MediaItem.DEFAULT_MEDIA_ID, "toString", MediaItem.DEFAULT_MEDIA_ID, "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IcecastStatusDto {
    public static final int $stable = 8;

    @dj5("icestats")
    private final IceStatsDto iceStats;

    public IcecastStatusDto(IceStatsDto iceStatsDto) {
        iceStatsDto.getClass();
        this.iceStats = iceStatsDto;
    }

    public static /* synthetic */ IcecastStatusDto copy$default(IcecastStatusDto icecastStatusDto, IceStatsDto iceStatsDto, int i, Object obj) {
        if ((i & 1) != 0) {
            iceStatsDto = icecastStatusDto.iceStats;
        }
        return icecastStatusDto.copy(iceStatsDto);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IceStatsDto getIceStats() {
        return this.iceStats;
    }

    public final IcecastStatusDto copy(IceStatsDto iceStats) {
        iceStats.getClass();
        return new IcecastStatusDto(iceStats);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof IcecastStatusDto) && qs2.H(this.iceStats, ((IcecastStatusDto) other).iceStats);
    }

    public final IceStatsDto getIceStats() {
        return this.iceStats;
    }

    public int hashCode() {
        return this.iceStats.hashCode();
    }

    public String toString() {
        return "IcecastStatusDto(iceStats=" + this.iceStats + ")";
    }
}
