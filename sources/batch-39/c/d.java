package c;

import android.app.Activity;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.yk.e.inf.IComCallback;

/* JADX INFO: compiled from: AdmobRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class d implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ f b;

    public d(f fVar, Activity activity) {
        this.b = fVar;
        this.a = activity;
    }

    public final void onFailed(int i, String str) {
        this.b.D(str);
    }

    public final void onSuccess() {
        RewardedAd.load(this.a, this.b.F, new AdRequest.Builder().build(), this.b.H);
    }
}
