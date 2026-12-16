package cu.picta.beta.data.local.database;

import cu.picta.beta.data.local.dao.DownloadDao;
import cu.picta.beta.data.local.dao.HistoryDao;
import cu.picta.beta.data.local.dao.UserInteractionDao;
import defpackage.s85;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcu/picta/beta/data/local/database/AppDatabase;", "Ls85;", "<init>", "()V", "Lcu/picta/beta/data/local/dao/DownloadDao;", "downloadDao", "()Lcu/picta/beta/data/local/dao/DownloadDao;", "Lcu/picta/beta/data/local/dao/UserInteractionDao;", "userInteractionDao", "()Lcu/picta/beta/data/local/dao/UserInteractionDao;", "Lcu/picta/beta/data/local/dao/HistoryDao;", "historyDao", "()Lcu/picta/beta/data/local/dao/HistoryDao;", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AppDatabase extends s85 {
    public static final int $stable = 8;

    public abstract DownloadDao downloadDao();

    public abstract HistoryDao historyDao();

    public abstract UserInteractionDao userInteractionDao();
}
