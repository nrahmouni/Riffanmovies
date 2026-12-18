package yc;

/* JADX INFO: compiled from: MainInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class s implements Runnable {
    public final /* synthetic */ c0 a;

    public s(c0 c0Var) {
        this.a = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        c0 c0Var = this.a;
        synchronized (c0Var) {
            z = c0Var.D == 0;
        }
        if (z) {
            c0 c0Var2 = this.a;
            synchronized (c0Var2) {
                c0Var2.D++;
            }
            this.a.m("视频缓冲超时");
        }
    }
}
