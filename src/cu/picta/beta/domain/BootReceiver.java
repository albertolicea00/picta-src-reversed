package cu.picta.beta.domain;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.UserManager;
import android.util.Log;
import defpackage.a10;
import defpackage.fy5;
import defpackage.q04;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcu/picta/beta/domain/BootReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lnn6;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Companion", "a10", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BootReceiver extends BroadcastReceiver {
    public static final int $stable = 8;
    public static final a10 Companion = new a10();
    private static final String TAG = "BootReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        if (action.equals("android.intent.action.BOOT_COMPLETED") || action.equals("android.intent.action.QUICKBOOT_POWERON") || action.equals("com.htc.intent.action.QUICKBOOT_POWERON")) {
            UserManager userManager = (UserManager) context.getSystemService(UserManager.class);
            if (userManager != null && !userManager.isUserUnlocked()) {
                Log.i(TAG, "Boot recibido antes de desbloqueo; se omite arranque del servicio");
                return;
            }
            NotificationForegroundService.Companion.getClass();
            if (context.getSharedPreferences("notification_service_prefs", 0).getBoolean("service_enabled", false)) {
                String strA = q04.a(context);
                if (strA == null || fy5.K(strA)) {
                    Log.w(TAG, "Boot recibido pero no hay codigo de usuario guardado");
                    return;
                }
                try {
                    q04.c(context, strA);
                } catch (IllegalStateException e) {
                    Log.e(TAG, "Inicio en boot no permitido por el sistema", e);
                } catch (SecurityException e2) {
                    Log.e(TAG, "No se pudo iniciar el servicio al reiniciar (SecurityException)", e2);
                } catch (RuntimeException e3) {
                    Log.e(TAG, "Fallo inesperado al iniciar servicio en boot", e3);
                }
            }
        }
    }
}
