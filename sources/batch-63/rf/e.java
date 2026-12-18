package rf;

import io.bidmachine.rendering.ad.view.AdView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class e implements io.bidmachine.rendering.internal.n {
    public final /* synthetic */ AdView a;

    public /* synthetic */ e(AdView adView) {
        this.a = adView;
    }

    @Override // io.bidmachine.util.SafeRunnable
    public final void onRun() {
        AdView.k(this.a);
    }
}
