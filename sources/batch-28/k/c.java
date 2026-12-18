package k;

import android.app.Activity;
import com.applovin.mediation.ads.MaxAppOpenAd;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: ApplovinSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class c implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ c0 b;

    public c(c0 c0Var, Activity activity) {
        this.b = c0Var;
        this.a = activity;
    }

    public final void onFailed(int i, String str) {
        this.b.B(str);
    }

    public final void onSuccess() {
        c0 c0Var = this.b;
        c0.Q(c0Var, new MaxAppOpenAd(c0.R(c0Var), this.a.getApplicationContext()));
        c0.P(this.b).setListener(c0.O(this.b));
        c0.P(this.b).loadAd();
    }
}
