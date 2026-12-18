package l;

/* JADX INFO: compiled from: InmobiNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class i implements Runnable {
    public final /* synthetic */ l a;

    public i(l lVar) {
        this.a = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar = this.a;
        if (lVar.F) {
            return;
        }
        lVar.B("load ad time out!");
    }
}
