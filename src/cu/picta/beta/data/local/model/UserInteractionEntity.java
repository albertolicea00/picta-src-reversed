package cu.picta.beta.data.local.model;

import androidx.media3.common.MediaItem;
import defpackage.dt0;
import defpackage.qs2;
import defpackage.ri6;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcu/picta/beta/data/local/model/UserInteractionEntity;", MediaItem.DEFAULT_MEDIA_ID, "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UserInteractionEntity {
    public final long a;
    public final int b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final long f;
    public final Long g;

    public /* synthetic */ UserInteractionEntity(int i, String str, long j, Long l, int i2) {
        this(0L, i, str, (i2 & 8) == 0, (i2 & 16) == 0, (i2 & 32) != 0 ? System.currentTimeMillis() : j, (i2 & 64) != 0 ? null : l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserInteractionEntity)) {
            return false;
        }
        UserInteractionEntity userInteractionEntity = (UserInteractionEntity) obj;
        return this.a == userInteractionEntity.a && this.b == userInteractionEntity.b && qs2.H(this.c, userInteractionEntity.c) && this.d == userInteractionEntity.d && this.e == userInteractionEntity.e && this.f == userInteractionEntity.f && qs2.H(this.g, userInteractionEntity.g);
    }

    public final int hashCode() {
        int iH = sn3.h(ri6.a(ri6.a(sn3.k(this.c, dt0.d(this.b, Long.hashCode(this.a) * 31, 31), 31), 31, this.d), 31, this.e), 31, this.f);
        Long l = this.g;
        return iH + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "UserInteractionEntity(id=" + this.a + ", publicacionId=" + this.b + ", userName=" + this.c + ", hasVisited=" + this.d + ", hasPlayed=" + this.e + ", lastVisitTimestamp=" + this.f + ", lastPlayTimestamp=" + this.g + ")";
    }

    public UserInteractionEntity(long j, int i, String str, boolean z, boolean z2, long j2, Long l) {
        str.getClass();
        this.a = j;
        this.b = i;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = j2;
        this.g = l;
    }
}
