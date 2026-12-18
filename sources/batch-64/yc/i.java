package yc;

/* JADX INFO: compiled from: ApplovinInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class i implements Runnable {
    public final /* synthetic */ a0 a;

    public i(a0 a0Var) {
        this.a = a0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0 a0Var = this.a;
        if (a0Var.D) {
            return;
        }
        a0Var.B("load ad time out!");
        this.a.E = true;
    }
}
