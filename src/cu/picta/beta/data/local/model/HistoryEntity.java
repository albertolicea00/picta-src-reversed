package cu.picta.beta.data.local.model;

import androidx.media3.common.MediaItem;
import defpackage.dt0;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcu/picta/beta/data/local/model/HistoryEntity;", MediaItem.DEFAULT_MEDIA_ID, "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HistoryEntity {
    public final long a;
    public final int b;
    public final int c;
    public final long d;
    public final String e;
    public final String f;
    public final long g;
    public final String h;
    public final long i;

    public HistoryEntity(long j, int i, int i2, long j2, String str, String str2, long j3, String str3, long j4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = j2;
        this.e = str;
        this.f = str2;
        this.g = j3;
        this.h = str3;
        this.i = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HistoryEntity)) {
            return false;
        }
        HistoryEntity historyEntity = (HistoryEntity) obj;
        return this.a == historyEntity.a && this.b == historyEntity.b && this.c == historyEntity.c && this.d == historyEntity.d && qs2.H(this.e, historyEntity.e) && qs2.H(this.f, historyEntity.f) && this.g == historyEntity.g && qs2.H(this.h, historyEntity.h) && this.i == historyEntity.i;
    }

    public final int hashCode() {
        return Long.hashCode(this.i) + sn3.k(this.h, sn3.h(sn3.k(this.f, sn3.k(this.e, sn3.h(dt0.d(this.c, dt0.d(this.b, Long.hashCode(this.a) * 31, 31), 31), 31, this.d), 31), 31), 31, this.g), 31);
    }

    public final String toString() {
        return "HistoryEntity(id=" + this.a + ", userId=" + this.b + ", videoId=" + this.c + ", timestamp=" + this.d + ", videoTitle=" + this.e + ", videoThumbnail=" + this.f + ", videoDuration=" + this.g + ", videoUrl=" + this.h + ", playbackPosition=" + this.i + ")";
    }
}
