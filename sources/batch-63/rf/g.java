package rf;

import io.bidmachine.rendering.ad.view.AdView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class g implements io.bidmachine.rendering.internal.n {
    public final /* synthetic */ io.bidmachine.rendering.internal.view.f a;
    public final /* synthetic */ AdView b;

    public /* synthetic */ g(io.bidmachine.rendering.internal.view.f fVar, AdView adView) {
        this.a = fVar;
        this.b = adView;
    }

    @Override // io.bidmachine.util.SafeRunnable
    public final void onRun() {
        AdView.s(this.a, this.b);
    }
}
