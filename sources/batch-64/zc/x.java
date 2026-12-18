package zc;

import io.bidmachine.ads.networks.adaptiverendering.AdaptiveRenderingParamsKt;
import io.bidmachine.protobuf.rendering.Rendering;
import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class x implements LazyValue {
    public final /* synthetic */ Rendering.Phase.Event.Task.TaskName a;

    public /* synthetic */ x(Rendering.Phase.Event.Task.TaskName taskName) {
        this.a = taskName;
    }

    public final Object get() {
        return AdaptiveRenderingParamsKt.c(this.a);
    }
}
