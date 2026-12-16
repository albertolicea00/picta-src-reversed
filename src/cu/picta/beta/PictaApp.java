package cu.picta.beta;

import android.app.Application;
import defpackage.q71;
import defpackage.s82;
import defpackage.uf4;
import defpackage.vf4;
import defpackage.zn;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
public final class PictaApp extends Application implements s82 {
    public static PictaApp m;
    public static volatile int n;
    public boolean k = false;
    public final zn l = new zn(new q71(13, this));

    public final void a() {
        if (!this.k) {
            this.k = true;
            ((vf4) this.l.generatedComponent()).getClass();
        }
        super.onCreate();
    }

    @Override // defpackage.s82
    public final Object generatedComponent() {
        return this.l.generatedComponent();
    }

    @Override // android.app.Application
    public final void onCreate() {
        a();
        m = this;
        registerActivityLifecycleCallbacks(new uf4());
    }
}
