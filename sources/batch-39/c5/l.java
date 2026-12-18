package c5;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class l implements Runnable {
    public final /* synthetic */ k.c a;
    public final /* synthetic */ k b;

    public /* synthetic */ l(k.c cVar, k kVar) {
        this.a = cVar;
        this.b = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k.c.a(this.a, this.b);
    }
}
