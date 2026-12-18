package xf;

import io.bidmachine.rendering.model.BrokenCreativeEvent;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ io.bidmachine.rendering.internal.view.f a;
    public final /* synthetic */ BrokenCreativeEvent b;

    public /* synthetic */ d(io.bidmachine.rendering.internal.view.f fVar, BrokenCreativeEvent brokenCreativeEvent) {
        this.a = fVar;
        this.b = brokenCreativeEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        io.bidmachine.rendering.internal.view.f.e(this.a, this.b);
    }
}
