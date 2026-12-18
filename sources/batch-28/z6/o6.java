package z6;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class o6 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ com.inmobi.media.f5 c;

    public /* synthetic */ o6(String str, boolean z, com.inmobi.media.f5 f5Var) {
        this.a = str;
        this.b = z;
        this.c = f5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.inmobi.media.u2.c(this.a, this.b, this.c);
    }
}
