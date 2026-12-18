package z6;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class r4 implements Runnable {
    public final /* synthetic */ com.inmobi.media.d7 a;
    public final /* synthetic */ com.inmobi.media.f7 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ r4(com.inmobi.media.d7 d7Var, com.inmobi.media.f7 f7Var, boolean z) {
        this.a = d7Var;
        this.b = f7Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.inmobi.media.d7.a(this.a, this.b, this.c);
    }
}
