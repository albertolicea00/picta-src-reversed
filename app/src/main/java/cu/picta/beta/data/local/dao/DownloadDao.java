package cu.picta.beta.data.local.dao;

import cu.picta.beta.data.local.model.DownloadEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/**
 * Room DAO for the downloads table, seen from Java: Kotlin suspend functions
 * take a trailing Continuation and return Object. Room annotations and SQL
 * were stripped by R8; the generated implementation is obfuscated (ah1).
 */
public interface DownloadDao {
    Object clearManagerIdByManagerId(long downloadManagerId, int userId,
            Continuation<? super Unit> continuation);

    Object delete(DownloadEntity download, Continuation<? super Unit> continuation);

    Object deleteAll(Continuation<? super Unit> continuation);

    Object deleteAllForUser(int userId, Continuation<? super Unit> continuation);

    Object deleteByIdForUser(long id, int userId, Continuation<? super Unit> continuation);

    Object expireOldDownloads(long generatedTimestampBefore, int userId, Continuation<? super Unit> continuation);

    Object getActiveDownloads(Continuation<? super List<DownloadEntity>> continuation);

    Object getActiveDownloadsForUser(int userId,
            Continuation<? super List<DownloadEntity>> continuation);

    Flow<List<DownloadEntity>> getAllDownloads();

    Flow<List<DownloadEntity>> getAllDownloadsForUser(int userId);

    Object getDownloadById(long id, int userId, Continuation<? super DownloadEntity> continuation);

    Object getDownloadByManagerId(long downloadManagerId, int userId,
            Continuation<? super DownloadEntity> continuation);

    Object getDownloadByPublicationAndQuality(int publicationId, String quality, int userId,
            Continuation<? super DownloadEntity> continuation);

    Object getExistingDownloadQualities(int publicationId, int userId,
            Continuation<? super List<String>> continuation);

    Object insert(DownloadEntity download, Continuation<? super Long> continuation);

    Object update(DownloadEntity download, Continuation<? super Unit> continuation);

    Object updateFilePath(long id, String filePath, int userId,
            Continuation<? super Unit> continuation);

    Object updateFilePathByManagerId(long downloadManagerId, String filePath, int userId,
            Continuation<? super Unit> continuation);

    Object updateProgress(long id, int downloadProgress, int userId,
            Continuation<? super Unit> continuation);

    Object updateProgressAndBytes(long id, int downloadProgress, long bytesDownloaded, int userId,
            Continuation<? super Unit> continuation);

    Object updateProgressByManagerId(long downloadManagerId, int downloadProgress, int userId,
            Continuation<? super Unit> continuation);

    Object updateStatus(long id, String downloadStatus, int userId,
            Continuation<? super Unit> continuation);

    Object updateStatusByManagerId(long downloadManagerId, String downloadStatus, int userId,
            Continuation<? super Unit> continuation);
}
