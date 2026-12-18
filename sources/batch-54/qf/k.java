package qf;

import io.bidmachine.rendering.ad.fullscreen.FullScreenAd;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class k implements Runnable {
    public final /* synthetic */ FullScreenAd a;

    public /* synthetic */ k(FullScreenAd fullScreenAd) {
        this.a = fullScreenAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FullScreenAd.p(this.a);
    }
}
