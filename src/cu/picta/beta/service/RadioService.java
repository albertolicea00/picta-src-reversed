package cu.picta.beta.service;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;
import androidx.media3.common.MediaItem;
import androidx.media3.common.d;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.session.MediaSessionService;
import cu.picta.beta.MainActivity;
import defpackage.ak3;
import defpackage.b00;
import defpackage.bj3;
import defpackage.bz4;
import defpackage.cc6;
import defpackage.cj3;
import defpackage.cz4;
import defpackage.di4;
import defpackage.dz4;
import defpackage.ez4;
import defpackage.fi3;
import defpackage.fi4;
import defpackage.fy5;
import defpackage.g00;
import defpackage.gr;
import defpackage.hv0;
import defpackage.hv1;
import defpackage.kh6;
import defpackage.kn2;
import defpackage.mk3;
import defpackage.o81;
import defpackage.oi3;
import defpackage.ou1;
import defpackage.p07;
import defpackage.q81;
import defpackage.qi3;
import defpackage.qk3;
import defpackage.qs2;
import defpackage.r71;
import defpackage.ri3;
import defpackage.s51;
import defpackage.si3;
import defpackage.t11;
import defpackage.t81;
import defpackage.ti3;
import defpackage.ti4;
import defpackage.tj3;
import defpackage.tw4;
import defpackage.ui3;
import defpackage.ui4;
import defpackage.uy0;
import defpackage.vh6;
import defpackage.vi3;
import defpackage.vi4;
import defpackage.vo3;
import defpackage.wi4;
import defpackage.wp2;
import defpackage.xi4;
import defpackage.y35;
import defpackage.yj3;
import defpackage.ys6;
import defpackage.zd1;
import defpackage.zf3;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 Y2\u00020\u00012\u00020\u00022\u00020\u0003:\u0003Z[\\B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u001b\u0010\u000b\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u001c\u0010\u0005J\u001f\u0010 \u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0014H\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u0004\u0018\u00010\u001d2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0006H\u0016¢\u0006\u0004\b2\u0010\u0005J)\u00106\u001a\u00020*2\b\u00103\u001a\u0004\u0018\u00010\"2\u0006\u00104\u001a\u00020*2\u0006\u00105\u001a\u00020*H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00062\u0006\u00108\u001a\u00020*H\u0016¢\u0006\u0004\b9\u0010-J\u0017\u0010;\u001a\u00020*2\b\u0010:\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b;\u0010<R\u0018\u0010=\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010B\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010D\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010CR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010K\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010M\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010P\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010S\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010U\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010LR\u0014\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006]"}, d2 = {"Lcu/picta/beta/service/RadioService;", "Landroidx/media3/session/MediaSessionService;", "Lvi4;", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "<init>", "()V", "Lnn6;", "initializeService", "setupNotificationProvider", MediaItem.DEFAULT_MEDIA_ID, "streamUrl", "setupPlayer", "(Ljava/lang/String;)V", "Landroidx/media3/common/MediaItem;", "createMediaItem", "(Ljava/lang/String;)Landroidx/media3/common/MediaItem;", "Lq81;", "createOptimizedLoadControl", "()Lq81;", "setupMediaSession", MediaItem.DEFAULT_MEDIA_ID, "requestAudioFocus", "()Z", "abandonAudioFocus", "scheduleReconnect", "attemptReconnect", "resetReconnectState", "closeServiceCompletely", "onCreate", "Lak3;", "session", "startInForegroundRequired", "onUpdateNotification", "(Lak3;Z)V", "Landroid/content/Intent;", "rootIntent", "onTaskRemoved", "(Landroid/content/Intent;)V", "Ldi4;", "error", "onPlayerError", "(Ldi4;)V", MediaItem.DEFAULT_MEDIA_ID, "playbackState", "onPlaybackStateChanged", "(I)V", "Lyj3;", "controllerInfo", "onGetSession", "(Lyj3;)Lak3;", "onDestroy", "intent", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "focusChange", "onAudioFocusChange", "stationName", "getRadioLogoRes", "(Ljava/lang/String;)I", "mediaSession", "Lak3;", "Landroidx/media3/exoplayer/ExoPlayer;", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "currentStreamUrl", "Ljava/lang/String;", "currentStationName", "Landroid/media/AudioManager;", "audioManager", "Landroid/media/AudioManager;", "Landroid/media/AudioFocusRequest;", "audioFocusRequest", "Landroid/media/AudioFocusRequest;", "playOnFocusGain", "Z", "reconnectAttempts", "I", MediaItem.DEFAULT_MEDIA_ID, "currentReconnectDelay", "J", "Landroid/os/Handler;", "reconnectHandler", "Landroid/os/Handler;", "isReconnecting", "Ljava/lang/Runnable;", "reconnectRunnable", "Ljava/lang/Runnable;", "Companion", "dz4", "ez4", "zf3", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RadioService extends MediaSessionService implements vi4, AudioManager.OnAudioFocusChangeListener {
    public static final int $stable = 8;
    public static final String ACTION_CLOSE = "ACTION_CLOSE";
    public static final String ACTION_INIT = "ACTION_INIT";
    public static final String ACTION_PAUSE = "ACTION_PAUSE";
    public static final String ACTION_STOP = "ACTION_STOP";
    public static final dz4 Companion = new dz4();
    private static final int MAX_RECONNECT_ATTEMPTS = 10;
    private AudioFocusRequest audioFocusRequest;
    private AudioManager audioManager;
    private boolean isReconnecting;
    private ak3 mediaSession;
    private boolean playOnFocusGain;
    private ExoPlayer player;
    private int reconnectAttempts;
    private String currentStreamUrl = "https://live.picta.cu/live/463defa0f2a04d27850f35a6950a0a13.m3u8";
    private String currentStationName = "CubanDjPro Radio";
    private long currentReconnectDelay = 1000;
    private final Handler reconnectHandler = new Handler(Looper.getMainLooper());
    private final Runnable reconnectRunnable = new cz4(this, 1);

    private final void abandonAudioFocus() {
        if (Build.VERSION.SDK_INT < 26) {
            AudioManager audioManager = this.audioManager;
            if (audioManager != null) {
                audioManager.abandonAudioFocus(this);
                return;
            } else {
                qs2.c0("audioManager");
                throw null;
            }
        }
        AudioFocusRequest audioFocusRequest = this.audioFocusRequest;
        if (audioFocusRequest != null) {
            AudioManager audioManager2 = this.audioManager;
            if (audioManager2 != null) {
                audioManager2.abandonAudioFocusRequest(audioFocusRequest);
            } else {
                qs2.c0("audioManager");
                throw null;
            }
        }
    }

    private final void attemptReconnect() {
        this.reconnectAttempts++;
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            hv1 hv1Var = (hv1) exoPlayer;
            hv1Var.b();
            if (requestAudioFocus()) {
                hv1Var.V(true);
            }
        }
        this.currentReconnectDelay = Math.min((long) (this.currentReconnectDelay * 2.0d), 30000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeServiceCompletely() {
        new Handler(Looper.getMainLooper()).post(new cz4(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void closeServiceCompletely$lambda$0(RadioService radioService) {
        radioService.resetReconnectState();
        radioService.abandonAudioFocus();
        ExoPlayer exoPlayer = radioService.player;
        if (exoPlayer != null) {
            ((hv1) exoPlayer).stop();
        }
        new Handler(Looper.getMainLooper()).post(new cz4(radioService, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void closeServiceCompletely$lambda$0$0(RadioService radioService) {
        ak3 ak3Var = radioService.mediaSession;
        if (ak3Var != null) {
            ak3Var.b();
        }
        radioService.mediaSession = null;
        ExoPlayer exoPlayer = radioService.player;
        if (exoPlayer != null) {
            ((hv1) exoPlayer).a();
        }
        radioService.player = null;
        radioService.stopForeground(1);
        radioService.stopSelf();
    }

    private final MediaItem createMediaItem(String streamUrl) throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = 2;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), getRadioLogoRes(this.currentStationName), options);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            bitmapDecodeResource.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
            bitmapDecodeResource.recycle();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            oi3 oi3Var = new oi3();
            ri3 ri3Var = new ri3();
            List list = Collections.EMPTY_LIST;
            y35 y35Var = y35.o;
            vi3 vi3Var = vi3.d;
            String strI = mk3.i("radio_stream_", this.currentStationName);
            d dVar = null;
            Uri uri = streamUrl == null ? null : Uri.parse(streamUrl);
            bj3 bj3Var = new bj3();
            bj3Var.b = this.currentStationName;
            bj3Var.a = "Picta Radio";
            bj3Var.b(byteArray, 3);
            bj3Var.s = Boolean.TRUE;
            cj3 cj3Var = new cj3(bj3Var);
            ti3 ti3Var = new ti3();
            ti3Var.a = 15000L;
            ti3Var.b = 10000L;
            ti3Var.c = 30000L;
            ti3Var.d = 0.97f;
            ti3Var.e = 1.03f;
            ti3 ti3VarA = new ui3(ti3Var).a();
            hv0.B(((Uri) ri3Var.e) == null || ((UUID) ri3Var.d) != null);
            si3 si3Var = null;
            if (uri != null) {
                if (((UUID) ri3Var.d) != null) {
                    si3Var = new si3(ri3Var);
                }
                dVar = new d(uri, null, si3Var, null, list, null, y35Var, null, -9223372036854775807L);
            }
            return new MediaItem(strI, new qi3(oi3Var), dVar, new ui3(ti3VarA), cj3Var, vi3Var);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                p07.J(byteArrayOutputStream, th);
                throw th2;
            }
        }
    }

    public static /* synthetic */ MediaItem createMediaItem$default(RadioService radioService, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "https://live.picta.cu/live/463defa0f2a04d27850f35a6950a0a13.m3u8";
        }
        return radioService.createMediaItem(str);
    }

    private final q81 createOptimizedLoadControl() {
        o81 o81Var = new o81();
        o81Var.b(15000, 50000, 2500, 5000);
        hv0.B(!o81Var.p);
        o81Var.k = -1;
        o81Var.c();
        return o81Var.a();
    }

    private final void initializeService() throws IOException {
        Object systemService = getSystemService("audio");
        systemService.getClass();
        this.audioManager = (AudioManager) systemService;
        setupNotificationProvider();
        setupPlayer$default(this, null, 1, null);
        setupMediaSession();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reconnectRunnable$lambda$0(RadioService radioService) {
        if (radioService.isReconnecting) {
            radioService.attemptReconnect();
        }
    }

    private final boolean requestAudioFocus() {
        if (Build.VERSION.SDK_INT >= 26) {
            AudioFocusRequest audioFocusRequestBuild = bz4.j().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).setAcceptsDelayedFocusGain(true).setWillPauseWhenDucked(false).setOnAudioFocusChangeListener(this).build();
            this.audioFocusRequest = audioFocusRequestBuild;
            AudioManager audioManager = this.audioManager;
            if (audioManager == null) {
                qs2.c0("audioManager");
                throw null;
            }
            audioFocusRequestBuild.getClass();
            if (audioManager.requestAudioFocus(audioFocusRequestBuild) != 1) {
                return false;
            }
        } else {
            AudioManager audioManager2 = this.audioManager;
            if (audioManager2 == null) {
                qs2.c0("audioManager");
                throw null;
            }
            if (audioManager2.requestAudioFocus(this, 3, 1) != 1) {
                return false;
            }
        }
        return true;
    }

    private final void resetReconnectState() {
        this.isReconnecting = false;
        this.reconnectAttempts = 0;
        this.currentReconnectDelay = 1000L;
        this.reconnectHandler.removeCallbacks(this.reconnectRunnable);
    }

    private final void scheduleReconnect() {
        this.reconnectHandler.postDelayed(this.reconnectRunnable, this.currentReconnectDelay);
    }

    private final void setupMediaSession() {
        ExoPlayer exoPlayer;
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            tj3 tj3Var = new tj3(this, exoPlayer2);
            tj3Var.d = new zf3(this);
            PendingIntent activity = PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MainActivity.class), 201326592);
            int i = Build.VERSION.SDK_INT;
            if (i >= 31) {
                hv0.q(activity.isActivity());
            }
            activity.getClass();
            tj3Var.e = activity;
            hv0.B(!tj3Var.n);
            tj3Var.n = true;
            Object obj = ak3.b;
            int iIntValue = ((Integer) qk3.F.get()).intValue();
            Context context = tj3Var.a;
            if (i < 27) {
                iIntValue = Math.max(iIntValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
            }
            b00 b00Var = tj3Var.h;
            if (b00Var == null) {
                r71 r71Var = new r71(context);
                r71Var.c = iIntValue;
                r71Var.b = true;
                tj3Var.h = new t11(r71Var);
            } else {
                tj3Var.h = new g00(b00Var, iIntValue, 10);
            }
            if (i == 29) {
                b00 b00Var2 = tj3Var.h;
                AtomicReference atomicReference = tj3.o;
                kn2 kn2Var = (kn2) atomicReference.get();
                if (kn2Var == null) {
                    Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                    Point point = new Point();
                    defaultDisplay.getSize(point);
                    Point point2 = new Point();
                    defaultDisplay.getRealSize(point2);
                    int i2 = point2.y;
                    int i3 = point2.x;
                    Point point3 = new Point(i2 - (i3 - point.x), i3 - (i2 - point.y));
                    kn2 kn2Var2 = new kn2(new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)});
                    atomicReference.set(kn2Var2);
                    kn2Var = kn2Var2;
                }
                tj3Var.h = new fi3(15, b00Var2, kn2Var);
            }
            tj3Var.h = new wp2(tj3Var.h);
            this.mediaSession = new ak3(tj3Var.a, tj3Var.c, tj3Var.b, tj3Var.e, tj3Var.j, tj3Var.k, tj3Var.l, tj3Var.d, tj3Var.f, tj3Var.g, tj3Var.h, tj3Var.i, tj3Var.m);
        }
        if (!requestAudioFocus() || (exoPlayer = this.player) == null) {
            return;
        }
        ((hv1) exoPlayer).V(true);
    }

    private final void setupNotificationProvider() {
        s51 s51Var = new s51(24);
        int i = t81.h;
        ez4 ez4Var = new ez4(this, s51Var);
        ez4Var.e = tw4.picta_logo;
        setMediaNotificationProvider(ez4Var);
    }

    private final void setupPlayer(String streamUrl) throws IOException {
        if (streamUrl == null) {
            streamUrl = this.currentStreamUrl;
        }
        this.currentStreamUrl = streamUrl;
        MediaItem mediaItemCreateMediaItem = createMediaItem(streamUrl);
        q81 q81VarCreateOptimizedLoadControl = createOptimizedLoadControl();
        ou1 ou1Var = new ou1(this);
        ou1Var.b(q81VarCreateOptimizedLoadControl);
        hv0.B(!ou1Var.A);
        ou1Var.k = true;
        hv1 hv1VarA = ou1Var.a();
        hv1VarA.V(false);
        hv1VarA.p0(0);
        hv1VarA.c0(mediaItemCreateMediaItem);
        hv1VarA.R(0.7f);
        hv1VarA.m.a(this);
        hv1VarA.b();
        this.player = hv1VarA;
    }

    public static /* synthetic */ void setupPlayer$default(RadioService radioService, String str, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            str = null;
        }
        radioService.setupPlayer(str);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final int getRadioLogoRes(String stationName) {
        String string;
        if (stationName != null) {
            String lowerCase = stationName.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            string = fy5.Y(lowerCase).toString();
        } else {
            string = null;
        }
        if (string != null) {
            switch (string.hashCode()) {
                case -1868102705:
                    if (string.equals("radio reloj")) {
                        return tw4.radioreloj;
                    }
                    break;
                case -1866377736:
                    if (string.equals("radio taino")) {
                        return tw4.radiotaino;
                    }
                    break;
                case -863682518:
                    if (string.equals("cubandjpro")) {
                        return tw4.cubandj_radio;
                    }
                    break;
                case 112877:
                    if (string.equals("rhc")) {
                        return tw4.radiohabana;
                    }
                    break;
                case 40102226:
                    if (string.equals("radio rebelde")) {
                        return tw4.radiorebelde;
                    }
                    break;
                case 669723206:
                    if (string.equals("habana radio")) {
                        return tw4.radiohabana;
                    }
                    break;
                case 1079367854:
                    if (string.equals("radio progreso")) {
                        return tw4.radioprogreso;
                    }
                    break;
                case 1571069141:
                    if (string.equals("radio enciclopedia")) {
                        return tw4.radio_enciclopedia;
                    }
                    break;
            }
        }
        return tw4.radio_default;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int focusChange) {
        if (focusChange == -3) {
            ExoPlayer exoPlayer = this.player;
            if (exoPlayer != null) {
                ((hv1) exoPlayer).R(0.3f);
                return;
            }
            return;
        }
        if (focusChange == -2) {
            ExoPlayer exoPlayer2 = this.player;
            this.playOnFocusGain = exoPlayer2 != null ? ((hv1) exoPlayer2).h0() : false;
            ExoPlayer exoPlayer3 = this.player;
            if (exoPlayer3 != null) {
                ((hv1) exoPlayer3).V(false);
                return;
            }
            return;
        }
        if (focusChange == -1) {
            this.playOnFocusGain = false;
            ExoPlayer exoPlayer4 = this.player;
            if (exoPlayer4 != null) {
                ((hv1) exoPlayer4).V(false);
                return;
            }
            return;
        }
        if (focusChange != 1) {
            return;
        }
        if (this.playOnFocusGain) {
            ExoPlayer exoPlayer5 = this.player;
            if (exoPlayer5 != null) {
                ((hv1) exoPlayer5).V(true);
            }
            this.playOnFocusGain = false;
        }
        ExoPlayer exoPlayer6 = this.player;
        if (exoPlayer6 != null) {
            ((hv1) exoPlayer6).R(0.7f);
        }
    }

    @Override // androidx.media3.session.MediaSessionService, defpackage.f53, android.app.Service
    public void onCreate() throws IOException {
        super.onCreate();
        initializeService();
    }

    @Override // androidx.media3.session.MediaSessionService, defpackage.f53, android.app.Service
    public void onDestroy() {
        resetReconnectState();
        abandonAudioFocus();
        ak3 ak3Var = this.mediaSession;
        if (ak3Var != null) {
            ak3Var.a().a();
            ak3Var.b();
        }
        this.mediaSession = null;
        this.player = null;
        super.onDestroy();
    }

    @Override // androidx.media3.session.MediaSessionService
    public ak3 onGetSession(yj3 controllerInfo) {
        controllerInfo.getClass();
        return this.mediaSession;
    }

    @Override // defpackage.vi4
    public void onPlaybackStateChanged(int playbackState) {
        if (playbackState == 3) {
            resetReconnectState();
        }
    }

    @Override // defpackage.vi4
    public void onPlayerError(di4 error) {
        error.getClass();
        if (this.isReconnecting || this.reconnectAttempts >= 10) {
            return;
        }
        this.isReconnecting = true;
        scheduleReconnect();
    }

    @Override // androidx.media3.session.MediaSessionService, android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) throws IOException {
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -529033863) {
                if (iHashCode != -528730005) {
                    if (iHashCode == 785908365 && action.equals(ACTION_PAUSE)) {
                        ExoPlayer exoPlayer = this.player;
                        if (exoPlayer != null) {
                            ((hv1) exoPlayer).V(false);
                        }
                        abandonAudioFocus();
                    }
                } else if (action.equals("ACTION_STOP")) {
                    ExoPlayer exoPlayer2 = this.player;
                    if (exoPlayer2 != null) {
                        ((hv1) exoPlayer2).stop();
                    }
                    abandonAudioFocus();
                    stopSelf();
                }
            } else if (action.equals(ACTION_INIT)) {
                String stringExtra = intent.getStringExtra("STREAM_URL");
                String stringExtra2 = intent.getStringExtra("STATION_NAME");
                if (stringExtra2 == null || fy5.K(stringExtra2)) {
                    stringExtra2 = "CubanDjPro Radio";
                }
                this.currentStationName = stringExtra2;
                if (this.player == null || this.mediaSession == null) {
                    if (stringExtra != null && !fy5.K(stringExtra)) {
                        this.currentStreamUrl = stringExtra;
                    }
                    initializeService();
                } else if (stringExtra != null && !fy5.K(stringExtra) && !qs2.H(stringExtra, this.currentStreamUrl)) {
                    this.currentStreamUrl = stringExtra;
                    ExoPlayer exoPlayer3 = this.player;
                    if (exoPlayer3 != null) {
                        hv1 hv1Var = (hv1) exoPlayer3;
                        hv1Var.c0(createMediaItem(stringExtra));
                        hv1Var.b();
                        if (requestAudioFocus()) {
                            hv1Var.V(true);
                        }
                    }
                }
            }
        }
        super.onStartCommand(intent, flags, startId);
        return 1;
    }

    @Override // androidx.media3.session.MediaSessionService, android.app.Service
    public void onTaskRemoved(Intent rootIntent) {
        xi4 xi4VarA;
        ak3 ak3Var = this.mediaSession;
        if (!((ak3Var == null || (xi4VarA = ak3Var.a()) == null) ? false : xi4VarA.h0())) {
            closeServiceCompletely();
        }
        super.onTaskRemoved(rootIntent);
    }

    @Override // androidx.media3.session.MediaSessionService
    public void onUpdateNotification(ak3 session, boolean startInForegroundRequired) {
        session.getClass();
        super.onUpdateNotification(session, startInForegroundRequired);
        if (session.a().h0() || startInForegroundRequired) {
            return;
        }
        stopForeground(2);
    }

    @Override // defpackage.vi4
    @Deprecated
    public /* bridge */ /* synthetic */ void onCues(List list) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(wi4 wi4Var, wi4 wi4Var2, int i) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onAudioAttributesChanged(gr grVar) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(ti4 ti4Var) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onCues(uy0 uy0Var) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onDeviceInfoChanged(zd1 zd1Var) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z) {
    }

    @Override // defpackage.vi4
    @Deprecated
    public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onMediaMetadataChanged(cj3 cj3Var) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onMetadata(vo3 vo3Var) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(fi4 fi4Var) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onPlayerErrorChanged(di4 di4Var) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(cj3 cj3Var) {
    }

    @Override // defpackage.vi4
    @Deprecated
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(kh6 kh6Var) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onTracksChanged(vh6 vh6Var) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onVideoSizeChanged(ys6 ys6Var) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onVolumeChanged(float f) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onEvents(xi4 xi4Var, ui4 ui4Var) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onMediaItemTransition(MediaItem mediaItem, int i) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
    }

    @Override // defpackage.vi4
    @Deprecated
    public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
    }

    @Override // defpackage.vi4
    public /* bridge */ /* synthetic */ void onTimelineChanged(cc6 cc6Var, int i) {
    }
}
