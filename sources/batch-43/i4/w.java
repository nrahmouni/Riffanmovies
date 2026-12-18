package i4;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class w implements Runnable {
    public final /* synthetic */ b0.a a;
    public final /* synthetic */ b0 b;
    public final /* synthetic */ b0.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0.c f146d;

    public /* synthetic */ w(b0.a aVar, b0 b0Var, b0.b bVar, b0.c cVar) {
        this.a = aVar;
        this.b = b0Var;
        this.c = bVar;
        this.f146d = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0.a.a(this.a, this.b, this.c, this.f146d);
    }
}
