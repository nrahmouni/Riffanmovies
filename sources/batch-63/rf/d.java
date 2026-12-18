package rf;

import io.bidmachine.rendering.ad.view.AdView;
import io.bidmachine.rendering.model.PrivacySheetParams;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ AdView a;
    public final /* synthetic */ PrivacySheetParams b;

    public /* synthetic */ d(AdView adView, PrivacySheetParams privacySheetParams) {
        this.a = adView;
        this.b = privacySheetParams;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdView.l(this.a, this.b);
    }
}
