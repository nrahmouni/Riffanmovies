package ed;

import io.bidmachine.ads.networks.gam_dynamic.InternalAd;
import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class z implements LazyValue {
    public final /* synthetic */ InternalAd a;

    public /* synthetic */ z(InternalAd internalAd) {
        this.a = internalAd;
    }

    public final Object get() {
        return InternalAd.c(this.a);
    }
}
