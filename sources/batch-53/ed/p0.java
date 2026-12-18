package ed;

import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class p0 implements LazyValue {
    public final /* synthetic */ io.bidmachine.ads.networks.gam_dynamic.a a;
    public final /* synthetic */ String b;

    public /* synthetic */ p0(io.bidmachine.ads.networks.gam_dynamic.a aVar, String str) {
        this.a = aVar;
        this.b = str;
    }

    public final Object get() {
        return io.bidmachine.ads.networks.gam_dynamic.a.f(this.a, this.b);
    }
}
