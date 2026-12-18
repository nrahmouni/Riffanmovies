package i4;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class x implements Runnable {
    public final /* synthetic */ b0.a a;
    public final /* synthetic */ b0 b;
    public final /* synthetic */ r.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0.c f147d;

    public /* synthetic */ x(b0.a aVar, b0 b0Var, r.a aVar2, b0.c cVar) {
        this.a = aVar;
        this.b = b0Var;
        this.c = aVar2;
        this.f147d = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0.a.b(this.a, this.b, this.c, this.f147d);
    }
}
