package qf;

import io.bidmachine.rendering.ad.fullscreen.FullScreenAd;
import io.bidmachine.rendering.ad.fullscreen.FullScreenAdListener;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.util.Executable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class f implements Executable {
    public final /* synthetic */ FullScreenAd a;
    public final /* synthetic */ PrivacySheetParams b;

    public /* synthetic */ f(FullScreenAd fullScreenAd, PrivacySheetParams privacySheetParams) {
        this.a = fullScreenAd;
        this.b = privacySheetParams;
    }

    public final void execute(Object obj) {
        FullScreenAd.o(this.a, this.b, (FullScreenAdListener) obj);
    }
}
