package yc;

import android.app.Activity;
import com.facebook.ads.InterstitialAd;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: FacebookInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b0 implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ p b;

    public b0(p pVar, Activity activity) {
        this.b = pVar;
        this.a = activity;
    }

    public final void onFailed(int i, String str) {
        this.b.B(str);
    }

    public final void onSuccess() {
        p.Q(this.b, new InterstitialAd(this.a.getApplicationContext(), p.S(this.b)));
        p.P(this.b).loadAd(p.P(this.b).buildLoadAdConfig().withAdListener(p.O(this.b)).build());
    }
}
