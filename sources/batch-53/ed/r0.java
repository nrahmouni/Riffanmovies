package ed;

import io.bidmachine.ads.networks.gam_dynamic.WaterfallLoader;
import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class r0 implements LazyValue {
    public final /* synthetic */ WaterfallLoader a;
    public final /* synthetic */ long b;

    public /* synthetic */ r0(WaterfallLoader waterfallLoader, long j) {
        this.a = waterfallLoader;
        this.b = j;
    }

    public final Object get() {
        return WaterfallLoader.c(this.a, this.b);
    }
}
