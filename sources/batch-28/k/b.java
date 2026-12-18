package k;

/* JADX INFO: compiled from: MainSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class b implements Runnable {
    public final /* synthetic */ x a;

    public b(x xVar) {
        this.a = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x xVar = this.a;
        if (xVar.J) {
            return;
        }
        xVar.K = true;
        xVar.m("视频缓冲超时");
    }
}
