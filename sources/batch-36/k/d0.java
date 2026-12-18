package k;

import android.app.Activity;
import com.facebook.ads.InterstitialAd;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: FacebookSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class d0 implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ o b;

    public d0(o oVar, Activity activity) {
        this.b = oVar;
        this.a = activity;
    }

    public final void onFailed(int i, String str) {
        this.b.B(str);
    }

    public final void onSuccess() {
        o.Q(this.b, new InterstitialAd(this.a.getApplicationContext(), o.S(this.b)));
        o.P(this.b).loadAd(o.P(this.b).buildLoadAdConfig().withAdListener(o.O(this.b)).build());
    }
}
