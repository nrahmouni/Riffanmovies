package qf;

import io.bidmachine.rendering.ad.fullscreen.FullScreenAd;
import io.bidmachine.rendering.ad.fullscreen.FullScreenAdListener;
import io.bidmachine.rendering.model.BrokenCreativeEvent;
import io.bidmachine.util.Executable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class g implements Executable {
    public final /* synthetic */ FullScreenAd a;
    public final /* synthetic */ BrokenCreativeEvent b;

    public /* synthetic */ g(FullScreenAd fullScreenAd, BrokenCreativeEvent brokenCreativeEvent) {
        this.a = fullScreenAd;
        this.b = brokenCreativeEvent;
    }

    public final void execute(Object obj) {
        FullScreenAd.k(this.a, this.b, (FullScreenAdListener) obj);
    }
}
