package vf;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ io.bidmachine.rendering.internal.animation.a a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ b(io.bidmachine.rendering.internal.animation.a aVar, Runnable runnable) {
        this.a = aVar;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        io.bidmachine.rendering.internal.animation.a.c(this.a, this.b);
    }
}
