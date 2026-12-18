package qf;

import io.bidmachine.rendering.ad.fullscreen.FullScreenAd;
import io.bidmachine.rendering.model.BrokenCreativeEvent;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ FullScreenAd a;
    public final /* synthetic */ BrokenCreativeEvent b;

    public /* synthetic */ c(FullScreenAd fullScreenAd, BrokenCreativeEvent brokenCreativeEvent) {
        this.a = fullScreenAd;
        this.b = brokenCreativeEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FullScreenAd.m(this.a, this.b);
    }
}
