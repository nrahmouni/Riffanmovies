package k;

/* JADX INFO: compiled from: ApplovinSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class i implements Runnable {
    public final /* synthetic */ c0 a;

    public i(c0 c0Var) {
        this.a = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0 c0Var = this.a;
        if (c0Var.E) {
            return;
        }
        c0Var.B("load ad time out!");
        this.a.F = true;
    }
}
