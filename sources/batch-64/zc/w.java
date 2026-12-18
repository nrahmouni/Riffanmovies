package zc;

import io.bidmachine.ads.networks.adaptiverendering.AdaptiveRenderingParamsKt;
import io.bidmachine.protobuf.rendering.Rendering;
import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class w implements LazyValue {
    public final /* synthetic */ Rendering.Orientation a;

    public /* synthetic */ w(Rendering.Orientation orientation) {
        this.a = orientation;
    }

    public final Object get() {
        return AdaptiveRenderingParamsKt.i(this.a);
    }
}
