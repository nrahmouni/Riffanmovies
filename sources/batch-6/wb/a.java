package wb;

/* JADX INFO: compiled from: DispatchGroup.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a {
    public int a = 0;
    public Runnable b;

    public synchronized void a() {
        this.a++;
    }

    public synchronized void b() {
        this.a--;
        d();
    }

    public void c(Runnable runnable) {
        this.b = runnable;
        d();
    }

    public final void d() {
        Runnable runnable;
        if (this.a > 0 || (runnable = this.b) == null) {
            return;
        }
        runnable.run();
    }
}
