package c;

import android.app.Activity;
import com.facebook.ads.RewardedVideoAd;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: FacebookRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class z implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ n b;

    public z(n nVar, Activity activity) {
        this.b = nVar;
        this.a = activity;
    }

    public final void onFailed(int i, String str) {
        this.b.B(str);
    }

    public final void onSuccess() {
        n.P(this.b, new RewardedVideoAd(this.a.getApplicationContext(), n.R(this.b)));
        n.O(this.b).loadAd(n.O(this.b).buildLoadAdConfig().withAdListener(n.N(this.b)).build());
    }
}
