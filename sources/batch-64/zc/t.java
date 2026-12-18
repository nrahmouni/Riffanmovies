package zc;

import io.bidmachine.ads.networks.adaptiverendering.AdaptiveRenderingParamsKt;
import io.bidmachine.protobuf.rendering.Rendering;
import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class t implements LazyValue {
    public final /* synthetic */ Rendering.Image.ScaleType a;

    public /* synthetic */ t(Rendering.Image.ScaleType scaleType) {
        this.a = scaleType;
    }

    public final Object get() {
        return AdaptiveRenderingParamsKt.d(this.a);
    }
}
