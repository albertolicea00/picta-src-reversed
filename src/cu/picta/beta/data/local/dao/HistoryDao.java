package cu.picta.beta.data.local.dao;

import androidx.media3.common.MediaItem;
import cu.picta.beta.data.local.model.HistoryEntity;
import defpackage.dw0;
import defpackage.dx0;
import defpackage.im4;
import defpackage.kt;
import defpackage.m90;
import defpackage.nn6;
import defpackage.s16;
import defpackage.tx0;
import defpackage.wd2;
import defpackage.y40;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bg\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcu/picta/beta/data/local/dao/HistoryDao;", MediaItem.DEFAULT_MEDIA_ID, "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface HistoryDao {
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    static Object e(HistoryDao historyDao, int i, int i2, long j, long j2, dw0 dw0Var) {
        wd2 wd2Var;
        if (dw0Var instanceof wd2) {
            wd2Var = (wd2) dw0Var;
            int i3 = wd2Var.u;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                wd2Var.u = i3 - Integer.MIN_VALUE;
            } else {
                wd2Var = new wd2(historyDao, dw0Var);
            }
        } else {
            wd2Var = new wd2(historyDao, dw0Var);
        }
        wd2 wd2Var2 = wd2Var;
        Object objH = wd2Var2.s;
        int i4 = wd2Var2.u;
        nn6 nn6Var = nn6.a;
        tx0 tx0Var = tx0.k;
        if (i4 == 0) {
            dx0.I(objH);
            wd2Var2.n = historyDao;
            wd2Var2.o = i;
            wd2Var2.p = i2;
            wd2Var2.q = j;
            wd2Var2.r = j2;
            wd2Var2.u = 1;
            objH = historyDao.h(i, i2, wd2Var2);
            if (objH != tx0Var) {
            }
            return tx0Var;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                dx0.I(objH);
                return nn6Var;
            }
            y40.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j2 = wd2Var2.r;
        j = wd2Var2.q;
        i2 = wd2Var2.p;
        i = wd2Var2.o;
        historyDao = wd2Var2.n;
        dx0.I(objH);
        if (((Number) objH).intValue() > 0) {
            wd2Var2.n = null;
            wd2Var2.o = i;
            wd2Var2.p = i2;
            wd2Var2.q = j;
            wd2Var2.r = j2;
            wd2Var2.u = 2;
            if (historyDao.a(i, i2, j, j2, wd2Var2) == tx0Var) {
                return tx0Var;
            }
        }
        return nn6Var;
    }

    Object a(int i, int i2, long j, long j2, wd2 wd2Var);

    default Object b(int i, int i2, long j, long j2, dw0 dw0Var) {
        return e(this, i, i2, j, j2, dw0Var);
    }

    Object c(HistoryEntity historyEntity, m90 m90Var);

    Object d(int i, int i2, s16 s16Var);

    Object f(int i, kt ktVar);

    Object h(int i, int i2, wd2 wd2Var);

    Object i(int i, int i2, im4 im4Var);
}
