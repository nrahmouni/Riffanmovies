package e5;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ f.b a;
    public final /* synthetic */ f.a b;

    public /* synthetic */ g(f.b bVar, f.a aVar) {
        this.a = bVar;
        this.b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.b.a(this.a, this.b);
    }
}
