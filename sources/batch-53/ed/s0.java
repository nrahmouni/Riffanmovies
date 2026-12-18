package ed;

import io.bidmachine.ads.networks.gam_dynamic.WaterfallLoader;
import io.bidmachine.protobuf.Waterfall;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class s0 implements Runnable {
    public final /* synthetic */ WaterfallLoader a;
    public final /* synthetic */ Waterfall.Configuration.AdUnit b;

    public /* synthetic */ s0(WaterfallLoader waterfallLoader, Waterfall.Configuration.AdUnit adUnit) {
        this.a = waterfallLoader;
        this.b = adUnit;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WaterfallLoader.d(this.a, this.b);
    }
}
