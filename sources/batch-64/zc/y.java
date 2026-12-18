package zc;

import io.bidmachine.ads.networks.adaptiverendering.AdaptiveRenderingParamsKt;
import io.bidmachine.protobuf.rendering.Rendering;
import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class y implements LazyValue {
    public final /* synthetic */ Rendering.Phase.Event.EventName a;

    public /* synthetic */ y(Rendering.Phase.Event.EventName eventName) {
        this.a = eventName;
    }

    public final Object get() {
        return AdaptiveRenderingParamsKt.e(this.a);
    }
}
