package ed;

import io.bidmachine.ads.networks.gam_dynamic.InternalAd;
import io.bidmachine.protobuf.Waterfall;
import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a0 implements LazyValue {
    public final /* synthetic */ InternalAd a;
    public final /* synthetic */ Waterfall.Result.EstimatedPrice b;

    public /* synthetic */ a0(InternalAd internalAd, Waterfall.Result.EstimatedPrice estimatedPrice) {
        this.a = internalAd;
        this.b = estimatedPrice;
    }

    public final Object get() {
        return InternalAd.d(this.a, this.b);
    }
}
