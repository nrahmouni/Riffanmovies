package rf;

import io.bidmachine.rendering.ad.view.AdView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class o implements Runnable {
    public final /* synthetic */ AdView a;

    public /* synthetic */ o(AdView adView) {
        this.a = adView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdView.r(this.a);
    }
}
