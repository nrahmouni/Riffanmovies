package rf;

import io.bidmachine.rendering.ad.view.AdView;
import io.bidmachine.rendering.model.Error;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ AdView a;
    public final /* synthetic */ Error b;

    public /* synthetic */ a(AdView adView, Error error) {
        this.a = adView;
        this.b = error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdView.t(this.a, this.b);
    }
}
