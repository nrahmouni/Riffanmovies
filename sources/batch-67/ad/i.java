package ad;

import io.bidmachine.NetworkAdUnit;
import io.bidmachine.ads.networks.gam.GAMLoader;
import io.bidmachine.ads.networks.gam.InternalGAMAd;
import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class i implements LazyValue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NetworkAdUnit f5a;
    public final /* synthetic */ InternalGAMAd b;

    public /* synthetic */ i(NetworkAdUnit networkAdUnit, InternalGAMAd internalGAMAd) {
        this.f5a = networkAdUnit;
        this.b = internalGAMAd;
    }

    @Override // io.bidmachine.utils.lazy.LazyValue
    public final Object get() {
        return GAMLoader.c(this.f5a, this.b);
    }
}
