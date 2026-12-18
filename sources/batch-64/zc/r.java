package zc;

import io.bidmachine.ads.networks.adaptiverendering.AdaptiveRenderingParamsKt;
import io.bidmachine.protobuf.rendering.Rendering;
import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class r implements LazyValue {
    public final /* synthetic */ Rendering.CacheType a;

    public /* synthetic */ r(Rendering.CacheType cacheType) {
        this.a = cacheType;
    }

    public final Object get() {
        return AdaptiveRenderingParamsKt.a(this.a);
    }
}
