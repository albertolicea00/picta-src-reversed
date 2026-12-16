package cu.picta.beta.data.local.model;

import androidx.media3.common.MediaItem;
import defpackage.dt0;
import defpackage.qs2;
import defpackage.sn3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b(\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0015\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u0017\u0010\u0017\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006R\u0017\u0010\u001b\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0010\u001a\u0004\b\u001c\u0010\u0012R\"\u0010\u001d\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0010\u001a\u0004\b\u001e\u0010\u0012\"\u0004\b\u001f\u0010 R\u0017\u0010!\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b!\u0010\u0010\u001a\u0004\b\"\u0010\u0012R$\u0010#\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0010\u001a\u0004\b$\u0010\u0012\"\u0004\b%\u0010 R$\u0010&\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010,\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\t\u001a\u0004\b-\u0010\u000b\"\u0004\b.\u0010/R\"\u00100\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010\u0004\u001a\u0004\b1\u0010\u0006\"\u0004\b2\u00103R\u0017\u00104\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b4\u0010\u0010\u001a\u0004\b5\u0010\u0012¨\u00066"}, d2 = {"Lcu/picta/beta/data/local/model/DownloadEntity;", MediaItem.DEFAULT_MEDIA_ID, MediaItem.DEFAULT_MEDIA_ID, "id", "J", "k", "()J", MediaItem.DEFAULT_MEDIA_ID, "userId", "I", "q", "()I", "publicationId", "m", MediaItem.DEFAULT_MEDIA_ID, "publicacionName", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "publicationImageUrl", "n", "quality", "o", "downloadUrl", "g", "generatedTimestamp", "j", "fileSize", "i", "downloadStatus", "e", "setDownloadStatus", "(Ljava/lang/String;)V", "downloadType", "f", "filePath", "h", "setFilePath", "downloadManagerId", "Ljava/lang/Long;", "c", "()Ljava/lang/Long;", "setDownloadManagerId", "(Ljava/lang/Long;)V", "downloadProgress", "d", "setDownloadProgress", "(I)V", "bytesDownloaded", "b", "setBytesDownloaded", "(J)V", "storagePath", "p", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DownloadEntity {
    public static final int $stable = 8;
    private long bytesDownloaded;
    private Long downloadManagerId;
    private int downloadProgress;
    private String downloadStatus;
    private final String downloadType;
    private final String downloadUrl;
    private String filePath;
    private final String fileSize;
    private final long generatedTimestamp;
    private final long id;
    private final String publicacionName;
    private final int publicationId;
    private final String publicationImageUrl;
    private final String quality;
    private final String storagePath;
    private final int userId;

    public DownloadEntity(long j, int i, int i2, String str, String str2, String str3, String str4, long j2, String str5, String str6, String str7, String str8, Long l, int i3, long j3, String str9) {
        dt0.v(str, str3, str4, str5, str6);
        str7.getClass();
        str9.getClass();
        this.id = j;
        this.userId = i;
        this.publicationId = i2;
        this.publicacionName = str;
        this.publicationImageUrl = str2;
        this.quality = str3;
        this.downloadUrl = str4;
        this.generatedTimestamp = j2;
        this.fileSize = str5;
        this.downloadStatus = str6;
        this.downloadType = str7;
        this.filePath = str8;
        this.downloadManagerId = l;
        this.downloadProgress = i3;
        this.bytesDownloaded = j3;
        this.storagePath = str9;
    }

    public static DownloadEntity a(DownloadEntity downloadEntity, long j, String str, long j2, String str2, int i, String str3, int i2) {
        long j3 = (i2 & 1) != 0 ? downloadEntity.id : j;
        int i3 = downloadEntity.userId;
        int i4 = downloadEntity.publicationId;
        String str4 = downloadEntity.publicacionName;
        String str5 = downloadEntity.publicationImageUrl;
        String str6 = downloadEntity.quality;
        String str7 = (i2 & 64) != 0 ? downloadEntity.downloadUrl : str;
        long j4 = (i2 & 128) != 0 ? downloadEntity.generatedTimestamp : j2;
        String str8 = (i2 & 256) != 0 ? downloadEntity.fileSize : str2;
        String str9 = (i2 & 512) != 0 ? downloadEntity.downloadStatus : "PENDING";
        String str10 = downloadEntity.downloadType;
        String str11 = downloadEntity.filePath;
        Long l = downloadEntity.downloadManagerId;
        int i5 = (i2 & 8192) != 0 ? downloadEntity.downloadProgress : i;
        long j5 = (i2 & 16384) != 0 ? downloadEntity.bytesDownloaded : 0L;
        String str12 = (i2 & 32768) != 0 ? downloadEntity.storagePath : str3;
        downloadEntity.getClass();
        str4.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        str10.getClass();
        str12.getClass();
        return new DownloadEntity(j3, i3, i4, str4, str5, str6, str7, j4, str8, str9, str10, str11, l, i5, j5, str12);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getBytesDownloaded() {
        return this.bytesDownloaded;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Long getDownloadManagerId() {
        return this.downloadManagerId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getDownloadProgress() {
        return this.downloadProgress;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getDownloadStatus() {
        return this.downloadStatus;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadEntity)) {
            return false;
        }
        DownloadEntity downloadEntity = (DownloadEntity) obj;
        return this.id == downloadEntity.id && this.userId == downloadEntity.userId && this.publicationId == downloadEntity.publicationId && qs2.H(this.publicacionName, downloadEntity.publicacionName) && qs2.H(this.publicationImageUrl, downloadEntity.publicationImageUrl) && qs2.H(this.quality, downloadEntity.quality) && qs2.H(this.downloadUrl, downloadEntity.downloadUrl) && this.generatedTimestamp == downloadEntity.generatedTimestamp && qs2.H(this.fileSize, downloadEntity.fileSize) && qs2.H(this.downloadStatus, downloadEntity.downloadStatus) && qs2.H(this.downloadType, downloadEntity.downloadType) && qs2.H(this.filePath, downloadEntity.filePath) && qs2.H(this.downloadManagerId, downloadEntity.downloadManagerId) && this.downloadProgress == downloadEntity.downloadProgress && this.bytesDownloaded == downloadEntity.bytesDownloaded && qs2.H(this.storagePath, downloadEntity.storagePath);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getDownloadType() {
        return this.downloadType;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getFilePath() {
        return this.filePath;
    }

    public final int hashCode() {
        int iK = sn3.k(this.publicacionName, dt0.d(this.publicationId, dt0.d(this.userId, Long.hashCode(this.id) * 31, 31), 31), 31);
        String str = this.publicationImageUrl;
        int iK2 = sn3.k(this.downloadType, sn3.k(this.downloadStatus, sn3.k(this.fileSize, sn3.h(sn3.k(this.downloadUrl, sn3.k(this.quality, (iK + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31, this.generatedTimestamp), 31), 31), 31);
        String str2 = this.filePath;
        int iHashCode = (iK2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.downloadManagerId;
        return this.storagePath.hashCode() + sn3.h(dt0.d(this.downloadProgress, (iHashCode + (l != null ? l.hashCode() : 0)) * 31, 31), 31, this.bytesDownloaded);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getFileSize() {
        return this.fileSize;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getGeneratedTimestamp() {
        return this.generatedTimestamp;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getPublicacionName() {
        return this.publicacionName;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getPublicationId() {
        return this.publicationId;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getPublicationImageUrl() {
        return this.publicationImageUrl;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getQuality() {
        return this.quality;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getStoragePath() {
        return this.storagePath;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final int getUserId() {
        return this.userId;
    }

    public final String toString() {
        long j = this.id;
        int i = this.userId;
        int i2 = this.publicationId;
        String str = this.publicacionName;
        String str2 = this.publicationImageUrl;
        String str3 = this.quality;
        String str4 = this.downloadUrl;
        long j2 = this.generatedTimestamp;
        String str5 = this.fileSize;
        String str6 = this.downloadStatus;
        String str7 = this.downloadType;
        String str8 = this.filePath;
        Long l = this.downloadManagerId;
        int i3 = this.downloadProgress;
        long j3 = this.bytesDownloaded;
        String str9 = this.storagePath;
        StringBuilder sb = new StringBuilder("DownloadEntity(id=");
        sb.append(j);
        sb.append(", userId=");
        sb.append(i);
        sb.append(", publicationId=");
        sb.append(i2);
        sb.append(", publicacionName=");
        sb.append(str);
        dt0.x(sb, ", publicationImageUrl=", str2, ", quality=", str3);
        sb.append(", downloadUrl=");
        sb.append(str4);
        sb.append(", generatedTimestamp=");
        sb.append(j2);
        sb.append(", fileSize=");
        sb.append(str5);
        dt0.x(sb, ", downloadStatus=", str6, ", downloadType=", str7);
        sb.append(", filePath=");
        sb.append(str8);
        sb.append(", downloadManagerId=");
        sb.append(l);
        sb.append(", downloadProgress=");
        sb.append(i3);
        sb.append(", bytesDownloaded=");
        sb.append(j3);
        sb.append(", storagePath=");
        sb.append(str9);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ DownloadEntity(int i, int i2, String str, String str2, String str3, String str4, long j, String str5, String str6) {
        this(0L, i, i2, str, str2, str3, str4, j, str5, "PENDING", str6, null, null, 0, 0L, "internal");
    }
}
