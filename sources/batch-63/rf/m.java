package rf;

import io.bidmachine.rendering.ad.view.AdView;
import io.bidmachine.rendering.model.BrokenCreativeEvent;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class m implements Runnable {
    public final /* synthetic */ AdView a;
    public final /* synthetic */ BrokenCreativeEvent b;

    public /* synthetic */ m(AdView adView, BrokenCreativeEvent brokenCreativeEvent) {
        this.a = adView;
        this.b = brokenCreativeEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdView.j(this.a, this.b);
    }
}
