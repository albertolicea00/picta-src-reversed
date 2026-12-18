package cu.picta.beta.data.local.database;

import androidx.room.RoomDatabase;
import cu.picta.beta.data.local.dao.DownloadDao;
import cu.picta.beta.data.local.dao.HistoryDao;
import cu.picta.beta.data.local.dao.UserInteractionDao;

/**
 * Room database (superclass s85 = RoomDatabase). The {@code @Database}
 * annotation was stripped by R8; AppDatabase_Impl is the generated subclass.
 */
public abstract class AppDatabase extends RoomDatabase {
    public static final int $stable = 8;

    public abstract DownloadDao downloadDao();

    public abstract HistoryDao historyDao();

    public abstract UserInteractionDao userInteractionDao();
}
