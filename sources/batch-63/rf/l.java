package rf;

import io.bidmachine.rendering.ad.view.AdView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class l implements io.bidmachine.rendering.internal.n {
    public final /* synthetic */ AdView a;
    public final /* synthetic */ io.bidmachine.rendering.internal.view.f b;

    public /* synthetic */ l(AdView adView, io.bidmachine.rendering.internal.view.f fVar) {
        this.a = adView;
        this.b = fVar;
    }

    @Override // io.bidmachine.util.SafeRunnable
    public final void onRun() {
        AdView.v(this.a, this.b);
    }
}
