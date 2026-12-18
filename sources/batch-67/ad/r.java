package ad;

import io.bidmachine.ads.networks.gam.InternalGAMAd;
import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class r implements LazyValue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InternalGAMAd f11a;

    public /* synthetic */ r(InternalGAMAd internalGAMAd) {
        this.f11a = internalGAMAd;
    }

    @Override // io.bidmachine.utils.lazy.LazyValue
    public final Object get() {
        return InternalGAMAd.a(this.f11a);
    }
}
