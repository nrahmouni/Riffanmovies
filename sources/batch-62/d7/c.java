package d7;

import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ LevelPlayNativeAd a;
    public final /* synthetic */ AdapterNativeAdData b;
    public final /* synthetic */ AdapterNativeAdViewBinder c;
    public final /* synthetic */ AdInfo d;

    public /* synthetic */ c(LevelPlayNativeAd levelPlayNativeAd, AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder, AdInfo adInfo) {
        this.a = levelPlayNativeAd;
        this.b = adapterNativeAdData;
        this.c = adapterNativeAdViewBinder;
        this.d = adInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LevelPlayNativeAd.f(this.a, this.b, this.c, this.d);
    }
}
