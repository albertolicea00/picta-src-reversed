package cu.picta.beta.data.local.database;

import cu.picta.beta.data.local.dao.DownloadDao;
import cu.picta.beta.data.local.dao.HistoryDao;
import cu.picta.beta.data.local.dao.UserInteractionDao;
import cu.picta.beta.data.local.database.AppDatabase_Impl;
import defpackage.d26;
import defpackage.fh0;
import defpackage.gt2;
import defpackage.h35;
import defpackage.om;
import defpackage.w85;
import defpackage.y62;
import defpackage.yp1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcu/picta/beta/data/local/database/AppDatabase_Impl;", "Lcu/picta/beta/data/local/database/AppDatabase;", "<init>", "()V", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppDatabase_Impl extends AppDatabase {
    public final d26 a;
    public final d26 b;
    public final d26 c;

    public AppDatabase_Impl() {
        final int i = 0;
        this.a = new d26(new y62(this) { // from class: nm
            public final /* synthetic */ AppDatabase_Impl l;

            {
                this.l = this;
            }

            @Override // defpackage.y62
            public final Object a() {
                int i2 = i;
                AppDatabase_Impl appDatabase_Impl = this.l;
                switch (i2) {
                    case 0:
                        return new ah1(appDatabase_Impl);
                    case 1:
                        return new ip6(appDatabase_Impl);
                    default:
                        return new yd2(appDatabase_Impl);
                }
            }
        });
        final int i2 = 1;
        this.b = new d26(new y62(this) { // from class: nm
            public final /* synthetic */ AppDatabase_Impl l;

            {
                this.l = this;
            }

            @Override // defpackage.y62
            public final Object a() {
                int i3 = i2;
                AppDatabase_Impl appDatabase_Impl = this.l;
                switch (i3) {
                    case 0:
                        return new ah1(appDatabase_Impl);
                    case 1:
                        return new ip6(appDatabase_Impl);
                    default:
                        return new yd2(appDatabase_Impl);
                }
            }
        });
        final int i3 = 2;
        this.c = new d26(new y62(this) { // from class: nm
            public final /* synthetic */ AppDatabase_Impl l;

            {
                this.l = this;
            }

            @Override // defpackage.y62
            public final Object a() {
                int i4 = i3;
                AppDatabase_Impl appDatabase_Impl = this.l;
                switch (i4) {
                    case 0:
                        return new ah1(appDatabase_Impl);
                    case 1:
                        return new ip6(appDatabase_Impl);
                    default:
                        return new yd2(appDatabase_Impl);
                }
            }
        });
    }

    @Override // defpackage.s85
    public final void clearAllTables() {
        performClear(false, "downloads", "user_interaction", "history");
    }

    @Override // defpackage.s85
    public final List createAutoMigrations(Map map) {
        map.getClass();
        return new ArrayList();
    }

    @Override // defpackage.s85
    public final gt2 createInvalidationTracker() {
        return new gt2(this, new LinkedHashMap(), new LinkedHashMap(), "downloads", "user_interaction", "history");
    }

    @Override // defpackage.s85
    public final w85 createOpenDelegate() {
        return new om(this);
    }

    @Override // cu.picta.beta.data.local.database.AppDatabase
    public final DownloadDao downloadDao() {
        return (DownloadDao) this.a.getValue();
    }

    @Override // defpackage.s85
    public final Set getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override // defpackage.s85
    public final Map getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        fh0 fh0VarA = h35.a(DownloadDao.class);
        yp1 yp1Var = yp1.k;
        linkedHashMap.put(fh0VarA, yp1Var);
        linkedHashMap.put(h35.a(UserInteractionDao.class), yp1Var);
        linkedHashMap.put(h35.a(HistoryDao.class), yp1Var);
        return linkedHashMap;
    }

    @Override // cu.picta.beta.data.local.database.AppDatabase
    public final HistoryDao historyDao() {
        return (HistoryDao) this.c.getValue();
    }

    @Override // cu.picta.beta.data.local.database.AppDatabase
    public final UserInteractionDao userInteractionDao() {
        return (UserInteractionDao) this.b.getValue();
    }
}
