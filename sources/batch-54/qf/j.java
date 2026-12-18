package qf;

import io.bidmachine.rendering.ad.fullscreen.FullScreenAd;
import io.bidmachine.rendering.model.PrivacySheetParams;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class j implements Runnable {
    public final /* synthetic */ FullScreenAd a;
    public final /* synthetic */ PrivacySheetParams b;

    public /* synthetic */ j(FullScreenAd fullScreenAd, PrivacySheetParams privacySheetParams) {
        this.a = fullScreenAd;
        this.b = privacySheetParams;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FullScreenAd.q(this.a, this.b);
    }
}
