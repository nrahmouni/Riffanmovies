package ed;

import io.bidmachine.ads.networks.gam_dynamic.InternalAd;
import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class b0 implements LazyValue {
    public final /* synthetic */ InternalAd a;

    public /* synthetic */ b0(InternalAd internalAd) {
        this.a = internalAd;
    }

    public final Object get() {
        return InternalAd.f(this.a);
    }
}
