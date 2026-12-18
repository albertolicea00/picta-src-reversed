package cu.picta.beta.data.local.model;

import java.util.Objects;

/**
 * Room entity for a download. downloadStatus, filePath, downloadManagerId,
 * downloadProgress and bytesDownloaded are non-final in the APK; their setters
 * were removed by R8, so only getters remain.
 */
public final class DownloadEntity {
    private final long id;
    private final int userId;
    private final int publicationId;
    private final String publicacionName;
    private final String publicationImageUrl;
    private final String quality;
    private final String downloadUrl;
    private final long generatedTimestamp;
    private final String fileSize;
    private String downloadStatus;
    private final String downloadType;
    private String filePath;
    private Long downloadManagerId;
    private int downloadProgress;
    private long bytesDownloaded;
    private final String storagePath;

    public DownloadEntity(long id, int userId, int publicationId, String publicacionName,
            String publicationImageUrl, String quality, String downloadUrl,
            long generatedTimestamp, String fileSize, String downloadStatus,
            String downloadType, String filePath, Long downloadManagerId,
            int downloadProgress, long bytesDownloaded, String storagePath) {
        Objects.requireNonNull(publicacionName);
        Objects.requireNonNull(quality);
        Objects.requireNonNull(downloadUrl);
        Objects.requireNonNull(fileSize);
        Objects.requireNonNull(downloadStatus);
        Objects.requireNonNull(downloadType);
        Objects.requireNonNull(storagePath);
        this.id = id;
        this.userId = userId;
        this.publicationId = publicationId;
        this.publicacionName = publicacionName;
        this.publicationImageUrl = publicationImageUrl;
        this.quality = quality;
        this.downloadUrl = downloadUrl;
        this.generatedTimestamp = generatedTimestamp;
        this.fileSize = fileSize;
        this.downloadStatus = downloadStatus;
        this.downloadType = downloadType;
        this.filePath = filePath;
        this.downloadManagerId = downloadManagerId;
        this.downloadProgress = downloadProgress;
        this.bytesDownloaded = bytesDownloaded;
        this.storagePath = storagePath;
    }

    /** Kotlin default-argument constructor specialized by R8. */
    public DownloadEntity(int userId, int publicationId, String publicacionName,
            String publicationImageUrl, String quality, String downloadUrl,
            long generatedTimestamp, String fileSize, String downloadType) {
        this(0L, userId, publicationId, publicacionName, publicationImageUrl, quality,
                downloadUrl, generatedTimestamp, fileSize, "PENDING", downloadType, null, null,
                0, 0L, "internal");
    }

    /**
     * R8-specialized copy$default (obfuscated as {@code a}). Bit masks follow the
     * Kotlin component order: 1 id, 64 downloadUrl, 128 generatedTimestamp,
     * 256 fileSize, 512 keep downloadStatus (otherwise "PENDING"), 8192
     * downloadProgress, 16384 keep bytesDownloaded (otherwise 0), 32768 storagePath.
     * A set bit keeps the current value.
     */
    public static DownloadEntity copy(DownloadEntity entity, long id, String downloadUrl,
            long generatedTimestamp, String fileSize, int downloadProgress, String storagePath,
            int mask) {
        long newId = (mask & 1) != 0 ? entity.id : id;
        String newUrl = (mask & 64) != 0 ? entity.downloadUrl : downloadUrl;
        long newTimestamp = (mask & 128) != 0 ? entity.generatedTimestamp : generatedTimestamp;
        String newFileSize = (mask & 256) != 0 ? entity.fileSize : fileSize;
        String newStatus = (mask & 512) != 0 ? entity.downloadStatus : "PENDING";
        int newProgress = (mask & 8192) != 0 ? entity.downloadProgress : downloadProgress;
        long newBytes = (mask & 16384) != 0 ? entity.bytesDownloaded : 0L;
        String newStoragePath = (mask & 32768) != 0 ? entity.storagePath : storagePath;
        return new DownloadEntity(newId, entity.userId, entity.publicationId,
                entity.publicacionName, entity.publicationImageUrl, entity.quality, newUrl,
                newTimestamp, newFileSize, newStatus, entity.downloadType, entity.filePath,
                entity.downloadManagerId, newProgress, newBytes, newStoragePath);
    }

    public long getId() { return id; }
    public int getUserId() { return userId; }
    public int getPublicationId() { return publicationId; }
    public String getPublicacionName() { return publicacionName; }
    public String getPublicationImageUrl() { return publicationImageUrl; }
    public String getQuality() { return quality; }
    public String getDownloadUrl() { return downloadUrl; }
    public long getGeneratedTimestamp() { return generatedTimestamp; }
    public String getFileSize() { return fileSize; }
    public String getDownloadStatus() { return downloadStatus; }
    public String getDownloadType() { return downloadType; }
    public String getFilePath() { return filePath; }
    public Long getDownloadManagerId() { return downloadManagerId; }
    public int getDownloadProgress() { return downloadProgress; }
    public long getBytesDownloaded() { return bytesDownloaded; }
    public String getStoragePath() { return storagePath; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadEntity other)) {
            return false;
        }
        return id == other.id && userId == other.userId
                && publicationId == other.publicationId
                && Objects.equals(publicacionName, other.publicacionName)
                && Objects.equals(publicationImageUrl, other.publicationImageUrl)
                && Objects.equals(quality, other.quality)
                && Objects.equals(downloadUrl, other.downloadUrl)
                && generatedTimestamp == other.generatedTimestamp
                && Objects.equals(fileSize, other.fileSize)
                && Objects.equals(downloadStatus, other.downloadStatus)
                && Objects.equals(downloadType, other.downloadType)
                && Objects.equals(filePath, other.filePath)
                && Objects.equals(downloadManagerId, other.downloadManagerId)
                && downloadProgress == other.downloadProgress
                && bytesDownloaded == other.bytesDownloaded
                && Objects.equals(storagePath, other.storagePath);
    }

    @Override
    public int hashCode() {
        int result = Long.hashCode(id);
        result = result * 31 + Integer.hashCode(userId);
        result = result * 31 + Integer.hashCode(publicationId);
        result = result * 31 + publicacionName.hashCode();
        result = result * 31 + Objects.hashCode(publicationImageUrl);
        result = result * 31 + quality.hashCode();
        result = result * 31 + downloadUrl.hashCode();
        result = result * 31 + Long.hashCode(generatedTimestamp);
        result = result * 31 + fileSize.hashCode();
        result = result * 31 + downloadStatus.hashCode();
        result = result * 31 + downloadType.hashCode();
        result = result * 31 + Objects.hashCode(filePath);
        result = result * 31 + Objects.hashCode(downloadManagerId);
        result = result * 31 + Integer.hashCode(downloadProgress);
        result = result * 31 + Long.hashCode(bytesDownloaded);
        return result * 31 + storagePath.hashCode();
    }

    @Override
    public String toString() {
        return "DownloadEntity(id=" + id + ", userId=" + userId
                + ", publicationId=" + publicationId
                + ", publicacionName=" + publicacionName
                + ", publicationImageUrl=" + publicationImageUrl
                + ", quality=" + quality + ", downloadUrl=" + downloadUrl
                + ", generatedTimestamp=" + generatedTimestamp
                + ", fileSize=" + fileSize + ", downloadStatus=" + downloadStatus
                + ", downloadType=" + downloadType + ", filePath=" + filePath
                + ", downloadManagerId=" + downloadManagerId
                + ", downloadProgress=" + downloadProgress
                + ", bytesDownloaded=" + bytesDownloaded
                + ", storagePath=" + storagePath + ")";
    }
}
