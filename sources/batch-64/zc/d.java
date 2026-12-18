package zc;

import io.bidmachine.ads.networks.adaptiverendering.AdaptiveRenderingParams;
import io.bidmachine.protobuf.rendering.Rendering;
import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class d implements LazyValue {
    public final /* synthetic */ Rendering.Phase.ViewComponent.Layout.Constraint.Anchor a;

    public /* synthetic */ d(Rendering.Phase.ViewComponent.Layout.Constraint.Anchor anchor) {
        this.a = anchor;
    }

    public final Object get() {
        return AdaptiveRenderingParams.p(this.a);
    }
}
