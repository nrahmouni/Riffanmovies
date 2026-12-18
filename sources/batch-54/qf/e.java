package qf;

import io.bidmachine.rendering.ad.fullscreen.FullScreenAd;
import io.bidmachine.rendering.model.Error;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ FullScreenAd a;
    public final /* synthetic */ Error b;

    public /* synthetic */ e(FullScreenAd fullScreenAd, Error error) {
        this.a = fullScreenAd;
        this.b = error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FullScreenAd.i(this.a, this.b);
    }
}
