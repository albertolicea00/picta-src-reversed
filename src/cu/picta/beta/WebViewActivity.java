package cu.picta.beta;

import android.os.Bundle;
import defpackage.i82;
import defpackage.iq0;
import defpackage.nn6;
import defpackage.on0;
import defpackage.pn0;
import defpackage.s40;
import defpackage.w80;
import defpackage.yn0;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8e6c70bd238c50375d2e8fd915b95d7c21985a606749bf4fc94f12f92148a09c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcu/picta/beta/WebViewActivity;", "Lon0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lnn6;", "onCreate", "(Landroid/os/Bundle;)V", "app"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WebViewActivity extends on0 {
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final nn6 onCreate$lambda$0(String str, iq0 iq0Var, int i) {
        i82 i82Var = (i82) iq0Var;
        if (i82Var.Q(i & 1, (i & 3) != 2)) {
            s40.j(str, i82Var, 0);
        } else {
            i82Var.T();
        }
        return nn6.a;
    }

    @Override // defpackage.on0, defpackage.nn0, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String stringExtra = getIntent().getStringExtra("url");
        if (stringExtra == null) {
            finish();
        } else {
            pn0.a(this, new yn0(new w80(stringExtra, 22), true, -597313969));
        }
    }
}
