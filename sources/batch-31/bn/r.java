package bn;

/* JADX INFO: compiled from: InmobiPauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class r implements Runnable {
    public final /* synthetic */ h a;

    public r(h hVar) {
        this.a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.a;
        if (hVar.I) {
            return;
        }
        hVar.B("load ad time out!");
    }
}
