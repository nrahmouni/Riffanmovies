package i4;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class s implements Runnable {
    public final /* synthetic */ b0.a a;
    public final /* synthetic */ b0 b;
    public final /* synthetic */ b0.c c;

    public /* synthetic */ s(b0.a aVar, b0 b0Var, b0.c cVar) {
        this.a = aVar;
        this.b = b0Var;
        this.c = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0.a.d(this.a, this.b, this.c);
    }
}
