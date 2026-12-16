package cu.picta.beta.data.local.dao;

import androidx.media3.common.MediaItem;
import cu.picta.beta.data.local.model.DownloadEntity;
import defpackage.cw0;
import defpackage.nn6;
import defpackage.x02;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u001a\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\b\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\t\u0010\u0006J\u0010\u0010\n\u001a\u00020\u0007H§@¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b\u0016\u0010\u0017J(\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u001c0\u001b2\u0006\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u001c0\u001bH'¢\u0006\u0004\b\u001f\u0010 J\"\u0010!\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b!\u0010\u0012J\"\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b#\u0010\u0012J&\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00140\u001c2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b$\u0010%J(\u0010&\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b&\u0010\u001aJ(\u0010(\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b(\u0010)J*\u0010+\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010\u00142\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b+\u0010\u001aJ\u001e\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020\u001c2\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b,\u0010\u000fJ\u0016\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH§@¢\u0006\u0004\b-\u0010\u000bJ \u0010.\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b.\u0010\u0012J \u00100\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b0\u0010\u0012J(\u00101\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b1\u0010)J0\u00103\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\f2\u0006\u00102\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b3\u00104J*\u00105\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010\u00142\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b5\u0010\u001a¨\u00066À\u0006\u0003"}, d2 = {"Lcu/picta/beta/data/local/dao/DownloadDao;", MediaItem.DEFAULT_MEDIA_ID, "Lcu/picta/beta/data/local/model/DownloadEntity;", "download", MediaItem.DEFAULT_MEDIA_ID, "insert", "(Lcu/picta/beta/data/local/model/DownloadEntity;Lcw0;)Ljava/lang/Object;", "Lnn6;", "update", "delete", "deleteAll", "(Lcw0;)Ljava/lang/Object;", MediaItem.DEFAULT_MEDIA_ID, "userId", "deleteAllForUser", "(ILcw0;)Ljava/lang/Object;", "id", "deleteByIdForUser", "(JILcw0;)Ljava/lang/Object;", "publicationId", MediaItem.DEFAULT_MEDIA_ID, "quality", "getDownloadByPublicationAndQuality", "(ILjava/lang/String;ILcw0;)Ljava/lang/Object;", "status", "updateStatus", "(JLjava/lang/String;ILcw0;)Ljava/lang/Object;", "Lx02;", MediaItem.DEFAULT_MEDIA_ID, "getAllDownloadsForUser", "(I)Lx02;", "getAllDownloads", "()Lx02;", "getDownloadById", "managerId", "getDownloadByManagerId", "getExistingDownloadQualities", "(IILcw0;)Ljava/lang/Object;", "updateStatusByManagerId", "progress", "updateProgressByManagerId", "(JIILcw0;)Ljava/lang/Object;", "path", "updateFilePathByManagerId", "getActiveDownloadsForUser", "getActiveDownloads", "clearManagerIdByManagerId", "expiryTime", "expireOldDownloads", "updateProgress", "bytesDownloaded", "updateProgressAndBytes", "(JIJILcw0;)Ljava/lang/Object;", "updateFilePath", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DownloadDao {
    Object clearManagerIdByManagerId(long j, int i, cw0<? super nn6> cw0Var);

    Object delete(DownloadEntity downloadEntity, cw0<? super nn6> cw0Var);

    Object deleteAll(cw0<? super nn6> cw0Var);

    Object deleteAllForUser(int i, cw0<? super nn6> cw0Var);

    Object deleteByIdForUser(long j, int i, cw0<? super nn6> cw0Var);

    Object expireOldDownloads(long j, int i, cw0<? super nn6> cw0Var);

    Object getActiveDownloads(cw0<? super List<DownloadEntity>> cw0Var);

    Object getActiveDownloadsForUser(int i, cw0<? super List<DownloadEntity>> cw0Var);

    x02 getAllDownloads();

    x02 getAllDownloadsForUser(int userId);

    Object getDownloadById(long j, int i, cw0<? super DownloadEntity> cw0Var);

    Object getDownloadByManagerId(long j, int i, cw0<? super DownloadEntity> cw0Var);

    Object getDownloadByPublicationAndQuality(int i, String str, int i2, cw0<? super DownloadEntity> cw0Var);

    Object getExistingDownloadQualities(int i, int i2, cw0<? super List<String>> cw0Var);

    Object insert(DownloadEntity downloadEntity, cw0<? super Long> cw0Var);

    Object update(DownloadEntity downloadEntity, cw0<? super nn6> cw0Var);

    Object updateFilePath(long j, String str, int i, cw0<? super nn6> cw0Var);

    Object updateFilePathByManagerId(long j, String str, int i, cw0<? super nn6> cw0Var);

    Object updateProgress(long j, int i, int i2, cw0<? super nn6> cw0Var);

    Object updateProgressAndBytes(long j, int i, long j2, int i2, cw0<? super nn6> cw0Var);

    Object updateProgressByManagerId(long j, int i, int i2, cw0<? super nn6> cw0Var);

    Object updateStatus(long j, String str, int i, cw0<? super nn6> cw0Var);

    Object updateStatusByManagerId(long j, String str, int i, cw0<? super nn6> cw0Var);
}
