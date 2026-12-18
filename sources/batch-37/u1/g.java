package u1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ h a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ g(h hVar, Runnable runnable) {
        this.a = hVar;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.a(this.a, this.b);
    }
}
