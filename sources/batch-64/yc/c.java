package yc;

import aj.i0;
import android.app.Activity;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: ApplovinInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class c implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ a0 b;

    public c(a0 a0Var, Activity activity) {
        this.b = a0Var;
        this.a = activity;
    }

    public final void onFailed(int i, String str) {
        this.b.D(str);
    }

    public final void onSuccess() {
        i0.a aVarA = i0.b().a(this.b.G);
        if (aVarA != null) {
            this.b.C = aVarA.a();
            MaxAd maxAdD = aVarA.d();
            if (this.b.C.isReady() && maxAdD != null) {
                this.b.C.setListener(this.b.H);
                this.b.H.onAdLoaded(maxAdD);
                return;
            }
        }
        this.b.C = new MaxInterstitialAd(this.b.G, this.a);
        this.b.C.setListener(this.b.H);
        this.b.C.loadAd();
    }
}
