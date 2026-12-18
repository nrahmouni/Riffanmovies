package aj;

/* JADX INFO: compiled from: ComUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class n implements Runnable {
    public final /* synthetic */ l.a a;
    public final /* synthetic */ int b;

    public n(l.a aVar, int i) {
        this.a = aVar;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l.a aVar = this.a;
        if (aVar != null) {
            ((e) aVar).a(this.b);
        }
    }
}
