package l;

import android.app.Activity;
import com.facebook.ads.NativeBannerAd;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: FacebookNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class y implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ n b;

    public y(n nVar, Activity activity) {
        this.b = nVar;
        this.a = activity;
    }

    public final void onFailed(int i, String str) {
        this.b.B(str);
    }

    public final void onSuccess() {
        this.b.C = new NativeBannerAd(this.a.getApplicationContext(), this.b.F);
        this.b.C.loadAd(this.b.C.buildLoadAdConfig().withAdListener(this.b.G).build());
    }
}
