package d7;

import com.ironsource.mediationsdk.ads.nativead.LevelPlayNativeAd;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ LevelPlayNativeAd a;
    public final /* synthetic */ IronSourceError b;

    public /* synthetic */ d(LevelPlayNativeAd levelPlayNativeAd, IronSourceError ironSourceError) {
        this.a = levelPlayNativeAd;
        this.b = ironSourceError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LevelPlayNativeAd.b(this.a, this.b);
    }
}
