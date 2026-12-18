package d7;

import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ LevelPlayNativeAd a;
    public final /* synthetic */ AdInfo b;

    public /* synthetic */ e(LevelPlayNativeAd levelPlayNativeAd, AdInfo adInfo) {
        this.a = levelPlayNativeAd;
        this.b = adInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LevelPlayNativeAd.e(this.a, this.b);
    }
}
