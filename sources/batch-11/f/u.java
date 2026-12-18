package f;

import android.app.Activity;
import com.facebook.ads.NativeAd;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: FacebookBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ r b;

    public u(r rVar, Activity activity) {
        this.b = rVar;
        this.a = activity;
    }

    public final void onFailed(int i, String str) {
        this.b.B(str);
    }

    public final void onSuccess() {
        this.b.E = new NativeAd(this.a.getApplicationContext(), this.b.F);
        this.b.E.loadAd(this.b.E.buildLoadAdConfig().withAdListener(this.b.G).build());
    }
}
