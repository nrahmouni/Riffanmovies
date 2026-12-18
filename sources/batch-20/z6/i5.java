package z6;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class i5 implements Runnable {
    public final /* synthetic */ com.inmobi.media.b2 a;
    public final /* synthetic */ com.inmobi.media.h7 b;

    public /* synthetic */ i5(com.inmobi.media.b2 b2Var, com.inmobi.media.h7 h7Var) {
        this.a = b2Var;
        this.b = h7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.inmobi.media.h7.a(this.a, this.b);
    }
}
