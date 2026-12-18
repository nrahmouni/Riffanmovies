package i4;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class y implements Runnable {
    public final /* synthetic */ b0.a a;
    public final /* synthetic */ b0 b;
    public final /* synthetic */ r.a c;

    public /* synthetic */ y(b0.a aVar, b0 b0Var, r.a aVar2) {
        this.a = aVar;
        this.b = b0Var;
        this.c = aVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0.a.f(this.a, this.b, this.c);
    }
}
