package cu.picta.beta.domain;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;
import androidx.media3.common.MediaItem;
import androidx.media3.session.MediaSessionService;
import cu.picta.beta.PictaApp;
import defpackage.b81;
import defpackage.cw0;
import defpackage.d14;
import defpackage.dx0;
import defpackage.k91;
import defpackage.m04;
import defpackage.mj1;
import defpackage.nf1;
import defpackage.p04;
import defpackage.p7;
import defpackage.q04;
import defpackage.qs2;
import defpackage.qu2;
import defpackage.s04;
import defpackage.s06;
import defpackage.sx0;
import defpackage.td2;
import defpackage.tj5;
import defpackage.tw4;
import defpackage.we5;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 C2\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J)\u0010\u001d\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010\u0003J\u0019\u0010$\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0018\u00104\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001c\u00108\u001a\b\u0018\u000106R\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010?R\u0016\u0010A\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006E"}, d2 = {"Lcu/picta/beta/domain/NotificationForegroundService;", "Landroid/app/Service;", "<init>", "()V", MediaItem.DEFAULT_MEDIA_ID, "code", "Lnn6;", "connectWebSocket", "(Ljava/lang/String;)V", "startReconnectionMonitor", "stopService", MediaItem.DEFAULT_MEDIA_ID, "appInForeground", "updateForegroundState", "(Z)V", "showForegroundNotification", "hideForegroundNotification", "acquireWakeLock", "releaseWakeLock", "createNotificationChannel", "Landroid/app/Notification;", "createSilentNotification", "()Landroid/app/Notification;", "onCreate", "Landroid/content/Intent;", "intent", MediaItem.DEFAULT_MEDIA_ID, "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "onDestroy", "rootIntent", "onTaskRemoved", "(Landroid/content/Intent;)V", "Ld14;", "notificationWebSocketService", "Ld14;", "getNotificationWebSocketService", "()Ld14;", "setNotificationWebSocketService", "(Ld14;)V", "Ltj5;", "sessionManager", "Ltj5;", "getSessionManager", "()Ltj5;", "setSessionManager", "(Ltj5;)V", "userCode", "Ljava/lang/String;", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "wakeLock", "Landroid/os/PowerManager$WakeLock;", "Lsx0;", "serviceScope", "Lsx0;", "Lqu2;", "reconnectJob", "Lqu2;", "logoutObserverJob", "isForegroundVisible", "Z", "Companion", "q04", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NotificationForegroundService extends td2 {
    public static final int $stable = 8;
    public static final String ACTION_APP_BACKGROUND = "ACTION_APP_BACKGROUND";
    public static final String ACTION_APP_FOREGROUND = "ACTION_APP_FOREGROUND";
    public static final String ACTION_START = "ACTION_START";
    public static final String ACTION_STOP = "ACTION_STOP";
    private static final String CHANNEL_ID = "picta_silent_service";
    private static final String CHANNEL_NAME = "Servicio en segundo plano";
    public static final q04 Companion = new q04();
    public static final String EXTRA_USER_CODE = "EXTRA_USER_CODE";
    private static final int NOTIFICATION_ID = 1001;
    private static final String PREFS_NAME = "notification_service_prefs";
    private static final String PREF_SERVICE_ENABLED = "service_enabled";
    private static final String PREF_USER_CODE = "user_code";
    private static final String TAG = "NotificationFgService";
    private boolean isForegroundVisible;
    private qu2 logoutObserverJob;
    public d14 notificationWebSocketService;
    private qu2 reconnectJob;
    private final sx0 serviceScope;
    public tj5 sessionManager;
    private String userCode;
    private PowerManager.WakeLock wakeLock;

    public NotificationForegroundService() {
        s06 s06VarA = we5.a();
        k91 k91Var = nf1.a;
        this.serviceScope = p7.a(dx0.A(s06VarA, b81.m));
    }

    private final void acquireWakeLock() {
        Object systemService = getSystemService("power");
        systemService.getClass();
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(1, "Picta::NotificationServiceWakeLock");
        wakeLockNewWakeLock.acquire(MediaSessionService.DEFAULT_FOREGROUND_SERVICE_TIMEOUT_MS);
        this.wakeLock = wakeLockNewWakeLock;
    }

    private final void connectWebSocket(String code) {
        qu2 qu2Var = this.reconnectJob;
        if (qu2Var != null) {
            qu2Var.f(null);
        }
        getNotificationWebSocketService().d();
        getNotificationWebSocketService().b("SUB " + code + " 1\r\n");
        startReconnectionMonitor(code);
    }

    private final void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
            p04.m();
            NotificationChannel notificationChannelC = p04.c();
            notificationChannelC.setDescription("Servicio en segundo plano");
            notificationChannelC.setShowBadge(false);
            notificationChannelC.setSound(null, null);
            notificationChannelC.enableVibration(false);
            notificationChannelC.enableLights(false);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannelC);
            }
        }
    }

    private final Notification createSilentNotification() {
        Intent intent = new Intent(this, (Class<?>) NotificationForegroundService.class);
        intent.setAction("ACTION_STOP");
        PendingIntent service = PendingIntent.getService(this, 0, intent, 201326592);
        m04 m04Var = new m04(this, CHANNEL_ID);
        int i = tw4.picta_logo;
        Notification notification = m04Var.y;
        notification.icon = i;
        m04Var.e = m04.c("Picta");
        m04Var.f = m04.c("Notificaciones activas en segundo plano");
        m04Var.r = "service";
        m04Var.j = -2;
        m04Var.d(8, true);
        m04Var.d(2, false);
        notification.deleteIntent = service;
        m04Var.a(tw4.ic_close, "Detener", service);
        m04Var.z = true;
        m04Var.t = -1;
        Notification notificationB = m04Var.b();
        notificationB.getClass();
        return notificationB;
    }

    private final void hideForegroundNotification() {
        if (this.isForegroundVisible) {
            stopForeground(1);
            this.isForegroundVisible = false;
        }
    }

    private final void releaseWakeLock() {
        PowerManager.WakeLock wakeLock = this.wakeLock;
        if (wakeLock != null && wakeLock.isHeld()) {
            wakeLock.release();
        }
        this.wakeLock = null;
    }

    private final void showForegroundNotification() {
        if (this.isForegroundVisible) {
            return;
        }
        startForeground(NOTIFICATION_ID, createSilentNotification());
        this.isForegroundVisible = true;
    }

    private final void startReconnectionMonitor(String code) {
        this.reconnectJob = qs2.W(this.serviceScope, null, null, new mj1(this, code, (cw0) null, 18), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopService() {
        qu2 qu2Var = this.reconnectJob;
        if (qu2Var != null) {
            qu2Var.f(null);
        }
        getNotificationWebSocketService().d();
        releaseWakeLock();
        hideForegroundNotification();
        stopSelf();
    }

    private final void updateForegroundState(boolean appInForeground) {
        if (appInForeground) {
            hideForegroundNotification();
        } else {
            showForegroundNotification();
        }
    }

    public final d14 getNotificationWebSocketService() {
        d14 d14Var = this.notificationWebSocketService;
        if (d14Var != null) {
            return d14Var;
        }
        qs2.c0("notificationWebSocketService");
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

    @Override // defpackage.td2, android.app.Service
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
        acquireWakeLock();
        try {
            cw0 cw0Var = null;
            this.logoutObserverJob = qs2.W(this.serviceScope, null, null, new s04(this, cw0Var, 0), 3);
            qs2.W(this.serviceScope, null, null, new s04(this, cw0Var, 1), 3);
        } catch (Exception e) {
            Log.w("NotificationService", "Could not observe logout events", e);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        qu2 qu2Var = this.logoutObserverJob;
        if (qu2Var != null) {
            qu2Var.f(null);
        }
        qu2 qu2Var2 = this.reconnectJob;
        if (qu2Var2 != null) {
            qu2Var2.f(null);
        }
        getNotificationWebSocketService().d();
        releaseWakeLock();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:43:0x007e  */
    /* JADX WARN: Code duplicated, block: B:45:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:50:0x0099  */
    /* JADX WARN: Code duplicated, block: B:52:0x009d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        String strA;
        String str;
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            switch (action.hashCode()) {
                case -1423767723:
                    if (action.equals(ACTION_APP_BACKGROUND)) {
                        if (this.userCode == null) {
                            Companion.getClass();
                            String strA2 = q04.a(this);
                            this.userCode = strA2;
                            if (strA2 != null) {
                                connectWebSocket(strA2);
                            }
                        }
                        updateForegroundState(false);
                        return 1;
                    }
                    Companion.getClass();
                    strA = q04.a(this);
                    this.userCode = strA;
                    if (strA != null) {
                        stopSelf();
                        return 2;
                    }
                    PictaApp pictaApp = PictaApp.m;
                    updateForegroundState(PictaApp.n > 0);
                    str = this.userCode;
                    if (str != null) {
                        connectWebSocket(str);
                    }
                    break;
                    break;
                case -528730005:
                    if (action.equals("ACTION_STOP")) {
                        stopService();
                        return 2;
                    }
                    Companion.getClass();
                    strA = q04.a(this);
                    this.userCode = strA;
                    if (strA != null) {
                        stopSelf();
                        return 2;
                    }
                    PictaApp pictaApp2 = PictaApp.m;
                    updateForegroundState(PictaApp.n > 0);
                    str = this.userCode;
                    if (str != null) {
                        connectWebSocket(str);
                    }
                    break;
                    break;
                case 789225721:
                    if (action.equals(ACTION_START)) {
                        String stringExtra = intent.getStringExtra(EXTRA_USER_CODE);
                        if (stringExtra == null) {
                            Companion.getClass();
                            stringExtra = q04.a(this);
                        }
                        this.userCode = stringExtra;
                        PictaApp pictaApp3 = PictaApp.m;
                        updateForegroundState(PictaApp.n > 0);
                        String str2 = this.userCode;
                        if (str2 != null) {
                            connectWebSocket(str2);
                            return 1;
                        }
                    } else {
                        Companion.getClass();
                        strA = q04.a(this);
                        this.userCode = strA;
                        if (strA != null) {
                            stopSelf();
                            return 2;
                        }
                        PictaApp pictaApp4 = PictaApp.m;
                        updateForegroundState(PictaApp.n > 0);
                        str = this.userCode;
                        if (str != null) {
                            connectWebSocket(str);
                        }
                    }
                    break;
                case 1892883306:
                    if (action.equals(ACTION_APP_FOREGROUND)) {
                        updateForegroundState(true);
                        return 1;
                    }
                    Companion.getClass();
                    strA = q04.a(this);
                    this.userCode = strA;
                    if (strA != null) {
                        stopSelf();
                        return 2;
                    }
                    PictaApp pictaApp5 = PictaApp.m;
                    updateForegroundState(PictaApp.n > 0);
                    str = this.userCode;
                    if (str != null) {
                        connectWebSocket(str);
                    }
                    break;
                    break;
                default:
                    Companion.getClass();
                    strA = q04.a(this);
                    this.userCode = strA;
                    if (strA != null) {
                        stopSelf();
                        return 2;
                    }
                    PictaApp pictaApp6 = PictaApp.m;
                    updateForegroundState(PictaApp.n > 0);
                    str = this.userCode;
                    if (str != null) {
                        connectWebSocket(str);
                    }
                    break;
                    break;
            }
        } else {
            Companion.getClass();
            strA = q04.a(this);
            this.userCode = strA;
            if (strA != null) {
                stopSelf();
                return 2;
            }
            PictaApp pictaApp7 = PictaApp.m;
            updateForegroundState(PictaApp.n > 0);
            str = this.userCode;
            if (str != null) {
                connectWebSocket(str);
            }
        }
        return 1;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent rootIntent) {
        super.onTaskRemoved(rootIntent);
        Companion.getClass();
        if (!getSharedPreferences(PREFS_NAME, 0).getBoolean(PREF_SERVICE_ENABLED, false) || this.userCode == null) {
            return;
        }
        Intent intent = new Intent(this, (Class<?>) NotificationForegroundService.class);
        intent.setAction(ACTION_START);
        intent.putExtra(EXTRA_USER_CODE, this.userCode);
        if (Build.VERSION.SDK_INT >= 26) {
            startForegroundService(intent);
        } else {
            startService(intent);
        }
    }

    public final void setNotificationWebSocketService(d14 d14Var) {
        d14Var.getClass();
        this.notificationWebSocketService = d14Var;
    }

    public final void setSessionManager(tj5 tj5Var) {
        tj5Var.getClass();
        this.sessionManager = tj5Var;
    }
}
