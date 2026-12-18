package yc;

import android.app.Activity;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: AdmobInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class d implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ g b;

    public d(g gVar, Activity activity) {
        this.b = gVar;
        this.a = activity;
    }

    public final void onFailed(int i, String str) {
        this.b.D(str);
    }

    public final void onSuccess() {
        InterstitialAd.load(this.a, g.P(this.b), new AdRequest.Builder().build(), g.U(this.b));
    }
}
