package cu.picta.beta;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.runtime.d;
import androidx.media3.common.MediaItem;
import cu.picta.beta.data.remote.model.auth.UserResponse;
import defpackage.a72;
import defpackage.ao1;
import defpackage.bu6;
import defpackage.bw0;
import defpackage.bx0;
import defpackage.by0;
import defpackage.cw0;
import defpackage.dq5;
import defpackage.dy;
import defpackage.ej0;
import defpackage.fh0;
import defpackage.fw5;
import defpackage.fy5;
import defpackage.gj5;
import defpackage.h35;
import defpackage.hq0;
import defpackage.i82;
import defpackage.ib3;
import defpackage.il5;
import defpackage.iq0;
import defpackage.jb3;
import defpackage.k0;
import defpackage.k03;
import defpackage.k16;
import defpackage.kb3;
import defpackage.l26;
import defpackage.l93;
import defpackage.lb3;
import defpackage.lj0;
import defpackage.ll5;
import defpackage.m6;
import defpackage.mb3;
import defpackage.mj1;
import defpackage.nj0;
import defpackage.nn6;
import defpackage.o72;
import defpackage.oh6;
import defpackage.ou3;
import defpackage.oy3;
import defpackage.p4;
import defpackage.p43;
import defpackage.p7;
import defpackage.pn;
import defpackage.pn0;
import defpackage.ps0;
import defpackage.ps2;
import defpackage.pu;
import defpackage.q43;
import defpackage.q93;
import defpackage.qg;
import defpackage.qn;
import defpackage.qs2;
import defpackage.qu3;
import defpackage.rb3;
import defpackage.s15;
import defpackage.s40;
import defpackage.sd2;
import defpackage.sd5;
import defpackage.sn1;
import defpackage.su;
import defpackage.t85;
import defpackage.tc2;
import defpackage.tn1;
import defpackage.u03;
import defpackage.uf1;
import defpackage.ug0;
import defpackage.un1;
import defpackage.vd;
import defpackage.vf1;
import defpackage.vn1;
import defpackage.wc5;
import defpackage.wn1;
import defpackage.xn1;
import defpackage.y40;
import defpackage.y43;
import defpackage.ye5;
import defpackage.yi;
import defpackage.yn0;
import defpackage.yn1;
import defpackage.z04;
import defpackage.zn1;
import defpackage.zx0;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u00062²\u0006\f\u0010,\u001a\u00020+8\nX\u008a\u0084\u0002²\u0006\f\u0010-\u001a\u00020+8\nX\u008a\u0084\u0002²\u0006\f\u0010.\u001a\u00020+8\nX\u008a\u0084\u0002²\u0006\f\u0010/\u001a\u00020+8\nX\u008a\u0084\u0002²\u0006\u000e\u00101\u001a\u0004\u0018\u0001008\nX\u008a\u0084\u0002"}, d2 = {"Lcu/picta/beta/MainActivity;", "Lon0;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Lnn6;", "onNewIntent", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lrb3;", "viewModel", "AdjustScreenOrientation", "(Lrb3;Liq0;I)V", "ObserveOrientation", "Lsu;", "authViewModel", "Lz04;", "notificationServiceViewModel", "ManageNotificationService", "(Lsu;Lz04;Liq0;I)V", MediaItem.DEFAULT_MEDIA_ID, "orientation", "LockScreenOrientation", "(ILiq0;I)V", "Loh6;", "matomoTracker", "Loh6;", "getMatomoTracker", "()Loh6;", "setMatomoTracker", "(Loh6;)V", "Lou3;", "_newIntentFlow", "Lou3;", "Lil5;", "newIntentFlow", "Lil5;", "getNewIntentFlow", "()Lil5;", MediaItem.DEFAULT_MEDIA_ID, "isConnected", "isFullScreen", "isPlayerScreenActive", "isLoggedIn", "Lcu/picta/beta/data/remote/model/auth/UserResponse;", "userData", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MainActivity extends sd2 {
    public static final int $stable = 8;
    private final ou3 _newIntentFlow;
    public oh6 matomoTracker;
    private final il5 newIntentFlow;

    public MainActivity() {
        ll5 ll5VarI = s40.i(0, 1, null, 4);
        this._newIntentFlow = ll5VarI;
        this.newIntentFlow = ll5VarI;
    }

    private static final boolean AdjustScreenOrientation$lambda$0(fw5 fw5Var) {
        return ((Boolean) fw5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uf1 AdjustScreenOrientation$lambda$1$0(Context context, fw5 fw5Var, vf1 vf1Var) {
        vf1Var.getClass();
        Activity activityP = qs2.P(context);
        if (activityP != null) {
            activityP.setRequestedOrientation(AdjustScreenOrientation$lambda$0(fw5Var) ? 6 : 1);
        }
        return new qg(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nn6 AdjustScreenOrientation$lambda$2(MainActivity mainActivity, rb3 rb3Var, int i, iq0 iq0Var, int i2) {
        mainActivity.AdjustScreenOrientation(rb3Var, iq0Var, bw0.I(i | 1));
        return nn6.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uf1 LockScreenOrientation$lambda$0$0(Context context, int i, vf1 vf1Var) {
        vf1Var.getClass();
        Activity activityP = qs2.P(context);
        if (activityP == null) {
            return new qg(3);
        }
        int requestedOrientation = activityP.getRequestedOrientation();
        activityP.setRequestedOrientation(i);
        return new lb3(activityP, requestedOrientation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nn6 LockScreenOrientation$lambda$1(MainActivity mainActivity, int i, int i2, iq0 iq0Var, int i3) {
        mainActivity.LockScreenOrientation(i, iq0Var, bw0.I(i2 | 1));
        return nn6.a;
    }

    private static final boolean ManageNotificationService$lambda$0(fw5 fw5Var) {
        return ((Boolean) fw5Var.getValue()).booleanValue();
    }

    private static final UserResponse ManageNotificationService$lambda$1(fw5 fw5Var) {
        return (UserResponse) fw5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final uf1 ManageNotificationService$lambda$2$0(String str, z04 z04Var, y43 y43Var, fw5 fw5Var, vf1 vf1Var) {
        vf1Var.getClass();
        cw0 cw0Var = null;
        if (!ManageNotificationService$lambda$0(fw5Var) || fy5.K(str)) {
            z04Var.getClass();
            qs2.W(ps2.y(z04Var), null, null, new pn(9, cw0Var, z04Var), 3);
            return new qg(4);
        }
        z04Var.getClass();
        if (!((Boolean) z04Var.c.getValue()).booleanValue()) {
            qs2.W(ps2.y(z04Var), null, null, new pu(z04Var, str, cw0Var, 10), 3);
        }
        p4 p4Var = new p4(2, z04Var);
        y43Var.getLifecycle().a(p4Var);
        if (y43Var.getLifecycle().b().compareTo(q43.n) >= 0) {
            z04Var.e(true);
        }
        return new qn(6, y43Var, p4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ManageNotificationService$lambda$2$0$1(z04 z04Var, y43 y43Var, p43 p43Var) {
        y43Var.getClass();
        p43Var.getClass();
        int i = mb3.a[p43Var.ordinal()];
        if (i == 1) {
            z04Var.e(true);
        } else {
            if (i != 2) {
                return;
            }
            z04Var.e(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nn6 ManageNotificationService$lambda$3(MainActivity mainActivity, su suVar, z04 z04Var, int i, iq0 iq0Var, int i2) {
        mainActivity.ManageNotificationService(suVar, z04Var, iq0Var, bw0.I(i | 1));
        return nn6.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ObserveOrientation$lambda$0(fw5 fw5Var) {
        return ((Boolean) fw5Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nn6 ObserveOrientation$lambda$2(MainActivity mainActivity, rb3 rb3Var, int i, iq0 iq0Var, int i2) {
        mainActivity.ObserveOrientation(rb3Var, iq0Var, bw0.I(i | 1));
        return nn6.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nn6 onCreate$lambda$0(MainActivity mainActivity, iq0 iq0Var, int i) {
        int i2 = 0;
        i82 i82Var = (i82) iq0Var;
        if (i82Var.Q(i & 1, (i & 3) != 2)) {
            ye5.a(false, s40.B(-1847212705, new kb3(mainActivity, i2), i82Var), i82Var, 48);
        } else {
            i82Var.T();
        }
        return nn6.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nn6 onCreate$lambda$0$0(MainActivity mainActivity, iq0 iq0Var, int i) {
        int i2 = 1;
        i82 i82Var = (i82) iq0Var;
        if (i82Var.Q(i & 1, (i & 3) != 2)) {
            k16.a(dq5.c, null, ((lj0) i82Var.j(nj0.a)).n, 0L, 0.0f, 0.0f, null, s40.B(-1468030172, new kb3(mainActivity, i2), i82Var), i82Var, 12582918, 122);
        } else {
            i82Var.T();
        }
        return nn6.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nn6 onCreate$lambda$0$0$0(MainActivity mainActivity, iq0 iq0Var, int i) {
        i82 i82Var = (i82) iq0Var;
        if (i82Var.Q(i & 1, (i & 3) != 2)) {
            bu6 bu6VarA = q93.a(i82Var);
            if (bu6VarA == null) {
                y40.m("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return null;
            }
            rb3 rb3Var = (rb3) wc5.z(h35.a(rb3.class), bu6VarA, bx0.p(bu6VarA, i82Var), bu6VarA instanceof tc2 ? ((tc2) bu6VarA).getDefaultViewModelCreationExtras() : zx0.b, i82Var);
            bu6 bu6VarA2 = q93.a(i82Var);
            if (bu6VarA2 == null) {
                y40.m("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return null;
            }
            su suVar = (su) wc5.z(h35.a(su.class), bu6VarA2, bx0.p(bu6VarA2, i82Var), bu6VarA2 instanceof tc2 ? ((tc2) bu6VarA2).getDefaultViewModelCreationExtras() : zx0.b, i82Var);
            bu6 bu6VarA3 = q93.a(i82Var);
            if (bu6VarA3 == null) {
                y40.m("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return null;
            }
            z04 z04Var = (z04) wc5.z(h35.a(z04.class), bu6VarA3, bx0.p(bu6VarA3, i82Var), bu6VarA3 instanceof tc2 ? ((tc2) bu6VarA3).getDefaultViewModelCreationExtras() : zx0.b, i82Var);
            mainActivity.ObserveOrientation(rb3Var, i82Var, 0);
            mainActivity.AdjustScreenOrientation(rb3Var, i82Var, 0);
            mainActivity.ManageNotificationService(suVar, z04Var, i82Var, 0);
            boolean zH = i82Var.h(mainActivity);
            Object objN = i82Var.N();
            if (zH || objN == hq0.a) {
                objN = new k0(29, mainActivity);
                i82Var.j0(objN);
            }
            a72 a72Var = (a72) objN;
            bu6 bu6VarA4 = q93.a(i82Var);
            if (bu6VarA4 == null) {
                y40.m("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return null;
            }
            fh0 fh0VarA = h35.a(oy3.class);
            ug0 ug0Var = new ug0(1);
            ug0Var.b(h35.a(oy3.class), a72Var);
            qs2.c(onCreate$lambda$0$0$0$1(p7.n(((oy3) wc5.z(fh0VarA, bu6VarA4, ug0Var.d(), sd5.k(bu6VarA4), i82Var)).b, i82Var)), rb3Var, suVar, mainActivity.getMatomoTracker(), i82Var, 0);
        } else {
            i82Var.T();
        }
        return nn6.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final oy3 onCreate$lambda$0$0$0$0$0(MainActivity mainActivity, by0 by0Var) {
        by0Var.getClass();
        Context applicationContext = mainActivity.getApplicationContext();
        applicationContext.getClass();
        return new oy3(new ps0(applicationContext, 1));
    }

    private static final boolean onCreate$lambda$0$0$0$1(fw5 fw5Var) {
        return ((Boolean) fw5Var.getValue()).booleanValue();
    }

    public final void AdjustScreenOrientation(rb3 rb3Var, iq0 iq0Var, int i) {
        int i2;
        rb3Var.getClass();
        i82 i82Var = (i82) iq0Var;
        i82Var.b0(593393841);
        if ((i & 6) == 0) {
            i2 = (i82Var.h(rb3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = 1;
        if (i82Var.Q(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) i82Var.j(vd.b);
            qu3 qu3VarB = d.b(rb3Var.f, i82Var);
            Boolean boolValueOf = Boolean.valueOf(AdjustScreenOrientation$lambda$0(qu3VarB));
            boolean zH = i82Var.h(context) | i82Var.f(qu3VarB);
            Object objN = i82Var.N();
            if (zH || objN == hq0.a) {
                objN = new k03(8, context, qu3VarB);
                i82Var.j0(objN);
            }
            t85.n(boolValueOf, (a72) objN, i82Var);
        } else {
            i82Var.T();
        }
        s15 s15VarT = i82Var.t();
        if (s15VarT != null) {
            s15VarT.d = new ib3(this, rb3Var, i, i3);
        }
    }

    public final void LockScreenOrientation(int i, iq0 iq0Var, int i2) {
        int i3;
        i82 i82Var = (i82) iq0Var;
        i82Var.b0(-1325885847);
        int i4 = 2;
        if ((i2 & 6) == 0) {
            i3 = (i82Var.d(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i5 = 0;
        if (i82Var.Q(i3 & 1, (i3 & 3) != 2)) {
            Context context = (Context) i82Var.j(vd.b);
            Integer numValueOf = Integer.valueOf(i);
            boolean zH = i82Var.h(context) | ((i3 & 14) == 4);
            Object objN = i82Var.N();
            if (zH || objN == hq0.a) {
                objN = new u03(context, i, i4);
                i82Var.j0(objN);
            }
            t85.n(numValueOf, (a72) objN, i82Var);
        } else {
            i82Var.T();
        }
        s15 s15VarT = i82Var.t();
        if (s15VarT != null) {
            s15VarT.d = new jb3(this, i, i2, i5);
        }
    }

    public final void ManageNotificationService(su suVar, z04 z04Var, iq0 iq0Var, int i) {
        int i2;
        z04 z04Var2;
        Object yiVar;
        suVar.getClass();
        z04Var.getClass();
        i82 i82Var = (i82) iq0Var;
        i82Var.b0(-295336768);
        if ((i & 6) == 0) {
            i2 = (i82Var.h(suVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= i82Var.h(z04Var) ? 32 : 16;
        }
        if (i82Var.Q(i2 & 1, (i2 & 19) != 18)) {
            y43 y43Var = (y43) i82Var.j(l93.a);
            qu3 qu3VarB = d.b(suVar.n, i82Var);
            UserResponse userResponseManageNotificationService$lambda$1 = ManageNotificationService$lambda$1(d.b(suVar.y, i82Var));
            String codeUser = userResponseManageNotificationService$lambda$1 != null ? userResponseManageNotificationService$lambda$1.getCodeUser() : null;
            if (codeUser == null) {
                codeUser = MediaItem.DEFAULT_MEDIA_ID;
            }
            String str = codeUser;
            Boolean boolValueOf = Boolean.valueOf(ManageNotificationService$lambda$0(qu3VarB));
            boolean zF = i82Var.f(qu3VarB) | i82Var.f(str) | i82Var.h(z04Var) | i82Var.h(y43Var);
            Object objN = i82Var.N();
            if (zF || objN == hq0.a) {
                z04Var2 = z04Var;
                yiVar = new yi(str, z04Var2, y43Var, qu3VarB, 9);
                i82Var.j0(yiVar);
            } else {
                yiVar = objN;
                z04Var2 = z04Var;
            }
            t85.p(y43Var, boolValueOf, str, (a72) yiVar, i82Var);
        } else {
            z04Var2 = z04Var;
            i82Var.T();
        }
        s15 s15VarT = i82Var.t();
        if (s15VarT != null) {
            s15VarT.d = new m6(i, 16, this, suVar, z04Var2);
        }
    }

    public final void ObserveOrientation(rb3 rb3Var, iq0 iq0Var, int i) {
        int i2;
        rb3Var.getClass();
        i82 i82Var = (i82) iq0Var;
        i82Var.b0(-1411248682);
        if ((i & 6) == 0) {
            i2 = (i82Var.h(rb3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = 0;
        if (i82Var.Q(i2 & 1, (i2 & 3) != 2)) {
            int i4 = ((Configuration) i82Var.j(vd.a)).orientation;
            qu3 qu3VarB = d.b(rb3Var.h, i82Var);
            Integer numValueOf = Integer.valueOf(i4);
            Boolean boolValueOf = Boolean.valueOf(ObserveOrientation$lambda$0(qu3VarB));
            boolean zF = i82Var.f(qu3VarB) | i82Var.d(i4) | i82Var.h(rb3Var);
            Object objN = i82Var.N();
            if (zF || objN == hq0.a) {
                objN = new mj1(i4, rb3Var, qu3VarB, (cw0) null);
                i82Var.j0(objN);
            }
            t85.x(numValueOf, boolValueOf, (o72) objN, i82Var);
        } else {
            i82Var.T();
        }
        s15 s15VarT = i82Var.t();
        if (s15VarT != null) {
            s15VarT.d = new ib3(this, rb3Var, i, i3);
        }
    }

    public final oh6 getMatomoTracker() {
        oh6 oh6Var = this.matomoTracker;
        if (oh6Var != null) {
            return oh6Var;
        }
        qs2.c0("matomoTracker");
        throw null;
    }

    public final il5 getNewIntentFlow() {
        return this.newIntentFlow;
    }

    @Override // defpackage.sd2, defpackage.on0, defpackage.nn0, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        long j = ej0.m;
        l26 l26Var = new l26(ps2.C(j), ps2.C(j), 1, new gj5(24));
        int iC = ps2.C(j);
        int i = 2;
        l26 l26Var2 = new l26(iC, iC, 2, new gj5(25));
        ao1 ao1Var = tn1.a;
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        ao1 vn1Var = tn1.a;
        if (vn1Var == null) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 35) {
                vn1Var = new zn1();
            } else if (i2 >= 30) {
                vn1Var = new yn1();
            } else if (i2 >= 29) {
                vn1Var = new xn1();
            } else if (i2 >= 28) {
                vn1Var = new wn1();
            } else {
                vn1Var = i2 >= 26 ? new vn1() : new un1();
            }
            tn1.a = vn1Var;
        }
        ao1 ao1Var2 = vn1Var;
        dy dyVar = new dy(ao1Var2, l26Var2, l26Var, this, decorView, 2);
        ViewGroup viewGroup = (ViewGroup) decorView;
        int i3 = 0;
        while (i3 < viewGroup.getChildCount()) {
            int i4 = i3 + 1;
            View childAt = viewGroup.getChildAt(i3);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            if (childAt.getTag() instanceof ao1) {
                dyVar.run();
                Window window = getWindow();
                window.getClass();
                ao1Var2.a(window);
                pn0.a(this, new yn0(new kb3(this, i), true, -81636107));
            }
            i3 = i4;
        }
        sn1 sn1Var = new sn1(dyVar, viewGroup.getContext());
        sn1Var.setTag(ao1Var2);
        sn1Var.setVisibility(8);
        sn1Var.setWillNotDraw(true);
        viewGroup.addView(sn1Var);
        dyVar.run();
        Window window2 = getWindow();
        window2.getClass();
        ao1Var2.a(window2);
        pn0.a(this, new yn0(new kb3(this, i), true, -81636107));
    }

    @Override // defpackage.on0, android.app.Activity
    public void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        this._newIntentFlow.h(intent);
    }

    public final void setMatomoTracker(oh6 oh6Var) {
        oh6Var.getClass();
        this.matomoTracker = oh6Var;
    }
}
