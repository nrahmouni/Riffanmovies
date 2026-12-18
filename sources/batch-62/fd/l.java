package fd;

import com.google.android.gms.ads.rewarded.RewardedAd;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class l implements Runnable {
    public final /* synthetic */ j.b a;
    public final /* synthetic */ RewardedAd b;

    public /* synthetic */ l(j.b bVar, RewardedAd rewardedAd) {
        this.a = bVar;
        this.b = rewardedAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j.b.a(this.a, this.b);
    }
}
