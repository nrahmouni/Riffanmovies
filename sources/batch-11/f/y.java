package f;

/* JADX INFO: compiled from: InmobiBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y implements Runnable {
    public final /* synthetic */ k a;

    public y(k kVar) {
        this.a = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.a;
        if (kVar.F) {
            return;
        }
        kVar.B("load ad time out!");
    }
}
