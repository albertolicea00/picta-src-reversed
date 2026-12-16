package cu.picta.beta.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import androidx.media3.common.MediaItem;
import cu.picta.beta.MainActivity;
import cu.picta.beta.data.local.dao.DownloadDao;
import cu.picta.beta.data.local.model.DownloadEntity;
import cu.picta.beta.data.remote.model.auth.UserResponse;
import defpackage.bh1;
import defpackage.bj1;
import defpackage.ch1;
import defpackage.cw0;
import defpackage.d26;
import defpackage.dj1;
import defpackage.dx0;
import defpackage.eh1;
import defpackage.jz0;
import defpackage.k91;
import defpackage.m04;
import defpackage.nf1;
import defpackage.o70;
import defpackage.ob3;
import defpackage.oz0;
import defpackage.p04;
import defpackage.p7;
import defpackage.qd2;
import defpackage.qs2;
import defpackage.qu2;
import defpackage.s06;
import defpackage.sn3;
import defpackage.sx0;
import defpackage.sz0;
import defpackage.tj5;
import defpackage.tw4;
import defpackage.tx0;
import defpackage.we5;
import defpackage.xz2;
import defpackage.y40;
import defpackage.zg;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 p2\u00020\u0001:\u0001qB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J)\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J$\u0010\u0018\u001a\u00020\u00042\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0015H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020$H\u0002¢\u0006\u0004\b)\u0010*J/\u0010.\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J/\u00101\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u001c2\u0006\u0010-\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J\u001f\u00103\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u001cH\u0002¢\u0006\u0004\b3\u00104J'\u00106\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u001c2\u0006\u00105\u001a\u00020\u001cH\u0002¢\u0006\u0004\b6\u00107J\u000f\u00109\u001a\u000208H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u0002082\u0006\u0010\u001a\u001a\u00020\u0015H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u0002082\u0006\u0010\u001a\u001a\u00020\u0015H\u0002¢\u0006\u0004\b=\u0010<J\u0017\u0010>\u001a\u0002082\u0006\u0010\u001a\u001a\u00020\u0015H\u0002¢\u0006\u0004\b>\u0010<J\u0017\u0010@\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u0015H\u0002¢\u0006\u0004\b@\u0010AR\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u0014\u0010X\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010\\R \u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001c0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020\b0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00150a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010cR\u0016\u0010e\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u001b\u0010l\u001a\u00020g8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u0016\u0010o\u001a\u0004\u0018\u00010\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bm\u0010n¨\u0006r"}, d2 = {"Lcu/picta/beta/service/DownloadForegroundService;", "Landroid/app/Service;", "<init>", "()V", "Lnn6;", "onCreate", "Landroid/content/Intent;", "intent", MediaItem.DEFAULT_MEDIA_ID, "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "onDestroy", "stopDownloadService", "observeSessionEvents", "startStateCollector", MediaItem.DEFAULT_MEDIA_ID, MediaItem.DEFAULT_MEDIA_ID, "Lhj1;", "statesMap", "updateNotifications", "(Ljava/util/Map;Lcw0;)Ljava/lang/Object;", "downloadId", "userId", MediaItem.DEFAULT_MEDIA_ID, "getDownloadName", "(JILcw0;)Ljava/lang/Object;", "getNotificationId", "(J)I", "removeNotification", "(J)V", "createNotificationChannel", "Landroid/app/Notification;", "createMinimalForegroundNotification", "()Landroid/app/Notification;", "notificationId", "notification", "promoteToForeground", "(ILandroid/app/Notification;)V", "name", "Lbj1;", "state", "showDownloadingNotification", "(JILjava/lang/String;Lbj1;)V", "Ldj1;", "showPausedNotification", "(JILjava/lang/String;Ldj1;)V", "showCompletedNotification", "(ILjava/lang/String;)V", "error", "showFailedNotification", "(ILjava/lang/String;Ljava/lang/String;)V", "Landroid/app/PendingIntent;", "createMainActivityPendingIntent", "()Landroid/app/PendingIntent;", "createPausePendingIntent", "(J)Landroid/app/PendingIntent;", "createResumePendingIntent", "createCancelPendingIntent", "bytes", "formatSize", "(J)Ljava/lang/String;", "Lsz0;", "customDownloadHelper", "Lsz0;", "getCustomDownloadHelper", "()Lsz0;", "setCustomDownloadHelper", "(Lsz0;)V", "Lcu/picta/beta/data/local/dao/DownloadDao;", "downloadDao", "Lcu/picta/beta/data/local/dao/DownloadDao;", "getDownloadDao", "()Lcu/picta/beta/data/local/dao/DownloadDao;", "setDownloadDao", "(Lcu/picta/beta/data/local/dao/DownloadDao;)V", "Ltj5;", "sessionManager", "Ltj5;", "getSessionManager", "()Ltj5;", "setSessionManager", "(Ltj5;)V", "Lsx0;", "serviceScope", "Lsx0;", "Lqu2;", "stateCollectorJob", "Lqu2;", "logoutCollectorJob", MediaItem.DEFAULT_MEDIA_ID, "downloadNamesCache", "Ljava/util/Map;", MediaItem.DEFAULT_MEDIA_ID, "activeNotificationIds", "Ljava/util/Set;", "downloadsWithNotification", "currentForegroundNotificationId", "I", "Landroid/app/NotificationManager;", "notificationManager$delegate", "Lxz2;", "getNotificationManager", "()Landroid/app/NotificationManager;", "notificationManager", "getCurrentUserId", "()Ljava/lang/Integer;", "currentUserId", "Companion", "bh1", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DownloadForegroundService extends qd2 {
    public static final int $stable = 8;
    public static final String ACTION_CANCEL = "ACTION_CANCEL_DOWNLOAD";
    public static final String ACTION_PAUSE = "ACTION_PAUSE_DOWNLOAD";
    public static final String ACTION_RESUME = "ACTION_RESUME_DOWNLOAD";
    public static final String ACTION_START = "ACTION_START_DOWNLOAD_SERVICE";
    public static final String ACTION_STOP = "ACTION_STOP_DOWNLOAD_SERVICE";
    private static final String CHANNEL_ID = "picta_download_channel";
    private static final String CHANNEL_NAME = "Descargas";
    public static final bh1 Companion = new bh1();
    public static final String EXTRA_DOWNLOAD_ID = "EXTRA_DOWNLOAD_ID";
    private static final int FOREGROUND_NOTIFICATION_ID = 2001;
    private static final int NOTIFICATION_BASE_ID = 3000;
    private static final String TAG = "DownloadService";
    private static boolean isRunning;
    private final Set<Integer> activeNotificationIds;
    private int currentForegroundNotificationId;
    public sz0 customDownloadHelper;
    public DownloadDao downloadDao;
    private final Map<Long, String> downloadNamesCache;
    private final Set<Long> downloadsWithNotification;
    private qu2 logoutCollectorJob;

    /* JADX INFO: renamed from: notificationManager$delegate, reason: from kotlin metadata */
    private final xz2 notificationManager;
    private final sx0 serviceScope;
    public tj5 sessionManager;
    private qu2 stateCollectorJob;

    public DownloadForegroundService() {
        s06 s06VarA = we5.a();
        k91 k91Var = nf1.a;
        this.serviceScope = p7.a(dx0.A(s06VarA, ob3.a));
        this.downloadNamesCache = new LinkedHashMap();
        this.activeNotificationIds = new LinkedHashSet();
        this.downloadsWithNotification = new LinkedHashSet();
        this.currentForegroundNotificationId = FOREGROUND_NOTIFICATION_ID;
        this.notificationManager = new d26(new zg(15, this));
    }

    private final PendingIntent createCancelPendingIntent(long downloadId) {
        Intent intent = new Intent(this, (Class<?>) DownloadForegroundService.class);
        intent.setAction(ACTION_CANCEL);
        intent.putExtra(EXTRA_DOWNLOAD_ID, downloadId);
        PendingIntent service = PendingIntent.getService(this, (int) ((-900494172) + downloadId), intent, 201326592);
        service.getClass();
        return service;
    }

    private final PendingIntent createMainActivityPendingIntent() {
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.setFlags(536870912);
        intent.putExtra("navigate_to", "downloads");
        PendingIntent activity = PendingIntent.getActivity(this, 0, intent, 201326592);
        activity.getClass();
        return activity;
    }

    private final Notification createMinimalForegroundNotification() {
        m04 m04Var = new m04(this, CHANNEL_ID);
        m04Var.e = m04.c("Descargando...");
        m04Var.y.icon = tw4.ic_download;
        m04Var.d(2, true);
        m04Var.j = -2;
        m04Var.z = true;
        Notification notificationB = m04Var.b();
        notificationB.getClass();
        return notificationB;
    }

    private final void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= 26) {
            p04.m();
            NotificationChannel notificationChannelB = o70.b();
            notificationChannelB.setDescription("Notificaciones del progreso de descargas");
            notificationChannelB.setShowBadge(false);
            notificationChannelB.setSound(null, null);
            getNotificationManager().createNotificationChannel(notificationChannelB);
        }
    }

    private final PendingIntent createPausePendingIntent(long downloadId) {
        Intent intent = new Intent(this, (Class<?>) DownloadForegroundService.class);
        intent.setAction(ACTION_PAUSE);
        intent.putExtra(EXTRA_DOWNLOAD_ID, downloadId);
        PendingIntent service = PendingIntent.getService(this, (int) ((-1398573574) + downloadId), intent, 201326592);
        service.getClass();
        return service;
    }

    private final PendingIntent createResumePendingIntent(long downloadId) {
        Intent intent = new Intent(this, (Class<?>) DownloadForegroundService.class);
        intent.setAction(ACTION_RESUME);
        intent.putExtra(EXTRA_DOWNLOAD_ID, downloadId);
        PendingIntent service = PendingIntent.getService(this, (int) ((-1042928559) + downloadId), intent, 201326592);
        service.getClass();
        return service;
    }

    private final String formatSize(long bytes) {
        if (bytes >= 1024) {
            if (bytes < 1048576) {
                return String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(bytes / 1024.0d)}, 1));
            }
            return bytes < 1073741824 ? String.format("%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(bytes / 1048576.0d)}, 1)) : String.format("%.2f GB", Arrays.copyOf(new Object[]{Double.valueOf(bytes / 1.073741824E9d)}, 1));
        }
        return bytes + " B";
    }

    private final Integer getCurrentUserId() {
        UserResponse userResponseD = getSessionManager().d();
        if (userResponseD != null) {
            return Integer.valueOf(userResponseD.getId());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getDownloadName(long j, int i, cw0<? super String> cw0Var) {
        ch1 ch1Var;
        Map<Long, String> map;
        Long l;
        String strO;
        if (cw0Var instanceof ch1) {
            ch1Var = (ch1) cw0Var;
            int i2 = ch1Var.s;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ch1Var.s = i2 - Integer.MIN_VALUE;
            } else {
                ch1Var = new ch1(this, cw0Var);
            }
        } else {
            ch1Var = new ch1(this, cw0Var);
        }
        Object obj = ch1Var.q;
        int i3 = ch1Var.s;
        if (i3 == 0) {
            dx0.I(obj);
            Map<Long, String> map2 = this.downloadNamesCache;
            Long l2 = new Long(j);
            String str = map2.get(l2);
            if (str != null) {
                return str;
            }
            DownloadDao downloadDao = getDownloadDao();
            ch1Var.o = map2;
            ch1Var.p = l2;
            ch1Var.n = j;
            ch1Var.s = 1;
            Object downloadById = downloadDao.getDownloadById(j, i, ch1Var);
            tx0 tx0Var = tx0.k;
            if (downloadById == tx0Var) {
                return tx0Var;
            }
            map = map2;
            obj = downloadById;
            l = l2;
        } else {
            if (i3 != 1) {
                y40.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = ch1Var.n;
            l = ch1Var.p;
            map = ch1Var.o;
            dx0.I(obj);
        }
        DownloadEntity downloadEntity = (DownloadEntity) obj;
        if (downloadEntity == null || (strO = downloadEntity.getPublicacionName()) == null) {
            strO = sn3.o("Descarga ", j);
        }
        map.put(l, strO);
        return strO;
    }

    private final int getNotificationId(long downloadId) {
        return ((int) downloadId) + NOTIFICATION_BASE_ID;
    }

    private final NotificationManager getNotificationManager() {
        return (NotificationManager) this.notificationManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NotificationManager notificationManager_delegate$lambda$0(DownloadForegroundService downloadForegroundService) {
        Object systemService = downloadForegroundService.getSystemService("notification");
        systemService.getClass();
        return (NotificationManager) systemService;
    }

    private final void observeSessionEvents() {
        qu2 qu2Var = this.logoutCollectorJob;
        cw0 cw0Var = null;
        if (qu2Var != null) {
            qu2Var.f(null);
        }
        this.logoutCollectorJob = qs2.W(this.serviceScope, null, null, new eh1(this, cw0Var, 0), 3);
        qs2.W(this.serviceScope, null, null, new eh1(this, cw0Var, 1), 3);
    }

    private final void promoteToForeground(int notificationId, Notification notification) {
        if (Build.VERSION.SDK_INT >= 29) {
            startForeground(notificationId, notification, 1);
        } else {
            startForeground(notificationId, notification);
        }
    }

    private final void removeNotification(long downloadId) {
        int notificationId = getNotificationId(downloadId);
        getNotificationManager().cancel(notificationId);
        this.activeNotificationIds.remove(Integer.valueOf(notificationId));
        this.downloadNamesCache.remove(Long.valueOf(downloadId));
    }

    private final void showCompletedNotification(int notificationId, String name) {
        m04 m04Var = new m04(this, CHANNEL_ID);
        m04Var.e = m04.c(name);
        m04Var.f = m04.c("Descarga completada");
        m04Var.y.icon = tw4.ic_download_done;
        m04Var.d(2, false);
        m04Var.j = 0;
        m04Var.d(16, true);
        m04Var.g = createMainActivityPendingIntent();
        Notification notificationB = m04Var.b();
        notificationB.getClass();
        getNotificationManager().notify(notificationId, notificationB);
    }

    private final void showDownloadingNotification(long downloadId, int notificationId, String name, bj1 state) {
        StringBuilder sb = new StringBuilder();
        sb.append(state.a + "%");
        sb.append(" • ");
        sb.append(formatSize(state.b));
        long j = state.c;
        if (j > 0) {
            sb.append(" / ");
            sb.append(formatSize(j));
        }
        sb.append(" • ");
        sb.append(formatSize(state.d) + "/s");
        String string = sb.toString();
        m04 m04Var = new m04(this, CHANNEL_ID);
        m04Var.e = m04.c(name);
        m04Var.f = m04.c(string);
        m04Var.y.icon = tw4.ic_download;
        m04Var.d(2, true);
        m04Var.j = -1;
        int i = state.a;
        m04Var.n = 100;
        m04Var.o = i;
        m04Var.z = true;
        m04Var.g = createMainActivityPendingIntent();
        m04Var.a(tw4.ic_pause, "Pausar", createPausePendingIntent(downloadId));
        m04Var.a(tw4.ic_close, "Cancelar", createCancelPendingIntent(downloadId));
        Notification notificationB = m04Var.b();
        notificationB.getClass();
        int i2 = this.currentForegroundNotificationId;
        if (i2 != FOREGROUND_NOTIFICATION_ID && i2 != notificationId) {
            getNotificationManager().notify(notificationId, notificationB);
        } else {
            this.currentForegroundNotificationId = notificationId;
            promoteToForeground(notificationId, notificationB);
        }
    }

    private final void showFailedNotification(int notificationId, String name, String error) {
        m04 m04Var = new m04(this, CHANNEL_ID);
        m04Var.e = m04.c(name);
        m04Var.f = m04.c("Error: " + error);
        m04Var.y.icon = tw4.ic_error;
        m04Var.d(2, false);
        m04Var.j = 0;
        m04Var.d(16, true);
        m04Var.g = createMainActivityPendingIntent();
        Notification notificationB = m04Var.b();
        notificationB.getClass();
        getNotificationManager().notify(notificationId, notificationB);
    }

    private final void showPausedNotification(long downloadId, int notificationId, String name, dj1 state) {
        m04 m04Var = new m04(this, CHANNEL_ID);
        m04Var.e = m04.c(name);
        m04Var.f = m04.c("Pausada - ".concat(state.a));
        m04Var.y.icon = tw4.ic_pause;
        m04Var.d(2, false);
        m04Var.j = -1;
        m04Var.z = true;
        m04Var.g = createMainActivityPendingIntent();
        m04Var.a(tw4.ic_play, "Reanudar", createResumePendingIntent(downloadId));
        m04Var.a(tw4.ic_close, "Cancelar", createCancelPendingIntent(downloadId));
        Notification notificationB = m04Var.b();
        notificationB.getClass();
        getNotificationManager().notify(notificationId, notificationB);
    }

    private final void startStateCollector() {
        qu2 qu2Var = this.stateCollectorJob;
        cw0 cw0Var = null;
        if (qu2Var != null) {
            qu2Var.f(null);
        }
        this.stateCollectorJob = qs2.W(this.serviceScope, null, null, new eh1(this, cw0Var, 2), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopDownloadService() {
        isRunning = false;
        qu2 qu2Var = this.stateCollectorJob;
        if (qu2Var != null) {
            qu2Var.f(null);
        }
        Iterator<T> it = this.activeNotificationIds.iterator();
        while (it.hasNext()) {
            getNotificationManager().cancel(((Number) it.next()).intValue());
        }
        this.activeNotificationIds.clear();
        this.downloadsWithNotification.clear();
        this.downloadNamesCache.clear();
        this.currentForegroundNotificationId = FOREGROUND_NOTIFICATION_ID;
        getCustomDownloadHelper().r();
        stopForeground(1);
        stopSelf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:118:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:38:0x0143  */
    /* JADX WARN: Code duplicated, block: B:40:0x0147  */
    /* JADX WARN: Code duplicated, block: B:45:0x0175  */
    /* JADX WARN: Code duplicated, block: B:48:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:50:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:52:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x027b -> B:89:0x027e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x0288 -> B:91:0x0289). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object updateNotifications(java.util.Map<java.lang.Long, ? extends defpackage.hj1> r20, defpackage.cw0<? super defpackage.nn6> r21) {
        /*
            Method dump skipped, instruction units count: 766
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cu.picta.beta.service.DownloadForegroundService.updateNotifications(java.util.Map, cw0):java.lang.Object");
    }

    public final sz0 getCustomDownloadHelper() {
        sz0 sz0Var = this.customDownloadHelper;
        if (sz0Var != null) {
            return sz0Var;
        }
        qs2.c0("customDownloadHelper");
        throw null;
    }

    public final DownloadDao getDownloadDao() {
        DownloadDao downloadDao = this.downloadDao;
        if (downloadDao != null) {
            return downloadDao;
        }
        qs2.c0("downloadDao");
        throw null;
    }

    public final tj5 getSessionManager() {
        tj5 tj5Var = this.sessionManager;
        if (tj5Var != null) {
            return tj5Var;
        }
        qs2.c0("sessionManager");
        throw null;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // defpackage.qd2, android.app.Service
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
        observeSessionEvents();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        isRunning = false;
        qu2 qu2Var = this.stateCollectorJob;
        if (qu2Var != null) {
            qu2Var.f(null);
        }
        qu2 qu2Var2 = this.logoutCollectorJob;
        if (qu2Var2 != null) {
            qu2Var2.f(null);
        }
        p7.m(this.serviceScope, null);
        Iterator<T> it = this.activeNotificationIds.iterator();
        while (it.hasNext()) {
            getNotificationManager().cancel(((Number) it.next()).intValue());
        }
        this.activeNotificationIds.clear();
        this.downloadsWithNotification.clear();
        this.downloadNamesCache.clear();
        getCustomDownloadHelper().r();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        cw0 cw0Var = null;
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            switch (action.hashCode()) {
                case -1912580302:
                    if (action.equals(ACTION_STOP)) {
                        stopDownloadService();
                    }
                    break;
                case -1398573574:
                    if (action.equals(ACTION_PAUSE)) {
                        long longExtra = intent.getLongExtra(EXTRA_DOWNLOAD_ID, -1L);
                        if (longExtra != -1) {
                            sz0 customDownloadHelper = getCustomDownloadHelper();
                            qs2.W(customDownloadHelper.e, null, null, new jz0(customDownloadHelper, longExtra, cw0Var, 1), 3);
                            return 1;
                        }
                    }
                    break;
                case -1174774684:
                    if (action.equals(ACTION_START)) {
                        isRunning = true;
                        startForeground(FOREGROUND_NOTIFICATION_ID, createMinimalForegroundNotification());
                        startStateCollector();
                        return 1;
                    }
                    break;
                case -1042928559:
                    if (action.equals(ACTION_RESUME)) {
                        long longExtra2 = intent.getLongExtra(EXTRA_DOWNLOAD_ID, -1L);
                        if (longExtra2 != -1) {
                            sz0 customDownloadHelper2 = getCustomDownloadHelper();
                            qs2.W(customDownloadHelper2.e, null, null, new oz0(customDownloadHelper2, longExtra2, null), 3);
                            return 1;
                        }
                    }
                    break;
                case -900494172:
                    if (action.equals(ACTION_CANCEL)) {
                        long longExtra3 = intent.getLongExtra(EXTRA_DOWNLOAD_ID, -1L);
                        if (longExtra3 != -1) {
                            getCustomDownloadHelper().q(longExtra3);
                            removeNotification(longExtra3);
                            return 1;
                        }
                    }
                    break;
            }
        }
        return 1;
    }

    public final void setCustomDownloadHelper(sz0 sz0Var) {
        sz0Var.getClass();
        this.customDownloadHelper = sz0Var;
    }

    public final void setDownloadDao(DownloadDao downloadDao) {
        downloadDao.getClass();
        this.downloadDao = downloadDao;
    }

    public final void setSessionManager(tj5 tj5Var) {
        tj5Var.getClass();
        this.sessionManager = tj5Var;
    }
}
