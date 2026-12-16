package cu.picta.beta.data.local.dao;

import androidx.media3.common.MediaItem;
import cu.picta.beta.data.local.model.UserInteractionEntity;
import defpackage.rp6;
import defpackage.s16;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bg\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcu/picta/beta/data/local/dao/UserInteractionDao;", MediaItem.DEFAULT_MEDIA_ID, "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UserInteractionDao {
    Object a(UserInteractionEntity userInteractionEntity, s16 s16Var);

    Object b(int i, String str, s16 s16Var);

    Object c(int i, String str, long j, rp6 rp6Var);

    Object d(int i, String str, long j, rp6 rp6Var);
}
