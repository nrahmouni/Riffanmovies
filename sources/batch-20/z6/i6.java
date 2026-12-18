package z6;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class i6 implements Runnable {
    public final /* synthetic */ com.inmobi.media.t3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;

    public /* synthetic */ i6(com.inmobi.media.t3 t3Var, int i, int i2, int i3, int i4, int i5) {
        this.a = t3Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.inmobi.media.t3.a(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
