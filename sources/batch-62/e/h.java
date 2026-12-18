package e;

/* JADX INFO: compiled from: InmobiWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class h implements Runnable {
    public final /* synthetic */ k a;

    public h(k kVar) {
        this.a = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.a;
        if (kVar.N) {
            return;
        }
        kVar.B("load ad time out!");
    }
}
