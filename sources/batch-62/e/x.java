package e;

import android.app.Activity;
import com.facebook.ads.NativeBannerAd;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: FacebookWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class x implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ m b;

    public x(m mVar, Activity activity) {
        this.b = mVar;
        this.a = activity;
    }

    public final void onFailed(int i2, String str) {
        this.b.B(str);
    }

    public final void onSuccess() {
        m.Y(this.b, new NativeBannerAd(this.a.getApplicationContext(), m.a0(this.b)));
        m.X(this.b).loadAd(m.X(this.b).buildLoadAdConfig().withAdListener(m.W(this.b)).build());
    }
}
