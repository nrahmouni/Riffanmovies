package ed;

import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class j0 implements LazyValue {
    public final /* synthetic */ io.bidmachine.ads.networks.gam_dynamic.a a;
    public final /* synthetic */ long b;

    public /* synthetic */ j0(io.bidmachine.ads.networks.gam_dynamic.a aVar, long j) {
        this.a = aVar;
        this.b = j;
    }

    public final Object get() {
        return io.bidmachine.ads.networks.gam_dynamic.a.g(this.a, this.b);
    }
}
