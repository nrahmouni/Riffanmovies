package bn;

import android.app.Activity;
import com.facebook.ads.NativeBannerAd;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: FacebookPauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class x implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ e b;

    public x(e eVar, Activity activity) {
        this.b = eVar;
        this.a = activity;
    }

    public final void onFailed(int i, String str) {
        this.b.B(str);
    }

    public final void onSuccess() {
        this.b.G = new NativeBannerAd(this.a.getApplicationContext(), this.b.I);
        this.b.G.loadAd(this.b.G.buildLoadAdConfig().withAdListener(this.b.J).build());
    }
}
