package ad;

import io.bidmachine.NetworkAdUnit;
import io.bidmachine.ads.networks.gam.GAMLoader;
import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class e implements LazyValue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NetworkAdUnit f3a;

    public /* synthetic */ e(NetworkAdUnit networkAdUnit) {
        this.f3a = networkAdUnit;
    }

    @Override // io.bidmachine.utils.lazy.LazyValue
    public final Object get() {
        return GAMLoader.a(this.f3a);
    }
}
